package com.ss.android.ugc.aweme.feed.api;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.c2recommend.FeedC2RecommendServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FeedC2RecommendService implements IFeedC2RecommendService {
    public static final FeedC2RecommendService INSTANCE = new FeedC2RecommendService();
    public final /* synthetic */ IFeedC2RecommendService $$delegate_0 = FeedC2RecommendServiceImpl.LIZ();

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public void c2EnterVideoDetail(FragmentActivity activity, Aweme aweme, View view, Long l) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.$$delegate_0.c2EnterVideoDetail(activity, aweme, view, l);
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public boolean c2PreloadContainer() {
        return this.$$delegate_0.c2PreloadContainer();
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public boolean c2RecommendLiveIsDetailPageExp() {
        return this.$$delegate_0.c2RecommendLiveIsDetailPageExp();
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public Class<?> getC2HomePageControllerDoubleRadioBoxComponent() {
        return this.$$delegate_0.getC2HomePageControllerDoubleRadioBoxComponent();
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public float getDoubleColumnPreloadDelayTime() {
        return this.$$delegate_0.getDoubleColumnPreloadDelayTime();
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public Fragment getFragmentCommonImpl() {
        return this.$$delegate_0.getFragmentCommonImpl();
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public int getInnerSlierDownGuide() {
        return this.$$delegate_0.getInnerSlierDownGuide();
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public boolean isPinchEntranceShowMobed() {
        return this.$$delegate_0.isPinchEntranceShowMobed();
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public boolean isPinchingQuitC2Feed() {
        return this.$$delegate_0.isPinchingQuitC2Feed();
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public boolean isPinchingToC2Feed() {
        return this.$$delegate_0.isPinchingToC2Feed();
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public boolean pinchToC2FeedEnable() {
        return this.$$delegate_0.pinchToC2FeedEnable();
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public boolean pullRefreshVibration() {
        return this.$$delegate_0.pullRefreshVibration();
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public void setIsPinchingQuitC2Feed(boolean z) {
        this.$$delegate_0.setIsPinchingQuitC2Feed(z);
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public void setIsPinchingToC2Feed(boolean z) {
        this.$$delegate_0.setIsPinchingToC2Feed(z);
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public void setPinchEntranceShowMobed(boolean z) {
        this.$$delegate_0.setPinchEntranceShowMobed(z);
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public boolean showBottomEntrance() {
        return this.$$delegate_0.showBottomEntrance();
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public boolean showEntrance() {
        return this.$$delegate_0.showEntrance();
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public boolean showEntranceExceptBottom() {
        return this.$$delegate_0.showEntranceExceptBottom();
    }

    @Override // com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService
    public void switchToC2(boolean z) {
        this.$$delegate_0.switchToC2(z);
    }
}
