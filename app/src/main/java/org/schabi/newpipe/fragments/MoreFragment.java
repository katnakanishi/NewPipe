package org.schabi.newpipe.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.preference.PreferenceManager;

import org.schabi.newpipe.BaseFragment;
import org.schabi.newpipe.R;
import org.schabi.newpipe.databinding.FragmentMoreBinding;
import org.schabi.newpipe.util.NavigationHelper;
import org.schabi.newpipe.util.external_communication.ShareUtils;

/**
 * The last tab of the main screen: everything that used to be in the navigation drawer.
 */
public class MoreFragment extends BaseFragment {
    private FragmentMoreBinding binding;

    @Override
    public View onCreateView(@NonNull final LayoutInflater inflater,
                             @Nullable final ViewGroup container,
                             @Nullable final Bundle savedInstanceState) {
        binding = FragmentMoreBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    protected void initListeners() {
        super.initListeners();
        binding.moreLists.setOnClickListener(v -> NavigationHelper.openBookmarksFragment(
                requireActivity().getSupportFragmentManager()));
        binding.moreHistory.setOnClickListener(v -> NavigationHelper.openStatisticFragment(
                requireActivity().getSupportFragmentManager()));
        binding.moreSettings.setOnClickListener(v ->
                NavigationHelper.openSettings(requireContext()));
        binding.moreAbout.setOnClickListener(v -> NavigationHelper.openAbout(requireContext()));
        binding.moreDonation.setOnClickListener(v -> ShareUtils.openUrlInBrowser(
                requireContext(), getString(R.string.donation_url)));
    }

    @Override
    public void onResume() {
        super.onResume();
        final boolean isHistoryEnabled = PreferenceManager
                .getDefaultSharedPreferences(requireContext())
                .getBoolean(getString(R.string.enable_watch_history_key), true);
        binding.moreHistory.setVisibility(isHistoryEnabled ? View.VISIBLE : View.INVISIBLE);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
