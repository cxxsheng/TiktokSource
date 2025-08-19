package com.ss.android.ugc.aweme.feed.api;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;

/* loaded from: classes21.dex */
public interface IFeedModuleService {
    void attachActivityToGlobalAcViewModel(FragmentActivity fragmentActivity);

    Object fetchOpenRecommendFeed(String str, String str2, String str3, String str4, String str5, boolean z);

    boolean fullscreenShowLive(String str);

    BaseComponentGroup<ViewModel> getRecommendFeedComponentGroup();

    void initLegoInflate();

    void initPosterSRProcessorOnHotStart();

    boolean isLandingSunroof(boolean z, String str);

    boolean isSearchLongBarVisible(Fragment fragment);

    void posterSRProcessorOnDestroy();

    void preloadFeedRequest();

    void refreshFeedFragment(Fragment fragment, boolean z);

    void releaseRecommendFeedApiLock();
}
