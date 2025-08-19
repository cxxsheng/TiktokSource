package com.tt.miniapp.page;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.pkg.config.TabBar;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.guide.RevisitGuideService;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.lineup.LineUpService;
import com.tt.miniapp.lynx.BulletLocation;
import com.tt.miniapp.lynx.VerticalPosition;
import com.tt.miniapp.page.AppbrandTabHost;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.tab.TabBarCache;
import com.tt.miniapp.preload.PreloadManager;
import com.tt.miniapp.report.pagetimeline.CollectEndType;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.view.BaseAnniePageView;
import com.tt.miniapp.view.lift.LiftLayout;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.ALambdaS136S1100000_11;
import kotlin.jvm.internal.ALambdaS21S0010000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class AppbrandHomePageViewWindow extends AppbrandViewWindowBase {
    public static final Companion Companion = new Companion();
    public final MiniAppContext appContext;
    public AppbrandSinglePage currentPage;
    public final Lazy isLineUpTabSwitchOn$delegate;
    public boolean isNeedHideTabBarForLineUp;
    public boolean isTabMode;
    public ConcurrentHashMap<View, BulletLocation> mBulletContainers;
    public final RelativeLayout mContentView;
    public boolean mEnableDragFromContainer;
    public final boolean mEnableSlideByAbTest;
    public AppbrandSinglePage mFirstPage;
    public BaseRenderView mFirstRenderView;
    public final Lazy mFullScreenLaunch$delegate;
    public StateChangeListenerImpl mListener;
    public final FrameLayout mPageContainer;
    public boolean mShouldHandleGestureFromContainer;
    public List<LiftLayout.StateChangeListener> mStateListeners;
    public HashMap<String, AppbrandSinglePage> mTab2PageMap;
    public final Lazy mTabHeightPx$delegate;
    public AppbrandTabHost mTabHost;
    public final TabHostCallbackImpl mTabHostCallback;

    public static final class Companion {
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VerticalPosition.values().length];
            try {
                iArr[VerticalPosition.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pag.AppbrandHomePageViewWindow$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[VerticalPosition.TOP_BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.pag.AppbrandHomePageViewWindow$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static void android_widget_FrameLayout_fork_by_sceneContext_setId(FrameLayout frameLayout, int i) {
        frameLayout.setId(i);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.tt.miniapp.page.AppbrandHomePageViewWindow.<init>()");
    }

    public static void com_tt_miniapp_page_AppbrandTabHost_fork_by_sceneContext_setId(AppbrandTabHost appbrandTabHost, int i) {
        appbrandTabHost.setId(i);
        SceneContextHookUtil.setViewInvokePoint(appbrandTabHost, "com.tt.miniapp.page.AppbrandHomePageViewWindow.setupTabHost()");
    }

    public boolean com_tt_miniapp_page_AppbrandHomePageViewWindow__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase
    public boolean isStackTopPage() {
        return true;
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase, com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_page_AppbrandHomePageViewWindow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final MiniAppContext getAppContext() {
        return this.appContext;
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase
    public AppbrandSinglePage getCurrentPage() {
        return this.currentPage;
    }

    public final ConcurrentHashMap<View, BulletLocation> getMBulletContainers() {
        return this.mBulletContainers;
    }

    public final boolean isTabMode() {
        return this.isTabMode;
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onActivityPause() {
        AppbrandSinglePage appbrandSinglePage = this.currentPage;
        if (appbrandSinglePage != null) {
            appbrandSinglePage.onActivityPause();
        }
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onActivityResume() throws NumberFormatException {
        AppbrandSinglePage appbrandSinglePage = this.currentPage;
        if (appbrandSinglePage != null) {
            appbrandSinglePage.onActivityResume();
        }
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onDestroy() {
        cleanUp(null);
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onViewStop() {
        AppbrandSinglePage appbrandSinglePage = this.currentPage;
        if (appbrandSinglePage != null) {
            appbrandSinglePage.onViewStop();
        }
    }

    private final boolean getMFullScreenLaunch() {
        return ((Boolean) this.mFullScreenLaunch$delegate.getValue()).booleanValue();
    }

    private final boolean isLineUpTabSwitchOn() {
        return ((Boolean) this.isLineUpTabSwitchOn$delegate.getValue()).booleanValue();
    }

    public final int getMTabHeightPx() {
        return ((Number) this.mTabHeightPx$delegate.getValue()).intValue();
    }

    public final boolean isTabBarVisible() {
        AppbrandTabHost appbrandTabHost = this.mTabHost;
        if (appbrandTabHost == null || appbrandTabHost.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onActivityDestroy() {
        forEachPage(AFLambdaS364S0000000_11.get$arr$(86));
    }

    public final void resetDragConfig() {
        this.mEnableDragFromContainer = false;
        this.mShouldHandleGestureFromContainer = true;
        setMHasTriggeredDrag(false);
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout
    public boolean shouldCloseWithoutMoveUp() {
        if (getMCurrentState() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout
    public boolean shouldHandleFirstTrigger() {
        if (getMConfigEnableSwipeBack() && this.mShouldHandleGestureFromContainer) {
            return true;
        }
        return false;
    }

    public final class StateChangeListenerImpl implements LiftLayout.StateChangeListener {
        @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
        public void onClose() {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("AppbrandHomePageViewWindow", "view window close in xScreen Mode");
            }
        }

        @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
        public void onDraggingEnd() {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("AppbrandHomePageViewWindow", "onDraggingEnd");
            }
        }

        @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
        public void onDraggingStart() {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("AppbrandHomePageViewWindow", "onDraggingStart");
            }
        }

        private final void resetTabHost() {
            Float fValueOf;
            AppbrandTabHost appbrandTabHost;
            AppbrandTabHost appbrandTabHost2 = AppbrandHomePageViewWindow.this.mTabHost;
            if (appbrandTabHost2 != null) {
                fValueOf = Float.valueOf(appbrandTabHost2.getTranslationY());
            } else {
                fValueOf = null;
            }
            if (!Intrinsics.areEqual(fValueOf, 0.0f) && (appbrandTabHost = AppbrandHomePageViewWindow.this.mTabHost) != null) {
                appbrandTabHost.setTranslationY(0.0f);
            }
        }

        public StateChangeListenerImpl() {
        }

        @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
        public void onFullScreen(int i) {
            String schema;
            if (DebugUtil.DEBUG) {
                BdpLogger.d("AppbrandHomePageViewWindow", "onFullScreen");
            }
            AppbrandHomePageViewWindow.this.setMCurrentState(0);
            AppbrandHomePageViewWindow.this.updateStateInAllViewWindow();
            AppbrandHomePageViewWindow.this.updateSlideScrollConfig();
            AppbrandHomePageViewWindow appbrandHomePageViewWindow = AppbrandHomePageViewWindow.this;
            appbrandHomePageViewWindow.forEachPage(new ALambdaS895S0100000_11(appbrandHomePageViewWindow, 120));
            resetTabHost();
            MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) AppbrandHomePageViewWindow.this.getAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
            Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "appContext.getService(Mi…java).miniAppLaunchConfig");
            if (AppbrandHomePageViewWindow.this.getMEnableLiftLayout() && miniAppLaunchConfig.isLaunchWithFloatStyle()) {
                BdpMiniAppService bdpMiniAppService = (BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class);
                FragmentActivity currentActivity = AppbrandHomePageViewWindow.this.getMApp().getCurrentActivity();
                if (currentActivity == null) {
                    DebugUtil.logOrThrow("AppbrandHomePageViewWindow", "activity is null when showLiveWindowView");
                    return;
                }
                if (bdpMiniAppService == null) {
                    return;
                }
                SchemaInfo schemeInfo = AppbrandHomePageViewWindow.this.getMApp().getAppInfo().getSchemeInfo();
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
            if (DebugUtil.DEBUG) {
                BdpLogger.d("AppbrandHomePageViewWindow", "onHalfScreen");
            }
            AppbrandHomePageViewWindow.this.setMCurrentState(-4);
            AppbrandHomePageViewWindow.this.updateStateInAllViewWindow();
            AppbrandHomePageViewWindow.this.updateSlideScrollConfig();
            AppbrandHomePageViewWindow appbrandHomePageViewWindow = AppbrandHomePageViewWindow.this;
            appbrandHomePageViewWindow.forEachPage(new ALambdaS895S0100000_11(appbrandHomePageViewWindow, BuildConfig.VERSION_CODE));
            resetTabHost();
            MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) AppbrandHomePageViewWindow.this.getAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
            Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "appContext.getService(Mi…java).miniAppLaunchConfig");
            if (AppbrandHomePageViewWindow.this.getMEnableLiftLayout() && miniAppLaunchConfig.isLaunchWithFloatStyle()) {
                BdpMiniAppService bdpMiniAppService = (BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class);
                FragmentActivity currentActivity = AppbrandHomePageViewWindow.this.getMApp().getCurrentActivity();
                if (currentActivity == null) {
                    DebugUtil.logOrThrow("AppbrandHomePageViewWindow", "activity is null when dismissLiveWindowView");
                    return;
                }
                if (bdpMiniAppService == null) {
                    return;
                }
                SchemaInfo schemeInfo = AppbrandHomePageViewWindow.this.getMApp().getAppInfo().getSchemeInfo();
                if (schemeInfo == null || (schema = schemeInfo.toSchema()) == null) {
                    schema = "";
                }
                bdpMiniAppService.dismissLiveWindowView(currentActivity, schema, false);
            }
        }

        @Override // com.tt.miniapp.view.lift.LiftLayout.StateChangeListener
        public void onHalDragging(int i, int i2) {
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onHalDragging, offset:");
                sb.append(i);
                sb.append(", targetOffset:");
                sb.append(i2);
                BdpLogger.d("AppbrandHomePageViewWindow", StringBuilderCache.release(sb));
            }
            if (i <= 0) {
                resetTabHost();
                return;
            }
            AppbrandTabHost appbrandTabHost = AppbrandHomePageViewWindow.this.mTabHost;
            if (appbrandTabHost != null) {
                appbrandTabHost.setTranslationY(i);
            }
        }
    }

    private final void cancelNeedHideTabBarForLineUp() {
        if (!isLineUpTabSwitchOn()) {
            return;
        }
        BdpLogger.w("AppbrandHomePageViewWindow", "cancelPendingHideTabBarForLineUp");
        this.isNeedHideTabBarForLineUp = false;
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
        if (!this.mEnableSlideByAbTest || !this.mEnableDragFromContainer) {
            return false;
        }
        int mCurrentState = getMCurrentState();
        if (mCurrentState != -6 && mCurrentState != -4 && mCurrentState != 0) {
            return false;
        }
        return super.isDragEnabled();
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout
    public boolean isInterceptClose() {
        if (((RevisitGuideService) getMApp().getService(RevisitGuideService.class)).beforeCloseCheck(new Runnable() { // from class: com.tt.miniapp.page.AppbrandHomePageViewWindow.isInterceptClose.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AppbrandHomePageViewWindow.this.scrollToEnd();
            }
        })) {
            return true;
        }
        return super.isInterceptClose();
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase, com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public boolean onBackPressed() {
        if (super.onBackPressed()) {
            return true;
        }
        AppbrandSinglePage appbrandSinglePage = this.currentPage;
        if (appbrandSinglePage != null) {
            return appbrandSinglePage.onBackPressed();
        }
        return false;
    }

    public final void setNeedHideTabBarForLineUp() {
        if (!isLineUpTabSwitchOn()) {
            return;
        }
        BdpLogger.w("AppbrandHomePageViewWindow", "setPendingHideTabBarForLineUp");
        this.isNeedHideTabBarForLineUp = true;
    }

    public final void updateStateInAllViewWindow() {
        final List<AppbrandViewWindowBase> allStacksViewList = ((MiniAppViewService) this.appContext.getService(MiniAppViewService.class)).getViewWindowRoot().getAllStacksViewList();
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.tt.miniapp.page.AppbrandHomePageViewWindow.updateStateInAllViewWindow.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<AppbrandViewWindowBase> list = allStacksViewList;
                AppbrandHomePageViewWindow appbrandHomePageViewWindow = this;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((AppbrandViewWindowBase) it.next()).setCurrentState(appbrandHomePageViewWindow.getMCurrentState());
                }
            }
        });
    }

    public final void checkHideTabForLineUp() throws Resources.NotFoundException {
        if (isLineUpTabSwitchOn() && ((LineUpService) this.appContext.getService(LineUpService.class)).isLaunchLiningUp() && this.isNeedHideTabBarForLineUp) {
            BdpLogger.w("AppbrandHomePageViewWindow", "HidePendingTabBarForLineUp");
            setTabBarVisibility(false, false);
        }
    }

    public final void updateSlideScrollConfig() {
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update scroll direction, state:");
            sb.append(getMCurrentState());
            BdpLogger.d("AppbrandHomePageViewWindow", StringBuilderCache.release(sb));
        }
        if (getMCurrentState() != 0) {
            setScrollDirection(true);
            setScrollRuleWhenSlide(1);
            updateDragCloseMinDest(0.25d);
        } else {
            setScrollDirection(true);
            setScrollRuleWhenSlide(0);
        }
    }

    public final class TabHostCallbackImpl implements AppbrandTabHost.TabHostCallback {
        public TabHostCallbackImpl() {
        }

        @Override // com.tt.miniapp.page.AppbrandTabHost.TabHostCallback
        public void onTabChanged(PageRouteParams params) throws JSONException, NumberFormatException {
            int mCurrentState;
            int mTabHeightPx;
            int mCurrentState2;
            Intrinsics.checkNotNullParameter(params, "params");
            AppbrandHomePageViewWindow.this.getMApp().getLog().i("AppbrandHomePageViewWindow", "#onTabChanged");
            AppbrandHomePageViewWindow appbrandHomePageViewWindow = AppbrandHomePageViewWindow.this;
            AppbrandSinglePage appbrandSinglePage = appbrandHomePageViewWindow.currentPage;
            HashMap<String, AppbrandSinglePage> map = appbrandHomePageViewWindow.mTab2PageMap;
            Intrinsics.checkNotNull(map);
            AppbrandSinglePage appbrandSinglePageTakePage = map.get(params.getPath());
            if (appbrandSinglePageTakePage == null) {
                appbrandSinglePageTakePage = AppbrandHomePageViewWindow.this.mFirstPage;
                if (appbrandSinglePageTakePage == null || !Intrinsics.areEqual(appbrandSinglePageTakePage.getPageUrl(), params.url)) {
                    PreloadManager preloadManager = (PreloadManager) AppbrandHomePageViewWindow.this.getMApp().getService(PreloadManager.class);
                    AppbrandHomePageViewWindow appbrandHomePageViewWindow2 = AppbrandHomePageViewWindow.this;
                    appbrandSinglePageTakePage = preloadManager.takePage(appbrandHomePageViewWindow2, params, appbrandHomePageViewWindow2.mFirstRenderView);
                    appbrandSinglePageTakePage.setupRouter(false);
                }
                AppbrandHomePageViewWindow appbrandHomePageViewWindow3 = AppbrandHomePageViewWindow.this;
                appbrandHomePageViewWindow3.mFirstPage = null;
                appbrandHomePageViewWindow3.mFirstRenderView = null;
                HashMap<String, AppbrandSinglePage> map2 = appbrandHomePageViewWindow3.mTab2PageMap;
                Intrinsics.checkNotNull(map2);
                map2.put(params.getPath(), appbrandSinglePageTakePage);
                MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) AppbrandHomePageViewWindow.this.getAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
                Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "appContext.getService(Mi…java).miniAppLaunchConfig");
                appbrandSinglePageTakePage.setupLiftConfig(miniAppLaunchConfig);
                appbrandSinglePageTakePage.setEnableLift(AppbrandHomePageViewWindow.this.getMEnableLiftLayout());
                AppbrandTabHost appbrandTabHost = AppbrandHomePageViewWindow.this.mTabHost;
                if (appbrandTabHost != null && appbrandTabHost.isTabCustom()) {
                    mTabHeightPx = 0;
                } else {
                    mTabHeightPx = AppbrandHomePageViewWindow.this.getMTabHeightPx();
                }
                appbrandSinglePageTakePage.setMarginTabHeight(mTabHeightPx);
                if (appbrandSinglePage != null) {
                    mCurrentState2 = appbrandSinglePage.getState();
                } else {
                    mCurrentState2 = AppbrandHomePageViewWindow.this.getMCurrentState();
                }
                if (appbrandSinglePageTakePage.getState() != mCurrentState2) {
                    appbrandSinglePageTakePage.setState(mCurrentState2);
                }
                AppbrandHomePageViewWindow.this.mPageContainer.addView(appbrandSinglePageTakePage);
            } else {
                ((PageTimeline) AppbrandHomePageViewWindow.this.getAppContext().getService(PageTimeline.class)).collectEnd(params.routeId, CollectEndType.NoRoute.INSTANCE, "tab has created.");
                appbrandSinglePageTakePage.sendOnAppRoute(params.routeType.name);
            }
            AppbrandHomePageViewWindow.this.currentPage = appbrandSinglePageTakePage;
            if (appbrandSinglePage != null) {
                appbrandSinglePage.setVisibility(4);
                appbrandSinglePage.setStateChangeListener(null);
            }
            appbrandSinglePageTakePage.setVisibility(0);
            if (appbrandSinglePage != null) {
                mCurrentState = appbrandSinglePage.getState();
            } else {
                mCurrentState = AppbrandHomePageViewWindow.this.getMCurrentState();
            }
            if (appbrandSinglePageTakePage.getState() != mCurrentState) {
                appbrandSinglePageTakePage.setState(mCurrentState);
            }
            appbrandSinglePageTakePage.setStateChangeListener(AppbrandHomePageViewWindow.this.mListener);
            if (AppbrandHomePageViewWindow.this.isResumed()) {
                if (appbrandSinglePage != null) {
                    appbrandSinglePage.onViewPause(1);
                }
                appbrandSinglePageTakePage.onViewResume(1);
            }
        }
    }

    public final void setMBulletContainers(ConcurrentHashMap<View, BulletLocation> concurrentHashMap) {
        Intrinsics.checkNotNullParameter(concurrentHashMap, "<set-?>");
        this.mBulletContainers = concurrentHashMap;
    }

    public final void addStateChangeListener(LiftLayout.StateChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mStateListeners.add(listener);
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onThemeChanged(String themeId) {
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        super.onThemeChanged(themeId);
        AppbrandSinglePage appbrandSinglePage = this.currentPage;
        if (appbrandSinglePage != null) {
            appbrandSinglePage.onThemeChanged(themeId);
        }
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase, com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onViewPause(int i) throws JSONException {
        super.onViewPause(i);
        AppbrandSinglePage appbrandSinglePage = this.currentPage;
        if (appbrandSinglePage != null) {
            appbrandSinglePage.onViewPause(i);
        }
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase, com.tt.miniapp.base.ui.viewwindow.ViewWindow, com.tt.miniapp.base.ui.viewwindow.IViewWindow
    public void onViewResume(int i) throws NumberFormatException {
        super.onViewResume(i);
        AppbrandSinglePage appbrandSinglePage = this.currentPage;
        if (appbrandSinglePage != null) {
            appbrandSinglePage.onViewResume(i);
        }
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase
    public void sendOnAppRoute(String openType) {
        Intrinsics.checkNotNullParameter(openType, "openType");
        AppbrandSinglePage appbrandSinglePage = this.currentPage;
        if (appbrandSinglePage != null) {
            appbrandSinglePage.sendOnAppRoute(openType);
        }
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase
    public void setEnableLift(boolean z) {
        super.setEnableLift(z);
        forEachPage(new ALambdaS21S0010000_11(z, 1));
    }

    public final void switchTab(PageRouteParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        AppbrandTabHost appbrandTabHost = this.mTabHost;
        if (appbrandTabHost != null) {
            appbrandTabHost.switchTab(params);
        }
    }

    private final void adjustTabHostPosition(boolean z) {
        ViewGroup.LayoutParams layoutParams = this.mPageContainer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        AppbrandTabHost appbrandTabHost = this.mTabHost;
        Intrinsics.checkNotNull(appbrandTabHost);
        ViewGroup.LayoutParams layoutParams3 = appbrandTabHost.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
        layoutParams4.removeRule(10);
        layoutParams4.removeRule(12);
        layoutParams4.addRule(12);
        layoutParams2.removeRule(2);
        layoutParams2.removeRule(3);
        if (!z) {
            forEachPage(new ALambdaS895S0100000_11(this, 122));
        }
    }

    private final void cleanUp(String str) {
        getMApp().getLog().i("AppbrandHomePageViewWindow", "#cleanUp");
        forEachPage(new ALambdaS136S1100000_11(this, str, 4));
        HashMap<String, AppbrandSinglePage> map = this.mTab2PageMap;
        if (map != null) {
            map.clear();
        }
        this.mTab2PageMap = null;
        this.currentPage = null;
        AppbrandTabHost appbrandTabHost = this.mTabHost;
        if (appbrandTabHost != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.mContentView, appbrandTabHost);
            this.mTabHost = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void forEachPage(Function1<? super AppbrandSinglePage, Unit> function1) {
        Collection<AppbrandSinglePage> collectionValues;
        if (this.isTabMode) {
            HashMap<String, AppbrandSinglePage> map = this.mTab2PageMap;
            if (map != null && (collectionValues = map.values()) != null) {
                for (Object it : collectionValues) {
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    function1.invoke(it);
                }
                return;
            }
            return;
        }
        AppbrandSinglePage appbrandSinglePage = this.currentPage;
        if (appbrandSinglePage != null) {
            function1.invoke(appbrandSinglePage);
        }
    }

    public final void setEnableDragFromContainer(boolean z) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setEnableDragFromContainer enable=");
            sb.append(z);
            BdpLogger.d("AppbrandHomePageViewWindow", StringBuilderCache.release(sb));
        }
        this.mEnableDragFromContainer = z;
        if (z) {
            updateSlideScrollConfig();
        }
    }

    public final void setHandleGestureFromContainer(boolean z) {
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setHandleGestureFromContainer enable=");
            sb.append(z);
            sb.append(", this=");
            sb.append(this);
            BdpLogger.d("AppbrandHomePageViewWindow", StringBuilderCache.release(sb));
        }
        this.mShouldHandleGestureFromContainer = z;
        if (z) {
            updateSlideScrollConfig();
        }
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase
    public void setLiftConfig(MiniAppLaunchConfig config) {
        Float fValueOf;
        AppbrandTabHost appbrandTabHost;
        Intrinsics.checkNotNullParameter(config, "config");
        forEachPage(new ALambdaS895S0100000_11(config, 123));
        AppbrandTabHost appbrandTabHost2 = this.mTabHost;
        if (appbrandTabHost2 != null) {
            fValueOf = Float.valueOf(appbrandTabHost2.getTranslationY());
        } else {
            fValueOf = null;
        }
        if (!Intrinsics.areEqual(fValueOf, 0.0f) && (appbrandTabHost = this.mTabHost) != null) {
            appbrandTabHost.setTranslationY(0.0f);
        }
    }

    public final void loadAndSetupSingle(final PageRouteParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        getMApp().getLog().i("AppbrandHomePageViewWindow", "#loadAndSetupSingle");
        cleanUp(params.routeType.name);
        this.isTabMode = false;
        if (TextUtils.equals(params.routeType.name, "appLaunch")) {
            ((PageTimeline) getMApp().getService(PageTimeline.class)).setSetUpFirstSingleTime(Long.valueOf(System.currentTimeMillis()));
            setupSingle(params);
        } else {
            loadPageTasks(params, new AppbrandViewWindowBase.PkgLoadCallback() { // from class: com.tt.miniapp.page.AppbrandHomePageViewWindow.loadAndSetupSingle.1
                @Override // com.tt.miniapp.page.AppbrandViewWindowBase.PkgLoadCallback
                public void onLoadPkgCancel() {
                }

                @Override // com.tt.miniapp.page.AppbrandViewWindowBase.PkgLoadCallback
                public void onLoadPkgSuccess() throws NumberFormatException {
                    AppbrandHomePageViewWindow.this.setupSingle(params);
                }
            });
        }
    }

    @Override // com.tt.miniapp.page.AppbrandViewWindowBase
    public void setCurrentState(int i) {
        AppbrandViewWindowBase topNormalViewWindow;
        AppbrandSinglePage currentPage;
        super.setCurrentState(i);
        AppbrandSinglePage appbrandSinglePage = this.currentPage;
        if (appbrandSinglePage != null) {
            appbrandSinglePage.setState(i);
        }
        if (i == -4 && (topNormalViewWindow = ((MiniAppViewService) this.appContext.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow()) != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null) {
            moveCustomViews(currentPage.getMContentView().getGlobalVisibleRectTopOffset(), currentPage.getMContentView().getSpecialOffset(currentPage.getMContentView().getHalfScreenOffset()));
        }
    }

    public final void setupTabHost(TabBar tabBar) throws Resources.NotFoundException {
        getMApp().getLog().i("AppbrandHomePageViewWindow", "#setupTabHost");
        this.mTab2PageMap = new HashMap<>();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        AppbrandTabHost tabHost = TabBarCache.getTabHost(context);
        this.mTabHost = tabHost;
        Intrinsics.checkNotNull(tabHost);
        tabHost.bindAppContext(this.appContext);
        if (tabBar.LIZ()) {
            setTabBarVisibility(false, false);
        }
        this.mContentView.addView(this.mTabHost);
        AppbrandTabHost appbrandTabHost = this.mTabHost;
        Intrinsics.checkNotNull(appbrandTabHost);
        appbrandTabHost.setupTabs(tabBar, this.mTabHostCallback);
        AppbrandTabHost appbrandTabHost2 = this.mTabHost;
        Intrinsics.checkNotNull(appbrandTabHost2);
        com_tt_miniapp_page_AppbrandTabHost_fork_by_sceneContext_setId(appbrandTabHost2, R.id.ax2);
        adjustTabHostPosition(tabBar.LIZ());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppbrandHomePageViewWindow(MiniAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        this.mContentView = relativeLayout;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.mPageContainer = frameLayout;
        this.mTabHostCallback = new TabHostCallbackImpl();
        this.mListener = new StateChangeListenerImpl();
        this.mEnableSlideByAbTest = HomePageSlideABHelper.INSTANCE.getEnableHomePageSlide();
        this.mShouldHandleGestureFromContainer = true;
        this.isLineUpTabSwitchOn$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(569));
        this.mBulletContainers = new ConcurrentHashMap<>();
        this.mFullScreenLaunch$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 586));
        this.mTabHeightPx$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 587));
        addView(relativeLayout, new FrameLayout.LayoutParams(-1, -1));
        relativeLayout.addView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        android_widget_FrameLayout_fork_by_sceneContext_setId(frameLayout, View.generateViewId());
        updateSlideScrollConfig();
        this.mStateListeners = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void prepareLaunch(com.tt.miniapp.base.route.PageRouteParams r6) {
        /*
            r5 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.tt.miniapp.base.MiniAppContext r0 = r5.getMApp()
            com.bytedance.bdp.appbase.base.log.BdpAppContextLogger r2 = r0.getLog()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "#prepareLaunch pageUrl="
            r1.append(r0)
            java.lang.String r0 = r6.url
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r3 = "AppbrandHomePageViewWindow"
            r2.i(r3, r0)
            com.tt.miniapp.base.MiniAppContext r1 = r5.getMApp()
            java.lang.Class<com.tt.miniapp.preload.PreloadManager> r0 = com.tt.miniapp.preload.PreloadManager.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.tt.miniapp.preload.PreloadManager r0 = (com.tt.miniapp.preload.PreloadManager) r0
            com.tt.miniapp.page.AppbrandSinglePage r0 = r0.takePageOrNull(r5, r6)
            r5.mFirstPage = r0
            r4 = 1
            if (r0 == 0) goto L3c
            r0.setupRouter(r4)
        L3c:
            com.tt.miniapp.page.AppbrandSinglePage r0 = r5.mFirstPage
            if (r0 != 0) goto L57
            com.tt.miniapp.base.MiniAppContext r1 = r5.getMApp()
            java.lang.Class<com.tt.miniapp.preload.PreloadManager> r0 = com.tt.miniapp.preload.PreloadManager.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.tt.miniapp.preload.PreloadManager r0 = (com.tt.miniapp.preload.PreloadManager) r0
            com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView r0 = r0.takeRenderViewOrNull(r5, r6)
            r5.mFirstRenderView = r0
            if (r0 == 0) goto L57
            r0.setupRouter()
        L57:
            com.tt.miniapp.page.AppbrandSinglePage r0 = r5.mFirstPage
            r1 = 0
            if (r0 == 0) goto L60
            com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView r1 = r0.getRenderView()
        L60:
            boolean r0 = r1 instanceof com.tt.miniapp.view.webcore.NativeNestWebView
            if (r0 == 0) goto L96
            com.tt.miniapp.view.webcore.NativeNestWebView r1 = (com.tt.miniapp.view.webcore.NativeNestWebView) r1
            if (r1 == 0) goto L96
            com.tt.miniapp.view.webcore.NestWebView r2 = r1.getWebView()
            if (r2 == 0) goto L96
            boolean r0 = r2.isTemplateHtmlLoaded()
            if (r0 != r4) goto L82
            com.tt.miniapp.base.MiniAppContext r1 = r5.appContext
            java.lang.Class<com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager> r0 = com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager r0 = (com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager) r0
            r0.isPreloadHtml = r4
            if (r2 == 0) goto L96
        L82:
            boolean r0 = r2.isPreloadFrame()
            if (r0 != r4) goto L96
            com.tt.miniapp.base.MiniAppContext r1 = r5.getMApp()
            java.lang.Class<com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager> r0 = com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager r0 = (com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager) r0
            r0.usePreloadFrame = r4
        L96:
            com.tt.miniapp.base.MiniAppContext r0 = r5.getMApp()
            com.bytedance.bdp.appbase.base.log.BdpAppContextLogger r1 = r0.getLog()
            java.lang.String r0 = "#prepareLaunch (finish)"
            r1.i(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.page.AppbrandHomePageViewWindow.prepareLaunch(com.tt.miniapp.base.route.PageRouteParams):void");
    }

    public final void setupSingle(PageRouteParams pageRouteParams) throws NumberFormatException {
        AppbrandSinglePage appbrandSinglePage;
        BaseAnniePageView baseAnniePageView;
        getMApp().getLog().i("AppbrandHomePageViewWindow", "#setupSingle");
        if (BdpTrace.ENABLE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setupSingle renderType:");
            sb.append(pageRouteParams.renderType);
            BdpTrace.appendTrace(StringBuilderCache.release(sb), null);
        }
        PreloadManager preloadManager = (PreloadManager) getMApp().getService(PreloadManager.class);
        AppbrandSinglePage appbrandSinglePageTakePage = this.mFirstPage;
        if (appbrandSinglePageTakePage == null || !Intrinsics.areEqual(appbrandSinglePageTakePage.getPageUrl(), pageRouteParams.url)) {
            appbrandSinglePageTakePage = null;
        }
        if (appbrandSinglePageTakePage == null) {
            appbrandSinglePageTakePage = preloadManager.takePage(this, pageRouteParams, this.mFirstRenderView);
            appbrandSinglePageTakePage.setupRouter(false);
        }
        this.mFirstPage = null;
        this.mFirstRenderView = null;
        BaseRenderView renderView = appbrandSinglePageTakePage.getRenderView();
        if ((renderView instanceof BaseAnniePageView) && (baseAnniePageView = (BaseAnniePageView) renderView) != null) {
            baseAnniePageView.tryToLoad();
        }
        MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) this.appContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
        Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "appContext.getService(Mi…java).miniAppLaunchConfig");
        appbrandSinglePageTakePage.setupLiftConfig(miniAppLaunchConfig);
        appbrandSinglePageTakePage.setEnableLift(getMEnableLiftLayout());
        int mCurrentState = getMCurrentState();
        if (appbrandSinglePageTakePage.getState() != mCurrentState) {
            appbrandSinglePageTakePage.setState(mCurrentState);
        }
        appbrandSinglePageTakePage.setMarginTabHeight(0);
        appbrandSinglePageTakePage.setStateChangeListener(this.mListener);
        this.mPageContainer.addView(appbrandSinglePageTakePage);
        this.currentPage = appbrandSinglePageTakePage;
        if (isResumed() && (appbrandSinglePage = this.currentPage) != null) {
            appbrandSinglePage.onViewResume(1);
        }
    }

    public final String setTabBarRedDotVisibility(int i, boolean z) {
        String tabBarRedDotVisibility;
        AppbrandTabHost appbrandTabHost = this.mTabHost;
        if (appbrandTabHost == null || (tabBarRedDotVisibility = appbrandTabHost.setTabBarRedDotVisibility(i, z)) == null) {
            return "tabbar item not found";
        }
        return tabBarRedDotVisibility;
    }

    public static boolean com_tt_miniapp_page_AppbrandHomePageViewWindow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AppbrandHomePageViewWindow appbrandHomePageViewWindow, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(appbrandHomePageViewWindow.com_tt_miniapp_page_AppbrandHomePageViewWindow__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, appbrandHomePageViewWindow);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pag.AppbrandHomePageViewWindow", "com_tt_miniapp_page_AppbrandHomePageViewWindow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void loadAndSetupTabHost(final TabBar tabBarConfig, final PageRouteParams params) {
        Intrinsics.checkNotNullParameter(tabBarConfig, "tabBarConfig");
        Intrinsics.checkNotNullParameter(params, "params");
        getMApp().getLog().i("AppbrandHomePageViewWindow", "#loadAndSetupTabHost");
        cleanUp(params.routeType.name);
        this.isTabMode = true;
        if (TextUtils.equals(params.routeType.name, "appLaunch")) {
            setupTabHost(tabBarConfig);
            switchTab(params);
            checkHideTabForLineUp();
            return;
        }
        loadPageTasks(params, new AppbrandViewWindowBase.PkgLoadCallback() { // from class: com.tt.miniapp.page.AppbrandHomePageViewWindow.loadAndSetupTabHost.1
            @Override // com.tt.miniapp.page.AppbrandViewWindowBase.PkgLoadCallback
            public void onLoadPkgCancel() {
            }

            @Override // com.tt.miniapp.page.AppbrandViewWindowBase.PkgLoadCallback
            public void onLoadPkgSuccess() throws Resources.NotFoundException {
                AppbrandHomePageViewWindow.this.setupTabHost(tabBarConfig);
                AppbrandHomePageViewWindow.this.switchTab(params);
                AppbrandHomePageViewWindow.this.checkHideTabForLineUp();
            }
        });
    }

    public final void moveCustomViews(float f, float f2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iIntValue;
        Iterator<T> it = this.mStateListeners.iterator();
        while (it.hasNext()) {
            ((LiftLayout.StateChangeListener) it.next()).onHalDragging((int) f, (int) f2);
        }
        if (this.mBulletContainers.size() > 0) {
            for (View view : this.mBulletContainers.keySet()) {
                BulletLocation bulletLocation = this.mBulletContainers.get(view);
                if (bulletLocation != null) {
                    int i = WhenMappings.$EnumSwitchMapping$0[bulletLocation.getVerticalPosition().ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                Integer top = bulletLocation.getTop();
                                if (top != null) {
                                    iIntValue = top.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                marginLayoutParams.topMargin = (int) (iIntValue + f2);
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                        }
                    } else {
                        view.setTranslationY(f2);
                    }
                }
            }
        }
    }

    public final String setTabBarVisibility(boolean z, boolean z2) throws Resources.NotFoundException {
        if (z) {
            cancelNeedHideTabBarForLineUp();
        }
        final AppbrandTabHost appbrandTabHost = this.mTabHost;
        if (appbrandTabHost == null) {
            return "tabbar item not found";
        }
        appbrandTabHost.clearAnimation();
        if (!z2) {
            if (z) {
                appbrandTabHost.setVisibility(0);
                AppbrandSinglePage appbrandSinglePage = this.currentPage;
                if (appbrandSinglePage != null) {
                    appbrandSinglePage.setMarginTabHeight(getMTabHeightPx());
                    return "";
                }
                return "";
            }
            AppbrandSinglePage appbrandSinglePage2 = this.currentPage;
            if (appbrandSinglePage2 != null) {
                appbrandSinglePage2.setMarginTabHeight(0);
            }
            appbrandTabHost.setVisibility(8);
            return "";
        }
        if (z) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.microapp_i_bottom_slide_in);
            animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.tt.miniapp.page.AppbrandHomePageViewWindow.setTabBarVisibility.1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    AppbrandHomePageViewWindow appbrandHomePageViewWindow = AppbrandHomePageViewWindow.this;
                    appbrandHomePageViewWindow.forEachPage(new ALambdaS895S0100000_11(appbrandHomePageViewWindow, 124));
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    AppbrandHomePageViewWindow appbrandHomePageViewWindow = AppbrandHomePageViewWindow.this;
                    final AppbrandTabHost appbrandTabHost2 = appbrandTabHost;
                    TimonTransmit.android_view_View_post(appbrandHomePageViewWindow, new Runnable() { // from class: com.tt.miniapp.page.AppbrandHomePageViewWindow$setTabBarVisibility$1$onAnimationStart$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            appbrandTabHost2.setVisibility(0);
                        }
                    });
                }
            });
            appbrandTabHost.startAnimation(animationLoadAnimation);
            return "";
        }
        if (appbrandTabHost.getVisibility() == 8) {
            return "";
        }
        forEachPage(AFLambdaS364S0000000_11.get$arr$(87));
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getContext(), R.anim.microapp_i_bottom_slide_out);
        animationLoadAnimation2.setAnimationListener(new Animation.AnimationListener() { // from class: com.tt.miniapp.page.AppbrandHomePageViewWindow.setTabBarVisibility.3
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                AppbrandHomePageViewWindow appbrandHomePageViewWindow = AppbrandHomePageViewWindow.this;
                final AppbrandTabHost appbrandTabHost2 = appbrandTabHost;
                TimonTransmit.android_view_View_post(appbrandHomePageViewWindow, new Runnable() { // from class: com.tt.miniapp.page.AppbrandHomePageViewWindow$setTabBarVisibility$3$onAnimationEnd$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        appbrandTabHost2.setVisibility(8);
                    }
                });
            }
        });
        appbrandTabHost.startAnimation(animationLoadAnimation2);
        return "";
    }

    public final String setTabBadge(boolean z, int i, String text) {
        String tabBarBadge;
        Intrinsics.checkNotNullParameter(text, "text");
        AppbrandTabHost appbrandTabHost = this.mTabHost;
        if (appbrandTabHost == null || (tabBarBadge = appbrandTabHost.setTabBarBadge(z, i, text)) == null) {
            return "tabbar item not found";
        }
        return tabBarBadge;
    }

    public final String setTabBarStyle(String str, String str2, String str3, String str4) {
        String tabBarStyle;
        AppbrandTabHost appbrandTabHost = this.mTabHost;
        if (appbrandTabHost == null || (tabBarStyle = appbrandTabHost.setTabBarStyle(str, str2, str3, str4)) == null) {
            return "tabbar item not found";
        }
        return tabBarStyle;
    }

    public final String setTabItem(int i, String str, String str2, String str3) {
        String tabBarItem;
        AppbrandTabHost appbrandTabHost = this.mTabHost;
        if (appbrandTabHost == null || (tabBarItem = appbrandTabHost.setTabBarItem(i, str, str2, str3)) == null) {
            return "tabbar item not found";
        }
        return tabBarItem;
    }
}
