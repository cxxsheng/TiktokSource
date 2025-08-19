package com.ss.android.ugc.aweme.music.template;

import X.C1653130t0m;
import X.C1655810t56;
import X.C1672530tW4;
import X.C1690660tzJ;
import X.C2081007yn;
import X.InterfaceC1067450dm8;
import X.InterfaceC1653220t0v;
import X.InterfaceC1668730tPw;
import X.InterfaceC1970007gt;
import X.InterfaceC2195308c8;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.mvtheme.IViewHolderSelectListener;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class MusicDetailTemplateViewHolder implements IFeedViewHolder {
    public final VideoViewHolderProducerParams a;
    public final String b;
    public Aweme c;
    public boolean d;
    public IViewHolderSelectListener e;
    public Fragment f;
    public boolean g;
    public Function0<Unit> h;

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void bind(Aweme aweme, int i) {
        bind(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void bindStoryList(Aweme aweme, int i) {
        IFeedViewHolder.CC.$default$bindStoryList(this, aweme, i);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ boolean blockCommonCleanModeEvent(boolean z) {
        return IFeedViewHolder.CC.$default$blockCommonCleanModeEvent(this, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ boolean canShowShareIcon(Aweme aweme) {
        return IFeedViewHolder.CC.$default$canShowShareIcon(this, aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ boolean enableVideoPlay() {
        return IFeedViewHolder.CC.$default$enableVideoPlay(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void enterDislikeMode(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void enterDislikeMode(boolean z, int i) {
        enterDislikeMode(z);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getAwemeType() {
        return 7600;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ String getCollectionType() {
        return IFeedViewHolder.CC.$default$getCollectionType(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final InterfaceC1668730tPw getCommerceDelegate() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ IFeedViewHolder getCurrentViewHolder() {
        return IFeedViewHolder.CC.$default$getCurrentViewHolder(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ InterfaceC1970007gt getDelegateP(Class cls) {
        return IFeedViewHolder.CC.$default$getDelegateP(this, cls);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ C1655810t56 getFeedFamiliarVM() {
        return IFeedViewHolder.CC.$default$getFeedFamiliarVM(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final IFeedPlayerView getFeedPlayerView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ IFeedSlidesPhotosVM getFeedSlidesPhotosVM() {
        return IFeedViewHolder.CC.$default$getFeedSlidesPhotosVM(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final InterfaceC2195308c8 getFeedUGView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ FeedItemFragmentVM getFeedVM() {
        return IFeedViewHolder.CC.$default$getFeedVM(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ Aweme getFromAweme() {
        return IFeedViewHolder.CC.$default$getFromAweme(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ String getOriginRequestId() {
        return IFeedViewHolder.CC.$default$getOriginRequestId(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ Aweme getOriginalAweme() {
        return getAweme();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ C1653130t0m getPreparePlayConfig() {
        return IFeedViewHolder.CC.$default$getPreparePlayConfig(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ View getRecommendLiveRootView() {
        return IFeedViewHolder.CC.$default$getRecommendLiveRootView(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ InterfaceC1067450dm8 getTrackNode() {
        return IFeedViewHolder.CC.$default$getTrackNode(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ VideoItemParams getVideoItemParams() {
        return IFeedViewHolder.CC.$default$getVideoItemParams(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final InterfaceC1653220t0v getVideoPlayerView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ IFeedViewHolder getViewHolderByAwemeId(String str) {
        return IFeedViewHolder.CC.$default$getViewHolderByAwemeId(this, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return 36;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ Aweme getWrappedOriginalAweme() {
        return getOriginalAweme();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void handleDoubleClick(Aweme aweme) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void handlePageResume() {
        IFeedViewHolder.CC.$default$handlePageResume(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void handlePauseP(C1690660tzJ c1690660tzJ) {
        IFeedViewHolder.CC.$default$handlePauseP(this, c1690660tzJ);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void handleResumeP(C1690660tzJ c1690660tzJ) {
        IFeedViewHolder.CC.$default$handleResumeP(this, c1690660tzJ);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ String hashOfVideoView() {
        return IFeedViewHolder.CC.$default$hashOfVideoView(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ boolean isIMScene() {
        return IFeedViewHolder.CC.$default$isIMScene(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ boolean isInDislikeMode() {
        return IFeedViewHolder.CC.$default$isInDislikeMode(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onDestroyView() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onExitGuestMode() {
        IFeedViewHolder.CC.$default$onExitGuestMode(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onHolderPause(int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onHolderResume(int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onImTopShareClick() {
        IFeedViewHolder.CC.$default$onImTopShareClick(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onInstantiateItem() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPageScrolled() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPageSelected() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onPanelHandlePageResume() {
        IFeedViewHolder.CC.$default$onPanelHandlePageResume(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPause() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onPreScrolled() {
        IFeedViewHolder.CC.$default$onPreScrolled(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onProgressBarStateChanged(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onRecycle() {
        IFeedViewHolder.CC.$default$onRecycle(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onResume() {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onResumePlayInContinue(String str) {
        IFeedViewHolder.CC.$default$onResumePlayInContinue(this, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onStart() {
        IFeedViewHolder.CC.$default$onStart(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onStop() {
        IFeedViewHolder.CC.$default$onStop(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onStoryAwemeExchangeEvent(C2081007yn c2081007yn) {
        IFeedViewHolder.CC.$default$onStoryAwemeExchangeEvent(this, c2081007yn);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onUserLeaveHint() {
        IFeedViewHolder.CC.$default$onUserLeaveHint(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onViewHolderDataChanged() {
        IFeedViewHolder.CC.$default$onViewHolderDataChanged(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void onViewHolderStartToSettle(int i) {
        IFeedViewHolder.CC.$default$onViewHolderStartToSettle(i, this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void postEvent(Object obj) {
        IFeedViewHolder.CC.$default$postEvent(this, obj);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void privateFeedSuccess(C1672530tW4 c1672530tW4) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void releasePlayer() {
        IFeedViewHolder.CC.$default$releasePlayer(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void scrollStateForNextViewHolder(int i) {
        IFeedViewHolder.CC.$default$scrollStateForNextViewHolder(i, this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void scrollStateForPreviousViewHolder(int i) {
        IFeedViewHolder.CC.$default$scrollStateForPreviousViewHolder(i, this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void setCurrentFrontierState(Long l) {
        IFeedViewHolder.CC.$default$setCurrentFrontierState(this, l);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void setEnterMethodValue(String enterMethodValue) {
        Intrinsics.checkNotNullParameter(enterMethodValue, "enterMethodValue");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void setIsPageChangeDown(boolean z) {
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
    public final void shareComplete(ShareCompleteEvent shareCompleteEvent) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ boolean stopSamplePlayProgressWhenPlayCompleted() {
        return IFeedViewHolder.CC.$default$stopSamplePlayProgressWhenPlayCompleted(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void tryStartAnimationWhenScrolledIdle(int i) {
        IFeedViewHolder.CC.$default$tryStartAnimationWhenScrolledIdle(i, this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void tryStopAnimationWhenScrollStart() {
        IFeedViewHolder.CC.$default$tryStopAnimationWhenScrollStart(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final /* synthetic */ void updateStatisticInfo(Map map, int i) {
        IFeedViewHolder.CC.$default$updateStatisticInfo(this, map, i);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getAweme() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final boolean getCleanMode() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Context getContext() {
        Context context = this.a.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        IViewHolderSelectListener iViewHolderSelectListener = this.e;
        if (iViewHolderSelectListener != null) {
            iViewHolderSelectListener.onSelectStateChange(false);
        }
        this.g = true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() {
        Integer numValueOf;
        this.g = false;
        this.e = null;
        this.c = null;
        this.d = false;
        this.h = null;
        try {
            Fragment fragment = this.f;
            if (fragment != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = this.a.LJ.getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.remove(fragment);
                numValueOf = Integer.valueOf(fragmentTransactionBeginTransaction.commitAllowingStateLoss());
            } else {
                numValueOf = null;
            }
            Result.m1866constructorimpl(numValueOf);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.tem.mus11", "unbi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.f = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void openCleanMode(boolean z) {
        this.d = z;
    }

    public MusicDetailTemplateViewHolder(VideoViewHolderProducerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        this.b = "MusicDetailTemplateView";
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        IViewHolderSelectListener iViewHolderSelectListener = this.e;
        if (iViewHolderSelectListener != null) {
            iViewHolderSelectListener.onSelectStateChange(true);
        }
        this.g = false;
    }

    @Override // X.InterfaceC2236208ij
    public final <T extends QViewModel> T getVM(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Fragment fragment = this.f;
        if (fragment != null) {
            return (T) ViewModelProviders.of(fragment).get(modelClass);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f3, code lost:
    
        if (r0 != null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.fragment.app.Fragment LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r36) throws java.lang.NumberFormatException {
        /*
            r2 = r36
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.music.model.template.LvTemplateAweme
            r16 = 0
            java.lang.String r8 = ""
            if (r0 == 0) goto Lce
            r5 = r2
            com.ss.android.ugc.aweme.music.model.template.LvTemplateAweme r5 = (com.ss.android.ugc.aweme.music.model.template.LvTemplateAweme) r5
            java.lang.String r3 = r5.getMusicId()
            com.ss.android.ugc.aweme.material.model.MaterialStruct r4 = r5.getTemplate()
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r3)
            r11 = 0
            if (r0 == 0) goto Lca
            long r0 = r0.longValue()
        L21:
            java.lang.String r35 = r5.getAwemeAuthorId()
            java.lang.String r5 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r5)
            com.ss.android.ugc.aweme.feed.model.Video r5 = r4.LJIILIIL()
            if (r5 == 0) goto Lf6
            java.lang.String r5 = r4.LJFF()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            long r25 = java.lang.Long.parseLong(r5)
            com.ss.android.ugc.aweme.feed.model.Video r27 = r4.LJIILIIL()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r27)
            boolean r28 = r4.LJIILJJIL()
            com.ss.android.ugc.aweme.profile.model.User r5 = r4.LIZ()
            com.ss.android.ugc.aweme.music.model.Music r6 = new com.ss.android.ugc.aweme.music.model.Music
            r6.<init>()
            r6.setId(r0)
            java.lang.String r7 = r4.LJIIJJI()
            if (r7 != 0) goto L59
            r7 = r8
        L59:
            java.lang.String r0 = r4.LIZIZ()
            if (r0 == 0) goto L60
            r8 = r0
        L60:
            java.lang.String r9 = ""
            java.lang.Long r0 = r4.LJ()
            if (r0 == 0) goto Lc8
            long r0 = r0.longValue()
            int r10 = (int) r0
        L6d:
            java.lang.Long r0 = r4.LJIIL()
            if (r0 == 0) goto L77
            long r11 = r0.longValue()
        L77:
            java.lang.String r13 = ""
            java.lang.String r14 = ""
            r15 = -1
            java.lang.String r19 = ""
            int r21 = r4.LIZLLL()
            java.lang.String r22 = r4.LJII()
            java.lang.String r23 = r4.LJIIIIZZ()
            com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem r4 = new com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem
            r20 = r16
            r17 = r16
            r18 = r16
            r24 = r16
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem r0 = new com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem
            r24 = 13
            r33 = 0
            java.util.ArrayList r31 = new java.util.ArrayList
            r31.<init>()
            java.lang.String r32 = ""
            r23 = r0
            r29 = r16
            r30 = r4
            r34 = r16
            r36 = r16
            r23.<init>(r24, r25, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36)
        Lb1:
            java.lang.Class<com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService> r1 = com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService.class
            java.lang.Object r5 = com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(r1)
            com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService r5 = (com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService) r5
            if (r5 == 0) goto Lc7
            java.lang.String r4 = r2.getGroupIdForMob()
            java.lang.String r1 = r2.getRepostFromGroupId()
            androidx.fragment.app.Fragment r16 = r5.createTemplateDetailFragment(r0, r4, r1, r3)
        Lc7:
            return r16
        Lc8:
            r10 = 0
            goto L6d
        Lca:
            r0 = 0
            goto L21
        Lce:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.music.model.template.AwemeTemplate
            if (r0 == 0) goto Lf5
            r0 = r2
            com.ss.android.ugc.aweme.music.model.template.AwemeTemplate r0 = (com.ss.android.ugc.aweme.music.model.template.AwemeTemplate) r0
            java.lang.String r3 = r0.getMusicId()
            com.ss.android.ugc.aweme.music.model.template.UlikeMergedTemplateStruct r5 = r0.getTemplate()
            com.ss.android.ugc.aweme.music.model.template.TemplateResponseItem r4 = r5.getCutsameInfo()
            if (r4 == 0) goto Lef
            int r1 = r5.getTemplateType()
            java.lang.String r0 = ""
            com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem r0 = r4.toNewMvItem(r1, r0)
            if (r0 != 0) goto Lb1
        Lef:
            com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem r0 = r5.toNewMvItem()
            if (r0 != 0) goto Lb1
        Lf5:
            return r16
        Lf6:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.template.MusicDetailTemplateViewHolder.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):androidx.fragment.app.Fragment");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        AttachStateFrameLayout attachStateFrameLayout;
        Function0<Unit> function0;
        if (aweme == null) {
            return;
        }
        this.c = aweme;
        try {
            if (IExternalService.Companion.isInjected()) {
                Fragment fragmentLIZ = LIZ(aweme);
                IViewHolderSelectListener iViewHolderSelectListener = null;
                if (fragmentLIZ instanceof IViewHolderSelectListener) {
                    iViewHolderSelectListener = (IViewHolderSelectListener) fragmentLIZ;
                }
                this.e = iViewHolderSelectListener;
                this.f = fragmentLIZ;
                if (fragmentLIZ == 0) {
                    return;
                }
                View view = this.a.LJ.getView();
                if (view != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_c_res_0x7f0aab21) != null) {
                    FragmentTransaction fragmentTransactionBeginTransaction = this.a.LJ.getChildFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction.replace(R.id.z_c_res_0x7f0aab21, fragmentLIZ);
                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                } else {
                    this.h = new ALambdaS547S0200000_22(this, fragmentLIZ, 187);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.LIZ, R.id.z_c_res_0x7f0aab21);
                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof AttachStateFrameLayout) && (attachStateFrameLayout = (AttachStateFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null && (function0 = this.h) != null) {
                        if (attachStateFrameLayout.a) {
                            function0.invoke();
                        } else {
                            attachStateFrameLayout.b = new WeakReference<>(function0);
                        }
                    }
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.tem.mus11", "bi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
