package com.ss.android.ugc.aweme.feed.api;

import X.C1012950cME;
import X.C1235000i8N;
import X.C1259460ilp;
import X.C20060513Ui;
import X.InterfaceC773050UEa;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import java.util.concurrent.Callable;

/* loaded from: classes21.dex */
public abstract class FeedModuleServiceCommonImpl implements IFeedModuleService {
    @Override // com.ss.android.ugc.aweme.feed.api.IFeedModuleService
    public abstract /* synthetic */ void attachActivityToGlobalAcViewModel(FragmentActivity fragmentActivity);

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedModuleService
    public abstract /* synthetic */ Object fetchOpenRecommendFeed(String str, String str2, String str3, String str4, String str5, boolean z);

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedModuleService
    public abstract /* synthetic */ BaseComponentGroup<ViewModel> getRecommendFeedComponentGroup();

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedModuleService
    public abstract /* synthetic */ void initLegoInflate();

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedModuleService
    public abstract /* synthetic */ void initPosterSRProcessorOnHotStart();

    public abstract /* synthetic */ boolean isFromBaseFeedListFragment(Fragment fragment);

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedModuleService
    public abstract /* synthetic */ boolean isLandingSunroof(boolean z, String str);

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedModuleService
    public abstract /* synthetic */ boolean isSearchLongBarVisible(Fragment fragment);

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedModuleService
    public abstract /* synthetic */ void posterSRProcessorOnDestroy();

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedModuleService
    public abstract /* synthetic */ void preloadFeedRequest();

    public abstract /* synthetic */ Fragment recommendFragmentNewInstance(Context context);

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedModuleService
    public abstract /* synthetic */ void refreshFeedFragment(Fragment fragment, boolean z);

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedModuleService
    public abstract /* synthetic */ void releaseRecommendFeedApiLock();

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedModuleService
    public boolean fullscreenShowLive(String str) {
        return C1012950cME.LIZ(str);
    }

    public InterfaceC773050UEa newTopNoticeFeedManager(Activity activity, View view) {
        return new C1235000i8N(activity, view);
    }

    public void mobStartRequest(Fragment fragment, String str) {
        new C20060513Ui().LIZIZ(str);
    }

    public void commitFeedRequest(int i, WeakHandler weakHandler, Callable callable, int i2, boolean z) {
        C1259460ilp.LIZ(i, -1, weakHandler, callable, i2, z);
    }
}
