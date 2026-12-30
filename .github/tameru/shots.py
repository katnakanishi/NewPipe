"""Starts the app on an emulator, opens the main screens and saves pictures and the log."""
import re
import subprocess
import time

PKG = "org.schabi.newpipe.tameru"
OUT = "result/"


def adb(*args):
    return subprocess.run(["adb", *args], capture_output=True, timeout=90)


def shell(cmd):
    return adb("shell", cmd).stdout.decode(errors="replace")


def shot(name):
    time.sleep(3)
    with open(f"{OUT}{name}.png", "wb") as f:
        f.write(adb("exec-out", "screencap", "-p").stdout)


def tap(text):
    for _ in range(4):
        shell("uiautomator dump /sdcard/u.xml")
        xml = shell("cat /sdcard/u.xml")
        for node in re.findall(r"<node [^>]*>", xml):
            if f'text="{text}"' in node or f'content-desc="{text}"' in node:
                a, b, c, d = map(int, re.search(r'bounds="\[(\d+),(\d+)\]\[(\d+),(\d+)\]"', node).groups())
                shell(f"input tap {(a + c) // 2} {(b + d) // 2}")
                return True
        time.sleep(2)
    print("not found:", text)
    return False


print(adb("install", "-r", OUT + "tameru.apk").stdout)
shell(f"pm grant {PKG} android.permission.POST_NOTIFICATIONS")
shell(f"cmd locale set-app-locales {PKG} --locales ja")
for mode in ("no", "yes"):
    n = "light" if mode == "no" else "dark"
    shell(f"cmd uimode night {mode}")
    shell(f"am force-stop {PKG}")
    shell(f"monkey -p {PKG} -c android.intent.category.LAUNCHER 1")
    time.sleep(8)
    shot(f"{n}-1-new")
    for i, t in enumerate(("チャンネル", "ためた", "その他")):
        tap(t)
        shot(f"{n}-{i + 2}")
    tap("聴いた番組")
    shot(f"{n}-5-history")
    shell("input keyevent 4")
    tap("設定")
    shot(f"{n}-6-settings")
    shell("input keyevent 4")
    tap("ためた")
    shot(f"{n}-7-saved-again")
    shell(f"am start -a android.intent.action.VIEW -d https://www.youtube.com/watch?v=aqz-KE-bpKQ -n {PKG}/org.schabi.newpipe.RouterActivity")
    time.sleep(12)
    shot(f"{n}-8-video")
    shell("input keyevent 4")
    shot(f"{n}-9-mini")
shell("input keyevent 3")
shot("launcher")
with open(OUT + "logcat.txt", "w") as f:
    f.write(shell("logcat -d -v time *:W | grep -iE 'newpipe|AndroidRuntime|FATAL' | tail -n 400"))
