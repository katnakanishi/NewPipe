package org.schabi.newpipe.settings.tabs;

import android.content.Context;

import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;

import org.schabi.newpipe.R;
import org.schabi.newpipe.fragments.MoreFragment;
import org.schabi.newpipe.local.feed.FeedFragment;
import org.schabi.newpipe.local.subscription.SubscriptionFragment;

import java.util.List;
import java.util.function.Supplier;

import us.shandian.giga.ui.fragment.MissionsFragment;

/**
 * The four fixed tabs at the bottom of the main screen.
 */
public final class HomeTabs {
    private HomeTabs() { }

    @NonNull
    public static List<HomeTab> get() {
        return List.of(
                new HomeTab(100, R.string.nav_new, R.string.fragment_feed_title,
                        R.drawable.ic_rss_feed, FeedFragment::new),
                new HomeTab(101, R.string.nav_channels, R.string.tab_subscriptions,
                        R.drawable.ic_tv, SubscriptionFragment::new),
                new HomeTab(102, R.string.nav_saved, R.string.saved_title,
                        R.drawable.ic_file_download, MissionsFragment::new),
                new HomeTab(103, R.string.nav_more, R.string.nav_more,
                        R.drawable.ic_more_horiz, MoreFragment::new));
    }

    public static final class HomeTab extends Tab {
        private final int id;
        @StringRes
        private final int label;
        @StringRes
        private final int title;
        @DrawableRes
        private final int icon;
        private final Supplier<Fragment> fragment;

        private HomeTab(final int id, @StringRes final int label, @StringRes final int title,
                        @DrawableRes final int icon, final Supplier<Fragment> fragment) {
            this.id = id;
            this.label = label;
            this.title = title;
            this.icon = icon;
            this.fragment = fragment;
        }

        @Override
        public int getTabId() {
            return id;
        }

        /**
         * @param context used to load the text
         * @return the short text shown in the bottom bar
         */
        public String getLabel(final Context context) {
            return context.getString(label);
        }

        @Override
        public String getTabName(final Context context) {
            return context.getString(title);
        }

        @DrawableRes
        @Override
        public int getTabIconRes(final Context context) {
            return icon;
        }

        @Override
        public Fragment getFragment(final Context context) {
            return fragment.get();
        }
    }
}
