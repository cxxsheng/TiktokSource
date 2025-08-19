package com.tt.miniapp.page;

import X.C0XNL;
import X.C483960Irf;
import android.app.Application;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.pkg.app.BdpAnnieConfig;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService;
import com.bytedance.bdp.appbase.service.protocol.media.MediaService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.base.ui.viewwindow.ViewWindowRoot;
import com.tt.miniapp.debug.PerformanceService;
import com.tt.miniapp.favorite.FavoriteGuideWidgetService;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.lynx.BulletLocation;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import com.tt.miniapp.lynx.VerticalPosition;
import com.tt.miniapp.monitor.performance.PerfMonitor;
import com.tt.miniapp.pagecontainer.PageContainerService;
import com.tt.miniapp.report.pagetimeline.CollectEndType;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.RouteType;
import com.tt.miniapp.stoploss.StopLossService;
import com.tt.miniapp.titlemenu.item.MenuPage;
import com.tt.miniapp.util.PageUtil;
import com.tt.miniapphost.util.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.jvm.internal.ALambdaS131S0400000_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS7S0600000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class AppbrandViewWindowRoot extends ViewWindowRoot<AppbrandViewWindowBase, AppbrandViewWindowRoot> {
    public static final Companion Companion = new Companion();
    public String currentPagePath;
    public String currentPageUrl;
    public RenderType currentRenderType;
    public String lastPagePath;
    public String lastPageUrl;
    public final Object loadPageLock;
    public final MiniAppContext mAppContext;
    public final AppbrandHomePageViewWindow mHomePage;

    public static final class Companion {
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VerticalPosition.values().length];
            try {
                iArr[VerticalPosition.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pag.AppbrandViewWindowRoot$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[VerticalPosition.TOP_BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.pag.AppbrandViewWindowRoot$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowRoot
    public void clearPageStatus() {
    }

    public boolean com_tt_miniapp_page_AppbrandViewWindowRoot__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowRoot, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowRoot, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_page_AppbrandViewWindowRoot_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final AppbrandHomePageViewWindow getAppbrandHomePage() {
        return this.mHomePage;
    }

    public final String getCurrentPagePath() {
        return this.currentPagePath;
    }

    public final String getCurrentPageUrl() {
        return this.currentPageUrl;
    }

    public final RenderType getCurrentRenderType() {
        return this.currentRenderType;
    }

    public final String getLastPagePath() {
        return this.lastPagePath;
    }

    public final String getLastPageUrl() {
        return this.lastPageUrl;
    }

    public final Object getLoadPageLock() {
        return this.loadPageLock;
    }

    public final BaseRenderView getCurrentPageRenderer() {
        AppbrandSinglePage currentPage;
        AppbrandViewWindowBase topNormalViewWindow = getTopNormalViewWindow();
        if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null) {
            return currentPage.getRenderView();
        }
        return null;
    }

    private final boolean needCheckPagePath() {
        MiniAppMetaInfo miniAppMetaInfo;
        MetaInfo metaInfo = this.mAppContext.getAppInfo().getMetaInfo();
        if ((metaInfo instanceof MiniAppMetaInfo) && (miniAppMetaInfo = (MiniAppMetaInfo) metaInfo) != null) {
            if (miniAppMetaInfo.LJIIJJI()) {
                return true;
            }
            Lazy lazy = BdpAnnieConfig.LIZ;
            String appId = miniAppMetaInfo.appId;
            Intrinsics.checkNotNullParameter(appId, "appId");
            return ((List) BdpAnnieConfig.LIZJ.getValue()).contains(appId);
        }
        return false;
    }

    public final ArrayList<PageRouteParams> getPageRouteParamsList() {
        PageRouteParams mParams;
        ArrayList<PageRouteParams> arrayList = new ArrayList<>();
        synchronized (getMNormalViewWindowList()) {
            Iterator it = CollectionsKt__ReversedViewsKt.asReversedMutable(getMNormalViewWindowList()).iterator();
            while (it.hasNext()) {
                AppbrandSinglePage currentPage = ((AppbrandViewWindowBase) it.next()).getCurrentPage();
                if (currentPage != null && (mParams = currentPage.getMParams()) != null) {
                    arrayList.add(mParams);
                }
            }
        }
        return arrayList;
    }

    public final void setCurrentRenderType(RenderType renderType) {
        this.currentRenderType = renderType;
    }

    public final void setLastPagePath(String str) {
        this.lastPagePath = str;
    }

    public final void setLastPageUrl(String str) {
        this.lastPageUrl = str;
    }

    public final void setCurrentPagePath(String str) {
        String str2 = this.currentPagePath;
        if (str2 != null) {
            this.lastPagePath = str2;
        }
        this.currentPagePath = str;
    }

    public final void setCurrentPageUrl(String str) {
        String str2 = this.currentPageUrl;
        if (str2 != null) {
            this.lastPageUrl = str2;
        }
        this.currentPageUrl = str;
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowRoot
    public void onChildViewSwipedBack(AppbrandViewWindowBase viewWindow) {
        AppbrandViewWindowBase topViewInAllStacks;
        Intrinsics.checkNotNullParameter(viewWindow, "viewWindow");
        super.onChildViewSwipedBack((AppbrandViewWindowRoot) viewWindow);
        if (!(viewWindow instanceof AppbrandMenuPageViewWindow) && (topViewInAllStacks = getTopViewInAllStacks()) != null) {
            topViewInAllStacks.sendOnAppRoute("navigateBack");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppbrandViewWindowRoot(MiniAppContext mAppContext) {
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        Application applicationContext = mAppContext.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "mAppContext.applicationContext");
        super(applicationContext);
        this.mAppContext = mAppContext;
        AppbrandHomePageViewWindow appbrandHomePageViewWindow = new AppbrandHomePageViewWindow(mAppContext);
        this.mHomePage = appbrandHomePageViewWindow;
        this.loadPageLock = new Object();
        showNormalViewWindow(appbrandHomePageViewWindow);
    }

    public final void navigateToMenuItemView(MenuPage menuPage) {
        Intrinsics.checkNotNullParameter(menuPage, "menuPage");
        AppbrandViewWindowBase topViewInAllStacks = getTopViewInAllStacks();
        final AppbrandMenuPageViewWindow appbrandMenuPageViewWindow = new AppbrandMenuPageViewWindow(this.mAppContext, menuPage);
        if (topViewInAllStacks != null) {
            appbrandMenuPageViewWindow.setCurrentState(topViewInAllStacks.getCurrentState());
        }
        showMenuViewWindowWithAnim(appbrandMenuPageViewWindow, UIUtils.getSlideInAnimation(), new Animation.AnimationListener() { // from class: com.tt.miniapp.page.AppbrandViewWindowRoot.navigateToMenuItemView.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                appbrandMenuPageViewWindow.onPageAnimationFinish();
            }
        });
        appbrandMenuPageViewWindow.loadAndSetupMenuItemView();
    }

    public final C483960Irf navigateBack(PageRouteParams params) {
        AppbrandSinglePage currentPage;
        Intrinsics.checkNotNullParameter(params, "params");
        BdpAppContextLogger log = this.mAppContext.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#navigateBack params=");
        sb.append(params);
        log.i("AppbrandViewWindowRoot", StringBuilderCache.release(sb));
        int normalViewWindowCount = getNormalViewWindowCount();
        if (normalViewWindowCount < 1) {
            return new C483960Irf(1002, "normal window count < 1");
        }
        if (normalViewWindowCount == 1) {
            return new C483960Irf(1003, "last page can not navigateBack");
        }
        if (!com.bytedance.bdp.bdpbase.util.UIUtils.isScreenOriatationPortrait(this.mAppContext.getApplicationContext()) && ((MediaService) this.mAppContext.getService(MediaService.class)).isGlobalFullScreen()) {
            this.mAppContext.getLog().i("AppbrandViewWindowRoot", "videoContext is FullScreen");
            return new C483960Irf(1005, "screen is not portrait");
        }
        AppbrandViewWindowBase topNormalViewWindow = getTopNormalViewWindow();
        if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null) {
            if (((PageContainerService) this.mAppContext.getService(PageContainerService.class)).onNavigateBack(currentPage.getWebId())) {
                return new C483960Irf(1012, "fail:navigateBack intercepted");
            }
        }
        int iMin = Math.min(Math.max(params.delta, 1), normalViewWindowCount - 1) - 1;
        for (int i = 0; i < iMin; i++) {
            AppbrandViewWindowBase appbrandViewWindowBase = getMNormalViewWindowList().get(getMNormalViewWindowList().size() - 2);
            Intrinsics.checkNotNullExpressionValue(appbrandViewWindowBase, "mNormalViewWindowList[mN…lViewWindowList.size - 2]");
            closeViewWindow(appbrandViewWindowBase);
        }
        final AppbrandViewWindowBase topNormalViewWindow2 = getTopNormalViewWindow();
        if (topNormalViewWindow2 != null) {
            topNormalViewWindow2.releaseDragStatus();
            closeViewWindowWithAnim(topNormalViewWindow2, UIUtils.getSlideOutAnimation(), new Animation.AnimationListener() { // from class: com.tt.miniapp.page.AppbrandViewWindowRoot.navigateBack.2
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    topNormalViewWindow2.onPageClosingAnimationStart();
                }
            });
            AppbrandViewWindowBase topNormalViewWindow3 = getTopNormalViewWindow();
            if (topNormalViewWindow3 != null) {
                topNormalViewWindow3.sendOnAppRoute("navigateBack");
                return null;
            }
            throw new RuntimeException("TopViewEmpty，Impossible situation_navigateBack2");
        }
        throw new RuntimeException("TopViewEmpty，Impossible situation_navigateBack");
    }

    public final C483960Irf reLaunch(PageRouteParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        BdpAppContextLogger log = this.mAppContext.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#reLaunch params=");
        sb.append(params);
        log.i("AppbrandViewWindowRoot", StringBuilderCache.release(sb));
        int normalViewWindowCount = getNormalViewWindowCount();
        if (normalViewWindowCount < 1) {
            if (this.mAppContext.getAppInfo().isLiveInteractTool()) {
                showNormalViewWindow(this.mHomePage);
            } else {
                return new C483960Irf(1002, "normal window count < 1");
            }
        }
        int i = normalViewWindowCount - 2;
        for (int i2 = 0; i2 < i; i2++) {
            AppbrandViewWindowBase appbrandViewWindowBase = getMNormalViewWindowList().get(getMNormalViewWindowList().size() - 2);
            Intrinsics.checkNotNullExpressionValue(appbrandViewWindowBase, "mNormalViewWindowList[mN…lViewWindowList.size - 2]");
            closeViewWindow(appbrandViewWindowBase);
        }
        AppConfig appConfigCache = ((AbsPkgSource) this.mAppContext.getService(AbsPkgSource.class)).getAppConfigCache();
        Intrinsics.checkNotNull(appConfigCache);
        if (needCheckPagePath() && !PageUtil.isPageValidate(appConfigCache, params.getPath())) {
            return new C483960Irf(1008, "path not found");
        }
        AppbrandViewWindowBase topNormalViewWindow = getTopNormalViewWindow();
        if (topNormalViewWindow != null) {
            if (((MiniAppStatusService) this.mAppContext.getService(MiniAppStatusService.class)).isFloatState()) {
                this.mHomePage.setCurrentState(-4);
            } else {
                this.mHomePage.setCurrentState(topNormalViewWindow.getCurrentState());
            }
        }
        setupHomePage(appConfigCache, params);
        AppbrandViewWindowBase topNormalViewWindow2 = getTopNormalViewWindow();
        if (topNormalViewWindow2 != null) {
            if (topNormalViewWindow2 != this.mHomePage) {
                topNormalViewWindow2.releaseDragStatus();
                closeViewWindow(topNormalViewWindow2);
                return null;
            }
            return null;
        }
        throw new RuntimeException("TopView为空，不可能的情况_reLaunch");
    }

    public final C483960Irf redirectTo(PageRouteParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        BdpAppContextLogger log = this.mAppContext.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#redirectTo params=");
        sb.append(params);
        log.i("AppbrandViewWindowRoot", StringBuilderCache.release(sb));
        if (getNormalViewWindowCount() < 1) {
            return new C483960Irf(1002, "normal window count < 1");
        }
        AppConfig appConfigCache = ((AbsPkgSource) this.mAppContext.getService(AbsPkgSource.class)).getAppConfigCache();
        Intrinsics.checkNotNull(appConfigCache);
        if (PageUtil.isTabPage(params.url, appConfigCache)) {
            return new C483960Irf(1001, "can not redirectTo tab page.");
        }
        AppbrandViewWindowBase topNormalViewWindow = getTopNormalViewWindow();
        if (topNormalViewWindow != null) {
            if (topNormalViewWindow != this.mHomePage) {
                AppbrandSinglePageViewWindow appbrandSinglePageViewWindow = new AppbrandSinglePageViewWindow(this.mAppContext);
                if (!params.forceHalfToFullScreen) {
                    appbrandSinglePageViewWindow.setCurrentState(topNormalViewWindow.getCurrentState());
                }
                showNormalViewWindow(appbrandSinglePageViewWindow);
                topNormalViewWindow.releaseDragStatus();
                closeViewWindow(topNormalViewWindow);
                appbrandSinglePageViewWindow.loadAndSetupRouterParams(params, false);
                return null;
            }
            params.forceHalfToFullScreen = false;
            this.mHomePage.loadAndSetupSingle(params);
            return null;
        }
        throw new RuntimeException("TopView为空，不可能的情况_redirectTo");
    }

    public final C483960Irf switchTab(PageRouteParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        BdpAppContextLogger log = this.mAppContext.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#switchTab params=");
        sb.append(params);
        log.i("AppbrandViewWindowRoot", StringBuilderCache.release(sb));
        int normalViewWindowCount = getNormalViewWindowCount();
        boolean z = true;
        if (normalViewWindowCount < 1) {
            return new C483960Irf(1002, "normal window count < 1");
        }
        AppConfig appConfigCache = ((AbsPkgSource) this.mAppContext.getService(AbsPkgSource.class)).getAppConfigCache();
        Intrinsics.checkNotNull(appConfigCache);
        if (!PageUtil.isTabPage(params.url, appConfigCache)) {
            return new C483960Irf(1004, "can not switchTab non-tab page.");
        }
        int i = normalViewWindowCount - 2;
        for (int i2 = 0; i2 < i; i2++) {
            AppbrandViewWindowBase appbrandViewWindowBase = getMNormalViewWindowList().get(getMNormalViewWindowList().size() - 2);
            Intrinsics.checkNotNullExpressionValue(appbrandViewWindowBase, "mNormalViewWindowList[mN…lViewWindowList.size - 2]");
            closeViewWindow(appbrandViewWindowBase);
        }
        AppbrandViewWindowBase topNormalViewWindow = getTopNormalViewWindow();
        if (topNormalViewWindow != null) {
            AppbrandHomePageViewWindow appbrandHomePageViewWindow = this.mHomePage;
            if (topNormalViewWindow == appbrandHomePageViewWindow) {
                z = false;
            }
            appbrandHomePageViewWindow.setCurrentState(topNormalViewWindow.getCurrentState());
            if (this.mHomePage.isTabMode()) {
                AppbrandSinglePage currentPage = this.mHomePage.getCurrentPage();
                if (z && currentPage != null && Intrinsics.areEqual(currentPage.getPagePath(), params.getPath())) {
                    currentPage.sendOnAppRoute("switchTab");
                    ((PageTimeline) this.mAppContext.getService(PageTimeline.class)).collectEnd(params.routeId, CollectEndType.NoRoute.INSTANCE, "just clear top page.");
                    topNormalViewWindow.releaseDragStatus();
                    closeViewWindow(topNormalViewWindow);
                    return null;
                }
                this.mHomePage.switchTab(params);
            } else {
                this.mHomePage.loadAndSetupTabHost(appConfigCache.getTabBar(), params);
            }
            if (!z) {
                return null;
            }
            topNormalViewWindow.releaseDragStatus();
            closeViewWindow(topNormalViewWindow);
            return null;
        }
        throw new RuntimeException("TopView is null,impossible situation _switchTab");
    }

    public static boolean com_tt_miniapp_page_AppbrandViewWindowRoot_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AppbrandViewWindowRoot appbrandViewWindowRoot, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(appbrandViewWindowRoot.com_tt_miniapp_page_AppbrandViewWindowRoot__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, appbrandViewWindowRoot);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pag.AppbrandViewWindowRoot", "com_tt_miniapp_page_AppbrandViewWindowRoot_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void dispatchKeyDown(int i, KeyEvent keyEvent) {
        AppbrandViewWindowBase topNormalViewWindow = getTopNormalViewWindow();
        BdpAppContextLogger log = this.mAppContext.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#dispatchKeyDown topView=");
        sb.append(topNormalViewWindow);
        log.i("AppbrandViewWindowRoot", StringBuilderCache.release(sb));
        if (topNormalViewWindow != null) {
            topNormalViewWindow.dispatchKeyDown(i, keyEvent);
        }
    }

    public final void setupLaunch(AppConfig appConfig, PageRouteParams params) {
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        Intrinsics.checkNotNullParameter(params, "params");
        BdpAppContextLogger log = this.mAppContext.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#setupLaunch routeId=");
        sb.append(params.routeId);
        sb.append(" entryUrl=");
        sb.append(params.url);
        log.i("AppbrandViewWindowRoot", StringBuilderCache.release(sb));
        ((StopLossService) this.mAppContext.getService(StopLossService.class)).waitIfNeedShowStopLossPage(params.url, true, StopLossService.TriggerType.COLD).map(new ALambdaS331S0300000_11(this, params, appConfig, 166)).start();
    }

    public final C483960Irf navigateTo(PageRouteParams params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        BdpAppContextLogger log = this.mAppContext.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#navigateTo params=");
        sb.append(params);
        log.i("AppbrandViewWindowRoot", StringBuilderCache.release(sb));
        if (getNormalViewWindowCount() >= 10) {
            return new C483960Irf(1000, "10");
        }
        if (!com.bytedance.bdp.bdpbase.util.UIUtils.isScreenOriatationPortrait(this.mAppContext.getApplicationContext()) && ((MediaService) this.mAppContext.getService(MediaService.class)).isGlobalFullScreen()) {
            this.mAppContext.getLog().i("AppbrandViewWindowRoot", "videoContext is FullScreen");
            return new C483960Irf(1005, "screen is not portrait");
        }
        AppConfig appConfigCache = ((AbsPkgSource) this.mAppContext.getService(AbsPkgSource.class)).getAppConfigCache();
        Intrinsics.checkNotNull(appConfigCache);
        if (PageUtil.isTabPage(params.url, appConfigCache)) {
            return new C483960Irf(1001, "can not navigateTo tab page.");
        }
        if (needCheckPagePath() && !PageUtil.isPageValidate(appConfigCache, params.url)) {
            BdpAppContextLogger log2 = this.mAppContext.getLog();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#navigateTo page not found ");
            sb2.append(params.url);
            log2.i("AppbrandViewWindowRoot", StringBuilderCache.release(sb2));
            return new C483960Irf(1008, "path not found.");
        }
        AppbrandViewWindowBase topNormalViewWindow = getTopNormalViewWindow();
        final AppbrandSinglePageViewWindow appbrandSinglePageViewWindow = new AppbrandSinglePageViewWindow(this.mAppContext);
        if (topNormalViewWindow != null) {
            if (!params.forceHalfToFullScreen) {
                appbrandSinglePageViewWindow.setCurrentState(topNormalViewWindow.getCurrentState());
            }
            topNormalViewWindow.resetByScroll();
        }
        final PerformanceService performanceService = (PerformanceService) this.mAppContext.getService(PerformanceService.class);
        if (z) {
            showNormalViewWindow(appbrandSinglePageViewWindow);
            appbrandSinglePageViewWindow.loadAndSetupRouterParams(params, false);
            return null;
        }
        showNormalViewWindowWithAnim(appbrandSinglePageViewWindow, UIUtils.getSlideInAnimation(), new Animation.AnimationListener() { // from class: com.tt.miniapp.page.AppbrandViewWindowRoot.navigateTo.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                appbrandSinglePageViewWindow.onPageAnimationFinish();
                performanceService.stopMonitorFps(-1);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                performanceService.startMonitorFps(-1, PerfMonitor.MonitorScene.NAVIGATE_TO);
            }
        });
        appbrandSinglePageViewWindow.loadAndSetupRouterParams(params, true);
        return null;
    }

    public final void reLaunchByUrl(final String url, final String str) {
        final MiniAppMetaInfo miniAppMetaInfo;
        Intrinsics.checkNotNullParameter(url, "url");
        BdpAppContextLogger log = this.mAppContext.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#reLaunchByUrl routeId=");
        sb.append(str);
        sb.append(" url=");
        sb.append(url);
        log.i("AppbrandViewWindowRoot", StringBuilderCache.release(sb));
        ((FavoriteGuideWidgetService) this.mAppContext.getService(FavoriteGuideWidgetService.class)).dismissAll();
        if (TextUtils.isEmpty(url)) {
            return;
        }
        MetaInfo metaInfo = this.mAppContext.getAppInfo().getMetaInfo();
        if (metaInfo instanceof MiniAppMetaInfo) {
            miniAppMetaInfo = (MiniAppMetaInfo) metaInfo;
        } else {
            miniAppMetaInfo = null;
        }
        if (miniAppMetaInfo == null) {
            BdpLogger.e("AppbrandViewWindowRoot", "meta is null");
        } else {
            ((StopLossService) this.mAppContext.getService(StopLossService.class)).waitIfNeedShowStopLossPage(url, false, StopLossService.TriggerType.ROUTE_OTHER).map(new ALambdaS948S0100000_11(new Runnable() { // from class: com.tt.miniapp.page.AppbrandViewWindowRoot$reLaunchByUrl$runnable$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PageRouteParams pageRouteParamsCreate = PageRouteParams.Companion.create(RouteType.ReLaunch.INSTANCE, url, str, miniAppMetaInfo);
                    if (str == null) {
                        ((PageTimeline) this.mAppContext.getService(PageTimeline.class)).subPageRouteStart(pageRouteParamsCreate);
                    }
                    this.reLaunch(pageRouteParamsCreate);
                }
            }, 595)).start();
        }
    }

    public final void setupHomePage(AppConfig appConfig, PageRouteParams params) {
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        Intrinsics.checkNotNullParameter(params, "params");
        if (BdpTrace.ENABLE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setupHomePage openType:");
            sb.append(params.routeType);
            sb.append(" entryUrl:");
            sb.append(params.url);
            sb.append(" renderType:");
            sb.append(params.renderType);
            BdpTrace.appendTrace(StringBuilderCache.release(sb), null);
        }
        BdpAppContextLogger log = this.mAppContext.getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#setupHomePage routeId=");
        sb2.append(params.routeId);
        sb2.append(" openType=");
        sb2.append(params.routeType);
        sb2.append(" entryUrl=");
        sb2.append(params.url);
        sb2.append(" renderType:");
        sb2.append(params.renderType);
        log.i("AppbrandViewWindowRoot", StringBuilderCache.release(sb2));
        if (PageUtil.isTabPage(params.url, appConfig)) {
            this.mHomePage.loadAndSetupTabHost(appConfig.getTabBar(), params);
        } else {
            this.mHomePage.loadAndSetupSingle(params);
        }
    }

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowRoot, com.tt.frontendapiinterface.IBackPress
    public boolean onBackPressed(int i, ExitReason exitReason, String str) throws Resources.NotFoundException {
        boolean zOnBackPressed;
        Intrinsics.checkNotNullParameter(exitReason, "exitReason");
        BdpAppContextLogger log = this.mAppContext.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onBackPressed exitType=");
        sb.append(i);
        sb.append(" reason=");
        sb.append(exitReason);
        sb.append(" desc=");
        sb.append(str);
        log.i("AppbrandViewWindowRoot", StringBuilderCache.release(sb));
        final AppbrandViewWindowBase topViewInAllStacks = getTopViewInAllStacks();
        if (topViewInAllStacks != null) {
            zOnBackPressed = topViewInAllStacks.onBackPressed();
            if (!zOnBackPressed && getViewWindowCountInAllStacks() > 1) {
                closeViewWindowWithAnim(topViewInAllStacks, UIUtils.getSlideOutAnimation(), new Animation.AnimationListener() { // from class: com.tt.miniapp.page.AppbrandViewWindowRoot.onBackPressed.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                        topViewInAllStacks.onPageClosingAnimationStart();
                    }
                });
                AppbrandViewWindowBase topViewInAllStacks2 = getTopViewInAllStacks();
                if (topViewInAllStacks2 != null) {
                    if (!(topViewInAllStacks instanceof AppbrandMenuPageViewWindow)) {
                        topViewInAllStacks2.sendOnAppRoute("navigateBack");
                    }
                    zOnBackPressed = true;
                } else {
                    throw new RuntimeException("TopViewEmpty，Impossible situation_onBackPressed");
                }
            }
        } else {
            zOnBackPressed = false;
        }
        ((FavoriteGuideWidgetService) this.mAppContext.getService(FavoriteGuideWidgetService.class)).dismissAll();
        return zOnBackPressed;
    }

    public final void addBulletContainers(View view, BulletLocation bulletLocation, IBulletLifecycleListener iBulletLifecycleListener, boolean z) {
        AppbrandSinglePage currentPage;
        if (view != null && bulletLocation != null) {
            AppbrandViewWindowBase topNormalViewWindow = getTopNormalViewWindow();
            Integer numValueOf = null;
            if (topNormalViewWindow != null) {
                currentPage = topNormalViewWindow.getCurrentPage();
            } else {
                currentPage = null;
            }
            if (currentPage == null && z) {
                BdpLogger.i("AppbrandViewWindowRoot", "currentPage == null, delay now");
                ((LaunchTaskOptService) this.mAppContext.getService(LaunchTaskOptService.class)).delayIOTask("AppbrandViewWindowRoot", new ALambdaS131S0400000_11(this, view, bulletLocation, iBulletLifecycleListener, 15));
                return;
            }
            int i = WhenMappings.$EnumSwitchMapping$0[bulletLocation.getVerticalPosition().ordinal()];
            if (i == 1 || i == 2) {
                Integer top = bulletLocation.getTop();
                if (top != null) {
                    numValueOf = Integer.valueOf(top.intValue() + com.bytedance.bdp.bdpbase.util.UIUtils.getStatusBarHeight(getContext()));
                }
                bulletLocation.setTop(numValueOf);
            }
            AppbrandHomePageViewWindow appbrandHomePage = getAppbrandHomePage();
            Ref.FloatRef floatRef = new Ref.FloatRef();
            if (currentPage == null) {
                MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) this.mAppContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
                Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "mAppContext.getService(M…java).miniAppLaunchConfig");
                if (miniAppLaunchConfig.isLaunchWithFloatStyle()) {
                    floatRef.element = RangesKt___RangesKt.coerceAtLeast(com.bytedance.bdp.bdpbase.util.UIUtils.getScreenHeight(getContext()), getMeasuredHeight()) * (1.0f - miniAppLaunchConfig.getContainerViewInitHeightRate());
                    int statusBarHeight = com.bytedance.bdp.bdpbase.util.UIUtils.getStatusBarHeight(getContext());
                    float f = floatRef.element;
                    float f2 = statusBarHeight;
                    if (f > f2) {
                        floatRef.element = f - f2;
                    }
                }
            }
            final ALambdaS7S0600000_11 aLambdaS7S0600000_11 = new ALambdaS7S0600000_11(bulletLocation, currentPage, view, appbrandHomePage, floatRef, this, 3);
            if (currentPage != null) {
                TimonTransmit.android_view_View_post(currentPage, new Runnable() { // from class: com.tt.miniapp.page.AppbrandViewWindowRoot.addBulletContainers.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        aLambdaS7S0600000_11.invoke();
                    }
                });
            } else {
                aLambdaS7S0600000_11.invoke();
            }
        }
    }
}
