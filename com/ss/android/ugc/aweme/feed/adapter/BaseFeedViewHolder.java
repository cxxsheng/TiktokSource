package com.ss.android.ugc.aweme.feed.adapter;

import X.C09BC;
import X.C1025120cfr;
import X.C1318760kJT;
import X.C1653130t0m;
import X.C1655810t56;
import X.C1672530tW4;
import X.C1690660tzJ;
import X.C2081007yn;
import X.C928210a9Y;
import X.InterfaceC1067450dm8;
import X.InterfaceC1653220t0v;
import X.InterfaceC1654930t3g;
import X.InterfaceC1668730tPw;
import X.InterfaceC1970007gt;
import X.InterfaceC2195308c8;
import android.view.View;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.trackevent.TrackVVHNode;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import java.util.Map;

/* loaded from: classes16.dex */
public abstract class BaseFeedViewHolder implements Observer<C09BC>, ViewModelStoreOwner, IFeedViewHolder, InterfaceC1654930t3g {
    public C1318760kJT a;
    public WidgetManager b;
    public C1025120cfr c;
    public boolean e;
    public ViewModelStore g;
    public String d = "click";
    public final TrackVVHNode f = new TrackVVHNode(new C928210a9Y(this));

    public void LJIIL(boolean z) {
    }

