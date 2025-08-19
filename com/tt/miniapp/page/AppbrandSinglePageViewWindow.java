package com.tt.miniapp.page;

import X.C0XNL;
import X.C483300Iqb;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.preload.PreloadManager;
import com.tt.miniapp.view.lift.LiftLayout;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class AppbrandSinglePageViewWindow extends AppbrandViewWindowBase {
    public static final Companion Companion = new Companion();
    public final MiniAppContext appContext;
    public AppbrandSinglePage mPage;
    public boolean mRouteWithAnimation;
    public StateChangeListenerImpl mStateChangeListener;

    public static final class Companion {
    }

    public boolean com_tt_miniapp_page_AppbrandSinglePageViewWindow__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase
    public boolean isStackTopPage() {
        return false;
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase, com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_page_AppbrandSinglePageViewWindow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final MiniAppContext getAppContext() {
        return this.appContext;
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase
    public AppbrandSinglePage getCurrentPage() {
        return this.mPage;
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onActivityDestroy() {
        AppbrandSinglePage appbrandSinglePage = this.mPage;
        if (appbrandSinglePage != null) {
            appbrandSinglePage.onActivityDestroy();
        }
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onActivityPause() {
        AppbrandSinglePage appbrandSinglePage = this.mPage;
        if (appbrandSinglePage != null) {
            appbrandSinglePage.onActivityPause();
        }
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onActivityResume() throws NumberFormatException {
        AppbrandSinglePage appbrandSinglePage = this.mPage;
        if (appbrandSinglePage != null) {
            appbrandSinglePage.onActivityResume();
        }
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onDestroy() {
        AppbrandSinglePage appbrandSinglePage = this.mPage;
        if (appbrandSinglePage != null) {
            appbrandSinglePage.onDestroy();
        }
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onViewStop() {
        AppbrandSinglePage appbrandSinglePage = this.mPage;
        if (appbrandSinglePage != null) {
            appbrandSinglePage.onViewStop();
        }
    }

    public final class StateChangeListenerImpl implements LiftLayout.StateChangeListener {
        @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
        public void onDraggingEnd() {
        }

        @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
        public void onDraggingStart() {
        }

        @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
        public void onHalDragging(int i, int i2) {
        }

        @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
        public void onClose() {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("AppbrandSinglePageViewWindow", "view window close in xScreen Mode");
            }
        }

        public StateChangeListenerImpl() {
        }

        @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
        public void onFullScreen(int i) {
            String schema;
            AppbrandSinglePageViewWindow.this.setMCurrentState(0);
            AppbrandSinglePageViewWindow.this.updateStateInAllViewWindow();
            AppbrandSinglePageViewWindow appbrandSinglePageViewWindow = AppbrandSinglePageViewWindow.this;
            AppbrandSinglePage appbrandSinglePage = appbrandSinglePageViewWindow.mPage;
            if (appbrandSinglePage != null) {
                appbrandSinglePage.setState(appbrandSinglePageViewWindow.getMCurrentState());
            }
            MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) AppbrandSinglePageViewWindow.this.getAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
            Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "appContext.getService(Mi…java).miniAppLaunchConfig");
            if (AppbrandSinglePageViewWindow.this.getMEnableLiftLayout() && miniAppLaunchConfig.isLaunchWithFloatStyle()) {
                BdpMiniAppService bdpMiniAppService = (BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class);
                FragmentActivity currentActivity = AppbrandSinglePageViewWindow.this.getMApp().getCurrentActivity();
                if (currentActivity == null) {
                    DebugUtil.logOrThrow("AppbrandSinglePageViewWindow", "activity is null when showLiveWindowView");
                    return;
                }
                if (bdpMiniAppService == null) {
                    return;
                }
                SchemaInfo schemeInfo = AppbrandSinglePageViewWindow.this.getMApp().getAppInfo().getSchemeInfo();
                if (schemeInfo == null || (schema = schemeInfo.toSchema()) == null) {
                    schema = "";
                }
                bdpMiniAppService.showLiveWindowView(currentActivity, schema);
                bdpMiniAppService.pauseFeedPlayerAndCancelPlayTiming();
            }
        }

        @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
        public void onHalfScreen(int i) {
            String schema;
            AppbrandSinglePageViewWindow.this.setMCurrentState(-4);
            AppbrandSinglePageViewWindow.this.updateStateInAllViewWindow();
            AppbrandSinglePageViewWindow appbrandSinglePageViewWindow = AppbrandSinglePageViewWindow.this;
            AppbrandSinglePage appbrandSinglePage = appbrandSinglePageViewWindow.mPage;
            if (appbrandSinglePage != null) {
                appbrandSinglePage.setState(appbrandSinglePageViewWindow.getMCurrentState());
            }
            MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) AppbrandSinglePageViewWindow.this.getAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
            Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "appContext.getService(Mi…java).miniAppLaunchConfig");
            if (AppbrandSinglePageViewWindow.this.getMEnableLiftLayout() && miniAppLaunchConfig.isLaunchWithFloatStyle()) {
                BdpMiniAppService bdpMiniAppService = (BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class);
                FragmentActivity currentActivity = AppbrandSinglePageViewWindow.this.getMApp().getCurrentActivity();
                if (currentActivity == null) {
                    DebugUtil.logOrThrow("AppbrandSinglePageViewWindow", "activity is null when dismissLiveWindowView");
                    return;
                }
                if (bdpMiniAppService == null) {
                    return;
                }
                SchemaInfo schemeInfo = AppbrandSinglePageViewWindow.this.getMApp().getAppInfo().getSchemeInfo();
                if (schemeInfo == null || (schema = schemeInfo.toSchema()) == null) {
                    schema = "";
                }
                bdpMiniAppService.dismissLiveWindowView(currentActivity, schema, false);
            }
        }
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout
    public int getShadowHeight() {
        if (getCurrentPage() == null) {
            return super.getShadowHeight();
        }
        AppbrandSinglePage currentPage = getCurrentPage();
        Intrinsics.checkNotNull(currentPage);
        return currentPage.getShadowHeight();
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase, com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout
    public boolean isDragEnabled() {
        if (this.mRouteWithAnimation && !this.mPageAnimationFinish) {
            BdpLogger.d("AppbrandSinglePageViewWindow", "animation not finish, unEnable to drag");
            return false;
        }
        return super.isDragEnabled();
    }

    public final boolean isNeedPageFullScreen() {
        if (getMForceIgnoreFullScreen()) {
            return false;
        }
        MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) this.appContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
        Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "appContext.getService(Mi…java).miniAppLaunchConfig");
        return miniAppLaunchConfig.isSecondPageJumpFullScreen();
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase, com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public boolean onBackPressed() {
        if (super.onBackPressed()) {
            BdpLogger.i("AppbrandSinglePageViewWindow", "onBackPress, super return true");
            return true;
        }
        AppbrandSinglePage appbrandSinglePage = this.mPage;
        if (appbrandSinglePage == null) {
            return false;
        }
        return appbrandSinglePage.onBackPressed();
    }

    public final void updateStateInAllViewWindow() {
        final List<AppbrandViewWindowBase> allStacksViewList = ((MiniAppViewService) this.appContext.getService(MiniAppViewService.class)).getViewWindowRoot().getAllStacksViewList();
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.tt.miniapp.page.AppbrandSinglePageViewWindow.updateStateInAllViewWindow.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<AppbrandViewWindowBase> list = allStacksViewList;
                AppbrandSinglePageViewWindow appbrandSinglePageViewWindow = this;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((AppbrandViewWindowBase) it.next()).setCurrentState(appbrandSinglePageViewWindow.getMCurrentState());
                }
            }
        });
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase
    public void onPageAnimationFinish() {
        BaseRenderView renderView;
        super.onPageAnimationFinish();
        AppbrandSinglePage appbrandSinglePage = this.mPage;
        if (appbrandSinglePage != null && (renderView = appbrandSinglePage.getRenderView()) != null) {
            renderView.onRouteAnimationFinish();
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("AppbrandSinglePageViewWindow", "onPageAnimationFinish");
        }
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindow
    public void onSwipeCancel() {
        BdpTitleBar titleBar;
        super.onSwipeCancel();
        AppbrandSinglePage appbrandSinglePage = this.mPage;
        if (appbrandSinglePage != null && (titleBar = appbrandSinglePage.getTitleBar()) != null) {
            Object tag = titleBar.z.getTag();
            if (tag != null) {
                titleBar.z.setAlpha(((Float) tag).floatValue());
            }
            titleBar.getBackIcon().setAlpha(1.0f);
        }
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onThemeChanged(String themeId) {
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        super.onThemeChanged(themeId);
        AppbrandSinglePage appbrandSinglePage = this.mPage;
        if (appbrandSinglePage != null) {
            appbrandSinglePage.onThemeChanged(themeId);
        }
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase, com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onViewPause(int i) throws JSONException {
        super.onViewPause(i);
        AppbrandSinglePage appbrandSinglePage = this.mPage;
        if (appbrandSinglePage != null) {
            appbrandSinglePage.onViewPause(i);
        }
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase, com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onViewResume(int i) throws NumberFormatException {
        super.onViewResume(i);
        AppbrandSinglePage appbrandSinglePage = this.mPage;
        if (appbrandSinglePage != null) {
            appbrandSinglePage.onViewResume(i);
        }
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase
    public void setEnableLift(boolean z) {
        super.setEnableLift(z);
        AppbrandSinglePage appbrandSinglePage = this.mPage;
        if (appbrandSinglePage != null) {
            appbrandSinglePage.setEnableLift(z);
        }
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase
    public void setLiftConfig(MiniAppLaunchConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        super.setLiftConfig(config);
        AppbrandSinglePage appbrandSinglePage = this.mPage;
        if (appbrandSinglePage != null) {
            appbrandSinglePage.setupLiftConfig(config);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppbrandSinglePageViewWindow(MiniAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.mStateChangeListener = new StateChangeListenerImpl();
        this.mRouteWithAnimation = true;
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase
    public void sendOnAppRoute(String openType) {
        Intrinsics.checkNotNullParameter(openType, "openType");
        BdpLogger.i("AppbrandSinglePageViewWindow", "sendOnAppRoute", openType);
        AppbrandSinglePage appbrandSinglePage = this.mPage;
        if (appbrandSinglePage != null) {
            appbrandSinglePage.sendOnAppRoute(openType);
        }
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase
    public void setCurrentState(int i) {
        if (!isNeedPageFullScreen()) {
            super.setCurrentState(i);
            AppbrandSinglePage appbrandSinglePage = this.mPage;
            if (appbrandSinglePage != null) {
                appbrandSinglePage.setState(i);
            }
        }
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout
    public void updateCurrX(int i) {
        BdpTitleBar titleBar;
        super.updateCurrX(i);
        float screenAvailableWidth = WindowAdapterUtil.getScreenAvailableWidth(this.appContext.getCurrentActivity());
        float f = 0.0f;
        if (i <= screenAvailableWidth * 0.4d) {
            f = 1.0f;
            if (screenAvailableWidth > 0.0f) {
                f = 1.0f - (i / (screenAvailableWidth * 0.4f));
            }
        }
        AppbrandSinglePage appbrandSinglePage = this.mPage;
        if (appbrandSinglePage != null && (titleBar = appbrandSinglePage.getTitleBar()) != null) {
            titleBar.setTempTitleAndIconAlpha(f);
        }
    }

    public static boolean com_tt_miniapp_page_AppbrandSinglePageViewWindow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AppbrandSinglePageViewWindow appbrandSinglePageViewWindow, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(appbrandSinglePageViewWindow.com_tt_miniapp_page_AppbrandSinglePageViewWindow__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, appbrandSinglePageViewWindow);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pag.AppbrandSinglePageViewWindow", "com_tt_miniapp_page_AppbrandSinglePageViewWindow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void loadAndSetupRouterParams(final PageRouteParams params, final boolean z) {
        int renderViewId;
        BaseRenderView renderView;
        Intrinsics.checkNotNullParameter(params, "params");
        this.mRouteWithAnimation = z;
        if (C483300Iqb.b.isTTWebView()) {
            this.mPage = ((PreloadManager) getMApp().getService(PreloadManager.class)).takePage(this, params, null);
        }
        BdpAppContextLogger log = getMApp().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#loadAndSetupRouterParams, webId:");
        AppbrandSinglePage appbrandSinglePage = this.mPage;
        if (appbrandSinglePage != null && (renderView = appbrandSinglePage.getRenderView()) != null) {
            renderViewId = renderView.getRenderViewId();
        } else {
            renderViewId = -1;
        }
        sb.append(renderViewId);
        sb.append(" routeId=");
        sb.append(params.routeId);
        log.i("AppbrandSinglePageViewWindow", StringBuilderCache.release(sb));
        loadPageTasks(params, new AppbrandViewWindowBase.PkgLoadCallback() { // from class: com.tt.miniapp.page.AppbrandSinglePageViewWindow.loadAndSetupRouterParams.1
            @Override // com.tt.miniapp.page.AppbrandViewWindowBase.PkgLoadCallback
            public void onLoadPkgCancel() {
                BdpLogger.i("AppbrandSinglePageViewWindow", "loadAndSetupRouterParams, onLoadPkgCancel");
            }

            @Override // com.tt.miniapp.page.AppbrandViewWindowBase.PkgLoadCallback
            public void onLoadPkgSuccess() throws NumberFormatException {
                int renderViewId2;
                String schema;
                AppbrandSinglePageViewWindow appbrandSinglePageViewWindow = AppbrandSinglePageViewWindow.this;
                AppbrandSinglePage appbrandSinglePageTakePage = appbrandSinglePageViewWindow.mPage;
                if (appbrandSinglePageTakePage == null) {
                    appbrandSinglePageTakePage = ((PreloadManager) appbrandSinglePageViewWindow.getMApp().getService(PreloadManager.class)).takePage(AppbrandSinglePageViewWindow.this, params, null);
                    Intrinsics.checkNotNullExpressionValue(appbrandSinglePageTakePage, "mApp.getService(PreloadM…ViewWindow, params, null)");
                }
                AppbrandSinglePageViewWindow.this.mPage = appbrandSinglePageTakePage;
                Object[] objArr = new Object[1];
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadAndSetupRouterParams, onLoadPkgSuccess, webId:");
                BaseRenderView renderView2 = appbrandSinglePageTakePage.getRenderView();
                if (renderView2 != null) {
                    renderViewId2 = renderView2.getRenderViewId();
                } else {
                    renderViewId2 = -1;
                }
                sb2.append(renderViewId2);
                sb2.append(" routeId=");
                sb2.append(params.routeId);
                sb2.append(" + renderType=");
                sb2.append(params.renderType);
                objArr[0] = StringBuilderCache.release(sb2);
                BdpLogger.i("AppbrandSinglePageViewWindow", objArr);
                if (AppbrandSinglePageViewWindow.this.mPageAnimationFinish) {
                    BaseRenderView renderView3 = appbrandSinglePageTakePage.getRenderView();
                    if (renderView3 != null) {
                        renderView3.setRouteWithAnimation(false);
                    }
                } else {
                    BaseRenderView renderView4 = appbrandSinglePageTakePage.getRenderView();
                    if (renderView4 != null) {
                        renderView4.setRouteWithAnimation(z);
                    }
                }
                MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) AppbrandSinglePageViewWindow.this.getAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
                Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "appContext.getService(Mi…java).miniAppLaunchConfig");
                if (!AppbrandSinglePageViewWindow.this.isNeedPageFullScreen() && !params.forceHalfToFullScreen) {
                    if (appbrandSinglePageTakePage.getState() != AppbrandSinglePageViewWindow.this.getMCurrentState()) {
                        appbrandSinglePageTakePage.setState(AppbrandSinglePageViewWindow.this.getMCurrentState());
                    }
                    AppbrandSinglePageViewWindow.this.setMEnableLiftLayout(true);
                    appbrandSinglePageTakePage.setEnableLift(AppbrandSinglePageViewWindow.this.getMEnableLiftLayout());
                }
                if (miniAppLaunchConfig.isLaunchWithFloatStyle() && params.forceHalfToFullScreen) {
                    AppbrandSinglePageViewWindow.this.setMEnableLiftLayout(true);
                    appbrandSinglePageTakePage.setEnableLift(AppbrandSinglePageViewWindow.this.getMEnableLiftLayout());
                }
                if (AppbrandSinglePageViewWindow.this.isNeedPageFullScreen() && miniAppLaunchConfig.isLaunchWithFloatStyle() && params.forceHalfToFullScreen) {
                    BdpMiniAppService bdpMiniAppService = (BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class);
                    FragmentActivity currentActivity = AppbrandSinglePageViewWindow.this.getMApp().getCurrentActivity();
                    if (currentActivity == null) {
                        DebugUtil.logOrThrow("AppbrandSinglePageViewWindow", "activity is null when showLiveWindowView");
                    } else if (bdpMiniAppService != null) {
                        SchemaInfo schemeInfo = AppbrandSinglePageViewWindow.this.getMApp().getAppInfo().getSchemeInfo();
                        if (schemeInfo == null || (schema = schemeInfo.toSchema()) == null) {
                            schema = "";
                        }
                        bdpMiniAppService.showLiveWindowView(currentActivity, schema);
                        bdpMiniAppService.pauseFeedPlayerAndCancelPlayTiming();
                    }
                }
                appbrandSinglePageTakePage.setupLiftConfig(miniAppLaunchConfig);
                appbrandSinglePageTakePage.setStateChangeListener(AppbrandSinglePageViewWindow.this.mStateChangeListener);
                AppbrandSinglePageViewWindow.this.addView(appbrandSinglePageTakePage);
                appbrandSinglePageTakePage.setupRouter(false);
                if (AppbrandSinglePageViewWindow.this.isViewResume()) {
                    appbrandSinglePageTakePage.onViewResume(1);
                }
            }
        });
    }
}
