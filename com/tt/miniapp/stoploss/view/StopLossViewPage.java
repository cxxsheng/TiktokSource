package com.tt.miniapp.stoploss.view;

import X.C0WN4;
import X.C0XNL;
import android.app.Application;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBarHelper;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.processor.IWebApiProcessorV2;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.stoploss.StopLossEventReport;
import com.tt.miniapp.stoploss.StopLossService;
import com.tt.miniapp.titlebar.AppConfigHelper;
import com.tt.miniapp.titlemenu.MenuDialog;
import com.tt.miniapp.titlemenu.MenuService;
import com.tt.miniapp.titlemenu.item.FeedbackAndHelperMenuItem;
import com.tt.miniapp.util.PageUtil;
import com.tt.miniapp.view.lift.LiftLayout;
import com.tt.miniapp.view.webcore.BaseWebView;
import com.tt.miniapp.view.webcore.webclient.BaseWebViewClient;
import defpackage.v2;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class StopLossViewPage {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public final String baseUrl;
    public StopLossViewPageBase liftLayout;
    public final StopLossViewPageConfig pageConfig;

    public static final class Companion {
    }

    public static final class StopLossViewPageConfig {
        public final String content;
        public final int duration;
        public final String icon;
        public final String page;
        public final StopLossService.StopLossType stopLossType;
        public final String title;
        public final StopLossService.TriggerType triggerType;

        private Object[] getObjects() {
            return new Object[]{this.stopLossType, this.triggerType, Integer.valueOf(this.duration), this.title, this.content, this.icon, this.page};
        }

        public final StopLossViewPageConfig copy(StopLossService.StopLossType stopLossType, StopLossService.TriggerType triggerType, int i, String title, String content, String icon, String page) {
            Intrinsics.checkNotNullParameter(stopLossType, "stopLossType");
            Intrinsics.checkNotNullParameter(triggerType, "triggerType");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(page, "page");
            return new StopLossViewPageConfig(stopLossType, triggerType, i, title, content, icon, page);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof StopLossViewPageConfig) {
                return CheckNpe.checkEqual(((StopLossViewPageConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("StopLossViewPage$StopLossViewPageConfig:%s,%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final String getContent() {
            return this.content;
        }

        public final int getDuration() {
            return this.duration;
        }

        public final String getIcon() {
            return this.icon;
        }

        public final String getPage() {
            return this.page;
        }

        public final StopLossService.StopLossType getStopLossType() {
            return this.stopLossType;
        }

        public final String getTitle() {
            return this.title;
        }

        public final StopLossService.TriggerType getTriggerType() {
            return this.triggerType;
        }

        public StopLossViewPageConfig(StopLossService.StopLossType stopLossType, StopLossService.TriggerType triggerType, int i, String title, String content, String icon, String page) {
            Intrinsics.checkNotNullParameter(stopLossType, "stopLossType");
            Intrinsics.checkNotNullParameter(triggerType, "triggerType");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(page, "page");
            this.stopLossType = stopLossType;
            this.triggerType = triggerType;
            this.duration = i;
            this.title = title;
            this.content = content;
            this.icon = icon;
            this.page = page;
        }
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final StopLossViewPageConfig getPageConfig() {
        return this.pageConfig;
    }

    private final WebViewClient createWebViewClient() {
        return new BaseWebViewClient() { // from class: com.tt.miniapp.stoploss.view.StopLossViewPage.createWebViewClient.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                return com_tt_miniapp_stoploss_view_StopLossViewPage$createWebViewClient$1_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(this, webView, webResourceRequest);
            }

            public boolean com_tt_miniapp_stoploss_view_StopLossViewPage$createWebViewClient$1__shouldOverrideUrlLoading$___twin___(WebView webView, WebResourceRequest webResourceRequest) {
                String string;
                Uri url;
                if (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null || (string = url.toString()) == null) {
                    string = "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("url: ");
                sb.append(string);
                BdpLogger.d("StopLossService", StringBuilderCache.release(sb));
                if (!TextUtils.equals(string, StopLossViewPage.this.baseUrl) && !DebugUtil.debug()) {
                    BdpLogger.d("StopLossService", "error url schema");
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
            }

            public static boolean com_tt_miniapp_stoploss_view_StopLossViewPage$createWebViewClient$1_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_shouldOverrideUrlLoading(AnonymousClass1 anonymousClass1, WebView webView, WebResourceRequest webResourceRequest) {
                String string;
                if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
                    return anonymousClass1.com_tt_miniapp_stoploss_view_StopLossViewPage$createWebViewClient$1__shouldOverrideUrlLoading$___twin___(webView, webResourceRequest);
                }
                IWebApiProcessorV2 iWebApiProcessorV2BusinessMutiPlatformSafeCall = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall();
                Uri url = webResourceRequest.getUrl();
                if (url != null) {
                    string = url.toString();
                } else {
                    string = null;
                }
                boolean zShouldOverrideUrlLoading = iWebApiProcessorV2BusinessMutiPlatformSafeCall.shouldOverrideUrlLoading(webView, string);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(anonymousClass1.getClass().getCanonicalName());
                sb.append("@");
                sb.append(anonymousClass1.hashCode());
                StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
                sb2.append(!zShouldOverrideUrlLoading);
                sb2.append(" originUrl: ");
                sb2.append(url);
                StringBuilderCache.release(sb2);
                if (zShouldOverrideUrlLoading) {
                    return true;
                }
                if (url != null && TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, url.toString())) {
                    return true;
                }
                return anonymousClass1.com_tt_miniapp_stoploss_view_StopLossViewPage$createWebViewClient$1__shouldOverrideUrlLoading$___twin___(webView, webResourceRequest);
            }
        };
    }

    public final void hideFloatingCapsuleButton() {
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 661));
    }

    public final void showWithRemoveLoadingView() {
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 663));
    }

    public final boolean isShowing() {
        if (this.liftLayout.getParent() != null && this.liftLayout.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    private final BdpTitleBar initLossPageTitleBar() throws Resources.NotFoundException {
        BdpTitleBar.Companion companion = BdpTitleBar.Companion;
        Application applicationContext = this.appContext.getApplicationContext();
        ALambdaS895S0100000_11 aLambdaS895S0100000_11 = new ALambdaS895S0100000_11(this, 150);
        companion.getClass();
        BdpTitleBar bdpTitleBarLIZIZ = BdpTitleBar.Companion.LIZIZ(false, false, false, true, applicationContext, aLambdaS895S0100000_11);
        bdpTitleBarLIZIZ.setLeftViewState(BdpTitleBar.LeftViewState.NONE);
        bdpTitleBarLIZIZ.setCapsuleContainerVisibility(((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).isTitleBarMoreMenuVisible());
        return bdpTitleBarLIZIZ;
    }

    public final void closeInternal$miniapp_basic_release() {
        ((StopLossService) this.appContext.getService(StopLossService.class)).doReportLineUpStay(this.pageConfig.getPage(), StopLossEventReport.ExitType.USER_OUT);
        ((LaunchScheduler) this.appContext.getService(LaunchScheduler.class)).tryFinishApp(202);
    }

    public final void dismiss() {
        BdpLogger.d("StopLossService", "dismiss");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(((MiniAppViewService) this.appContext.getService(MiniAppViewService.class)).getMiniAppView().getStopLossPageContainer());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.liftLayout);
    }

    public final void onClickMore() {
        MenuDialog menuDialog = ((MenuService) this.appContext.getService(MenuService.class)).getMenuDialog();
        if (menuDialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(menuDialog);
        }
        Event.builder("mp_more_btn_click", this.appContext, null, null).flush();
        ((FavoriteService) this.appContext.getService(FavoriteService.class)).reportMoreClickWhenFavoriteGuideShow();
    }

    private final boolean canShowCompany() {
        AppbrandViewWindowBase topNormalViewWindow;
        AppbrandSinglePage currentPage;
        if (this.pageConfig.getTriggerType() == StopLossService.TriggerType.COLD || this.pageConfig.getTriggerType() == StopLossService.TriggerType.HOT || (topNormalViewWindow = ((MiniAppViewService) this.appContext.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow()) == null || (currentPage = topNormalViewWindow.getCurrentPage()) == null || currentPage.getPagePath() == null) {
            return true;
        }
        AppConfig appConfigCache = ((AbsPkgSource) this.appContext.getService(AbsPkgSource.class)).getAppConfigCache();
        if (appConfigCache == null) {
            return false;
        }
        if (StringsKt__StringsKt.isBlank(this.pageConfig.getPage()) || TextUtils.equals(appConfigCache.getEntryPath(), this.pageConfig.getPage()) || PageUtil.isTabPage(this.pageConfig.getPage(), appConfigCache)) {
            return true;
        }
        return false;
    }

    private final BaseWebView initLossPageWebView() throws JSONException {
        BaseWebView baseWebView = new BaseWebView(this.appContext.getApplicationContext());
        baseWebView.bindAppContext(this.appContext);
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(baseWebView, createWebViewClient());
        baseWebView.getSettings().setAllowFileAccess(false);
        baseWebView.getSettings().setAllowContentAccess(false);
        baseWebView.getSettings().setJavaScriptEnabled(true);
        baseWebView.addJavascriptInterface(new StopLossWebViewJsBridge(this.appContext, this), "ttJSCore");
        if (DebugUtil.isLocalTest()) {
            WebView.setWebContentsDebuggingEnabled(DebugUtil.isLocalTest());
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(baseWebView, this.baseUrl, DebugUtil.getDevRequestHeader());
            return baseWebView;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(baseWebView, this.baseUrl);
        return baseWebView;
    }

    private final void initView() throws Resources.NotFoundException {
        int color;
        StopLossViewPageBase stopLossViewPageBase = this.liftLayout;
        stopLossViewPageBase.updateView$miniapp_basic_release(initLossPageWebView(), initLossPageTitleBar().getRootView(), this);
        stopLossViewPageBase.setCapsuleButtonClickListener(new View.OnClickListener() { // from class: com.tt.miniapp.stoploss.view.StopLossViewPage$initView$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_stoploss_view_StopLossViewPage$initView$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_stoploss_view_StopLossViewPage$initView$1$1__onClick$___twin___(View view) {
                MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) this.this$0.getAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
                Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "appContext.getService(Mi…java).miniAppLaunchConfig");
                int capsuleButtonTypeWhenFloat = miniAppLaunchConfig.getCapsuleButtonTypeWhenFloat();
                if (capsuleButtonTypeWhenFloat != 1) {
                    if (capsuleButtonTypeWhenFloat != 2) {
                        if (capsuleButtonTypeWhenFloat == 3) {
                            BdpLogger.d("StopLossService", "float: onClickFeedback");
                            new FeedbackAndHelperMenuItem(this.this$0.getAppContext()).onItemClick();
                            return;
                        }
                        return;
                    }
                    BdpLogger.d("StopLossService", "float: onClickMore");
                    this.this$0.onClickMore();
                    return;
                }
                BdpLogger.d("StopLossService", "float: onClickClose");
                this.this$0.closeInternal$miniapp_basic_release();
            }

            public static void com_tt_miniapp_stoploss_view_StopLossViewPage$initView$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(StopLossViewPage$initView$1$1 stopLossViewPage$initView$1$1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_stoploss_view_StopLossViewPage$initView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(stopLossViewPage$initView$1$1, view);
                } else {
                    OperateMonitor.onClick(view, stopLossViewPage$initView$1$1.getClass().getName());
                    com_tt_miniapp_stoploss_view_StopLossViewPage$initView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(stopLossViewPage$initView$1$1, view);
                }
            }

            public static void com_tt_miniapp_stoploss_view_StopLossViewPage$initView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(StopLossViewPage$initView$1$1 stopLossViewPage$initView$1$1, View view) {
                String simpleName;
                stopLossViewPage$initView$1$1.com_tt_miniapp_stoploss_view_StopLossViewPage$initView$1$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(stopLossViewPage$initView$1$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.sto33.v.StopLossViewPage$initView$1$1", "com_tt_miniapp_stoploss_view_StopLossViewPage$initView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        BdpTitleBar titleBar$miniapp_basic_release = this.liftLayout.getTitleBar$miniapp_basic_release();
        if (titleBar$miniapp_basic_release != null) {
            BdpTitleBarHelper.INSTANCE.configTitleBarWithHeight(titleBar$miniapp_basic_release.getContext(), titleBar$miniapp_basic_release.getRootView(), titleBar$miniapp_basic_release.getStatusBarContainer());
            if (canShowCompany()) {
                titleBar$miniapp_basic_release.setCompanyIcon(this.appContext.getAppInfo().getIcon());
                titleBar$miniapp_basic_release.setLeftViewState(BdpTitleBar.LeftViewState.COMPANY);
            } else if (this.pageConfig.getTriggerType() == StopLossService.TriggerType.ROUTE_NAVIGATE_TO) {
                titleBar$miniapp_basic_release.setLeftViewState(BdpTitleBar.LeftViewState.BACK);
            } else {
                titleBar$miniapp_basic_release.setLeftViewState(BdpTitleBar.LeftViewState.NONE);
            }
            titleBar$miniapp_basic_release.setLightBackgroundListener(new LiftLayout.LiftLayoutIsLightBackgroundListener());
            AppConfig appConfigCache = ((AbsPkgSource) this.appContext.getService(AbsPkgSource.class)).getAppConfigCache();
            if (appConfigCache != null) {
                String page = this.pageConfig.getPage();
                if (!(!StringsKt__StringsKt.isBlank(page)) || page == null) {
                    page = appConfigCache.getEntryPath();
                }
                AppConfigHelper appConfigHelper = AppConfigHelper.INSTANCE;
                titleBar$miniapp_basic_release.setStyle(appConfigHelper.getNavigationStyle(page, appConfigCache));
                titleBar$miniapp_basic_release.setNavigationBarItemVisibilityConfig(appConfigHelper.getNavigationBarItemVisibilityConfig(page, appConfigCache));
                titleBar$miniapp_basic_release.setTransparentMode(appConfigHelper.getNavigationTransparentMode(page, appConfigCache));
                titleBar$miniapp_basic_release.setLightBackground(appConfigHelper.isLightBackground(page, appConfigCache));
                try {
                    color = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(UIUtils.rgbaToFullARGBStr(appConfigHelper.getNavigationBarBackgroundColor(page, appConfigCache), "#000000"));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.sto33.v.sto34", "inv", "java/lang/Exception", ProfileManager.VERSION);
                    color = ResUtils.getColor(R.color.__res_0x7f0612fd);
                }
                titleBar$miniapp_basic_release.setTitleBarBackGroundColor(color);
                titleBar$miniapp_basic_release.setMoreIconVisibility(((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).isTitleBarMoreMenuVisible());
                Pair<String, Boolean> titleText = AppConfigHelper.INSTANCE.getTitleText(page, appConfigCache);
                titleBar$miniapp_basic_release.setTitle(titleText.getFirst(), titleText.getSecond().booleanValue());
            }
        }
    }

    public final void onClickCompany() {
        AppConfig appConfigCache = ((AbsPkgSource) this.appContext.getService(AbsPkgSource.class)).getAppConfigCache();
        if (this.pageConfig.getStopLossType() == StopLossService.StopLossType.LINEUP) {
            if ((this.pageConfig.getTriggerType() == StopLossService.TriggerType.ROUTE_OTHER || this.pageConfig.getTriggerType() == StopLossService.TriggerType.ROUTE_NAVIGATE_TO) && appConfigCache != null && this.pageConfig.getPage().length() > 0 && !TextUtils.isEmpty(appConfigCache.getEntryPath()) && !TextUtils.equals(appConfigCache.getEntryPath(), this.pageConfig.getPage())) {
                ((StopLossService) this.appContext.getService(StopLossService.class)).notifyCancelOfLineUp(this.pageConfig.getPage());
                dismiss();
                ((MiniAppViewService) this.appContext.getService(MiniAppViewService.class)).getViewWindowRoot().reLaunchByUrl(appConfigCache.getEntryPath(), null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void show() {
        /*
            r6 = this;
            boolean r0 = r6.isShowing()
            java.lang.String r5 = "StopLossService"
            r4 = 0
            r3 = 1
            if (r0 == 0) goto L14
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r0 = "isShowing, skip duplicate invoke"
            r1[r4] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r5, r1)
            return
        L14:
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r0 = "show"
            r1[r4] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r5, r1)
            r6.initView()
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r6.appContext
            java.lang.Class<com.tt.miniapp.page.MiniAppViewService> r0 = com.tt.miniapp.page.MiniAppViewService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.tt.miniapp.page.MiniAppViewService r0 = (com.tt.miniapp.page.MiniAppViewService) r0
            com.tt.miniapp.page.MiniAppView r0 = r0.getMiniAppView()
            android.widget.FrameLayout r2 = r0.getStopLossPageContainer()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r2)
            com.tt.miniapp.stoploss.view.StopLossViewPageBase r0 = r6.liftLayout
            com.bytedance.bdp.bdpbase.util.UIUtils.removeParentView(r0)
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "initView triggerType: "
            r1.append(r0)
            com.tt.miniapp.stoploss.view.StopLossViewPage$StopLossViewPageConfig r0 = r6.pageConfig
            com.tt.miniapp.stoploss.StopLossService$TriggerType r0 = r0.getTriggerType()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3[r4] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r5, r3)
            com.tt.miniapp.stoploss.view.StopLossViewPage$StopLossViewPageConfig r0 = r6.pageConfig
            com.tt.miniapp.stoploss.StopLossService$TriggerType r1 = r0.getTriggerType()
            com.tt.miniapp.stoploss.StopLossService$TriggerType r0 = com.tt.miniapp.stoploss.StopLossService.TriggerType.COLD
            if (r1 == r0) goto L8b
            com.tt.miniapp.stoploss.view.StopLossViewPage$StopLossViewPageConfig r0 = r6.pageConfig
            com.tt.miniapp.stoploss.StopLossService$TriggerType r1 = r0.getTriggerType()
            com.tt.miniapp.stoploss.StopLossService$TriggerType r0 = com.tt.miniapp.stoploss.StopLossService.TriggerType.HOT
            if (r1 == r0) goto L8b
            com.tt.miniapp.stoploss.view.StopLossViewPage$StopLossViewPageConfig r0 = r6.pageConfig
            java.lang.String r3 = r0.getPage()
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r6.appContext
            java.lang.Class<com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource> r0 = com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource r0 = (com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource) r0
            com.bytedance.bdp.app.miniapp.pkg.config.AppConfig r0 = r0.getAppConfigCache()
            if (r0 == 0) goto Lb4
            java.lang.String r0 = r0.getEntryPath()
        L85:
            boolean r0 = android.text.TextUtils.equals(r3, r0)
            if (r0 == 0) goto L8c
        L8b:
            r4 = 1
        L8c:
            com.tt.miniapp.stoploss.view.StopLossViewPageBase r1 = r6.liftLayout
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r6.appContext
            r1.setupConfig$miniapp_basic_release(r0, r4)
            com.tt.miniapp.stoploss.view.StopLossViewPageBase r0 = r6.liftLayout
            r2.addView(r0)
            com.tt.miniapp.stoploss.view.StopLossViewPage$StopLossViewPageConfig r0 = r6.pageConfig
            com.tt.miniapp.stoploss.StopLossService$TriggerType r1 = r0.getTriggerType()
            com.tt.miniapp.stoploss.StopLossService$TriggerType r0 = com.tt.miniapp.stoploss.StopLossService.TriggerType.ROUTE_NAVIGATE_TO
            if (r1 != r0) goto Lb3
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r6.appContext
            android.app.Application r1 = r0.getApplicationContext()
            int r0 = com.tt.miniapphost.util.UIUtils.getSlideInAnimation()
            android.view.animation.Animation r0 = android.view.animation.AnimationUtils.loadAnimation(r1, r0)
            r2.startAnimation(r0)
        Lb3:
            return
        Lb4:
            r0 = 0
            goto L85
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.stoploss.view.StopLossViewPage.show():void");
    }

    public StopLossViewPage(BdpAppContext appContext, StopLossViewPageConfig pageConfig) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(pageConfig, "pageConfig");
        this.appContext = appContext;
        this.pageConfig = pageConfig;
        this.baseUrl = "https://ma.zijieapi.com/developer_stability/stop_loss_page";
        this.liftLayout = new StopLossViewPageBase(appContext.getApplicationContext());
    }
}
