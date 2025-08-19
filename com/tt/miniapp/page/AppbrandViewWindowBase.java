package com.tt.miniapp.page;

import X.C0IXI;
import X.C0J7S;
import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.CancelEvent;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.base.ui.viewwindow.PkgLoadingView;
import com.tt.miniapp.base.ui.viewwindow.ViewWindow;
import com.tt.miniapp.base.ui.viewwindow.ViewWindowRoot;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.event.PluginRouteRecorder;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.pagecontainer.PageContainerService;
import com.tt.miniapp.titlemenu.item.FeedbackAndHelperMenuItem;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS19S3100000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS484S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS85S2100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public abstract class AppbrandViewWindowBase extends ViewWindow<AppbrandViewWindowBase, AppbrandViewWindowRoot> {
    public final LoadingViewDelegate loadingViewDelegate;
    public final MiniAppContext mApp;
    public boolean mConfigEnableSwipeBack;
    public Flow mCurrentPageTaskFlow;
    public int mCurrentState;
    public boolean mEnableLiftLayout;
    public C0J7S mFloatingCapsuleView;
    public boolean mForceIgnoreFullScreen;
    public boolean mPageAnimationFinish;
    public boolean mPageCloseAnimationStart;
    public final Lazy mPkgLoadingView$delegate;
    public boolean mShouldHandleTouchEvent;
    public boolean pageIsOnDOMReady;
    public static final Companion Companion = new Companion();
    public static final String PAGE_TASK_STATUS = "PAGE_TASK_STATUS";
    public static final String PAGE_LOAD_CALLBACK = "PAGE_LOAD_CALLBACK";

    public static final class Companion {
    }

    public interface LoadingViewDelegate {
        void closeCurrentPage();

        void hideLoading();

        void setCallback(PkgLoadingView.Callback callback);

        void showError(String str, ErrorCodeEvent errorCodeEvent);

        void showLoading(String str);
    }

    public interface PkgLoadCallback {
        void onLoadPkgCancel();

        void onLoadPkgSuccess();
    }

    public static /* synthetic */ void getMCurrentState$annotations() {
    }

    public boolean com_tt_miniapp_page_AppbrandViewWindowBase__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public abstract AppbrandSinglePage getCurrentPage();

    public abstract boolean isStackTopPage();

    public void onPageAnimationFinish() {
        this.mPageAnimationFinish = true;
    }

    public final void onPageClosingAnimationStart() {
        this.mPageCloseAnimationStart = true;
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_page_AppbrandViewWindowBase_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public abstract void sendOnAppRoute(String str);

    public void setLiftConfig(MiniAppLaunchConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    public final boolean enableLift() {
        return this.mEnableLiftLayout;
    }

    public final int getCurrentState() {
        return this.mCurrentState;
    }

    public final LoadingViewDelegate getLoadingViewDelegate() {
        return this.loadingViewDelegate;
    }

    public final MiniAppContext getMApp() {
        return this.mApp;
    }

    public final boolean getMConfigEnableSwipeBack() {
        return this.mConfigEnableSwipeBack;
    }

    public final int getMCurrentState() {
        return this.mCurrentState;
    }

    public final boolean getMEnableLiftLayout() {
        return this.mEnableLiftLayout;
    }

    public final boolean getMForceIgnoreFullScreen() {
        return this.mForceIgnoreFullScreen;
    }

    public final boolean getPageIsOnDOMReady() {
        return this.pageIsOnDOMReady;
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout
    public boolean isFlingEnabled() {
        return isDragEnabled();
    }

    private final void showFloatingCaptureView() {
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.tt.miniapp.page.AppbrandViewWindowBase.showFloatingCaptureView.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("showFloatingCaptureView mFloatingCapsuleView = ");
                    sb.append(AppbrandViewWindowBase.this.mFloatingCapsuleView);
                    BdpLogger.i("AppbrandViewWindowBase", StringBuilderCache.release(sb));
                    FrameLayout floatingCapsuleViewContainer = ((MiniAppViewService) AppbrandViewWindowBase.this.getMApp().getService(MiniAppViewService.class)).getViewWindowRoot().getFloatingCapsuleViewContainer();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(floatingCapsuleViewContainer);
                    C0J7S c0j7s = AppbrandViewWindowBase.this.mFloatingCapsuleView;
                    if (c0j7s != null) {
                        floatingCapsuleViewContainer.addView(c0j7s);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.tt.m.pag.AppbrandViewWindowBase$showFloatingCaptureView$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("showFloatingCaptureView, ");
                    sb2.append(Log.getStackTraceString(th));
                    BdpLogger.e("AppbrandViewWindowBase", StringBuilderCache.release(sb2));
                }
            }
        });
    }

    public final PkgLoadingView getMPkgLoadingView() {
        return (PkgLoadingView) this.mPkgLoadingView$delegate.getValue();
    }

    public final void hidePageLoadingView() {
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.tt.miniapp.page.AppbrandViewWindowBase.hidePageLoadingView.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                UIUtils.removeParentView(AppbrandViewWindowBase.this.getMPkgLoadingView());
            }
        });
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout
    public boolean onSlideInterceptEvent() {
        AppbrandSinglePage currentPage = getCurrentPage();
        if (currentPage != null) {
            return ((PageContainerService) this.mApp.getService(PageContainerService.class)).onSlideInterceptEvent(currentPage.getWebId(), ExitReason.SLIDE);
        }
        return false;
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout
    public void dispatchSwipeBackEvent() {
        if (DebugUtil.DEBUG) {
            BdpLogger.i("AppbrandViewWindowBase", "dispatchSwipeBackEvent");
        }
        ((BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class)).sendMsgToLynxTmaCoreSync(this.mApp, "onLynxPageLeftSlider", new JSONObject());
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout
    public boolean isDragEnabled() {
        if ((WindowAdapterUtil.isAdaptLargeScreen(getContext()) && WindowAdapterUtil.getPaddingMin0(getContext()) != 0) || !this.mConfigEnableSwipeBack || this.mPageCloseAnimationStart) {
            return false;
        }
        return super.isDragEnabled();
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public boolean onBackPressed() throws Resources.NotFoundException {
        BdpLogger.i("AppbrandViewWindowBase", "onBackPressed");
        if (!isStackTopPage() && tryCancelPageTask()) {
            BdpLogger.i("AppbrandViewWindowBase", "onBackPressed, pkgTask cancel success");
            AppbrandViewWindowRoot mRoot = getMRoot();
            if (mRoot != null) {
                ViewWindowRoot.closeViewWindowWithAnim$default(mRoot, this, com.tt.miniapphost.util.UIUtils.getSlideOutAnimation(), null, 4, null);
            }
            return true;
        }
        releaseDragStatus();
        return super.onBackPressed();
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindow
    public void onSwipeBack() {
        BdpLogger.i("AppbrandViewWindowBase", "onSwipeBack");
        if (!isStackTopPage() && tryCancelPageTask()) {
            BdpLogger.i("AppbrandViewWindowBase", "onSwipeBack, pkgTask cancel success");
            AppbrandViewWindowRoot mRoot = getMRoot();
            if (mRoot != null) {
                mRoot.closeViewWindow(this);
                return;
            }
            return;
        }
        super.onSwipeBack();
    }

    private final boolean needFloatPkgLoadingView() {
        MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) this.mApp.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
        Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "mApp.getService(MiniAppS…java).miniAppLaunchConfig");
        if (isStackTopPage()) {
            return miniAppLaunchConfig.isLaunchWithFloatStyle();
        }
        if (!this.mForceIgnoreFullScreen && !miniAppLaunchConfig.isSecondPageJumpFullScreen()) {
            AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) this.mApp.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
            if (topNormalViewWindow != null && topNormalViewWindow.getCurrentState() == 0) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean tryCancelPageTask() {
        Flow flow = this.mCurrentPageTaskFlow;
        if (flow == null) {
            return false;
        }
        Integer num = (Integer) flow.get(PAGE_TASK_STATUS);
        PkgLoadCallback pkgLoadCallback = (PkgLoadCallback) flow.get(PAGE_LOAD_CALLBACK);
        if (num == null || num.intValue() == 2 || num == null) {
            return false;
        }
        if (num.intValue() == 1) {
            flow.cancel();
            if (pkgLoadCallback != null) {
                pkgLoadCallback.onLoadPkgCancel();
            }
        } else {
            if (num.intValue() != 4 && num.intValue() != 3) {
                return false;
            }
            if (pkgLoadCallback != null) {
                pkgLoadCallback.onLoadPkgCancel();
            }
        }
        return true;
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onViewPause(int i) {
        this.mShouldHandleTouchEvent = false;
    }

    public final void setConfigSwipeBack(boolean z) {
        this.mConfigEnableSwipeBack = z;
    }

    public void setCurrentState(int i) {
        setMCurrentState(i);
    }

    public void setEnableLift(boolean z) {
        this.mEnableLiftLayout = z;
    }

    public final void setMConfigEnableSwipeBack(boolean z) {
        this.mConfigEnableSwipeBack = z;
    }

    public final void setMEnableLiftLayout(boolean z) {
        this.mEnableLiftLayout = z;
    }

    public final void setMForceIgnoreFullScreen(boolean z) {
        this.mForceIgnoreFullScreen = z;
    }

    public final void setPageIsOnDOMReady(boolean z) {
        this.pageIsOnDOMReady = z;
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onViewResume(int i) {
        this.mShouldHandleTouchEvent = true;
        showFloatingCaptureView();
    }

    public final void bindFloatingCapsuleView(C0J7S floatingCapsuleView) {
        Intrinsics.checkNotNullParameter(floatingCapsuleView, "floatingCapsuleView");
        this.mFloatingCapsuleView = floatingCapsuleView;
        showFloatingCaptureView();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.mShouldHandleTouchEvent) {
            return super.dispatchTouchEvent(ev);
        }
        return false;
    }

    public final void showPageLoadingView(String str) {
        if (getMPkgLoadingView().getParent() == null) {
            addPkgLoadingView(needFloatPkgLoadingView());
        }
        getMPkgLoadingView().showLoading(str, isStackTopPage());
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout
    public void updateCurrY(float f) {
        super.updateCurrY(f);
        ((MiniAppViewService) this.mApp.getService(MiniAppViewService.class)).getViewWindowRoot().getFloatingCapsuleViewContainer().setTranslationY(f);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppbrandViewWindowBase(MiniAppContext mApp) {
        Intrinsics.checkNotNullParameter(mApp, "mApp");
        Context currentActivity = mApp.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = mApp.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(currentActivity, "mApp.applicationContext");
        }
        super(currentActivity);
        this.mApp = mApp;
        this.loadingViewDelegate = new LoadingViewDelegate() { // from class: com.tt.miniapp.page.AppbrandViewWindowBase$loadingViewDelegate$1
            @Override // com.tt.miniapp.page.AppbrandViewWindowBase.LoadingViewDelegate
            public void hideLoading() {
                BdpLogger.i("AppbrandViewWindowBase", "LoadingViewDelegate: hide");
                final AppbrandViewWindowBase appbrandViewWindowBase = this.this$0;
                TimonTransmit.android_view_View_post(appbrandViewWindowBase, new Runnable() { // from class: com.tt.miniapp.page.AppbrandViewWindowBase$loadingViewDelegate$1$hideLoading$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        appbrandViewWindowBase.hidePageLoadingView();
                    }
                });
            }

            @Override // com.tt.miniapp.page.AppbrandViewWindowBase.LoadingViewDelegate
            public void closeCurrentPage() {
                AppbrandViewWindowBase appbrandViewWindowBase = this.this$0;
                if (appbrandViewWindowBase instanceof AppbrandHomePageViewWindow) {
                    ((LaunchScheduler) ((AppbrandHomePageViewWindow) appbrandViewWindowBase).getAppContext().getService(LaunchScheduler.class)).tryFinishApp(4, ExitReason.TITLE_BAR_BACK_BTN, "pkg_loading_view");
                } else {
                    BdpPool.runOnMain(new ALambdaS842S0100000_11(appbrandViewWindowBase, 598));
                }
            }

            @Override // com.tt.miniapp.page.AppbrandViewWindowBase.LoadingViewDelegate
            public void setCallback(PkgLoadingView.Callback callback) {
                this.this$0.getMPkgLoadingView().setCallback(callback);
            }

            @Override // com.tt.miniapp.page.AppbrandViewWindowBase.LoadingViewDelegate
            public void showLoading(final String pageUrl) {
                Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LoadingViewDelegate: show(");
                sb.append(StringsKt___StringsKt.take(pageUrl, 100));
                sb.append(')');
                BdpLogger.i("AppbrandViewWindowBase", StringBuilderCache.release(sb));
                final AppbrandViewWindowBase appbrandViewWindowBase = this.this$0;
                TimonTransmit.android_view_View_post(appbrandViewWindowBase, new Runnable() { // from class: com.tt.miniapp.page.AppbrandViewWindowBase$loadingViewDelegate$1$showLoading$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        appbrandViewWindowBase.showPageLoadingView(pageUrl);
                    }
                });
            }

            @Override // com.tt.miniapp.page.AppbrandViewWindowBase.LoadingViewDelegate
            public void showError(final String pageUrl, final ErrorCodeEvent errorCodeEvent) {
                Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
                Intrinsics.checkNotNullParameter(errorCodeEvent, "errorCodeEvent");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LoadingViewDelegate: error(");
                sb.append(StringsKt___StringsKt.take(pageUrl, 100));
                sb.append(", ");
                sb.append(errorCodeEvent.getMsg());
                sb.append(", ");
                sb.append(errorCodeEvent.getDetailMsg());
                sb.append(')');
                BdpLogger.w("AppbrandViewWindowBase", StringBuilderCache.release(sb));
                final AppbrandViewWindowBase appbrandViewWindowBase = this.this$0;
                TimonTransmit.android_view_View_post(appbrandViewWindowBase, new Runnable() { // from class: com.tt.miniapp.page.AppbrandViewWindowBase$loadingViewDelegate$1$showError$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        appbrandViewWindowBase.showPageLoadingView(pageUrl);
                        appbrandViewWindowBase.showPageFailedView(pageUrl, errorCodeEvent);
                    }
                });
            }
        };
        this.mPkgLoadingView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 599));
        this.mConfigEnableSwipeBack = true;
    }

    public final void setMCurrentState(int i) {
        int i2 = this.mCurrentState;
        if (i2 != i) {
            if (i2 == 0) {
                ((MiniAppStatusService) this.mApp.getService(MiniAppStatusService.class)).setFloatState(true);
            } else if (i == 0) {
                ((MiniAppStatusService) this.mApp.getService(MiniAppStatusService.class)).setFloatState(false);
            }
        }
        this.mCurrentState = i;
    }

    private final void addPkgLoadingView(boolean z) {
        if (DebugUtil.DEBUG) {
            BdpLogger.d("AppbrandViewWindowBase", "Adding pkg loading view");
        }
        final MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) this.mApp.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
        Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "mApp.getService(MiniAppS…java).miniAppLaunchConfig");
        if (z) {
            if (getHeight() <= 0) {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.tt.miniapp.page.AppbrandViewWindowBase.addPkgLoadingView.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) (this.getHeight() * miniAppLaunchConfig.getContainerViewInitHeightRate()));
                        layoutParams.gravity = 80;
                        AppbrandViewWindowBase appbrandViewWindowBase = this;
                        appbrandViewWindowBase.addView(appbrandViewWindowBase.getMPkgLoadingView(), layoutParams);
                    }
                });
                return;
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) (getHeight() * miniAppLaunchConfig.getContainerViewInitHeightRate()));
            layoutParams.gravity = 80;
            addView(getMPkgLoadingView(), layoutParams);
            return;
        }
        addView(getMPkgLoadingView(), new FrameLayout.LayoutParams(-1, -1));
    }

    public final void showPageFailedView(String str, ErrorCodeEvent errorCodeEvent) {
        if (getMPkgLoadingView().getParent() != null) {
            getMPkgLoadingView().showFailed(str, isStackTopPage(), errorCodeEvent);
        }
    }

    public static boolean com_tt_miniapp_page_AppbrandViewWindowBase_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AppbrandViewWindowBase appbrandViewWindowBase, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(appbrandViewWindowBase.com_tt_miniapp_page_AppbrandViewWindowBase__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, appbrandViewWindowBase);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pag.AppbrandViewWindowBase", "com_tt_miniapp_page_AppbrandViewWindowBase_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void dispatchKeyDown(int i, KeyEvent keyEvent) {
        AppbrandSinglePage currentPage = getCurrentPage();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatchKeyDown, page: ");
        sb.append(currentPage);
        BdpLogger.i("AppbrandViewWindowBase", StringBuilderCache.release(sb));
        if (currentPage != null) {
            currentPage.dispatchKeyDown(i, keyEvent);
        }
    }

    public final Chain<C0IXI> loadInstallTTWebViewTask(String str, String str2) {
        TTWebViewService tTWebViewService = (TTWebViewService) this.mApp.getService(TTWebViewService.class);
        AppConfig appConfigCache = ((AbsPkgSource) this.mApp.getService(AbsPkgSource.class)).getAppConfigCache();
        Intrinsics.checkNotNull(appConfigCache);
        Chain<C0IXI> chainHotReloadIfNecessary = tTWebViewService.hotReloadIfNecessary(false, appConfigCache, str, str2);
        if (chainHotReloadIfNecessary == null) {
            BdpLogger.i("AppbrandViewWindowBase", "don't need to loadInstallTTWebViewTask, return");
            return null;
        }
        return chainHotReloadIfNecessary.map(AFLambdaS424S0000000_11.get$arr$(212));
    }

    public final void loadPageTasks(PageRouteParams params, final PkgLoadCallback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String str = params.url;
        String str2 = params.routeId;
        BdpAppContextLogger log = this.mApp.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#loadPageTasks routeId=");
        sb.append(str2);
        sb.append(" pageUrl=");
        sb.append(str);
        log.i("AppbrandViewWindowBase", StringBuilderCache.release(sb));
        if (params.renderType == RenderType.ANNIE) {
            callback.onLoadPkgSuccess();
            return;
        }
        Flow flow = this.mCurrentPageTaskFlow;
        if (flow != null) {
            flow.cancel();
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        String pluginName = PluginFileManager.getPluginName(str);
        if (pluginName != null) {
            PluginRouteRecorder.INSTANCE.recordRouteId(str2);
            InnerEventHelper.pluginSubPageLoadStart(this.mApp, pluginName);
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.lock(((MiniAppViewService) this.mApp.getService(MiniAppViewService.class)).getViewWindowRoot().getLoadPageLock());
        Chain chainCombine = chainCreate.asMulti().appendJoin(new ALambdaS230S1100000_11(this, str, 110)).appendJoin(new ALambdaS230S1100000_11(this, str, 111)).appendJoin(new ALambdaS85S2100000_11(this, str, str2, 17)).combine(new ALambdaS948S0100000_11(booleanRef, 594));
        chainCombine.runOnMain();
        Chain map = chainCombine.map(new ALambdaS180S1200000_11(this, str2, callback, 47));
        final ALambdaS19S3100000_11 aLambdaS19S3100000_11 = new ALambdaS19S3100000_11(this, str2, str, pluginName, 3);
        Chain chainCatchJava = map.catchJava(ErrorCodeEvent.class, new ICnCall() { // from class: com.tt.miniapp.page.AppbrandViewWindowBase$loadPageTasks$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(ErrorCodeEvent param, Flow flow2) {
                Function2 function2 = aLambdaS19S3100000_11;
                Intrinsics.checkNotNullExpressionValue(flow2, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow2, param);
            }
        });
        final ALambdaS19S3100000_11 aLambdaS19S3100000_112 = new ALambdaS19S3100000_11(this, str2, pluginName, str, 4);
        Chain chainCatchJava2 = chainCatchJava.catchJava(CancelEvent.class, new ICnCall() { // from class: com.tt.miniapp.page.AppbrandViewWindowBase$loadPageTasks$$inlined$catch$2
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(CancelEvent param, Flow flow2) {
                Function2 function2 = aLambdaS19S3100000_112;
                Intrinsics.checkNotNullExpressionValue(flow2, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow2, param);
            }
        });
        final ALambdaS19S3100000_11 aLambdaS19S3100000_113 = new ALambdaS19S3100000_11(this, str2, str, pluginName, 5);
        final Chain chainCatchJava3 = chainCatchJava2.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.page.AppbrandViewWindowBase$loadPageTasks$$inlined$catch$3
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow2) {
                Function2 function2 = aLambdaS19S3100000_113;
                Intrinsics.checkNotNullExpressionValue(flow2, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow2, param);
            }
        });
        chainCatchJava3.unlock(((MiniAppViewService) this.mApp.getService(MiniAppViewService.class)).getViewWindowRoot().getLoadPageLock());
        chainCatchJava3.start(new ALambdaS484S0200000_11(callback, this, 25));
        if (booleanRef.element) {
            if (((MiniAppViewService) this.mApp.getService(MiniAppViewService.class)).getMiniAppView().isShowLoadingView()) {
                ((MiniAppViewService) this.mApp.getService(MiniAppViewService.class)).getMiniAppView().showViewWindowPage(false);
            }
            showPageLoadingView(str);
        }
        getMPkgLoadingView().setCallback(new PkgLoadingView.Callback() { // from class: com.tt.miniapp.page.AppbrandViewWindowBase.loadPageTasks.2
            @Override // com.tt.miniapp.base.ui.viewwindow.PkgLoadingView.Callback
            public void onClickFeedbackButton() {
                BdpLogger.i("AppbrandViewWindowBase", "mPkgLoadingView#onClickFeedbackButton");
                new FeedbackAndHelperMenuItem(AppbrandViewWindowBase.this.getMApp()).onItemClick();
            }

            @Override // com.tt.miniapp.base.ui.viewwindow.PkgLoadingView.Callback
            public void onClickBackButton() throws Resources.NotFoundException {
                BdpLogger.i("AppbrandViewWindowBase", "mPkgLoadingView#onClickBackButton");
                AppbrandViewWindowBase.this.hidePageLoadingView();
                AppbrandViewWindowBase.this.tryCancelPageTask();
                BdpLogger.i("AppbrandViewWindowBase", "mPkgLoadingView#onClickBackButton (cancel success)");
                AppbrandViewWindowRoot mRoot = AppbrandViewWindowBase.this.getMRoot();
                if (mRoot != null) {
                    ViewWindowRoot.closeViewWindowWithAnim$default(mRoot, AppbrandViewWindowBase.this, com.tt.miniapphost.util.UIUtils.getSlideOutAnimation(), null, 4, null);
                }
            }

            @Override // com.tt.miniapp.base.ui.viewwindow.PkgLoadingView.Callback
            public void onClickRetry() {
                BdpLogger.i("AppbrandViewWindowBase", "pkgLoadingView onClickRetry");
                AppbrandViewWindowBase.this.showPageLoadingView(str);
                AppbrandViewWindowBase.this.mCurrentPageTaskFlow = chainCatchJava3.start(new ALambdaS895S0100000_11(callback, 135));
            }
        });
    }

    public final void reportSubPagePluginLoadFail(String str, String str2, String str3, int i, String str4) {
        InnerEventHelper.pluginSubPageLoadResult(this.mApp, str2, i, str4, PluginRouteRecorder.INSTANCE.getRouteDuration(str3), "webview");
    }
}
