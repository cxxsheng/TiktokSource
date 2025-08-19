package com.tt.miniapp.page;

import X.C0IXY;
import X.C0J12;
import X.C0J7P;
import X.C0J7S;
import X.C0XNL;
import X.C477680IhX;
import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.bdpservice.bottom.bar.BdpBottomBar;
import com.bytedance.bdp.app.miniapp.bdpservice.bottom.bar.BdpBottomBarService;
import com.bytedance.bdp.app.miniapp.business.apipermission.contextservice.ApiPermissionManager;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.block.contextservice.PageShieldConfigAB;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.regulus.RegulusManager;
import com.bytedance.bdp.app.miniapp.business.security.SecurityCheckService;
import com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.PathConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.Window;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.language.LanguageChangeListener;
import com.bytedance.bdp.appbase.base.language.LocaleManager;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.media.BdpMediaService;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService;
import com.bytedance.bdp.appbase.strategy.sensitive.NetInfoCollector;
import com.bytedance.bdp.appbase.strategy.sensitive.SensitiveServiceHelper;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.core.BdpLocalAB;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.bdp.bdpbase.util.InputMethodUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardObserver;
import com.bytedance.bdp.serviceapi.defaults.ui.model.DialogBeforeUnloadConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.business.ui.BdpTitleBarService;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.event.commercialization.PageClassifyInfoReporter;
import com.tt.miniapp.guide.ReenterGuideHelper;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.kernel.WebKernelSwitcherComponent;
import com.tt.miniapp.kernel.WebKernelSwitcherLogic;
import com.tt.miniapp.keyboarddetect.KeyBoardHeightService;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.livecast.MiniAppLiveCastService;
import com.tt.miniapp.lynx.BulletLocation;
import com.tt.miniapp.lynx.VerticalPosition;
import com.tt.miniapp.page.PageLiftDelegate;
import com.tt.miniapp.secrecy.ui.SecrecyUIHelper;
import com.tt.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.stability.IndicatorsManager;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapp.titlebar.AppConfigHelper;
import com.tt.miniapp.titlemenu.MenuDialog;
import com.tt.miniapp.titlemenu.MenuService;
import com.tt.miniapp.titlemenu.item.FeedbackAndHelperMenuItem;
import com.tt.miniapp.trust.BdpTrustService;
import com.tt.miniapp.trust.DistrustUIType;
import com.tt.miniapp.trust.TrustEventHelper;
import com.tt.miniapp.util.PageUtil;
import com.tt.miniapp.view.lift.LiftLayout;
import com.tt.miniapp.view.lift.LiftLayout.LiftLayoutIsLightBackgroundListener;
import com.tt.miniapp.view.refresh.NewMiniappRefreshHeaderView;
import com.tt.miniapp.view.refresh.OnRefreshListener;
import com.tt.miniapp.view.refresh.SwipeSizeDetectLayout;
import com.tt.miniapp.view.refresh.SwipeToLoadLayout;
import com.tt.miniapp.view.webcore.NativeNestWebView;
import com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase;
import com.tt.miniapphost.util.TimeMeter;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS26S1110000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class AppbrandSinglePage extends FrameLayout implements OnRefreshListener, IKeyboardObserver, LifecycleOwner {
    public static int fragmentIdentity;
    public final MiniAppContext appContext;
    public boolean checkedException;
    public DialogBeforeUnloadConfig dialogBeforeUnloadConfig;
    public boolean disableSwipeBack;
    public long durationOnFrontEnd;
    public final Lazy hasHideNavigationConfig$delegate;
    public final Lazy hasNavigationBarItemVisibilityConfig$delegate;
    public final AtomicBoolean hasSetupRouter;
    public boolean immersiveLayoutEnabled;
    public volatile boolean isFirstPage;
    public final Lazy isFirstPagePath$delegate;
    public Boolean isLightBackgroundPre;
    public boolean isOnDestroyView;
    public boolean isPageResumed;
    public long lastResumeTime;
    public BdpBottomBar mBottomBar;
    public final ViewGroup mBottomBarContainer;
    public final LiftLayout mContentView;
    public SinglePageDebugView mDebugStatusView;
    public SinglePageDebugTsView mDebugTimeStampView;
    public boolean mEnablePullDownRefresh;
    public C0J12 mFileChooseHandler;
    public boolean mHideHomeButton;
    public boolean mHideToolbarHomeButton;
    public AppbrandViewWindowBase mHost;
    public MiniLiveCastJumpView mMiniLiveCastJumpView;
    public final View mOutsizeView;
    public final PageLiftDelegate mPageLiftDelegate;
    public TimeMeter mPageStartTime;
    public final NewMiniappRefreshHeaderView mRefreshHeaderNew;
    public final SwipeSizeDetectLayout mRefreshLayout;
    public BaseRenderView mRenderView;
    public ViewGroup mRenderViewContainer;
    public final ViewGroup mView;
    public final Lazy pageCode$delegate;
    public final LifecycleRegistry pageLifecycle;
    public long pageShowTime;
    public Runnable screenshotRunnable;
    public int skeyboardId;
    public final BdpTitleBar titleBar;
    public static final Companion Companion = new Companion();
    public static final boolean enableFloatingCaptureView = true;
    public static volatile boolean isFirstAddFloatingCaptureView = true;
    public static final Lazy<BdpTrustService> bdpTrustService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(570));

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VerticalPosition.values().length];
            try {
                iArr[VerticalPosition.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pag.AppbrandSinglePage$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[VerticalPosition.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.pag.AppbrandSinglePage$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[VerticalPosition.TOP_BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.pag.AppbrandSinglePage$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public boolean com_tt_miniapp_page_AppbrandSinglePage__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public final void onActivityDestroy() {
    }

    public final void onActivityPause() {
    }

    public final void onThemeChanged(String str) {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_page_AppbrandSinglePage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public static final class Companion {
        public final int getFragmentIdentity() {
            return AppbrandSinglePage.fragmentIdentity;
        }

        public final BdpTrustService getBdpTrustService() {
            return AppbrandSinglePage.bdpTrustService$delegate.getValue();
        }

        public final void setFragmentIdentity(int i) {
            AppbrandSinglePage.fragmentIdentity = i;
        }

        public final boolean disableScroll(BdpAppContext appContext, String str) {
            Window window;
            Boolean boolDisableScroll;
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            AppConfig appConfigCache = ((AbsPkgSource) appContext.getService(AbsPkgSource.class)).getAppConfigCache();
            if (appConfigCache != null) {
                if (str == null) {
                    str = "";
                }
                PathConfig pathConfig = appConfigCache.getPathConfig(str);
                if (pathConfig != null && (window = pathConfig.getWindow()) != null && (boolDisableScroll = window.disableScroll()) != null) {
                    return boolDisableScroll.booleanValue();
                }
                Boolean boolDisableScroll2 = appConfigCache.getGlobalWindow().disableScroll();
                if (boolDisableScroll2 != null) {
                    return boolDisableScroll2.booleanValue();
                }
                return false;
            }
            return false;
        }
    }

    public final MiniAppContext getAppContext() {
        return this.appContext;
    }

    public final BdpBottomBar getBottomBar() {
        return this.mBottomBar;
    }

    public final DialogBeforeUnloadConfig getDialogBeforeUnloadConfig() {
        return this.dialogBeforeUnloadConfig;
    }

    public final AppbrandViewWindowBase getHost() {
        return this.mHost;
    }

    public final boolean getImmersiveLayoutEnabled() {
        return this.immersiveLayoutEnabled;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.pageLifecycle;
    }

    public final LiftLayout getMContentView() {
        return this.mContentView;
    }

    public final long getPageShowTime() {
        return this.pageShowTime;
    }

    public final SwipeSizeDetectLayout getRefreshLayout() {
        return this.mRefreshLayout;
    }

    public final BaseRenderView getRenderView() {
        return this.mRenderView;
    }

    @Override // android.view.View
    public View getRootView() {
        return this.mView;
    }

    public final BdpTitleBar getTitleBar() {
        return this.titleBar;
    }

    public final boolean isPageResumed() {
        return this.isPageResumed;
    }

    private final void stopTakingScreenshots() {
        Runnable runnable = this.screenshotRunnable;
        if (runnable != null) {
            BdpPool.cancelRunnable(runnable);
        }
    }

    public final String getPagePath() {
        return getMPagePath();
    }

    public final String getPageQuery() {
        return getMPageQuery();
    }

    public final String getPageUrl() {
        return getMPageUrl();
    }

    public final int getShadowHeight() {
        return this.mContentView.getShadowHeight();
    }

    public final int getState() {
        return this.mContentView.getState();
    }

    public final float getTitleBarBottomOffset() {
        return this.mContentView.getTitleBarBottomOffset();
    }

    public final boolean isPullDownRefreshEnabled() {
        return this.mRefreshLayout.isEnabled();
    }

    public final void startPullDownRefresh() {
        this.mRefreshLayout.setRefreshing(true);
    }

    public final void stopPullDownRefresh() {
        this.mRefreshLayout.setRefreshing(false);
    }

    private final void bindFloatingCapsuleView() {
        AppbrandViewWindowBase appbrandViewWindowBase = this.mHost;
        if (appbrandViewWindowBase != null) {
            appbrandViewWindowBase.bindFloatingCapsuleView(this.titleBar.getFloatingCapsuleView());
        }
    }

    private final String getMPageQuery() {
        PageRouteParams mParams = getMParams();
        if (mParams != null) {
            return mParams.getQuery();
        }
        return null;
    }

    private final RenderType getMRenderType() {
        PageRouteParams mParams = getMParams();
        if (mParams != null) {
            return mParams.renderType;
        }
        return null;
    }

    private final void onRenderViewDestroy() {
        BaseRenderView renderView = getRenderView();
        if (renderView != null) {
            renderView.onDestroy();
        }
    }

    public final Activity getActivity() {
        AppbrandViewWindowBase appbrandViewWindowBase = this.mHost;
        if (appbrandViewWindowBase != null) {
            return appbrandViewWindowBase.getActivity();
        }
        return null;
    }

    public final AppbrandViewWindowRoot getAppBrandViewWindowRoot() {
        AppbrandViewWindowBase appbrandViewWindowBase = this.mHost;
        if (appbrandViewWindowBase != null) {
            return appbrandViewWindowBase.getRoot();
        }
        return null;
    }

    public final boolean getHasHideNavigationConfig() {
        return ((Boolean) this.hasHideNavigationConfig$delegate.getValue()).booleanValue();
    }

    public final boolean getHasNavigationBarItemVisibilityConfig() {
        return ((Boolean) this.hasNavigationBarItemVisibilityConfig$delegate.getValue()).booleanValue();
    }

    public final String getMPagePath() {
        PageRouteParams mParams = getMParams();
        if (mParams != null) {
            return mParams.getPath();
        }
        return null;
    }

    public final String getMPageUrl() {
        PageRouteParams mParams = getMParams();
        if (mParams != null) {
            return mParams.url;
        }
        return null;
    }

    public final PageRouteParams getMParams() {
        BaseRenderView renderView = getRenderView();
        if (renderView != null) {
            return renderView.getRouteParams();
        }
        return null;
    }

    public final String getPageCode() {
        return (String) this.pageCode$delegate.getValue();
    }

    public final int getRenderHeight() {
        BaseRenderView renderView = getRenderView();
        if (renderView != null) {
            return renderView.getRenderHeight();
        }
        return -1;
    }

    public final int getRenderWidth() {
        BaseRenderView renderView = getRenderView();
        if (renderView != null) {
            return renderView.getRenderWidth();
        }
        return -1;
    }

    public final int getWebId() {
        BaseRenderView renderView = getRenderView();
        if (renderView != null) {
            return renderView.getRenderViewId();
        }
        return -1;
    }

    public final boolean isFirstPagePath() {
        return ((Boolean) this.isFirstPagePath$delegate.getValue()).booleanValue();
    }

    public final void onActivityResume() throws NumberFormatException {
        createBottomBarIfNeed(this.appContext.getAppInfo().getSchemeInfo());
    }

    public final void updateTitleBar() {
        ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.page.AppbrandSinglePage.updateTitleBar.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (AppbrandSinglePage.this.isOnDestroyView) {
                    return;
                }
                AppbrandSinglePage appbrandSinglePage = AppbrandSinglePage.this;
                BdpTitleBar titleBar = appbrandSinglePage.getTitleBar();
                String mPagePath = AppbrandSinglePage.this.getMPagePath();
                if (mPagePath == null) {
                    mPagePath = "";
                }
                appbrandSinglePage.setupTitleBar(titleBar, mPagePath);
            }
        });
    }

    private final BdpTitleBar initTitleBar() {
        BdpTitleBar.Companion companion = BdpTitleBar.Companion;
        boolean z = enableFloatingCaptureView;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        ALambdaS895S0100000_11 aLambdaS895S0100000_11 = new ALambdaS895S0100000_11(this, 134);
        companion.getClass();
        return BdpTitleBar.Companion.LIZIZ(false, true, z, true, context, aLambdaS895S0100000_11);
    }

    private final boolean isStartPage() {
        String str;
        C0IXY startPageVerifyResult = ((LaunchScheduler) this.appContext.getService(LaunchScheduler.class)).getStartPageVerifyResult();
        if (startPageVerifyResult != null) {
            str = startPageVerifyResult.LIZIZ;
        } else {
            str = null;
        }
        return TextUtils.equals(getMPageUrl(), str);
    }

    private final boolean keyboardIdMatch() {
        if (((KeyBoardHeightService) this.appContext.getService(KeyBoardHeightService.class)).getKeyboardId() == this.skeyboardId) {
            return true;
        }
        return false;
    }

    public final long getStayDuration() {
        if (this.isPageResumed && this.lastResumeTime > 0) {
            return (this.durationOnFrontEnd + System.currentTimeMillis()) - this.lastResumeTime;
        }
        return this.durationOnFrontEnd;
    }

    public final void hideBottomBar() {
        if (this.mBottomBar != null && this.mBottomBarContainer != null) {
            ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.page.AppbrandSinglePage.hideBottomBar.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AppbrandSinglePage appbrandSinglePage = AppbrandSinglePage.this;
                    if (appbrandSinglePage.isOnDestroyView) {
                        return;
                    }
                    appbrandSinglePage.mBottomBarContainer.setVisibility(8);
                    AppbrandSinglePage appbrandSinglePage2 = AppbrandSinglePage.this;
                    if (appbrandSinglePage2.mBottomBar != null) {
                        PageLiftDelegate pageLiftDelegate = appbrandSinglePage2.mPageLiftDelegate;
                        pageLiftDelegate.setMarginTabHeight(pageLiftDelegate.getTabHeight());
                    }
                }
            });
        }
    }

    public final boolean isBottomBarHidden() {
        ViewGroup viewGroup;
        if (this.mBottomBar != null && (viewGroup = this.mBottomBarContainer) != null && viewGroup.getVisibility() != 4 && this.mBottomBarContainer.getVisibility() != 8) {
            return false;
        }
        return true;
    }

    public final boolean isBottomBarShown() {
        ViewGroup viewGroup;
        if (this.mBottomBar != null && (viewGroup = this.mBottomBarContainer) != null && viewGroup.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final boolean isTabPage() {
        AppConfig appConfigCache = ((AbsPkgSource) this.appContext.getService(AbsPkgSource.class)).getAppConfigCache();
        if (appConfigCache == null) {
            return false;
        }
        return PageUtil.isTabPage(getPagePath(), appConfigCache);
    }

    public final boolean onBackPressed() {
        BaseRenderView renderView;
        if (this.mBottomBar != null || (renderView = getRenderView()) == null || !renderView.onBackPressed()) {
            return false;
        }
        return true;
    }

    public final void showBottomBar() {
        if (this.mBottomBar != null && this.mBottomBarContainer != null) {
            ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.page.AppbrandSinglePage.showBottomBar.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AppbrandSinglePage appbrandSinglePage = AppbrandSinglePage.this;
                    if (!appbrandSinglePage.isOnDestroyView && appbrandSinglePage.mBottomBar != null) {
                        appbrandSinglePage.mBottomBarContainer.setVisibility(0);
                        AppbrandSinglePage appbrandSinglePage2 = AppbrandSinglePage.this;
                        if (appbrandSinglePage2.mBottomBar != null) {
                            PageLiftDelegate pageLiftDelegate = appbrandSinglePage2.mPageLiftDelegate;
                            pageLiftDelegate.setMarginTabHeight(pageLiftDelegate.getTabHeight());
                        }
                    }
                }
            });
        }
    }

    public final void showOrderCommentCardIfNeed() {
        BdpTrustService bdpTrustService;
        if (isFirstPagePath() && (bdpTrustService = Companion.getBdpTrustService()) != null) {
            bdpTrustService.handleOrderComment(this.appContext, this);
        }
    }

    private final boolean canShowCompany() {
        if (this.mHost instanceof AppbrandHomePageViewWindow) {
            return true;
        }
        AppConfig appConfigCache = ((AbsPkgSource) this.appContext.getService(AbsPkgSource.class)).getAppConfigCache();
        if (appConfigCache == null) {
            return false;
        }
        return TextUtils.equals(appConfigCache.getEntryPath(), getPagePath());
    }

    private final void handleBottomBar() throws NumberFormatException {
        SchemaInfo schemeInfo;
        if (this.mBottomBarContainer == null || (schemeInfo = this.appContext.getAppInfo().getSchemeInfo()) == null) {
            return;
        }
        BdpBottomBar bdpBottomBar = this.mBottomBar;
        if (bdpBottomBar != null) {
            if (TextUtils.equals(bdpBottomBar.getSchema(), schemeInfo.toSchema())) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.mBottomBarContainer);
            if (this.mBottomBar != null) {
                PageLiftDelegate pageLiftDelegate = this.mPageLiftDelegate;
                pageLiftDelegate.setMarginTabHeight(pageLiftDelegate.getTabHeight());
            }
            this.mBottomBar = null;
        }
        createBottomBarIfNeed(schemeInfo);
    }

    private final void onKeyBoardHide() {
        BaseRenderView renderView;
        Integer numValueOf;
        if (DebugUtil.DEBUGLOG) {
            Object[] objArr = new Object[2];
            objArr[0] = "onKeyBoardHide mLastFocusInput renderViewId ";
            BaseRenderView renderView2 = getRenderView();
            if (renderView2 != null) {
                numValueOf = Integer.valueOf(renderView2.getRenderViewId());
            } else {
                numValueOf = null;
            }
            objArr[1] = numValueOf;
            BdpLogger.d("AppbrandSinglePage", objArr);
        }
        if (System.identityHashCode(this) == fragmentIdentity && (renderView = getRenderView()) != null) {
            renderView.onKeyBoardHide();
        }
    }

    public final C0J12 getFileChooseHandler() {
        AppbrandViewWindowBase appbrandViewWindowBase = this.mHost;
        if (appbrandViewWindowBase != null && appbrandViewWindowBase.getActivity() != null) {
            if (this.mFileChooseHandler == null) {
                BdpMediaService bdpMediaService = (BdpMediaService) BdpManager.getInst().getService(BdpMediaService.class);
                AppbrandViewWindowBase appbrandViewWindowBase2 = this.mHost;
                Intrinsics.checkNotNull(appbrandViewWindowBase2);
                this.mFileChooseHandler = bdpMediaService.createChooseFileHandler(appbrandViewWindowBase2.getActivity());
            }
            return this.mFileChooseHandler;
        }
        BdpLogger.e("AppbrandSinglePage", "getFileChooseHandler fail: activity is null");
        return null;
    }

    public final boolean isShowLeftBackHomeView() {
        AppConfig appConfigCache = ((AbsPkgSource) this.appContext.getService(AbsPkgSource.class)).getAppConfigCache();
        if (appConfigCache == null || !(this.mHost instanceof AppbrandHomePageViewWindow) || PageUtil.isTabPage(getPagePath(), appConfigCache) || TextUtils.equals(appConfigCache.getEntryPath(), getPagePath()) || this.mHideToolbarHomeButton) {
            return false;
        }
        return true;
    }

    @Override // com.tt.miniapp.view.refresh.OnRefreshListener
    public void onRefresh() {
        int renderViewId;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("AppbrandSinglePage", "onRefresh");
        }
        JsRuntimeService jsRuntimeService = (JsRuntimeService) this.appContext.getService(JsRuntimeService.class);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject());
        BaseRenderView renderView = getRenderView();
        if (renderView != null) {
            renderViewId = renderView.getRenderViewId();
        } else {
            renderViewId = -1;
        }
        jsRuntimeService.sendMsgToJsCore("onPullDownRefresh", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, renderViewId);
    }

    public final void onViewStop() {
        BdpAppContextLogger log = this.appContext.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onViewStop path=");
        sb.append(getMPagePath());
        sb.append(", webId:");
        sb.append(getWebId());
        log.i("AppbrandSinglePage", StringBuilderCache.release(sb));
        this.pageLifecycle.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    }

    private final void refreshCachePageState() {
        AppbrandViewWindowRoot appBrandViewWindowRoot = getAppBrandViewWindowRoot();
        if (appBrandViewWindowRoot != null) {
            String currentPageUrl = appBrandViewWindowRoot.getCurrentPageUrl();
            String mPageUrl = getMPageUrl();
            if (TextUtils.isEmpty(mPageUrl)) {
                BdpAppContextLogger log = this.appContext.getLog();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#refreshCachePageState oldUrl=");
                sb.append(currentPageUrl);
                sb.append(" newUrl=");
                sb.append(mPageUrl);
                sb.append(" stack=");
                log.e("AppbrandSinglePage", StringBuilderCache.release(sb), new Exception("callStack"));
            }
            appBrandViewWindowRoot.setCurrentPageUrl(mPageUrl);
            appBrandViewWindowRoot.setCurrentPagePath(getMPagePath());
            appBrandViewWindowRoot.setCurrentRenderType(getMRenderType());
        }
    }

    private final void startTakingScreenshots() {
        if (this.checkedException) {
            return;
        }
        this.checkedException = true;
        IndicatorsManager indicatorsManager = IndicatorsManager.INSTANCE;
        if (indicatorsManager.enableScreenshots(this.appContext, 1) || indicatorsManager.enableScreenshots(this.appContext, 2)) {
            final WeakReference weakReference = new WeakReference(this.appContext);
            final String mPagePath = getMPagePath();
            Runnable runnable = new Runnable() { // from class: com.tt.miniapp.page.AppbrandSinglePage.startTakingScreenshots.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    MiniAppContext miniAppContext = weakReference.get();
                    if (miniAppContext != null && (str = mPagePath) != null) {
                        IndicatorsManager.INSTANCE.doRenderExceptionCheck(miniAppContext, str);
                    }
                }
            };
            this.screenshotRunnable = runnable;
            JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_evidence_config");
            int iOptInt = 4;
            if (settings != null) {
                iOptInt = settings.optInt("page_detection_duration", 4);
            }
            BdpPool.postMain(iOptInt * 1000, runnable);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initPullDownRefresh() {
        /*
            r5 = this;
            com.tt.miniapp.base.MiniAppContext r1 = r5.appContext
            java.lang.Class<com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource> r0 = com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource r0 = (com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource) r0
            com.bytedance.bdp.app.miniapp.pkg.config.AppConfig r1 = r0.getAppConfigCache()
            r4 = 0
            if (r1 == 0) goto L54
            java.lang.String r0 = r5.getMPagePath()
            if (r0 != 0) goto L19
            java.lang.String r0 = ""
        L19:
            com.bytedance.bdp.app.miniapp.pkg.config.PathConfig r0 = r1.getPathConfig(r0)
            if (r0 == 0) goto L45
            com.bytedance.bdp.app.miniapp.pkg.config.Window r0 = r0.getWindow()
            if (r0 == 0) goto L45
            java.lang.Boolean r0 = r0.enablePullDownRefresh()
            if (r0 == 0) goto L45
            boolean r3 = r0.booleanValue()
        L2f:
            r5.mEnablePullDownRefresh = r3
            com.tt.miniapp.page.AppbrandSinglePage$Companion r2 = com.tt.miniapp.page.AppbrandSinglePage.Companion
            com.tt.miniapp.base.MiniAppContext r1 = r5.appContext
            java.lang.String r0 = r5.getMPagePath()
            boolean r0 = r2.disableScroll(r1, r0)
            if (r0 == 0) goto L62
            com.tt.miniapp.view.refresh.SwipeSizeDetectLayout r0 = r5.mRefreshLayout
            r0.setRefreshEnabled(r4)
            return
        L45:
            com.bytedance.bdp.app.miniapp.pkg.config.Window r0 = r1.getGlobalWindow()
            java.lang.Boolean r0 = r0.enablePullDownRefresh()
            if (r0 == 0) goto L60
            boolean r3 = r0.booleanValue()
            goto L2f
        L54:
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = "initPullDownRefresh appconfig == null"
            r1[r4] = r0
            java.lang.String r0 = "AppbrandSinglePage"
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r0, r1)
        L60:
            r3 = 0
            goto L2f
        L62:
            com.tt.miniapp.view.refresh.SwipeSizeDetectLayout r0 = r5.mRefreshLayout
            r0.setRefreshEnabled(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.page.AppbrandSinglePage.initPullDownRefresh():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initSwipeBack() {
        /*
            r5 = this;
            com.tt.miniapp.base.MiniAppContext r1 = r5.appContext
            java.lang.Class<com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource> r0 = com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource r0 = (com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource) r0
            com.bytedance.bdp.app.miniapp.pkg.config.AppConfig r1 = r0.getAppConfigCache()
            if (r1 == 0) goto L58
            java.lang.String r0 = r5.getMPagePath()
            if (r0 != 0) goto L18
            java.lang.String r0 = ""
        L18:
            com.bytedance.bdp.app.miniapp.pkg.config.PathConfig r0 = r1.getPathConfig(r0)
            if (r0 == 0) goto L58
            com.bytedance.bdp.app.miniapp.pkg.config.Window r0 = r0.getWindow()
            boolean r0 = r0.disableSwipeBack()
            r5.disableSwipeBack = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L2a:
            r4 = 0
            java.lang.String r3 = "AppbrandSinglePage"
            r2 = 1
            if (r0 != 0) goto L39
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.String r0 = "initSwipeBack appconfig == null or not found page"
            r1[r4] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r3, r1)
        L39:
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = "disableSwipeBack"
            r1[r4] = r0
            boolean r0 = r5.disableSwipeBack
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1[r2] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r3, r1)
            com.tt.miniapp.page.AppbrandViewWindowBase r1 = r5.mHost
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            boolean r0 = r5.disableSwipeBack
            r0 = r0 ^ 1
            r1.setConfigSwipeBack(r0)
            return
        L58:
            r0 = 0
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.page.AppbrandSinglePage.initSwipeBack():void");
    }

    public final void onClickCompany() {
        AppConfig appConfigCache;
        if (!this.mHideHomeButton && (appConfigCache = ((AbsPkgSource) this.appContext.getService(AbsPkgSource.class)).getAppConfigCache()) != null && !TextUtils.isEmpty(appConfigCache.getEntryPath()) && !TextUtils.equals(appConfigCache.getEntryPath(), getPagePath())) {
            ((MiniAppViewService) this.appContext.getService(MiniAppViewService.class)).getViewWindowRoot().reLaunchByUrl(appConfigCache.getEntryPath(), null);
            Event.Builder builder = Event.builder("mp_brand_logo_click", this.appContext, null, null);
            builder.kv("navigation_type", this.titleBar.getStyle().getStyle());
            builder.flush();
        }
    }

    public final void onDestroy() {
        BdpAppContextLogger log = this.appContext.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onDestroy, webId:");
        sb.append(getWebId());
        log.i("AppbrandSinglePage", StringBuilderCache.release(sb));
        this.isOnDestroyView = true;
        WebKernelSwitcherComponent.Companion.destroy(this.appContext);
        ((FeatureCenterService) BdpManager.getInst().getService(FeatureCenterService.class)).onViewDestroy(this.appContext, this);
        ((KeyBoardHeightService) this.appContext.getService(KeyBoardHeightService.class)).removeObserver(this);
        ((MiniAppViewService) this.appContext.getService(MiniAppViewService.class)).onPageDestroyed$miniapp_basic_release(this);
        BdpTitleBar bdpTitleBar = this.titleBar;
        bdpTitleBar.getClass();
        C0J7S.d.remove(Integer.valueOf(bdpTitleBar.hashCode()));
        this.mPageLiftDelegate.destroy();
        onRenderViewDestroy();
        this.pageLifecycle.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    public final void initImmersiveLayout() {
        List<String> listListOf;
        boolean zContains;
        String extend;
        String string;
        AppConfig appConfigCache = ((AbsPkgSource) this.appContext.getService(AbsPkgSource.class)).getAppConfigCache();
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_inner_navigation_bar_config");
        if (settings == null || (listListOf = MiniAppSettingsHelper.optListString(settings, "ext_list")) == null) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf("bdp_industry_sdk/novel");
        }
        if (appConfigCache != null) {
            String mPagePath = getMPagePath();
            if (mPagePath == null) {
                mPagePath = "";
            }
            PathConfig pathConfig = appConfigCache.getPathConfig(mPagePath);
            if (pathConfig != null && (extend = pathConfig.getExtend()) != null && (string = StringsKt__StringsKt.trim((CharSequence) extend).toString()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#initImmersiveLayout, extend=");
                sb.append(string);
                BdpLogger.i("AppbrandSinglePage", StringBuilderCache.release(sb));
                zContains = listListOf.contains(string);
            } else {
                zContains = false;
            }
            this.immersiveLayoutEnabled = zContains;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#initImmersiveLayout, immersiveLayoutEnabled=");
        sb2.append(this.immersiveLayoutEnabled);
        sb2.append(", targetExtList=");
        sb2.append(CollectionsKt___CollectionsKt.joinToString$default(listListOf, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        sb2.append(", ");
        BdpLogger.i("AppbrandSinglePage", StringBuilderCache.release(sb2));
        if (this.immersiveLayoutEnabled) {
            this.titleBar.setStyle(BdpTitleBar.Style.CUSTOM);
            this.titleBar.setLeftViewState(BdpTitleBar.LeftViewState.NONE);
        }
    }

    public final void initPullDownRefreshHeader() {
        String strBackgroundColor;
        Window window;
        String strBackgroundTextStyle;
        Window window2;
        AppConfig appConfigCache = ((AbsPkgSource) this.appContext.getService(AbsPkgSource.class)).getAppConfigCache();
        String str = "dark";
        if (appConfigCache != null) {
            String mPagePath = getMPagePath();
            String str2 = "";
            if (mPagePath == null) {
                mPagePath = "";
            }
            PathConfig pathConfig = appConfigCache.getPathConfig(mPagePath);
            if ((pathConfig == null || (window2 = pathConfig.getWindow()) == null || (strBackgroundColor = window2.backgroundColor()) == null) && (strBackgroundColor = appConfigCache.getGlobalWindow().backgroundColor()) == null) {
                strBackgroundColor = "#FFFFFF";
            }
            String mPagePath2 = getMPagePath();
            if (mPagePath2 != null) {
                str2 = mPagePath2;
            }
            PathConfig pathConfig2 = appConfigCache.getPathConfig(str2);
            if (pathConfig2 != null && (window = pathConfig2.getWindow()) != null && (strBackgroundTextStyle = window.backgroundTextStyle()) != null) {
                str = strBackgroundTextStyle;
            } else {
                String strBackgroundTextStyle2 = appConfigCache.getGlobalWindow().backgroundTextStyle();
                if (strBackgroundTextStyle2 != null) {
                    str = strBackgroundTextStyle2;
                }
            }
        } else {
            BdpLogger.e("AppbrandSinglePage", "initPullDownRefreshHeader appcofnig == null");
            strBackgroundColor = "#FFFFFF";
        }
        int color = UIUtils.parseColor(strBackgroundColor, "#FFFFFF");
        this.mRefreshLayout.setBackgroundColor(color);
        View headerView = this.mRefreshLayout.getHeaderView();
        Intrinsics.checkNotNull(headerView, "null cannot be cast to non-null type com.tt.miniapp.view.refresh.NewMiniappRefreshHeaderView");
        ((NewMiniappRefreshHeaderView) headerView).setPointColor(color);
        setRenderViewBackgroundColor(color);
        NewMiniappRefreshHeaderView newMiniappRefreshHeaderView = this.mRefreshHeaderNew;
        if (TextUtils.equals(str, "light")) {
            newMiniappRefreshHeaderView.setCompanyColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        }
    }

    public final void setDialogBeforeUnloadConfig(DialogBeforeUnloadConfig dialogBeforeUnloadConfig) {
        this.dialogBeforeUnloadConfig = dialogBeforeUnloadConfig;
    }

    public final void setHideHomeButton(boolean z) {
        this.mHideHomeButton = z;
    }

    public final void setHideToolbarHomeButton(boolean z) {
        this.mHideToolbarHomeButton = z;
    }

    public final void setPageShowTime(long j) {
        this.pageShowTime = j;
    }

    public final boolean setDisableRefresh(boolean z) {
        this.mRefreshLayout.setDisableRefresh(z);
        return true;
    }

    public final void setMarginTabHeight(int i) {
        this.mPageLiftDelegate.setMarginTabHeight(i);
    }

    public final void setScrollTop(boolean z) {
        this.mRefreshLayout.setScrollTop(z);
    }

    public final void setStateChangeListener(LiftLayout.StateChangeListener stateChangeListener) {
        this.mPageLiftDelegate.setStateChangeListener(stateChangeListener);
    }

    private final void setRenderViewBackgroundColor(int i) {
        BaseRenderView renderView = getRenderView();
        if (renderView instanceof NativeNestWebView) {
            ((NativeNestWebView) renderView).getWebView().setBackgroundColor(i);
        } else {
            if (renderView == null) {
                return;
            }
            renderView.setBackgroundColor(i);
        }
    }

    public final void assignRenderView(BaseRenderView renderView) {
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        this.mRenderView = renderView;
        renderView.bindMiniAppContainer(this.mPageLiftDelegate);
        renderView.setPageRender(this);
        BdpPool.postMain(new ALambdaS842S0100000_11(this, 588));
    }

    public final void logInfo(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.appContext.getLog().i("AppbrandSinglePage", msg);
    }

    private final void onKeyBoardShow(int i) {
        Integer numValueOf;
        fragmentIdentity = System.identityHashCode(this);
        if (DebugUtil.DEBUGLOG) {
            Object[] objArr = new Object[2];
            objArr[0] = "onKeyBoardShow renderViewId ";
            BaseRenderView renderView = getRenderView();
            if (renderView != null) {
                numValueOf = Integer.valueOf(renderView.getRenderViewId());
            } else {
                numValueOf = null;
            }
            objArr[1] = numValueOf;
            BdpLogger.d("AppbrandSinglePage", objArr);
        }
        BaseRenderView renderView2 = getRenderView();
        if (renderView2 != null) {
            renderView2.onKeyBoardShow(i);
        }
    }

    public final void sendOnAppRoute(String openType) {
        Intrinsics.checkNotNullParameter(openType, "openType");
        BdpAppContextLogger log = this.appContext.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#sendOnAppRoute openType=");
        sb.append(openType);
        log.i("AppbrandSinglePage", StringBuilderCache.release(sb));
        BaseRenderView renderView = getRenderView();
        if (renderView != null) {
            renderView.sendOnAppRoute(openType);
        }
    }

    public final void setEnableLift(boolean z) {
        this.mContentView.setEnableLift(z);
        if (z) {
            this.mRefreshLayout.setRefreshEnabled(false);
        } else if (Companion.disableScroll(this.appContext, getMPagePath())) {
            this.mRefreshLayout.setRefreshEnabled(false);
        } else {
            this.mRefreshLayout.setRefreshEnabled(this.mEnablePullDownRefresh);
        }
    }

    public final void setState(int i) {
        this.mPageLiftDelegate.setState(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewResume, ");
        sb.append(i);
        BdpLogger.i("AppbrandSinglePage", StringBuilderCache.release(sb));
        if (i != -4) {
            if (i == 0) {
                BdpTitleBar bdpTitleBar = this.titleBar;
                bdpTitleBar.getClass();
                TimonTransmit.android_view_View_post(bdpTitleBar, new C0J7P(bdpTitleBar));
                return;
            }
            return;
        }
        this.titleBar.LIZJ();
    }

    public final void setupLiftConfig(MiniAppLaunchConfig config) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(config, "config");
        boolean z = false;
        if (!config.isLaunchWithFloatStyle()) {
            this.mContentView.setState(0);
        }
        PageLiftDelegate.setupConfig(config, this.mContentView);
        ImageView capsuleButton = this.mContentView.getCapsuleButton();
        if (capsuleButton != null) {
            BdpTitleBar bdpTitleBar = this.titleBar;
            if (bdpTitleBar != null) {
                numValueOf = Integer.valueOf(bdpTitleBar.getNewType());
            } else {
                numValueOf = null;
            }
            capsuleButton.setTag(numValueOf);
            if (config.getCapsuleButtonTypeWhenFloat() == 2) {
                z = true;
            }
            secrecyUIRegisterOrNot(z, capsuleButton);
        }
    }

    private final void logEnterEvent(int i) {
        String currentPagePath;
        boolean z;
        int i2;
        BaseRenderView renderView;
        this.mPageStartTime = TimeMeter.newAndStart();
        AppbrandViewWindowRoot appBrandViewWindowRoot = getAppBrandViewWindowRoot();
        if (appBrandViewWindowRoot != null) {
            currentPagePath = appBrandViewWindowRoot.getCurrentPagePath();
        } else {
            currentPagePath = null;
        }
        int i3 = 1;
        if (this.titleBar.getStyle() == BdpTitleBar.Style.CUSTOM) {
            z = true;
        } else {
            z = false;
        }
        NativeComponentService nativeComponentService = (NativeComponentService) this.appContext.getService(NativeComponentService.class);
        BaseRenderView renderView2 = getRenderView();
        if (renderView2 != null && nativeComponentService.getFirstComponentOfWebView("webHtml", renderView2.getRenderViewId()) != null) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        AppbrandSinglePage currentPage = ((MiniAppViewService) this.appContext.getService(MiniAppViewService.class)).getViewWindowRoot().getAppbrandHomePage().getCurrentPage();
        if (currentPage == null || (renderView = currentPage.getRenderView()) == null || nativeComponentService.getFirstComponentOfWebView("webHtml", renderView.getRenderViewId()) == null) {
            i3 = 0;
        }
        InnerEventHelper.mpEnterPageEvent(this.appContext, getMPageQuery(), i2, currentPagePath, i3, z);
    }

    private final void logExitEvent(int i) {
        boolean z;
        TimeMeter timeMeter = this.mPageStartTime;
        if (timeMeter != null && timeMeter.isRunning()) {
            String str = "";
            if (i != 0) {
                str = "new_page";
            }
            try {
                BaseRenderView renderView = getRenderView();
                if (renderView != null && ((NativeComponentService) this.appContext.getService(NativeComponentService.class)).getFirstComponentOfWebView("webHtml", renderView.getRenderViewId()) != null) {
                    z = true;
                } else {
                    z = false;
                }
                InnerEventHelper.mpStayPageEvent(this.appContext, getMPageUrl(), getMPageQuery(), TimeMeter.stop(this.mPageStartTime), str, z);
                SensitiveServiceHelper.INSTANCE.getClass();
                SensitiveServiceHelper.LIZ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pag.app17", "lexie", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("AppbrandSinglePage", e);
            }
        }
    }

    private final void onRenderViewPause(int i) {
        View view;
        if (keyboardIdMatch()) {
            try {
                BaseAppComponent focusedInputOrTextAreaComponent = ((NativeComponentService) this.appContext.getService(NativeComponentService.class)).getFocusedInputOrTextAreaComponent();
                if (focusedInputOrTextAreaComponent != null) {
                    view = focusedInputOrTextAreaComponent.getView();
                } else {
                    view = null;
                }
                InputMethodUtil.hideSoftKeyboard((EditText) view, getContext());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pag.app17", "orenvpau", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("AppbrandSinglePage", "hide input method error", e);
            }
            onKeyBoardHide();
        }
        BaseRenderView renderView = getRenderView();
        if (renderView != null) {
            renderView.onViewPause();
        }
        logExitEvent(i);
    }

    private final void createBottomBarIfNeed(SchemaInfo schemaInfo) throws NumberFormatException {
        AppbrandViewWindowBase appbrandViewWindowBase;
        MatchResult matchResultFind$default;
        Long lValueOf;
        MatchGroup matchGroup;
        String value;
        if (schemaInfo == null || this.mBottomBarContainer == null || (appbrandViewWindowBase = this.mHost) == null || appbrandViewWindowBase.getActivity() == null || this.mBottomBar != null) {
            return;
        }
        String customField = schemaInfo.getCustomField("bottom_bar");
        if (!TextUtils.isEmpty(customField)) {
            try {
                JSONObject jSONObject = new JSONObject(customField);
                final String strOptString = jSONObject.optString("tag");
                if (strOptString == null || strOptString.length() == 0) {
                    return;
                }
                final Ref.LongRef longRef = new Ref.LongRef();
                long j = 0;
                if (isStartPage()) {
                    try {
                        String strOptString2 = jSONObject.optString("group_id", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "bottomBarData.optString(…omBar.KEY_GROUP_ID_S, \"\")");
                        j = Long.parseLong(strOptString2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.pag.app17", "cbotbarifnee", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    addBottomBar(j, strOptString);
                    return;
                }
                String mPageUrl = getMPageUrl();
                if (mPageUrl != null && (matchResultFind$default = Regex.find$default(new Regex("article_gid=(\\d*)"), mPageUrl, 0, 2, null)) != null) {
                    try {
                        matchGroup = matchResultFind$default.getGroups().get(1);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.tt.m.pag.app17", "cbotbarifnee", "java/lang/Exception", ProfileManager.VERSION);
                        lValueOf = 0L;
                    }
                    if (matchGroup != null && (value = matchGroup.getValue()) != null) {
                        lValueOf = Long.valueOf(Long.parseLong(value));
                        if (lValueOf != null) {
                            longRef.element = lValueOf.longValue();
                            ((SuffixMetaServiceInterface) this.appContext.getService(SuffixMetaServiceInterface.class)).subscribe(new SuffixMetaServiceInterface.SuffixMetaListener() { // from class: com.tt.miniapp.page.AppbrandSinglePage.createBottomBarIfNeed.2
                                @Override // com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface.SuffixMetaListener
                                public void onError(String str) {
                                }

                                @Override // com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface.SuffixMetaListener
                                public void onSuccess(SuffixMetaEntity suffixMetaEntity) {
                                    if (suffixMetaEntity != null && suffixMetaEntity.allowSecondPageShowBottomBar) {
                                        AppbrandSinglePage.this.addBottomBar(longRef.element, strOptString);
                                    }
                                }
                            });
                        }
                    }
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.pag.app17", "cbotbarifnee", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void onViewPause(int i) throws JSONException {
        NativeNestWebViewLoadBase nativeNestWebViewLoadBase;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onViewPause path=");
        sb.append(getMPagePath());
        sb.append(", webId:");
        sb.append(getWebId());
        logInfo(StringBuilderCache.release(sb));
        this.isPageResumed = false;
        if (this.lastResumeTime > 0) {
            this.durationOnFrontEnd += System.currentTimeMillis() - this.lastResumeTime;
        }
        long jNowAfterStart = TimeMeter.nowAfterStart(this.mPageStartTime);
        C477680IhX c477680IhX = RegulusManager.LIZ;
        String appId = this.appContext.getAppInfo().getAppId();
        String str = "";
        if (appId == null) {
            appId = "";
        }
        String mPageUrl = getMPageUrl();
        if (mPageUrl != null) {
            str = mPageUrl;
        }
        if (RegulusManager.LIZIZ().LIZ && RegulusManager.LIZIZ.get() == 1) {
            RegulusManager.Timing timing = RegulusManager.Timing.PAGE_EXIT;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mpId", appId);
            jSONObject.put("pageUrl", str);
            jSONObject.put("pageStayDuration", jNowAfterStart);
            RegulusManager.LJI(appId, timing, jSONObject);
        }
        BaseRenderView baseRenderView = this.mRenderView;
        if (((baseRenderView instanceof NativeNestWebView) && (nativeNestWebViewLoadBase = (NativeNestWebViewLoadBase) baseRenderView) != null && nativeNestWebViewLoadBase.isLCPHit()) || jNowAfterStart > 500) {
            ((SecurityCheckService) BdpManager.getInst().getService(SecurityCheckService.class)).checkSecuritySceneLeavePage(this.appContext, this, jNowAfterStart);
            PageClassifyInfoReporter.INSTANCE.reportWhenLeavePage(this.appContext, this);
        }
        onRenderViewPause(i);
        this.pageLifecycle.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        this.mRefreshLayout.setRefreshing(false);
        if (i != 0) {
            ((LaunchScheduler) this.appContext.getService(LaunchScheduler.class)).detectBlankView(this, false);
        }
        ToastManager.Companion.getGlobalInstance().checkAndReportPopupDuration(this.appContext.getAppInfo(), getMPagePath(), getMPageUrl(), this);
        stopTakingScreenshots();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppbrandSinglePage(MiniAppContext appContext) {
        super(appContext.getApplicationContext());
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.pageLifecycle = new LifecycleRegistry(this);
        this.hasSetupRouter = new AtomicBoolean(false);
        this.pageShowTime = -1L;
        this.isFirstPagePath$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 593));
        this.hasNavigationBarItemVisibilityConfig$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 590));
        this.hasHideNavigationConfig$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 589));
        if (DebugUtil.DEBUG && !ThreadUtil.isUIThread()) {
            DebugUtil.logOrThrow("AppbrandSinglePage", "Init must be called on UI Thread.");
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d251e, this);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.mView = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.q7v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "mView.findViewById(R.id.microapp_m_touch_outside)");
        this.mOutsizeView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LocaleManager.getInst().registerLangChangeListener(new LanguageChangeListener() { // from class: com.tt.miniapp.page.AppbrandSinglePage.1
            @Override // com.bytedance.bdp.appbase.base.language.LanguageChangeListener
            public final void onLanguageChange() {
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLanguageChange:RTL:");
                    sb.append(com.tt.miniapphost.util.UIUtils.isRTL());
                    BdpLogger.d("AppbrandSinglePage", StringBuilderCache.release(sb));
                }
                com.tt.miniapphost.util.UIUtils.setProperLayoutDirection(AppbrandSinglePage.this);
            }
        });
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("AppbrandSinglePage", Boolean.valueOf(com.tt.miniapphost.util.UIUtils.isRTL()));
        }
        com.tt.miniapphost.util.UIUtils.setProperLayoutDirection(this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.nll);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "mView.findViewById(R.id.microapp_m_content_view)");
        LiftLayout liftLayout = (LiftLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.mContentView = liftLayout;
        BdpTitleBar bdpTitleBarInitTitleBar = initTitleBar();
        this.titleBar = bdpTitleBarInitTitleBar;
        bdpTitleBarInitTitleBar.setLightBackgroundListener(liftLayout.new LiftLayoutIsLightBackgroundListener());
        liftLayout.addHeader(bdpTitleBarInitTitleBar.getRootView());
        liftLayout.setCapsuleButtonClickListener(new View.OnClickListener() { // from class: com.tt.miniapp.page.AppbrandSinglePage.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_page_AppbrandSinglePage$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_page_AppbrandSinglePage$2__onClick$___twin___(View view) {
                MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) AppbrandSinglePage.this.getAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
                Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "appContext.getService(Mi…java).miniAppLaunchConfig");
                int capsuleButtonTypeWhenFloat = miniAppLaunchConfig.getCapsuleButtonTypeWhenFloat();
                if (capsuleButtonTypeWhenFloat != 1) {
                    if (capsuleButtonTypeWhenFloat != 2) {
                        if (capsuleButtonTypeWhenFloat == 3) {
                            new FeedbackAndHelperMenuItem(AppbrandSinglePage.this.getAppContext()).onItemClick();
                            return;
                        }
                        return;
                    } else {
                        MenuDialog menuDialog = ((MenuService) AppbrandSinglePage.this.getAppContext().getService(MenuService.class)).getMenuDialog();
                        if (menuDialog != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(menuDialog);
                        }
                        Event.builder("mp_more_btn_click", AppbrandSinglePage.this.getAppContext(), null, null).flush();
                        ((FavoriteService) AppbrandSinglePage.this.getAppContext().getService(FavoriteService.class)).reportMoreClickWhenFavoriteGuideShow();
                        return;
                    }
                }
                Event.builder("mp_close_btn_click", AppbrandSinglePage.this.getAppContext(), null, null).flush();
                AppbrandSinglePage appbrandSinglePage = AppbrandSinglePage.this;
                appbrandSinglePage.exitInternal(appbrandSinglePage.getAppContext(), ExitReason.X_SCREEN_CAPSULE_BTN, "");
            }

            public static void com_tt_miniapp_page_AppbrandSinglePage$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_page_AppbrandSinglePage$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                    com_tt_miniapp_page_AppbrandSinglePage$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                }
            }

            public static void com_tt_miniapp_page_AppbrandSinglePage$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                anonymousClass2.com_tt_miniapp_page_AppbrandSinglePage$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.pag.AppbrandSinglePage$2", "com_tt_miniapp_page_AppbrandSinglePage$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.tt.miniapp.page.AppbrandSinglePage.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_page_AppbrandSinglePage$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_page_AppbrandSinglePage$3__onClick$___twin___(View view) {
                MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) AppbrandSinglePage.this.getAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
                Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "appContext.getService(Mi…java).miniAppLaunchConfig");
                AppbrandSinglePage appbrandSinglePage = AppbrandSinglePage.this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("(click outSide) exit=");
                sb.append(miniAppLaunchConfig.getCloseOnTouchOutside());
                appbrandSinglePage.logInfo(StringBuilderCache.release(sb));
                if (miniAppLaunchConfig.getCloseOnTouchOutside()) {
                    AppbrandSinglePage appbrandSinglePage2 = AppbrandSinglePage.this;
                    appbrandSinglePage2.exitInternal(appbrandSinglePage2.getAppContext(), ExitReason.X_SCREEN_TOUCH_OUTSIDE_AREA, "");
                }
            }

            public static void com_tt_miniapp_page_AppbrandSinglePage$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_page_AppbrandSinglePage$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass3.getClass().getName());
                    com_tt_miniapp_page_AppbrandSinglePage$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                }
            }

            public static void com_tt_miniapp_page_AppbrandSinglePage$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                String simpleName;
                anonymousClass3.com_tt_miniapp_page_AppbrandSinglePage$3__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass3.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.pag.AppbrandSinglePage$3", "com_tt_miniapp_page_AppbrandSinglePage$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ((BdpTitleBarService) appContext.getService(BdpTitleBarService.class)).observeState(this, BdpTitleBarService.Companion.createDefaultHandler(bdpTitleBarInitTitleBar));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.np__res_0x7f0a5c0b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "mView.findViewById(R.id.microapp_m_swipe_target)");
        this.mRenderViewContainer = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.q2m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "mView.findViewById(R.id.microapp_m_debug_status)");
        this.mDebugStatusView = (SinglePageDebugView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (BdpLocalAB.LcpTest.getValue()) {
            SinglePageDebugTsView singlePageDebugTsView = (SinglePageDebugTsView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.q35);
            this.mDebugTimeStampView = singlePageDebugTsView;
            if (singlePageDebugTsView != null) {
                singlePageDebugTsView.updateTimestamp();
            }
        }
        this.mMiniLiveCastJumpView = (MiniLiveCastJumpView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.q38);
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.nks);
        this.mBottomBarContainer = viewGroup2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.q80);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "mView.findViewById(R.id.…roapp_m_x_screen_content)");
        SwipeSizeDetectLayout swipeSizeDetectLayout = (SwipeSizeDetectLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.mRefreshLayout = swipeSizeDetectLayout;
        swipeSizeDetectLayout.setOnRefreshListener(this);
        swipeSizeDetectLayout.setGetHasMaskListener(new SwipeToLoadLayout.GetHasMaskListener() { // from class: com.tt.miniapp.page.AppbrandSinglePage.4
            @Override // com.tt.miniapp.view.refresh.SwipeToLoadLayout.GetHasMaskListener
            public final boolean hasMask() {
                return ((BasicUiService) AppbrandSinglePage.this.getAppContext().getService(BasicUiService.class)).getHasMask(AppbrandSinglePage.this.hashCode());
            }
        });
        swipeSizeDetectLayout.setRefreshEnabled(false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.np__res_0x7f0a5c0a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "mView.findViewById(R.id.…p_m_swipe_refresh_header)");
        this.mRefreshHeaderNew = (NewMiniappRefreshHeaderView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View headerView = swipeSizeDetectLayout.getHeaderView();
        Intrinsics.checkNotNull(headerView, "null cannot be cast to non-null type com.tt.miniapp.view.refresh.NewMiniappRefreshHeaderView");
        ((NewMiniappRefreshHeaderView) headerView).setRefreshState(new NewMiniappRefreshHeaderView.IRefreshState() { // from class: com.tt.miniapp.page.AppbrandSinglePage.5
            @Override // com.tt.miniapp.view.refresh.NewMiniappRefreshHeaderView.IRefreshState
            public void onRefresh() {
            }

            @Override // com.tt.miniapp.view.refresh.NewMiniappRefreshHeaderView.IRefreshState
            public void onComplete() {
                AppbrandSinglePage appbrandSinglePage = AppbrandSinglePage.this;
                appbrandSinglePage.mRefreshLayout.setEnabled(appbrandSinglePage.mEnablePullDownRefresh);
            }
        });
        swipeSizeDetectLayout.setEnabled(false);
        this.pageLifecycle.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        this.mPageLiftDelegate = new PageLiftDelegate(swipeSizeDetectLayout, viewGroup2, liftLayout, appContext, bdpTitleBarInitTitleBar, new PageLiftDelegate.OnWindowReSizeListener() { // from class: com.tt.miniapp.page.AppbrandSinglePage.6
            @Override // com.tt.miniapp.page.PageLiftDelegate.OnWindowReSizeListener
            public void onWindowReSize(boolean z, int i) {
                AppbrandSinglePage appbrandSinglePage = AppbrandSinglePage.this;
                if (!appbrandSinglePage.isPageResumed) {
                    return;
                }
                appbrandSinglePage.postOnPageResize("resize", z);
                if (i == 0 && AppbrandSinglePage.this.getTitleBar().getFeedbackHasContact() && AppbrandSinglePage.this.getTitleBar().getRightViewFeedbackVisibility()) {
                    TrustEventHelper.INSTANCE.mpLifeCustomerServiceBtnShow(AppbrandSinglePage.this.getAppContext());
                }
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<init> (finish) appInfo=");
        sb.append(appContext.getAppInfo());
        logInfo(StringBuilderCache.release(sb));
        this.pageCode$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 594));
    }

    public final void onViewResume(int i) throws NumberFormatException {
        boolean z = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onViewResume, path=");
        sb.append(getMPagePath());
        sb.append(", webId:");
        sb.append(getWebId());
        BdpLogger.i("AppbrandSinglePage", StringBuilderCache.release(sb));
        this.isPageResumed = true;
        if (isFirstAddFloatingCaptureView) {
            isFirstAddFloatingCaptureView = false;
        } else {
            bindFloatingCapsuleView();
        }
        this.lastResumeTime = System.currentTimeMillis();
        KeyBoardHeightService keyBoardHeightService = (KeyBoardHeightService) this.appContext.getService(KeyBoardHeightService.class);
        int iCreate = KeyBoardHeightService.Companion.create();
        this.skeyboardId = iCreate;
        keyBoardHeightService.setKeyboardId(iCreate);
        handleBottomBar();
        logEnterEvent(i);
        refreshCachePageState();
        String str = NetInfoCollector.LIZ;
        String appId = this.appContext.getAppInfo().getAppId();
        String mPageUrl = getMPageUrl();
        if (appId != null && appId.length() != 0 && mPageUrl != null && mPageUrl.length() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(appId);
            sb2.append(mPageUrl);
            NetInfoCollector.LIZ = StringBuilderCache.release(sb2);
        }
        BaseRenderView renderView = getRenderView();
        if (renderView != null) {
            renderView.onViewResume();
        }
        this.pageLifecycle.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        updateTitleBarLeftView(this.titleBar, true);
        if (getHasHideNavigationConfig() && this.titleBar.getHideNavigationConfig()) {
            this.titleBar.setFeedbackIconVisibility(false);
            this.titleBar.setCapsuleContainerVisibility(false);
        }
        if (isShown()) {
            AppbrandViewWindowBase appbrandViewWindowBase = this.mHost;
            Intrinsics.checkNotNull(appbrandViewWindowBase);
            if (appbrandViewWindowBase.isViewResume()) {
                AppbrandViewWindowBase appbrandViewWindowBase2 = this.mHost;
                Intrinsics.checkNotNull(appbrandViewWindowBase2);
                if (appbrandViewWindowBase2.isActivityResume()) {
                    ((KeyBoardHeightService) this.appContext.getService(KeyBoardHeightService.class)).addObserver(this);
                    this.titleBar.LIZLLL();
                }
            }
        }
        this.mDebugStatusView.update(this.appContext, getRenderView(), getPagePath());
        MiniLiveCastJumpView miniLiveCastJumpView = this.mMiniLiveCastJumpView;
        if (miniLiveCastJumpView != null) {
            miniLiveCastJumpView.initView(this.appContext);
        }
        ((MiniAppLiveCastService) this.appContext.getService(MiniAppLiveCastService.class)).onViewResume();
        ((MiniAppViewService) this.appContext.getService(MiniAppViewService.class)).getMiniAppView().getAnchorView().update();
        ((FeatureCenterService) BdpManager.getInst().getService(FeatureCenterService.class)).onViewResume(this.appContext, this);
        if (this.pageShowTime == -1) {
            this.pageShowTime = SystemClock.elapsedRealtime();
        } else {
            z = false;
        }
        postOnPageResize("resume", false);
        startTakingScreenshots();
        if (WebKernelSwitcherLogic.Companion.getExperimentGroup() != WebKernelSwitcherLogic.ExperimentGroup.NONE && z && ((TTWebViewService) this.appContext.getService(TTWebViewService.class)).needShowTips(getRenderView())) {
            WebKernelSwitcherComponent.Companion.init(this.appContext);
        }
    }

    public final void setupRouter(boolean z) {
        PathConfig pathConfig;
        Integer num;
        if (!this.hasSetupRouter.compareAndSet(false, true)) {
            BdpLogger.e("AppbrandSinglePage", "setupRouter has called");
            return;
        }
        PageRouteParams mParams = getMParams();
        if (mParams != null) {
            BaseRenderView renderView = getRenderView();
            Integer numValueOf = null;
            if (renderView != null) {
                numValueOf = Integer.valueOf(renderView.getRenderViewId());
            }
            mParams.setRenderViewId(numValueOf);
            String str = mParams.url;
            String str2 = mParams.routeType.name;
            if (str.length() != 0 && str2.length() != 0) {
                BdpAppContextLogger log = this.appContext.getLog();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#setupRouterParams openType=");
                sb.append(str2);
                sb.append(" pageUrl=");
                sb.append(str);
                sb.append(", webId:");
                sb.append(getWebId());
                log.i("AppbrandSinglePage", StringBuilderCache.release(sb));
                this.isFirstPage = z;
                if (z) {
                    this.titleBar.LIZJ();
                }
                refreshCachePageState();
                BaseRenderView renderView2 = getRenderView();
                if (renderView2 != null) {
                    renderView2.setupRouter();
                }
                AppConfig appConfigCache = ((AbsPkgSource) this.appContext.getService(AbsPkgSource.class)).getAppConfigCache(mParams.getPath());
                if (appConfigCache != null && (pathConfig = appConfigCache.getPathConfig(mParams.getPath())) != null && (num = (Integer) pathConfig.LJIJ.getValue()) != null) {
                    int iIntValue = num.intValue();
                    BaseRenderView renderView3 = getRenderView();
                    if (renderView3 != null) {
                        renderView3.setRenderOverScrollMode(iIntValue);
                    }
                }
                BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 595));
                ((SecurityCheckService) BdpManager.getInst().getService(SecurityCheckService.class)).setHadNotRequested();
                if (((Number) PageShieldConfigAB.LIZIZ.getValue()).intValue() == 1) {
                    ((SecurityCheckService) BdpManager.getInst().getService(SecurityCheckService.class)).requestSecurityRulesOnRoute(this.appContext, mParams);
                    return;
                }
                return;
            }
            BdpLogger.e("AppbrandSinglePage", "Illegal setupRouterParams ", "pageUrl", str, "openType", str2);
            return;
        }
        throw new IllegalArgumentException("PageRouteParams is null");
    }

    public final void dispatchKeyDown(int i, KeyEvent keyEvent) {
        BaseRenderView renderView = getRenderView();
        if (renderView != null) {
            renderView.dispatchKeyDown(i, keyEvent);
        }
    }

    private final void secrecyUIRegisterOrNot(boolean z, ImageView imageView) {
        if (z) {
            ((SecrecyUIHelper) this.appContext.getService(SecrecyUIHelper.class)).registerView(imageView);
        } else {
            ((SecrecyUIHelper) this.appContext.getService(SecrecyUIHelper.class)).unRegisterView(imageView);
        }
    }

    public static boolean com_tt_miniapp_page_AppbrandSinglePage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AppbrandSinglePage appbrandSinglePage, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(appbrandSinglePage.com_tt_miniapp_page_AppbrandSinglePage__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, appbrandSinglePage);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pag.app17", "com_tt_miniapp_page_AppbrandSinglePage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void addBottomBar(long j, String str) {
        BdpBottomBarService bdpBottomBarService = (BdpBottomBarService) BdpManager.getInst().getService(BdpBottomBarService.class);
        MiniAppContext miniAppContext = this.appContext;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        String mPageUrl = getMPageUrl();
        if (mPageUrl == null) {
            mPageUrl = "";
        }
        this.mBottomBar = bdpBottomBarService.createBottomBar(miniAppContext, context, mPageUrl, j, str);
    }

    public final void bindHost(AppbrandViewWindowBase host, boolean z) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (this.mHost == null) {
            this.mHost = host;
            if (z && ((MiniAppStatusService) this.appContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle()) {
                if (DebugUtil.DEBUG) {
                    BdpLogger.d("AppbrandSinglePage", "bindHost isFromPrepareLaunch=true, isFloatStyle=true, skip bind FloatingCapsuleView");
                    return;
                }
                return;
            }
            bindFloatingCapsuleView();
            return;
        }
        throw new RuntimeException("Cannot rebind host.");
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardObserver
    public void onKeyboardHeightChanged(int i, int i2) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("AppbrandSinglePage", "onKeyboardHeightChanged");
        }
        if (isShown()) {
            AppbrandViewWindowBase appbrandViewWindowBase = this.mHost;
            Intrinsics.checkNotNull(appbrandViewWindowBase);
            if (appbrandViewWindowBase.isViewResume()) {
                AppbrandViewWindowBase appbrandViewWindowBase2 = this.mHost;
                Intrinsics.checkNotNull(appbrandViewWindowBase2);
                if (appbrandViewWindowBase2.isActivityResume()) {
                    if (UIUtils.isKeyboardActive(i)) {
                        onKeyBoardShow(i);
                    } else {
                        onKeyBoardHide();
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        if (i == 0 && this.mHost != null && isShown()) {
            AppbrandViewWindowBase appbrandViewWindowBase = this.mHost;
            Intrinsics.checkNotNull(appbrandViewWindowBase);
            if (appbrandViewWindowBase.isViewResume()) {
                AppbrandViewWindowBase appbrandViewWindowBase2 = this.mHost;
                Intrinsics.checkNotNull(appbrandViewWindowBase2);
                if (appbrandViewWindowBase2.isActivityResume()) {
                    ((KeyBoardHeightService) this.appContext.getService(KeyBoardHeightService.class)).addObserver(this);
                    this.titleBar.LIZLLL();
                }
            }
        }
    }

    public final void postOnPageResize(String type, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        final BaseRenderView baseRenderView = this.mRenderView;
        if (baseRenderView == null || baseRenderView.getRenderType() != RenderType.WEB) {
            return;
        }
        final ALambdaS26S1110000_11 aLambdaS26S1110000_11 = new ALambdaS26S1110000_11(this, z, type, 3);
        if (baseRenderView.isAttachedToWindow()) {
            aLambdaS26S1110000_11.invoke();
        } else {
            baseRenderView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.tt.miniapp.page.AppbrandSinglePage.postOnPageResize.1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    baseRenderView.removeOnAttachStateChangeListener(this);
                    aLambdaS26S1110000_11.invoke();
                }
            });
        }
    }

    public final void setupTitleBar(BdpTitleBar bdpTitleBar, String str) {
        int color;
        AppConfig appConfigCache = ((AbsPkgSource) this.appContext.getService(AbsPkgSource.class)).getAppConfigCache();
        TitleBarService titleBarService = (TitleBarService) this.appContext.getService(TitleBarService.class);
        AppConfigHelper appConfigHelper = AppConfigHelper.INSTANCE;
        if (appConfigHelper.getHideRecordMenuButton(str, appConfigCache)) {
            titleBarService.setShareMenuVisibility("record_share_item", false);
        }
        bdpTitleBar.setStyle(appConfigHelper.getNavigationStyle(str, appConfigCache));
        bdpTitleBar.setHideNavigationConfig(appConfigHelper.getHideNavigationConfig(str, appConfigCache));
        if (getHasHideNavigationConfig() && bdpTitleBar.getHideNavigationConfig()) {
            bdpTitleBar.setStyle(BdpTitleBar.Style.CUSTOM);
        }
        bdpTitleBar.setNavigationBarItemVisibilityConfig(appConfigHelper.getNavigationBarItemVisibilityConfig(str, appConfigCache));
        bdpTitleBar.setTransparentMode(appConfigHelper.getNavigationTransparentMode(str, appConfigCache));
        bdpTitleBar.setLightBackground(appConfigHelper.isLightBackground(str, appConfigCache));
        try {
            color = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(UIUtils.rgbaToFullARGBStr(appConfigHelper.getNavigationBarBackgroundColor(str, appConfigCache), "#000000"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pag.app17", "set3titbar", "java/lang/Exception", ProfileManager.VERSION);
            color = ResUtils.getColor(R.color.__res_0x7f0612fd);
        }
        bdpTitleBar.setTitleBarBackGroundColor(color);
        updateTitleBarLeftView(bdpTitleBar, false);
        bdpTitleBar.setMoreIconVisibility(((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).isTitleBarMoreMenuVisible());
        Pair<String, Boolean> titleText = AppConfigHelper.INSTANCE.getTitleText(str, appConfigCache);
        bdpTitleBar.setTitle(titleText.getFirst(), titleText.getSecond().booleanValue());
        secrecyUIRegisterOrNot(true, bdpTitleBar.getMoreIcon());
        if (getHasHideNavigationConfig() && bdpTitleBar.getHideNavigationConfig()) {
            bdpTitleBar.setFeedbackIconVisibility(false);
            bdpTitleBar.setCapsuleContainerVisibility(false);
        }
    }

    public final void setupTitleBarForLiveInteractTool(BdpTitleBar bdpTitleBar, String str) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        AppConfig appConfigCache = ((AbsPkgSource) this.appContext.getService(AbsPkgSource.class)).getAppConfigCache();
        bdpTitleBar.setStyle(BdpTitleBar.Style.DEFAULT);
        bdpTitleBar.setLeftViewState(BdpTitleBar.LeftViewState.NONE);
        bdpTitleBar.setLeftContainerVisibility(false);
        bdpTitleBar.setCapsuleContainerVisibility(false);
        this.mContentView.setCapsuleButtonType(1);
        this.mContentView.setCloseCapsuleForLiveInteract();
        AppConfigHelper appConfigHelper = AppConfigHelper.INSTANCE;
        if (StringsKt__StringsJVMKt.equals(appConfigHelper.getNavigationBarBackgroundColor(str, appConfigCache), "#F6F6F6", true)) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F6F6F6");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
        }
        bdpTitleBar.setTitleBarBackGroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        int iDip2px = DensityUtil.dip2px(bdpTitleBar.getContext(), 61.0f);
        ViewGroup.LayoutParams layoutParams = bdpTitleBar.i.getLayoutParams();
        layoutParams.height = iDip2px;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bdpTitleBar.i, layoutParams);
        Pair<String, String> titleAndSubTitle = appConfigHelper.getTitleAndSubTitle(str, appConfigCache);
        String mainTitle = titleAndSubTitle.getFirst();
        String subTitle = titleAndSubTitle.getSecond();
        Intrinsics.checkNotNullParameter(mainTitle, "mainTitle");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        bdpTitleBar.z.setVisibility(8);
        bdpTitleBar.A.setVisibility(8);
        Object systemService = bdpTitleBar.getContext().getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) systemService, R.layout.__res_0x7f0d057f, bdpTitleBar.C, false);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.btd);
        textView.setText(mainTitle);
        textView.setSingleLine(true);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bte);
        textView2.setText(subTitle);
        textView2.setSingleLine(true);
        bdpTitleBar.C.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        bdpTitleBar.C.setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateTitleBarLeftView(final com.bytedance.bdp.appbase.titlebar.BdpTitleBar r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.page.AppbrandSinglePage.updateTitleBarLeftView(com.bytedance.bdp.appbase.titlebar.BdpTitleBar, boolean):void");
    }

    public final void addBulletContainers(View view, BulletLocation bulletLocation) {
        int iIntValue;
        Integer numValueOf;
        if (view != null && bulletLocation != null) {
            int height = bulletLocation.getHeight();
            VerticalPosition verticalPosition = bulletLocation.getVerticalPosition();
            int[] iArr = WhenMappings.$EnumSwitchMapping$0;
            int i = iArr[verticalPosition.ordinal()];
            Integer numValueOf2 = null;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        int titleBarHeight = UIUtils.getTitleBarHeight(getContext());
                        Integer top = bulletLocation.getTop();
                        if (top != null) {
                            numValueOf = Integer.valueOf(top.intValue() + titleBarHeight);
                        } else {
                            numValueOf = null;
                        }
                        bulletLocation.setTop(numValueOf);
                        if (isTabPage()) {
                            int iDip2Px = (int) UIUtils.dip2Px(getContext(), 50.0f);
                            Integer bottom = bulletLocation.getBottom();
                            if (bottom != null) {
                                numValueOf2 = Integer.valueOf(bottom.intValue() + iDip2Px);
                            }
                            bulletLocation.setBottom(numValueOf2);
                        }
                        height = -1;
                    }
                } else if (isTabPage()) {
                    Integer bottom2 = bulletLocation.getBottom();
                    if (bottom2 != null) {
                        numValueOf2 = Integer.valueOf(bottom2.intValue() + ((int) UIUtils.dip2Px(getContext(), 50.0f)));
                    }
                    bulletLocation.setBottom(numValueOf2);
                }
            } else {
                Integer top2 = bulletLocation.getTop();
                if (top2 != null) {
                    numValueOf2 = Integer.valueOf(top2.intValue() + UIUtils.getTitleBarHeight(getContext()));
                }
                bulletLocation.setTop(numValueOf2);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(bulletLocation.getWidth(), height);
            layoutParams.leftMargin = bulletLocation.getLeft();
            int i2 = iArr[bulletLocation.getVerticalPosition().ordinal()];
            int iIntValue2 = 0;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        Integer top3 = bulletLocation.getTop();
                        if (top3 != null) {
                            iIntValue = top3.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        layoutParams.topMargin = iIntValue + this.mContentView.getTargetOffset();
                        Integer bottom3 = bulletLocation.getBottom();
                        if (bottom3 != null) {
                            iIntValue2 = bottom3.intValue();
                        }
                        layoutParams.bottomMargin = iIntValue2;
                        layoutParams.gravity = 80;
                    }
                } else {
                    Integer bottom4 = bulletLocation.getBottom();
                    if (bottom4 != null) {
                        iIntValue2 = bottom4.intValue();
                    }
                    layoutParams.bottomMargin = iIntValue2;
                    layoutParams.gravity = 80;
                }
            } else {
                Integer top4 = bulletLocation.getTop();
                if (top4 != null) {
                    iIntValue2 = top4.intValue();
                }
                layoutParams.topMargin = iIntValue2;
                layoutParams.gravity = 48;
                view.setTranslationY(this.mContentView.getTargetOffset());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            BdpPool.runOnMain(new ALambdaS536S0200000_11(view, this, 134));
            ConcurrentHashMap<View, BulletLocation> concurrentHashMap = this.mContentView.mBulletContainers;
            Intrinsics.checkNotNullExpressionValue(concurrentHashMap, "mContentView.mBulletContainers");
            concurrentHashMap.put(view, bulletLocation);
        }
    }

    public final void logBrandLogoShowEvent(final boolean z, final String str, final Boolean bool) {
        BdpPool.executeQuickly(new Function0<Unit>() { // from class: com.tt.miniapp.page.AppbrandSinglePage.logBrandLogoShowEvent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    r6 = this;
                    com.tt.miniapp.page.AppbrandSinglePage r0 = com.tt.miniapp.page.AppbrandSinglePage.this
                    java.lang.String r0 = r0.getMPagePath()
                    r2 = 2
                    r4 = 0
                    r3 = 0
                    if (r0 == 0) goto L23
                    com.tt.miniapp.page.AppbrandSinglePage r0 = com.tt.miniapp.page.AppbrandSinglePage.this
                    java.lang.String r1 = r0.getMPagePath()
                    com.tt.miniapp.page.AppbrandSinglePage r0 = com.tt.miniapp.page.AppbrandSinglePage.this
                    com.tt.miniapp.page.AppbrandViewWindowRoot r0 = r0.getAppBrandViewWindowRoot()
                    if (r0 == 0) goto Lda
                    java.lang.String r0 = r0.getCurrentPagePath()
                L1d:
                    boolean r0 = kotlin.text.StringsKt.equals$default(r1, r0, r4, r2, r3)
                    if (r0 == 0) goto Ld1
                L23:
                    com.tt.miniapp.page.AppbrandSinglePage r0 = com.tt.miniapp.page.AppbrandSinglePage.this
                    com.bytedance.bdp.appbase.titlebar.BdpTitleBar r0 = r0.getTitleBar()
                    com.bytedance.bdp.appbase.titlebar.BdpTitleBar$LeftViewState r1 = r0.getLeftViewState()
                    com.bytedance.bdp.appbase.titlebar.BdpTitleBar$LeftViewState r0 = com.bytedance.bdp.appbase.titlebar.BdpTitleBar.LeftViewState.COMPANY
                    if (r1 != r0) goto Ld1
                    com.tt.miniapp.page.AppbrandSinglePage r0 = com.tt.miniapp.page.AppbrandSinglePage.this
                    com.tt.miniapp.base.MiniAppContext r1 = r0.getAppContext()
                    java.lang.Class<com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource> r0 = com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource.class
                    com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
                    com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource r0 = (com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource) r0
                    com.bytedance.bdp.app.miniapp.pkg.config.AppConfig r0 = r0.getAppConfigCache()
                    if (r0 == 0) goto Ld7
                    java.lang.String r1 = r0.getEntryPath()
                L49:
                    com.tt.miniapp.page.AppbrandSinglePage r0 = com.tt.miniapp.page.AppbrandSinglePage.this
                    java.lang.String r0 = r0.getPagePath()
                    boolean r5 = kotlin.text.StringsKt.equals$default(r1, r0, r4, r2, r3)
                    com.tt.miniapp.page.AppbrandSinglePage r0 = com.tt.miniapp.page.AppbrandSinglePage.this
                    com.tt.miniapp.base.MiniAppContext r1 = r0.getAppContext()
                    java.lang.String r0 = "mp_brand_logo_show"
                    com.tt.miniapp.event.Event$Builder r2 = com.tt.miniapp.event.Event.builder(r0, r1, r3, r3)
                    java.lang.String r1 = "is_homepage"
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
                    r2.kv(r1, r0)
                    boolean r0 = r3
                    if (r0 == 0) goto Ld4
                    java.lang.String r1 = "bubble"
                L6e:
                    java.lang.String r0 = "logo_effect"
                    r2.kv(r0, r1)
                    com.tt.miniapp.page.AppbrandSinglePage r0 = com.tt.miniapp.page.AppbrandSinglePage.this
                    com.tt.miniapp.base.MiniAppContext r0 = r0.getAppContext()
                    com.bytedance.bdp.appbase.core.AppInfo r0 = r0.getAppInfo()
                    com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo r0 = r0.getMetaInfo()
                    if (r0 == 0) goto L8d
                    com.bytedance.bdp.appbase.base.launchcache.meta.TrustExtra r0 = r0.trustExtra()
                    if (r0 == 0) goto L8d
                    int r4 = r0.getLevel()
                L8d:
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
                    java.lang.String r0 = "mp_trust_level"
                    r2.kv(r0, r1)
                    java.lang.String r1 = "page_template"
                    java.lang.String r0 = r4
                    r2.kv(r1, r0)
                    java.lang.Boolean r1 = r5
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    java.lang.String r0 = "is_v3"
                    r2.kv(r0, r1)
                    com.tt.miniapp.page.AppbrandSinglePage r0 = com.tt.miniapp.page.AppbrandSinglePage.this
                    com.tt.miniapp.base.MiniAppContext r0 = r0.getAppContext()
                    com.bytedance.bdp.appbase.core.AppInfo r0 = r0.getAppInfo()
                    com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo r0 = r0.getMetaInfo()
                    if (r0 == 0) goto Lc8
                    com.bytedance.bdp.appbase.base.launchcache.meta.TrustExtra r0 = r0.trustExtra()
                    if (r0 == 0) goto Lc8
                    java.lang.String r3 = r0.getVersion()
                Lc8:
                    java.lang.String r0 = "version"
                    r2.kv(r0, r3)
                    r2.flush()
                Ld1:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                Ld4:
                    java.lang.String r1 = ""
                    goto L6e
                Ld7:
                    r1 = r3
                    goto L49
                Lda:
                    r0 = r3
                    goto L1d
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.page.AppbrandSinglePage.C2436411.invoke():java.lang.Object");
            }
        });
    }

    public final void exitInternal(BdpAppContext appContext, ExitReason exitReason, String exitReasonDesc) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(exitReason, "exitReason");
        Intrinsics.checkNotNullParameter(exitReasonDesc, "exitReasonDesc");
        ((MiniAppStatusService) appContext.getService(MiniAppStatusService.class)).setStopReason("click_close_btn");
        if (((ApiPermissionManager) appContext.getService(ApiPermissionManager.class)).onBackPressed(2, exitReason, exitReasonDesc) || ((ReenterGuideHelper) appContext.getService(ReenterGuideHelper.class)).onBackPressed(2, exitReason, exitReasonDesc)) {
            return;
        }
        ((LaunchScheduler) appContext.getService(LaunchScheduler.class)).tryFinishApp(2, exitReason, exitReasonDesc);
    }

    public final void showTrustEnterDialogIfNeed(ArrayList<String> arrayList, String mpName, final Boolean bool) throws Throwable {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(mpName, "mpName");
        String pageCode = null;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2525, null, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new View.OnClickListener() { // from class: com.tt.miniapp.page.AppbrandSinglePage.showTrustEnterDialogIfNeed.1
            public final void com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterDialogIfNeed$1__onClick$___twin___(View view) {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterDialogIfNeed$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public static void com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterDialogIfNeed$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2436461 viewOnClickListenerC2436461, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterDialogIfNeed$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2436461, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2436461.getClass().getName());
                    com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterDialogIfNeed$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2436461, view);
                }
            }

            public static void com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterDialogIfNeed$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2436461 viewOnClickListenerC2436461, View view) {
                String simpleName;
                viewOnClickListenerC2436461.com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterDialogIfNeed$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2436461.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.pag.AppbrandSinglePage$showTrustEnterDialogIfNeed$1", "com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterDialogIfNeed$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q72);
        CharSequence text = textView.getText();
        Intrinsics.checkNotNull(text, "null cannot be cast to non-null type kotlin.String");
        String str3 = (String) text;
        if (arrayList != null && arrayList.size() >= 1 && (str2 = arrayList.get(0)) != null) {
            str3 = str2;
        }
        textView.setText(StringsKt__StringsJVMKt.replace$default(str3, "mp_name", mpName, false, 4, (Object) null));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q71);
        CharSequence text2 = textView2.getText();
        Intrinsics.checkNotNull(text2, "null cannot be cast to non-null type kotlin.String");
        String str4 = (String) text2;
        if (arrayList != null && arrayList.size() >= 2 && (str = arrayList.get(1)) != null) {
            str4 = str;
        }
        textView2.setText(StringsKt__StringsJVMKt.replace$default(str4, "mp_name", mpName, false, 4, (Object) null));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getParent() != null) {
            ViewParent parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q70), new View.OnClickListener() { // from class: com.tt.miniapp.page.AppbrandSinglePage.showTrustEnterDialogIfNeed.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterDialogIfNeed$6_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterDialogIfNeed$6__onClick$___twin___(View view) {
                String pageCode2;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getParent() != null) {
                    ViewParent parent2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getParent();
                    Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                TrustEventHelper trustEventHelper = TrustEventHelper.INSTANCE;
                MiniAppContext appContext = this.getAppContext();
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    pageCode2 = this.getPageCode();
                } else {
                    pageCode2 = null;
                }
                trustEventHelper.mpDisclaimerCloseClick(appContext, pageCode2, bool);
            }

            public static void com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterDialogIfNeed$6_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2436476 viewOnClickListenerC2436476, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterDialogIfNeed$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2436476, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2436476.getClass().getName());
                    com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterDialogIfNeed$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2436476, view);
                }
            }

            public static void com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterDialogIfNeed$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2436476 viewOnClickListenerC2436476, View view) {
                String simpleName;
                viewOnClickListenerC2436476.com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterDialogIfNeed$6__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2436476.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.pag.AppbrandSinglePage$showTrustEnterDialogIfNeed$6", "com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterDialogIfNeed$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onMain();
        builder.delayed(2000L, TimeUnit.MILLISECONDS);
        builder.runnable(new ALambdaS832S0100000_1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 558));
        BdpPool.execute(builder.build());
        TrustEventHelper trustEventHelper = TrustEventHelper.INSTANCE;
        MiniAppContext miniAppContext = this.appContext;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            pageCode = getPageCode();
        }
        trustEventHelper.mpDisclaimerToastShow(miniAppContext, pageCode, bool);
    }

    public final void showTrustEnterBottomToastIfNeed(final DistrustUIType distrustUIType, ArrayList<String> arrayList, String mpName, final Boolean bool) throws Throwable {
        String str;
        Intrinsics.checkNotNullParameter(distrustUIType, "distrustUIType");
        Intrinsics.checkNotNullParameter(mpName, "mpName");
        String pageCode = null;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2524, null, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new View.OnClickListener() { // from class: com.tt.miniapp.page.AppbrandSinglePage.showTrustEnterBottomToastIfNeed.1
            public final void com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterBottomToastIfNeed$1__onClick$___twin___(View view) {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterBottomToastIfNeed$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public static void com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterBottomToastIfNeed$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2436441 viewOnClickListenerC2436441, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterBottomToastIfNeed$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2436441, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2436441.getClass().getName());
                    com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterBottomToastIfNeed$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2436441, view);
                }
            }

            public static void com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterBottomToastIfNeed$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2436441 viewOnClickListenerC2436441, View view) {
                String simpleName;
                viewOnClickListenerC2436441.com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterBottomToastIfNeed$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2436441.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.pag.AppbrandSinglePage$showTrustEnterBottomToastIfNeed$1", "com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterBottomToastIfNeed$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (distrustUIType == DistrustUIType.STRONG_BOTTOM_TOAST) {
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF7629");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q7y);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(getContext().getDrawable(R.drawable.__res_0x7f084712));
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q7x);
            if (textView != null) {
                textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            }
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q7w);
            if (imageView != null) {
                imageView.setColorFilter(new PorterDuffColorFilter(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, PorterDuff.Mode.SRC_ATOP));
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(getContext().getDrawable(R.drawable.__res_0x7f084710));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q7w);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: com.tt.miniapp.page.AppbrandSinglePage.showTrustEnterBottomToastIfNeed.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterBottomToastIfNeed$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterBottomToastIfNeed$2__onClick$___twin___(View view) {
                    String pageCode2;
                    ViewParent parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getParent();
                    if (parent != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    }
                    TrustEventHelper trustEventHelper = TrustEventHelper.INSTANCE;
                    MiniAppContext appContext = this.getAppContext();
                    DistrustUIType distrustUIType2 = distrustUIType;
                    if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        pageCode2 = this.getPageCode();
                    } else {
                        pageCode2 = null;
                    }
                    trustEventHelper.mpOrderReminderCloseClick(appContext, distrustUIType2, pageCode2, bool);
                }

                public static void com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterBottomToastIfNeed$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2436452 viewOnClickListenerC2436452, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterBottomToastIfNeed$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2436452, view);
                    } else {
                        OperateMonitor.onClick(view, viewOnClickListenerC2436452.getClass().getName());
                        com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterBottomToastIfNeed$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2436452, view);
                    }
                }

                public static void com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterBottomToastIfNeed$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2436452 viewOnClickListenerC2436452, View view) {
                    String simpleName;
                    viewOnClickListenerC2436452.com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterBottomToastIfNeed$2__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC2436452.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.pag.AppbrandSinglePage$showTrustEnterBottomToastIfNeed$2", "com_tt_miniapp_page_AppbrandSinglePage$showTrustEnterBottomToastIfNeed$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q7x);
        CharSequence text = textView2.getText();
        Intrinsics.checkNotNull(text, "null cannot be cast to non-null type kotlin.String");
        String str2 = (String) text;
        if (arrayList == null || arrayList.size() < 1 || (str = arrayList.get(0)) == null) {
            str = str2;
        }
        textView2.setText(StringsKt__StringsJVMKt.replace$default(str, "mp_name", mpName, false, 4, (Object) null));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 16.0f);
        layoutParams.leftMargin = iDip2Px;
        layoutParams.rightMargin = iDip2Px;
        layoutParams.bottomMargin = (int) UIUtils.dip2Px(getContext(), 140.0f);
        layoutParams.gravity = 80;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getParent() != null) {
            ViewParent parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        TrustEventHelper trustEventHelper = TrustEventHelper.INSTANCE;
        MiniAppContext miniAppContext = this.appContext;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            pageCode = getPageCode();
        }
        trustEventHelper.mpOrderReminderShow(miniAppContext, distrustUIType, pageCode, bool);
    }
}
