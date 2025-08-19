package com.tt.miniapp.page;

import X.C0XNL;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.business.apipermission.contextservice.ApiPermissionManager;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.service.protocol.skeleton.SkeletonService;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.tt.miniapp.ad.MiniAppAdManagerService;
import com.tt.miniapp.ad.SplashAdConfigHelper;
import com.tt.miniapp.ad.SplashAdView;
import com.tt.miniapp.ad.TimeOutType;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout;
import com.tt.miniapp.business.ui.InnerConfigNaviToolStatusUiService;
import com.tt.miniapp.container.HostSnapShotManager;
import com.tt.miniapp.debug.remote.RemoteDebugStatusView;
import com.tt.miniapp.extraWeb.control.DebugWebViewControl;
import com.tt.miniapp.extraWeb.control.ModalWebViewControl;
import com.tt.miniapp.guide.ReenterGuideHelper;
import com.tt.miniapp.guide.RevisitGuideService;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.pagecontainer.PageContainerService;
import com.tt.miniapp.stoploss.StopLossService;
import com.tt.miniapphost.util.TimeMeter;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS124S0110000_11;
import kotlin.jvm.internal.ALambdaS156S0101000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class MiniAppView extends FrameLayout {
    public static final Companion Companion = new Companion();
    public AtomicInteger canShowSplashView;
    public final Lazy canUpdateSnapShot$delegate;
    public Integer delayResetSnapShotTaskId;
    public boolean hasRemovedLoadingView;
    public volatile boolean isShowFailMessage;
    public volatile boolean isShowLoadingView;
    public final Lazy mAnchorView$delegate;
    public final MiniAppContext mAppContext;
    public final HostSnapShotManager mHostSnapShotManager;
    public final Lazy mLoadingView$delegate;
    public final Lazy mRemoteDebugStatusView$delegate;
    public long mSplashDisplayTime;
    public AbsentValue<Boolean> mSplashTimeout;
    public AbsentValue<SplashAdView> mSplashView;
    public AbsentValue<Boolean> mSplashViewRenderSuccess;
    public final FrameLayout mStopLossPageContainer;
    public final ViewStub mVideoFullScreenContainerViewStub;
    public final AppbrandViewWindowRoot mViewWindowPageRoot;
    public final Lazy removeLoadingAnimator$delegate;
    public Integer removeLoadingViewTimeoutTaskId;
    public boolean shouldShowLoading;

    public static final class Companion {
    }

    public static void android_view_ViewStub_fork_by_sceneContext_setId(ViewStub viewStub, int i) {
        viewStub.setId(i);
        SceneContextHookUtil.setViewInvokePoint(viewStub, "com.tt.miniapp.page.MiniAppView.<init>()");
    }

    public static void com_tt_miniapp_page_MiniAppView_fork_by_sceneContext_setId(MiniAppView miniAppView, int i) {
        miniAppView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(miniAppView, "com.tt.miniapp.page.MiniAppView.<init>()");
    }

    public boolean com_tt_miniapp_page_MiniAppView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_page_MiniAppView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final AtomicInteger getCanShowSplashView() {
        return this.canShowSplashView;
    }

    public final MiniAppContext getMAppContext() {
        return this.mAppContext;
    }

    public final long getMSplashDisplayTime() {
        return this.mSplashDisplayTime;
    }

    public final AbsentValue<Boolean> getMSplashTimeout() {
        return this.mSplashTimeout;
    }

    public final FrameLayout getStopLossPageContainer() {
        return this.mStopLossPageContainer;
    }

    public final AppbrandViewWindowRoot getViewWindowRoot() {
        return this.mViewWindowPageRoot;
    }

    public final boolean isShowFailMessage() {
        return this.isShowFailMessage;
    }

    public final boolean isShowLoadingView() {
        return this.isShowLoadingView;
    }

    private final ViewGroup.LayoutParams matchParentLayoutParams() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    public final boolean dispatchBackPressed() {
        return this.mViewWindowPageRoot.dispatchBackPressed();
    }

    public final MiniAppAnchorViewContainer getAnchorView() {
        return getMAnchorView();
    }

    private final boolean getCanUpdateSnapShot() {
        return ((Boolean) this.canUpdateSnapShot$delegate.getValue()).booleanValue();
    }

    private final RemoteDebugStatusView getMRemoteDebugStatusView() {
        return (RemoteDebugStatusView) this.mRemoteDebugStatusView$delegate.getValue();
    }

    private final ObjectAnimator getRemoveLoadingAnimator() {
        Object value = this.removeLoadingAnimator$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-removeLoadingAnimator>(...)");
        return (ObjectAnimator) value;
    }

    private final ViewGroup.LayoutParams remoteDebugLayoutParams() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388611;
        layoutParams.topMargin = LivePhotoEditExperiments.DEFAULT;
        return layoutParams;
    }

    public final void clearDragListener() {
        this.mViewWindowPageRoot.getAppbrandHomePage().setDragListener(null);
    }

    public final MiniAppAnchorViewContainer getMAnchorView() {
        return (MiniAppAnchorViewContainer) this.mAnchorView$delegate.getValue();
    }

    public final MiniAppLoadingView getMLoadingView() {
        return (MiniAppLoadingView) this.mLoadingView$delegate.getValue();
    }

    public final void miniAppDownloadInstallFail() {
        if (this.shouldShowLoading) {
            getMLoadingView().updateProgressTv(8, 0);
        }
    }

    public final void onUpdateMiniAppLaunchConfig() {
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 605));
    }

    public final void preload() {
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 606));
    }

    public final void reset() {
        this.mViewWindowPageRoot.getAppbrandHomePage().reset();
        updateSnapShot();
    }

    public final void resetHomePageDragStatus() {
        this.mViewWindowPageRoot.getAppbrandHomePage().resetDragConfig();
    }

    public final void setSplashTimeout() {
        this.canShowSplashView.set(1);
        this.mSplashTimeout.setValueIfAbsent(Boolean.TRUE);
    }

    public final void showTTWebViewTips() {
        if (this.isShowLoadingView) {
            getMLoadingView().showTTWebViewTips();
        }
    }

    public final void disableHomePageSlide() {
        this.mViewWindowPageRoot.getAppbrandHomePage().setHandleGestureFromContainer(false);
        this.mViewWindowPageRoot.getAppbrandHomePage().setEnableDragFromContainer(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mHostSnapShotManager.setHomeView(null);
        Integer num = this.delayResetSnapShotTaskId;
        if (num != null) {
            BdpPool.cancelTask(num.intValue());
        }
    }

    public final void setEnterFullscreen() {
        Window window;
        FragmentActivity currentActivity = this.mAppContext.getCurrentActivity();
        if (currentActivity != null && (window = currentActivity.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 5894);
        }
    }

    public final void removeLoadingView() {
        if (getMLoadingView().isShowingError()) {
            BdpLogger.i("MiniAppView", "#removeLoadingView return: has error");
            return;
        }
        this.hasRemovedLoadingView = true;
        if (this.isShowLoadingView) {
            this.isShowLoadingView = false;
            getMLoadingView().setVisibility(8);
            if (getMLoadingView().getParent() != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, getMLoadingView());
            }
        }
    }

    public final void removeLoadingViewByExp() {
        if (((LoadStateManager) this.mAppContext.getService(LoadStateManager.class)).isPageSkeletonShowing() && ((SkeletonService) this.mAppContext.getService(SkeletonService.class)).isSkeletonShowLoadingIcon()) {
            return;
        }
        Integer num = this.removeLoadingViewTimeoutTaskId;
        if (num != null) {
            int iIntValue = num.intValue();
            this.removeLoadingViewTimeoutTaskId = null;
            BdpPool.cancelTask(iIntValue);
        }
        BdpPool.runOnMainQuickly(new ALambdaS842S0100000_11(this, 608));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        BdpLogger.d("MiniAppView", "onAttachedToWindow");
        BdpPool.directRun(new Runnable() { // from class: com.tt.miniapp.page.MiniAppView.onAttachedToWindow.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MiniAppView.super.onAttachedToWindow();
            }
        });
        HostSnapShotManager hostSnapShotManager = this.mHostSnapShotManager;
        Object parent = getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        hostSnapShotManager.setHomeView((View) parent);
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.delayedMillis(PageSessionHandleDelay.DEFAULT);
        builder.runnable(new ALambdaS842S0100000_11(this, 603));
        this.delayResetSnapShotTaskId = Integer.valueOf(builder.start());
    }

    public final void removeLoadingViewWithAnimator() {
        this.hasRemovedLoadingView = true;
        BdpAppContextLogger log = this.mAppContext.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#removeLoadingViewWithAnimator: ");
        sb.append(this.isShowLoadingView);
        log.i("MiniAppView", StringBuilderCache.release(sb));
        if (this.isShowLoadingView) {
            this.isShowLoadingView = false;
            getRemoveLoadingAnimator().setDuration(LivePhotoEditExperiments.DEFAULT);
            TimonTransmit.android_animation_Animator_addListener(getRemoveLoadingAnimator(), new AnimatorListenerAdapter() { // from class: com.tt.miniapp.page.MiniAppView.removeLoadingViewWithAnimator.1
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    MiniAppView.this.getMLoadingView().setVisibility(8);
                    if (MiniAppView.this.getMLoadingView().getParent() != null) {
                        MiniAppView miniAppView = MiniAppView.this;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(miniAppView, miniAppView.getMLoadingView());
                    }
                }
            });
            getRemoveLoadingAnimator().start();
        }
    }

    public final void showSplashAdIfCan() {
        Chain.Companion companion = Chain.Companion;
        Chain<Object> chainCreate = companion.create();
        chainCreate.postOnIO();
        AbsentValue absentValue = this.mSplashView;
        SplashAdConfigHelper splashAdConfigHelper = SplashAdConfigHelper.INSTANCE;
        chainCreate.waitIfAbsent(absentValue, splashAdConfigHelper.getTimeOutForView()).certain(new ALambdaS998S0100000_11(this, 80)).start();
        Chain<Object> chainCreate2 = companion.create();
        chainCreate2.postOnIO();
        chainCreate2.waitIfAbsent(this.mSplashViewRenderSuccess, splashAdConfigHelper.getTimeOutForView() + splashAdConfigHelper.getTimeOutForRender()).certain(new ALambdaS998S0100000_11(this, 81)).start();
    }

    public final void forceShowLoading() {
        if (this.isShowLoadingView) {
            return;
        }
        if (getRemoveLoadingAnimator().isRunning()) {
            getRemoveLoadingAnimator().pause();
            getMLoadingView().setAlpha(1.0f);
            this.isShowLoadingView = true;
            return;
        }
        this.mAppContext.getLog().i("MiniAppView", "#forceShowLoading (skeleton)");
        this.isShowLoadingView = true;
        getMLoadingView().updateViews(this.mAppContext.getAppInfo());
        if (getMLoadingView().getParent() == null) {
            MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) this.mAppContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
            Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "mAppContext.getService(M…java).miniAppLaunchConfig");
            if (miniAppLaunchConfig.isLaunchWithFloatStyle()) {
                final float containerViewInitHeightRate = miniAppLaunchConfig.getContainerViewInitHeightRate();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) (getHeight() * containerViewInitHeightRate));
                layoutParams.gravity = 80;
                if (getHeight() == 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tt.miniapp.page.MiniAppView.forceShowLoading.1
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public void onGlobalLayout() {
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, (int) (MiniAppView.this.getHeight() * containerViewInitHeightRate));
                            layoutParams2.gravity = 80;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(MiniAppView.this.getMLoadingView(), layoutParams2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(MiniAppView.this.getViewTreeObserver(), this);
                        }
                    });
                }
                addView(getMLoadingView(), layoutParams);
            } else {
                addView(getMLoadingView(), matchParentLayoutParams());
            }
            getMLoadingView().setAlpha(1.0f);
            getMLoadingView().setVisibility(0);
        }
        if (this.mViewWindowPageRoot.getParent() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.mViewWindowPageRoot);
        }
    }

    public final void showLoadingView() {
        if (this.hasRemovedLoadingView) {
            this.mAppContext.getLog().i("MiniAppView", "#showLoadingView return: has canceled");
            return;
        }
        this.mAppContext.getLog().i("MiniAppView", "#showLoadingView");
        this.isShowLoadingView = true;
        ((LoadStateManager) this.mAppContext.getService(LoadStateManager.class)).isShowedLoading = 1;
        getMLoadingView().updateViews(this.mAppContext.getAppInfo());
        if (getMLoadingView().getParent() == null) {
            MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) this.mAppContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
            Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "mAppContext.getService(M…java).miniAppLaunchConfig");
            if (miniAppLaunchConfig.isLaunchWithFloatStyle()) {
                final float containerViewInitHeightRate = miniAppLaunchConfig.getContainerViewInitHeightRate();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) (getHeight() * containerViewInitHeightRate));
                layoutParams.gravity = 80;
                if (getHeight() == 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tt.miniapp.page.MiniAppView.showLoadingView.1
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public void onGlobalLayout() {
                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, (int) (MiniAppView.this.getHeight() * containerViewInitHeightRate));
                            layoutParams2.gravity = 80;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(MiniAppView.this.getMLoadingView(), layoutParams2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(MiniAppView.this.getViewTreeObserver(), this);
                        }
                    });
                }
                addView(getMLoadingView(), layoutParams);
            } else {
                addView(getMLoadingView(), matchParentLayoutParams());
            }
            getMLoadingView().setVisibility(0);
        }
        if (this.mViewWindowPageRoot.getParent() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.mViewWindowPageRoot);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateSnapShot() {
        /*
            r6 = this;
            com.tt.miniapp.base.MiniAppContext r1 = r6.mAppContext
            java.lang.Class<com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService> r0 = com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService r0 = (com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService) r0
            com.tt.miniapp.launch.MiniAppLaunchConfig r5 = r0.getMiniAppLaunchConfig()
            java.lang.String r0 = "mAppContext.getService(M…java).miniAppLaunchConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            com.tt.miniapp.base.MiniAppContext r0 = r6.mAppContext
            androidx.fragment.app.FragmentActivity r3 = r0.getCurrentActivity()
            r2 = 1
            r4 = 0
            if (r3 == 0) goto Laf
            com.tt.miniapp.base.MiniAppContext r0 = r6.mAppContext
            com.bytedance.bdp.appbase.core.AppInfo r0 = r0.getAppInfo()
            java.lang.String r1 = r0.getLaunchFrom()
            java.lang.String r0 = "desktop"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L37
            java.lang.String r0 = "miniapk"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Laf
        L37:
            boolean r0 = r3 instanceof com.tt.miniapp.container.MiniAppBaseContainerActivity
            if (r0 == 0) goto Laf
            com.tt.miniapp.container.BaseContainerActivity r3 = (com.tt.miniapp.container.BaseContainerActivity) r3
            boolean r0 = r3.isInHostStack()
            if (r0 == 0) goto L49
            boolean r0 = r3.isTaskRoot()
            if (r0 == 0) goto Laf
        L49:
            r1 = 1
        L4a:
            boolean r0 = r6.getCanUpdateSnapShot()
            java.lang.String r3 = "MiniAppView"
            if (r0 == 0) goto L92
            boolean r0 = r5.isLaunchWithFloatStyle()
            if (r0 != 0) goto L92
            if (r1 != 0) goto L92
            com.tt.miniapp.base.MiniAppContext r0 = r6.mAppContext
            androidx.fragment.app.FragmentActivity r0 = r0.getCurrentActivity()
            boolean r0 = com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil.isAdaptLargeScreen(r0)
            if (r0 != 0) goto L92
            boolean r0 = com.bytedance.bdp.appbase.debug.DebugUtil.DEBUG
            if (r0 == 0) goto L74
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.String r0 = "update snapshot"
            r1[r4] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r3, r1)
        L74:
            com.tt.miniapp.page.AppbrandViewWindowRoot r0 = r6.mViewWindowPageRoot
            com.tt.miniapp.page.AppbrandHomePageViewWindow r0 = r0.getAppbrandHomePage()
            r0.setEnableDragFromContainer(r4)
            com.tt.miniapp.container.HostSnapShotManager r1 = r6.mHostSnapShotManager
            com.tt.miniapp.base.MiniAppContext r0 = r6.mAppContext
            boolean r0 = r1.updateSnapShotView(r0)
            if (r0 == 0) goto L92
            java.lang.Integer r0 = r6.delayResetSnapShotTaskId
            if (r0 == 0) goto L92
            int r0 = r0.intValue()
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.cancelTask(r0)
        L92:
            boolean r0 = r5.isLaunchWithFloatStyle()
            if (r0 == 0) goto Lae
            boolean r0 = com.bytedance.bdp.appbase.debug.DebugUtil.DEBUG
            if (r0 == 0) goto La5
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.String r0 = "launch with float style, no need to update snapshot"
            r1[r4] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r3, r1)
        La5:
            com.tt.miniapp.page.AppbrandViewWindowRoot r0 = r6.mViewWindowPageRoot
            com.tt.miniapp.page.AppbrandHomePageViewWindow r0 = r0.getAppbrandHomePage()
            r0.setEnableDragFromContainer(r2)
        Lae:
            return
        Laf:
            r1 = 0
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.page.MiniAppView.updateSnapShot():void");
    }

    public final void setMSplashDisplayTime(long j) {
        this.mSplashDisplayTime = j;
    }

    public final void setShowFailMessage(boolean z) {
        this.isShowFailMessage = z;
    }

    public final void setCanShowSplashView(AtomicInteger atomicInteger) {
        Intrinsics.checkNotNullParameter(atomicInteger, "<set-?>");
        this.canShowSplashView = atomicInteger;
    }

    public final void bind(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.mViewWindowPageRoot.bindActivityRef(new WeakReference<>(activity));
    }

    public final void onEnvironmentReady(boolean z) {
        BdpPool.runOnMain(new ALambdaS124S0110000_11(this, z, 11));
    }

    public final void onProgressChanged(int i) {
        if (this.shouldShowLoading) {
            BdpPool.runOnMain(new ALambdaS156S0101000_11(this, i, 16));
        }
    }

    public final void setDragListener(ViewWindowSlideLayout.OnDragListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mViewWindowPageRoot.getAppbrandHomePage().setDragListener(listener);
    }

    public final void setHomePageEnableDrag(boolean z) {
        this.mViewWindowPageRoot.getAppbrandHomePage().setEnableDragFromContainer(z);
    }

    public final void setHomePageEnableSlideGesture(boolean z) {
        this.mViewWindowPageRoot.getAppbrandHomePage().setHandleGestureFromContainer(z);
    }

    public final void setSplashViewRenderSuccess(long j) {
        this.mSplashDisplayTime = j;
        this.mSplashViewRenderSuccess.setValueIfAbsent(Boolean.TRUE);
    }

    public final void updateProcessOnTTwebTips(int i) {
        getMLoadingView().updateProcessTvOnTTWebTips(0, i);
    }

    public final void requestAppInfoSuccess(AppInfo appInfo) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        if (this.shouldShowLoading) {
            getMLoadingView().updateViews(appInfo);
        }
    }

    public final void setEnableSnapshot(boolean z) {
        BdpLogger.d("MiniAppView", "setEnableSnapshot", Boolean.valueOf(z));
        this.mHostSnapShotManager.setEnableSnapshot(z);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        Integer numValueOf;
        AppbrandViewWindowBase topNormalViewWindow;
        AppbrandSinglePage currentPage;
        super.onWindowFocusChanged(z);
        if (z) {
            if (!((MiniAppAdManagerService) this.mAppContext.getService(MiniAppAdManagerService.class)).isShowingVideoAd()) {
                InnerConfigNaviToolStatusUiService innerConfigNaviToolStatusUiService = (InnerConfigNaviToolStatusUiService) this.mAppContext.getService(InnerConfigNaviToolStatusUiService.class);
                AppbrandViewWindowRoot viewWindowRoot = getViewWindowRoot();
                if (viewWindowRoot != null && (topNormalViewWindow = viewWindowRoot.getTopNormalViewWindow()) != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null) {
                    numValueOf = Integer.valueOf(currentPage.getWebId());
                } else {
                    numValueOf = null;
                }
                if (!innerConfigNaviToolStatusUiService.isPageShouldFullScreen(numValueOf)) {
                    return;
                }
            }
            setEnterFullscreen();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppView(MiniAppContext mAppContext) {
        super(mAppContext.getApplicationContext());
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        this.mAppContext = mAppContext;
        this.mLoadingView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 601));
        AppbrandViewWindowRoot appbrandViewWindowRoot = new AppbrandViewWindowRoot(mAppContext);
        this.mViewWindowPageRoot = appbrandViewWindowRoot;
        this.canShowSplashView = new AtomicInteger(1);
        this.mSplashView = new AbsentValue<>();
        this.mSplashViewRenderSuccess = new AbsentValue<>();
        this.mSplashDisplayTime = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.mSplashTimeout = new AbsentValue<>();
        FrameLayout frameLayout = new FrameLayout(mAppContext.getApplicationContext());
        this.mStopLossPageContainer = frameLayout;
        this.mAnchorView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 600));
        this.mRemoteDebugStatusView$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS842S0100000_11(this, 602));
        ViewStub viewStub = new ViewStub(mAppContext.getApplicationContext());
        viewStub.setLayoutResource(R.layout.__res_0x7f0d24ec);
        android_view_ViewStub_fork_by_sceneContext_setId(viewStub, R.id.nsl);
        this.mVideoFullScreenContainerViewStub = viewStub;
        this.canUpdateSnapShot$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(571));
        this.removeLoadingAnimator$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 607));
        this.shouldShowLoading = true;
        this.mHostSnapShotManager = new HostSnapShotManager(getContext(), new HostSnapShotManager.SnapShotCallback() { // from class: com.tt.miniapp.page.MiniAppView$mHostSnapShotManager$1
            @Override // com.tt.miniapp.container.HostSnapShotManager.SnapShotCallback
            public final void snapShotReady(boolean z) {
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("snap shot ready=");
                    sb.append(z);
                    BdpLogger.d("MiniAppView", StringBuilderCache.release(sb));
                }
                if (z) {
                    this.this$0.setBackgroundColor(0);
                }
                this.this$0.setHomePageEnableDrag(z);
            }
        });
        com_tt_miniapp_page_MiniAppView_fork_by_sceneContext_setId(this, R.id.nn__res_0x7f0a5bba);
        addView(viewStub, new ViewGroup.LayoutParams(-1, -1));
        addView(appbrandViewWindowRoot, matchParentLayoutParams());
        addView(frameLayout, -1, matchParentLayoutParams());
        mAppContext.getLog().i("MiniAppView", "MiniAppView <init>");
    }

    public final void showViewWindowPage(boolean z) {
        MiniAppMetaInfo miniAppMetaInfo;
        SplashAdView v;
        BdpAppContextLogger log = this.mAppContext.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#showViewWindowPage: ");
        sb.append(this.isShowLoadingView);
        log.i("MiniAppView", StringBuilderCache.release(sb));
        if (this.isShowLoadingView && getMLoadingView().isShowingError()) {
            this.mAppContext.getLog().i("MiniAppView", "#showViewWindowPage has error in loadingView");
            return;
        }
        if (this.mViewWindowPageRoot.getParent() == null) {
            addView(this.mViewWindowPageRoot, matchParentLayoutParams());
            AbsentValue<SplashAdView>.Value<SplashAdView> value = this.mSplashView.getValue();
            if (value != null && (v = value.getV()) != null) {
                v.bringToFront();
            }
            UIUtils.removeParentView(this.mStopLossPageContainer);
            addView(this.mStopLossPageContainer, -1, matchParentLayoutParams());
        }
        bringChildToFront(getMLoadingView());
        getMLoadingView().keepIconLoading();
        this.removeLoadingViewTimeoutTaskId = Integer.valueOf(BdpPool.postMain(800L, new Runnable() { // from class: com.tt.miniapp.page.MiniAppView.showViewWindowPage.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MiniAppView.this.removeLoadingViewByExp();
            }
        }));
        MiniAppAnchorViewContainer mAnchorView = getMAnchorView();
        if (mAnchorView != null) {
            mAnchorView.update();
        }
        DebugWebViewControl debugWebViewControl = (DebugWebViewControl) this.mAppContext.getService(DebugWebViewControl.class);
        if (debugWebViewControl.isVConsoleSwitchOn()) {
            debugWebViewControl.initVConsoleView(this);
            debugWebViewControl.handleKeyBoardHeightChanged(this);
        }
        MetaInfo metaInfo = this.mAppContext.getAppInfo().getMetaInfo();
        if ((metaInfo instanceof MiniAppMetaInfo) && (miniAppMetaInfo = (MiniAppMetaInfo) metaInfo) != null && ((Boolean) miniAppMetaInfo.LJJJJJL.getValue()).booleanValue()) {
            debugWebViewControl.initDebugXPluginFloatView(this);
        }
        if (z && getMRemoteDebugStatusView().getParent() == null) {
            addView(getMRemoteDebugStatusView(), remoteDebugLayoutParams());
        }
    }

    public final void dispatchKeyDown(int i, KeyEvent keyEvent) {
        this.mViewWindowPageRoot.dispatchKeyDown(i, keyEvent);
    }

    public final boolean onBackPress(ExitReason exitReason, String str) {
        Intrinsics.checkNotNullParameter(exitReason, "exitReason");
        return dispatchBackPress(100, exitReason, str);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(final int i, final int i2) {
        BdpPool.directRun(new Runnable() { // from class: com.tt.miniapp.page.MiniAppView.onMeasure.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MiniAppView.super.onMeasure(i, i2);
            }
        });
    }

    public final void onStartLaunch(boolean z, TimeMeter timeMeter) {
        this.shouldShowLoading = z;
        if (z) {
            getMLoadingView().setLoadStartTime(timeMeter);
            BdpPool.postMain(new ALambdaS842S0100000_11(this, 604));
        }
    }

    public final void showFailMessage(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "str");
        if (this.isShowLoadingView) {
            getMLoadingView().showFailMessage(str, z, false);
        }
    }

    public static boolean com_tt_miniapp_page_MiniAppView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MiniAppView miniAppView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(miniAppView.com_tt_miniapp_page_MiniAppView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, miniAppView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pag.MiniAppView", "com_tt_miniapp_page_MiniAppView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void doShowSplashAd(Function0<Unit> function0, Function1<? super TimeOutType, Unit> function1) {
        SplashAdView v;
        SplashAdView v2;
        SplashAdView v3;
        if (!this.canShowSplashView.compareAndSet(1, 2)) {
            this.mAppContext.getLog().i("MiniAppView", "canShowSplashView is false");
            AbsentValue<SplashAdView>.Value<SplashAdView> value = this.mSplashView.getValue();
            if (value != null && (v3 = value.getV()) != null) {
                v3.onRenderTimeout(TimeOutType.TIME1);
            }
            function1.invoke(TimeOutType.TIME1);
            return;
        }
        if (this.isShowLoadingView && getMLoadingView().isShowingError()) {
            this.mAppContext.getLog().i("MiniAppView", "#doShowSlpashAd has error in loadingView");
            AbsentValue<SplashAdView>.Value<SplashAdView> value2 = this.mSplashView.getValue();
            if (value2 != null && (v2 = value2.getV()) != null) {
                v2.onRenderTimeout(TimeOutType.LOADINGERROR);
            }
            function1.invoke(TimeOutType.LOADINGERROR);
            this.canShowSplashView.set(-2);
            return;
        }
        function0.invoke();
        AbsentValue<SplashAdView>.Value<SplashAdView> value3 = this.mSplashView.getValue();
        if (value3 != null && (v = value3.getV()) != null) {
            v.onViewAdded();
        }
    }

    public final void setSplashView(SplashAdView view, Function0<Unit> success, Function1<? super TimeOutType, Unit> fail) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(fail, "fail");
        this.mSplashView.setValueIfAbsent(view);
        doShowSplashAd(success, fail);
    }

    private final boolean dispatchBackPress(final int i, final ExitReason exitReason, final String str) {
        AppbrandSinglePage currentPage;
        if (((MiniAppAdManagerService) this.mAppContext.getService(MiniAppAdManagerService.class)).onBackPressed()) {
            BdpLogger.i("MiniAppView", "MiniAppAdManagerService interceptBackPress exitType:", Integer.valueOf(i));
            return true;
        }
        if (((ModalWebViewControl) this.mAppContext.getService(ModalWebViewControl.class)).onBackPressed(i, exitReason, str)) {
            BdpLogger.i("MiniAppView", "ModalWebViewControl interceptBackPress exitType:", Integer.valueOf(i));
            return true;
        }
        if (((StopLossService) this.mAppContext.getService(StopLossService.class)).onBackPressed(i, exitReason, str)) {
            BdpLogger.i("MiniAppView", "StopLossService interceptBackPress exitType:", Integer.valueOf(i));
            return true;
        }
        AppbrandViewWindowBase topViewInAllStacks = this.mViewWindowPageRoot.getTopViewInAllStacks();
        if (topViewInAllStacks != null && (currentPage = topViewInAllStacks.getCurrentPage()) != null && ((PageContainerService) this.mAppContext.getService(PageContainerService.class)).onBackPressed(currentPage.getWebId(), i, exitReason, str)) {
            BdpLogger.i("MiniAppView", "PageContainerService interceptBackPress exitType:", Integer.valueOf(i));
            return true;
        }
        if (this.mViewWindowPageRoot.onBackPressed(i, exitReason, str)) {
            BdpLogger.i("MiniAppView", "mViewWindowPageRoot interceptBackPress exitType:", Integer.valueOf(i));
            return true;
        }
        Runnable runnable = new Runnable() { // from class: com.tt.miniapp.page.MiniAppView$dispatchBackPress$runnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (((ApiPermissionManager) this.this$0.getMAppContext().getService(ApiPermissionManager.class)).onBackPressed(i, exitReason, str)) {
                    BdpLogger.i("MiniAppView", "ApiPermissionManager interceptBackPress exitType:", Integer.valueOf(i));
                } else if (((ReenterGuideHelper) this.this$0.getMAppContext().getService(ReenterGuideHelper.class)).onBackPressed(i, exitReason, str)) {
                    BdpLogger.i("MiniAppView", "ReenterGuideHelper interceptBackPress exitType:", Integer.valueOf(i));
                } else {
                    ((LaunchScheduler) this.this$0.getMAppContext().getService(LaunchScheduler.class)).tryFinishApp(i, exitReason, str);
                }
            }
        };
        MiniAppAnchorViewContainer mAnchorView = getMAnchorView();
        if (mAnchorView != null && mAnchorView.beforeCloseCheck(runnable)) {
            BdpLogger.i("MiniAppView", "mAnchorView interceptBackPress exitType:", Integer.valueOf(i));
            return true;
        }
        if (exitReason == ExitReason.ANDROID_PHYSICAL_BACK_BTN && ((RevisitGuideService) this.mAppContext.getService(RevisitGuideService.class)).beforeCloseCheck(runnable)) {
            BdpLogger.i("MiniAppView", "RevisitGuideHelper interceptBackPress exitType:", Integer.valueOf(i));
            return true;
        }
        if (((ApiPermissionManager) this.mAppContext.getService(ApiPermissionManager.class)).onBackPressed(i, exitReason, str)) {
            BdpLogger.i("MiniAppView", "ApiPermissionManager interceptBackPress exitType:", Integer.valueOf(i));
            return true;
        }
        if (!((ReenterGuideHelper) this.mAppContext.getService(ReenterGuideHelper.class)).onBackPressed(i, exitReason, str)) {
            return false;
        }
        BdpLogger.i("MiniAppView", "ReenterGuideHelper interceptBackPress exitType:", Integer.valueOf(i));
        return true;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i4 == 0 && i3 == 0) {
            return;
        }
        ((JscCoreService) this.mAppContext.getService(JscCoreService.class)).sendOnWindowResize();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(final boolean z, final int i, final int i2, final int i3, final int i4) {
        BdpPool.directRun(new Runnable() { // from class: com.tt.miniapp.page.MiniAppView.onLayout.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MiniAppView.super.onLayout(z, i, i2, i3, i4);
            }
        });
    }
}
