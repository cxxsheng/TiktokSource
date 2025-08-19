package com.ss.android.ugc.aweme.feed.adapter;

import X.C14HE;
import X.C1653130t0m;
import X.C1655810t56;
import X.C1672530tW4;
import X.C1681480tkV;
import X.C1690660tzJ;
import X.C1690690tzM;
import X.C2081007yn;
import X.C356701Jy;
import X.C920003bv;
import X.C978530bSi;
import X.CountDownTimerC928540aA5;
import X.InterfaceC1067450dm8;
import X.InterfaceC1653220t0v;
import X.InterfaceC1668680tPr;
import X.InterfaceC1668730tPw;
import X.InterfaceC1970007gt;
import X.InterfaceC2195308c8;
import android.content.Context;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoErrorViewHolder;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class VideoErrorViewHolder implements IFeedViewHolder {
    public final VideoViewHolderProducerParams a;
    public final View b;
    public Aweme c;
    public final float d;
    public final TextView e;
    public final View f;
    public final View g;
    public final View h;
    public BaseListFragmentPanel i;
    public boolean j;
    public final CountDownTimerC928540aA5 k;

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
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
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final boolean getCleanMode() {
        return false;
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
        return 12;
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
    public final void openCleanMode(boolean z) {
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
    public final void onPanelHandlePageResume() {
        IFeedViewHolder.CC.$default$onPanelHandlePageResume(this);
        LIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() {
        cancel();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Context getContext() {
        Context context = this.b.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPause() {
        cancel();
        BaseListFragmentPanel baseListFragmentPanel = this.i;
        if (baseListFragmentPanel != null) {
            baseListFragmentPanel.recallAweme(null, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onResume() {
        if (this.i instanceof InterfaceC1668680tPr) {
            this.e.setText("5");
            cancel();
            CountDownTimerC928540aA5 countDownTimerC928540aA5 = this.k;
            if (countDownTimerC928540aA5 != null) {
                CallbackContextCarrier.captureAndSet(countDownTimerC928540aA5);
            }
            countDownTimerC928540aA5.start();
            return;
        }
        LIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        this.j = true;
        this.e.setText("5");
        cancel();
        if (Intrinsics.areEqual(this.a.LJIIIIZZ, "homepage_hot")) {
            C978530bSi c978530bSi = C978530bSi.LIZ;
            ALambdaS832S0100000_1 aLambdaS832S0100000_1 = new ALambdaS832S0100000_1(this, 186);
            c978530bSi.getClass();
            C978530bSi.LIZJ(aLambdaS832S0100000_1);
        }
    }

    public final void LIZ() {
        Aweme aweme;
        VideoControl videoControl;
        String strLIZIZ;
        VideoControl videoControl2;
        BaseListFragmentPanel baseListFragmentPanel = this.i;
        if (baseListFragmentPanel == null || (baseListFragmentPanel.mPageResumed && !baseListFragmentPanel.isPanelPaused())) {
            this.e.setText("5");
            cancel();
            CountDownTimerC928540aA5 countDownTimerC928540aA5 = this.k;
            if (countDownTimerC928540aA5 != null) {
                CallbackContextCarrier.captureAndSet(countDownTimerC928540aA5);
            }
            countDownTimerC928540aA5.start();
        }
        if (this.i != null && (aweme = this.c) != null && (videoControl = aweme.getVideoControl()) != null && videoControl.showProgressBar == 1) {
            Aweme aweme2 = this.c;
            if (aweme2 != null && (videoControl2 = aweme2.getVideoControl()) != null) {
                videoControl2.showProgressBar = 0;
            }
            BaseListFragmentPanel baseListFragmentPanel2 = this.i;
            if (baseListFragmentPanel2 != null) {
                Aweme aweme3 = this.c;
                if (this.a.LJI.LIZIZ() == null) {
                    strLIZIZ = "";
                } else {
                    strLIZIZ = this.a.LJI.LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getEventType(...)");
                }
                EventBusWrapper.post(new C1681480tkV(this.a.LJI.LIZLLL(), aweme3, baseListFragmentPanel2, strLIZIZ));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onHolderPause(int i) {
        cancel();
        BaseListFragmentPanel baseListFragmentPanel = this.i;
        if (baseListFragmentPanel != null) {
            baseListFragmentPanel.recallAweme(null, true);
        }
    }

    @Override // X.InterfaceC2236208ij
    public final <T extends QViewModel> T getVM(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        BaseListFragmentPanel baseListFragmentPanel = this.i;
        if (baseListFragmentPanel != null) {
            return (T) ViewModelProviders.of(baseListFragmentPanel.getFragment()).get(modelClass);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
        this.j = false;
        if (this.i == null) {
            TimonTransmit.android_view_View_postDelayed(this.b, new Runnable() { // from class: X.0aA6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ();
                }
            }, 1000L);
        } else {
            LIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0aA5] */
    public VideoErrorViewHolder(View rootView, VideoViewHolderProducerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = params;
        this.b = rootView;
        this.d = 25.0f;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4e7_res_0x7f0ac578);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4e5_res_0x7f0ac576);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4e4_res_0x7f0ac575);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4e6_res_0x7f0ac577);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4e8_res_0x7f0ac579);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText(C356701Jy.LIZ());
        this.k = new CountDownTimer() { // from class: X.0aA5
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                BaseListFragmentPanel baseListFragmentPanel;
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    cancel();
                    VideoErrorViewHolder videoErrorViewHolder = this.LIZ;
                    if (!videoErrorViewHolder.j && (baseListFragmentPanel = videoErrorViewHolder.i) != null) {
                        if (baseListFragmentPanel.getCurrentIndex() + 1 < baseListFragmentPanel.getItemCount()) {
                            baseListFragmentPanel.setCurrentItem(baseListFragmentPanel.getCurrentIndex() + 1, true);
                        } else if (baseListFragmentPanel.getCurrentIndex() - 1 >= 0) {
                            baseListFragmentPanel.setCurrentItem(baseListFragmentPanel.getCurrentIndex() - 1, true);
                        }
                        BaseListFragmentPanel baseListFragmentPanel2 = videoErrorViewHolder.i;
                        if (baseListFragmentPanel2 != null) {
                            baseListFragmentPanel2.recallAweme(null, false);
                        }
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            {
                super(6000L, 1000L);
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j) {
                VideoErrorViewHolder videoErrorViewHolder = this.LIZ;
                if (videoErrorViewHolder.j) {
                    return;
                }
                long j2 = j / 1000;
                if (j2 > 0) {
                    videoErrorViewHolder.e.setText(String.valueOf(j2));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme, int i) {
        BaseListFragmentPanel baseListFragmentPanel;
        this.c = aweme;
        if (aweme != null) {
            aweme.setJumpDetailVideoErrorType(false);
        }
        this.a.LJII.getPlayButton().setVisibility(8);
        View pauseButton = this.a.LJII.getPauseButton();
        if (pauseButton != null) {
            pauseButton.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = this.f.getLayoutParams();
        int i2 = C14HE.LJIIL;
        layoutParams.height = C920003bv.LIZ.LIZJ / 2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, layoutParams);
        if (C14HE.LJIJ == 0) {
            ViewGroup.LayoutParams layoutParams2 = this.h.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
            layoutParams3.bottomMargin = (int) (UIUtils.dip2Px(getContext(), this.d) + C14HE.LJFF(getContext()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.h, layoutParams3);
        }
        CommentService.LIZ.getClass();
        if (CommentServiceImpl.LLLL().LLJZ(getContext())) {
            CommentServiceImpl.LLLL().LJJLL(getContext());
        }
        if (!this.j && (baseListFragmentPanel = this.i) != null && baseListFragmentPanel.getItemCount() > 1 && baseListFragmentPanel.getCurrentIndex() != baseListFragmentPanel.getItemCount() - 1) {
            this.g.setVisibility(0);
            this.h.setVisibility(0);
            LIZ();
        }
    }
}