    public /* synthetic */ void bind(Aweme aweme, int i) {
        bind(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void bindStoryList(Aweme aweme, int i) {
        IFeedViewHolder.CC.$default$bindStoryList(this, aweme, i);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ boolean blockCommonCleanModeEvent(boolean z) {
        return IFeedViewHolder.CC.$default$blockCommonCleanModeEvent(this, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ boolean canShowShareIcon(Aweme aweme) {
        return IFeedViewHolder.CC.$default$canShowShareIcon(this, aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ boolean enableVideoPlay() {
        return IFeedViewHolder.CC.$default$enableVideoPlay(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void enterDislikeMode(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void enterDislikeMode(boolean z, int i) {
        enterDislikeMode(z);
    }

    public abstract Aweme getAweme();

    public /* synthetic */ String getCollectionType() {
        return IFeedViewHolder.CC.$default$getCollectionType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public InterfaceC1668730tPw getCommerceDelegate() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ IFeedViewHolder getCurrentViewHolder() {
        return IFeedViewHolder.CC.$default$getCurrentViewHolder(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ InterfaceC1970007gt getDelegateP(Class cls) {
        return IFeedViewHolder.CC.$default$getDelegateP(this, cls);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ C1655810t56 getFeedFamiliarVM() {
        return IFeedViewHolder.CC.$default$getFeedFamiliarVM(this);
    }

    public /* synthetic */ IFeedSlidesPhotosVM getFeedSlidesPhotosVM() {
        return IFeedViewHolder.CC.$default$getFeedSlidesPhotosVM(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public InterfaceC2195308c8 getFeedUGView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ FeedItemFragmentVM getFeedVM() {
        return IFeedViewHolder.CC.$default$getFeedVM(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ Aweme getFromAweme() {
        return IFeedViewHolder.CC.$default$getFromAweme(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ String getOriginRequestId() {
        return IFeedViewHolder.CC.$default$getOriginRequestId(this);
    }

    public /* synthetic */ Aweme getOriginalAweme() {
        return getAweme();
    }

    public /* synthetic */ C1653130t0m getPreparePlayConfig() {
        return IFeedViewHolder.CC.$default$getPreparePlayConfig(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ View getRecommendLiveRootView() {
        return IFeedViewHolder.CC.$default$getRecommendLiveRootView(this);
    }

    public /* synthetic */ VideoItemParams getVideoItemParams() {
        return IFeedViewHolder.CC.$default$getVideoItemParams(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public InterfaceC1653220t0v getVideoPlayerView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ IFeedViewHolder getViewHolderByAwemeId(String str) {
        return IFeedViewHolder.CC.$default$getViewHolderByAwemeId(this, str);
    }

    public /* synthetic */ Aweme getWrappedOriginalAweme() {
        return getOriginalAweme();
    }

    public void handleDoubleClick(Aweme aweme) {
    }

    public /* synthetic */ void handlePageResume() {
        IFeedViewHolder.CC.$default$handlePageResume(this);
    }

    public /* synthetic */ void handlePauseP(C1690660tzJ c1690660tzJ) {
        IFeedViewHolder.CC.$default$handlePauseP(this, c1690660tzJ);
    }

    public /* synthetic */ void handleResumeP(C1690660tzJ c1690660tzJ) {
        IFeedViewHolder.CC.$default$handleResumeP(this, c1690660tzJ);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ String hashOfVideoView() {
        return IFeedViewHolder.CC.$default$hashOfVideoView(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ boolean isIMScene() {
        return IFeedViewHolder.CC.$default$isIMScene(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ boolean isInDislikeMode() {
        return IFeedViewHolder.CC.$default$isInDislikeMode(this);
    }

    public void onDestroyView() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void onExitGuestMode() {
        IFeedViewHolder.CC.$default$onExitGuestMode(this);
    }

    public void onHolderPause(int i) {
    }

    public void onHolderResume(int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void onImTopShareClick() {
        IFeedViewHolder.CC.$default$onImTopShareClick(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onInstantiateItem() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onPageScrolled() {
    }

    public void onPageSelected() {
    }

    public /* synthetic */ void onPanelHandlePageResume() {
        IFeedViewHolder.CC.$default$onPanelHandlePageResume(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void onPreScrolled() {
        IFeedViewHolder.CC.$default$onPreScrolled(this);
    }

    public void onProgressBarStateChanged(boolean z) {
    }

    public /* synthetic */ void onRecycle() {
        IFeedViewHolder.CC.$default$onRecycle(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void onResumePlayInContinue(String str) {
        IFeedViewHolder.CC.$default$onResumePlayInContinue(this, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onStart() {
        IFeedViewHolder.CC.$default$onStart(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void onStop() {
        IFeedViewHolder.CC.$default$onStop(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void onStoryAwemeExchangeEvent(C2081007yn c2081007yn) {
        IFeedViewHolder.CC.$default$onStoryAwemeExchangeEvent(this, c2081007yn);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onUserLeaveHint() {
        IFeedViewHolder.CC.$default$onUserLeaveHint(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void onViewHolderDataChanged() {
        IFeedViewHolder.CC.$default$onViewHolderDataChanged(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void onViewHolderStartToSettle(int i) {
        IFeedViewHolder.CC.$default$onViewHolderStartToSettle(i, this);
    }

    public /* synthetic */ void postEvent(Object obj) {
        IFeedViewHolder.CC.$default$postEvent(this, obj);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void privateFeedSuccess(C1672530tW4 c1672530tW4) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void releasePlayer() {
        IFeedViewHolder.CC.$default$releasePlayer(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void scrollStateForNextViewHolder(int i) {
        IFeedViewHolder.CC.$default$scrollStateForNextViewHolder(i, this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void scrollStateForPreviousViewHolder(int i) {
        IFeedViewHolder.CC.$default$scrollStateForPreviousViewHolder(i, this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void setCurrentFrontierState(Long l) {
        IFeedViewHolder.CC.$default$setCurrentFrontierState(this, l);
    }

    public /* synthetic */ void setIsPageChangeDown(boolean z) {
        IFeedViewHolder.CC.$default$setIsPageChangeDown(this, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void setLastConnectionTime(Long l) {
        IFeedViewHolder.CC.$default$setLastConnectionTime(this, l);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void setLastDisconnectionTime(Long l) {
        IFeedViewHolder.CC.$default$setLastDisconnectionTime(this, l);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void shareComplete(ShareCompleteEvent shareCompleteEvent) {
    }

    public /* synthetic */ boolean stopSamplePlayProgressWhenPlayCompleted() {
        return IFeedViewHolder.CC.$default$stopSamplePlayProgressWhenPlayCompleted(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void tryStartAnimationWhenScrolledIdle(int i) {
        IFeedViewHolder.CC.$default$tryStartAnimationWhenScrolledIdle(i, this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void tryStopAnimationWhenScrollStart() {
        IFeedViewHolder.CC.$default$tryStopAnimationWhenScrollStart(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public /* synthetic */ void updateStatisticInfo(Map map, int i) {
        IFeedViewHolder.CC.$default$updateStatisticInfo(this, map, i);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final boolean getCleanMode() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final InterfaceC1067450dm8 getTrackNode() {
        return this.f;
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        if (ViewLeakFixV3.LIZ()) {
            if (this.g == null) {
                this.g = new ViewModelStore();
            }
            return this.g;
        }
        return new ViewModelStore();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void openCleanMode(boolean z) {
        this.e = z;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void setEnterMethodValue(String str) {
        this.d = str;
    }

    @Override // X.InterfaceC2236208ij
    public final <T extends QViewModel> T getVM(Class<T> cls) {
        return (T) ViewModelProviders.of(this.c).get(cls);
    }
}
