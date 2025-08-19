package com.tt.miniapp.view.webcore;

import X.C0XNL;
import X.InterfaceC472760IZb;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedance.unisus.unicorn.UniApp;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.debug.PerformanceService;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.event.PluginRouteRecorder;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.lineup.LineUpService;
import com.tt.miniapp.manager.netapi.impl.RobotAuditPathRequest;
import com.tt.miniapp.monitor.DomReadyInfo;
import com.tt.miniapp.monitor.performance.PerfMonitor;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.timeline.TLPoint;
import com.tt.miniapphost.util.TimeMeter;
import defpackage.v2;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS156S0101000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class NativeNestWebViewLoadBase extends BaseRenderView {
    public static final Companion Companion = new Companion();
    public DomReadyInfo domReadyInfo;
    public boolean hasSendLineUpData;
    public final AtomicBoolean hasSetRouteParams;
    public boolean isLCPHit;
    public final Lazy isLineUpPage$delegate;
    public final Lazy isWebViewEnableTrace$delegate;
    public PuppetValue<ErrorCodeEvent> mInspectSuspend;
    public final TimeMeter mPageLoadStartTime;
    public final PerformanceService mPerformanceService;
    public final NestWebView mWebView;
    public final MiniAppContext miniAppContext;
    public final PageRouteParams routeParams;

    public static final class Companion {
    }

    public boolean com_tt_miniapp_view_webcore_NativeNestWebViewLoadBase__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_webcore_NativeNestWebViewLoadBase_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final DomReadyInfo getDomReadyInfo() {
        return this.domReadyInfo;
    }

    public final boolean isLCPHit() {
        return this.isLCPHit;
    }

    private final String getMPageContent() {
        return this.routeParams.getPath();
    }

    private final String getMPageQuery() {
        return this.routeParams.getQuery();
    }

    public final long getLoadingStatusCode() {
        return this.mWebView.getLoadingStatusCode();
    }

    public final String getMOpenType() {
        return this.routeParams.routeType.name;
    }

    public final String getMPageUrl() {
        return this.routeParams.url;
    }

    public final String getOpenType() {
        return getMOpenType();
    }

    public final String getPageFrameUrl() {
        return this.mWebView.getPageFrameUrl();
    }

    public final int getWebViewId() {
        return this.mWebView.webviewId;
    }

    public final boolean isTTWebView() {
        return this.mWebView.isTTWebView();
    }

    public final void startInspectIfNeed() {
        getDebugger().LIZ();
    }

    public boolean isDomReady() {
        DomReadyInfo domReadyInfo = this.domReadyInfo;
        if (domReadyInfo != null) {
            return domReadyInfo.isDomReady;
        }
        return false;
    }

    public final boolean isLineUpPage() {
        return ((Boolean) this.isLineUpPage$delegate.getValue()).booleanValue();
    }

    public final boolean isWebViewEnableTrace() {
        return ((Boolean) this.isWebViewEnableTrace$delegate.getValue()).booleanValue();
    }

    public final void onInspectReady() {
        PuppetValue<ErrorCodeEvent> puppetValue = this.mInspectSuspend;
        if (puppetValue != null) {
            puppetValue.resume(null);
        }
        this.mInspectSuspend = null;
    }

    private final void sendLineUpDataToWeb() {
        Chain.Companion.create().asMulti().appendJoin(new ALambdaS948S0100000_11(this, 641)).appendJoin(new ALambdaS948S0100000_11(this, 642)).combine(AFLambdaS424S0000000_11.get$arr$(225)).map(new ALambdaS948S0100000_11(this, 643)).start();
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public void onDestroy() {
        super.onDestroy();
        WebPageCache.pageDestroy(this.mWebView.webviewId);
        if (isLineUpPage() && !((LineUpService) this.miniAppContext.getService(LineUpService.class)).isPageLineUpSuc(getMPageUrl())) {
            ((LineUpService) this.miniAppContext.getService(LineUpService.class)).notifyCancelOfLine(getMPageUrl());
        }
    }

    public final void onWebviewReady() {
        logInfo("#onWebviewReady");
        ((PageTimeline) this.mApp.getService(PageTimeline.class)).setRenderViewReady(getRouteId(), true);
        ((LaunchScheduler) this.mApp.getService(LaunchScheduler.class)).onRenderViewReady();
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public void onViewPause() {
        ((JsRuntimeService) this.miniAppContext.getService(JsRuntimeService.class)).webviewEvent(getWebViewId(), UniApp.WebViewEvent.PAUSE);
        if (this.isResumed) {
            WebPageCache.disablePendingPreloadWebPage(this.mWebView.webviewId);
        }
        super.onViewPause();
        WebPageCache.enterBackground(this.mWebView.webviewId);
        if (isLineUpPage() && !((LineUpService) this.miniAppContext.getService(LineUpService.class)).isPageLineUpSuc(getMPageUrl())) {
            this.mWebView.waitHtmlReady().map(new ALambdaS948S0100000_11(this, 638)).start();
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public void setupRouter() {
        if (!this.hasSetRouteParams.compareAndSet(false, true)) {
            return;
        }
        String mOpenType = getMOpenType();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#updateArgument openType[");
        sb.append(mOpenType);
        sb.append("] pageUrl[");
        sb.append(getMPageUrl());
        sb.append(']');
        logInfo(StringBuilderCache.release(sb));
        InnerEventHelper.mpPageLoadStart(this.mApp, getMPageContent(), "standard");
        BdpLogger.i("important_key_log", "updateArgument bridgeOptAb");
        sendOnAppRoute(mOpenType);
        this.mWebView.waitNativeMessagePort().map(new ALambdaS230S1100000_11(this, mOpenType, 116)).start();
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public void onViewResume() {
        MiniAppMetaInfo miniAppMetaInfo;
        Map map;
        Set set;
        super.onViewResume();
        ((JsRuntimeService) this.miniAppContext.getService(JsRuntimeService.class)).webviewEvent(this.mWebView.webviewId, UniApp.WebViewEvent.RESUME);
        WebPageCache.enterForeground(this.mWebView.webviewId);
        if (!this.isLCPHit && !this.mWebView.hasError()) {
            WebPageCache.enablePendingPreloadWebPage(this.mWebView.webviewId);
        }
        if (isLineUpPage() && !((LineUpService) this.miniAppContext.getService(LineUpService.class)).isPageLineUpSuc(getMPageUrl())) {
            this.mWebView.waitHtmlReady().map(new ALambdaS948S0100000_11(this, 639)).start();
        }
        MetaInfo metaInfo = this.miniAppContext.getAppInfo().getMetaInfo();
        if ((metaInfo instanceof MiniAppMetaInfo) && (miniAppMetaInfo = (MiniAppMetaInfo) metaInfo) != null && (map = (Map) miniAppMetaInfo.LJJJLL.getValue()) != null && (set = (Set) map.get(this.routeParams.getPath())) != null && set.contains(UGCMonitor.TYPE_VIDEO)) {
            Chain<ErrorCodeEvent> chainWaitHtmlReady = this.mWebView.waitHtmlReady();
            chainWaitHtmlReady.runOnMain();
            chainWaitHtmlReady.map(new ALambdaS948S0100000_11(this, 640)).start();
        }
    }

    public final void logInfo(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.mWebView.logInfo("NativeNestWebViewLoadBase", msg);
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public void setRenderOverScrollMode(int i) {
        BdpPool.postMain(new ALambdaS156S0101000_11(this, i, 17));
    }

    public final void foregroundEvalJs(String script) {
        Intrinsics.checkNotNullParameter(script, "script");
        if (this.isDestroyed) {
            return;
        }
        Chain<N> chainWaitIfAbsent = Chain.Companion.create().waitIfAbsent(WebPageCache.getWebPagePublishAuditor(this.mWebView.webviewId));
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onMainUrgent();
        builder.nonCancel();
        chainWaitIfAbsent.runOnTask(builder);
        chainWaitIfAbsent.join(new ALambdaS230S1100000_11(this, script, 115)).start();
    }

    public void initView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.mPerformanceService.isHitPerformanceCollectSample(PerfMonitor.MonitorType.WEBVIEW)) {
            this.mWebView.getTtPerfWebBridge().bindContext(this.mApp);
        }
        addView(this.mWebView, new FrameLayout.LayoutParams(-1, -1));
        this.mWebView.setWebChromeClient(new WebChromeClient() { // from class: com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase.initView.1
            public int errorUploadCount;

            @Override // android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                Intrinsics.checkNotNullParameter(consoleMessage, "consoleMessage");
                if (consoleMessage.messageLevel() == ConsoleMessage.MessageLevel.ERROR) {
                    int i = this.errorUploadCount + 1;
                    this.errorUploadCount = i;
                    if (i < 10) {
                        try {
                            String str = consoleMessage.message() + " at line:" + consoleMessage.lineNumber() + " source:" + consoleMessage.sourceId();
                            int launchProgress = ((LaunchScheduler) NativeNestWebViewLoadBase.this.mApp.getService(LaunchScheduler.class)).getLaunchProgress();
                            NativeNestWebViewLoadBase.this.logError("#onConsoleMessage (web_view_error) progress=" + launchProgress + " detail=" + str, null);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.tt.m.v.web8.NativeNestWebViewLoadBase$initView$1", "ocon39me", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
                return super.onConsoleMessage(consoleMessage);
            }
        });
    }

    public final void onLargestContentfulPaint(long j) {
        if (this.isResumed) {
            WebPageCache.disablePendingPreloadWebPage(this.mWebView.webviewId);
        }
        this.mWebView.onLCP();
        this.isLCPHit = true;
        ((JsRuntimeService) this.miniAppContext.getService(JsRuntimeService.class)).webviewEvent(getWebViewId(), UniApp.WebViewEvent.LCP);
        if (this.mPerformanceService.isHitPerformanceCollectSample(PerfMonitor.MonitorType.WEBVIEW)) {
            this.mPerformanceService.observeWebViewPerformance(this.mWebView);
        }
    }

    public void initBase(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        logInfo("#initBase");
        this.mWebView.waitHtmlReady().map(new ALambdaS948S0100000_11(this, 633)).join(new ALambdaS948S0100000_11(this, 635)).map(new ALambdaS948S0100000_11(this, 636)).join(new ALambdaS948S0100000_11(this, 637)).certain(new ALambdaS998S0100000_11(this, 86)).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void sendOnAppRoute(java.lang.String r13) {
        /*
            r12 = this;
            java.lang.String r0 = "openType"
            r5 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = r12.isDestroyed
            if (r0 == 0) goto L25
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "#sendOnAppRoute (return: webview is destroyed) openType="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.Throwable r1 = new java.lang.Throwable
            java.lang.String r0 = "stack"
            r1.<init>(r0)
            r12.logError(r2, r1)
            return
        L25:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "#sendOnAppRoute openType="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r12.logInfo(r0)
            com.tt.miniapp.base.MiniAppContext r1 = r12.miniAppContext
            java.lang.Class<com.tt.miniapp.lineup.LineUpService> r0 = com.tt.miniapp.lineup.LineUpService.class
            com.bytedance.bdp.appbase.context.service.ContextService r1 = r1.getService(r0)
            com.tt.miniapp.lineup.LineUpService r1 = (com.tt.miniapp.lineup.LineUpService) r1
            java.lang.String r0 = r12.getMPageUrl()
            boolean r1 = r1.isPageLineUpSuc(r0)
            java.lang.String r3 = "navigateBack"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r3)
            r2 = 1
            if (r0 != 0) goto Lf4
            boolean r0 = r12.isLineUpPage()
            if (r0 == 0) goto Lf4
            if (r1 != 0) goto Lf4
            r8 = 1
        L5c:
            java.lang.String r0 = "appLaunch"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto Lf1
            if (r8 == 0) goto La0
            java.lang.String r0 = "#sendOnAppRoute (hide loading: needLineUp)"
            r12.logInfo(r0)
            kotlin.jvm.internal.ALambdaS842S0100000_11 r1 = new kotlin.jvm.internal.ALambdaS842S0100000_11
            r0 = 685(0x2ad, float:9.6E-43)
            r1.<init>(r12, r0)
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.runOnMain(r1)
        L75:
            boolean r0 = r12.hasSendLineUpData
            if (r0 != 0) goto La0
            r12.hasSendLineUpData = r2
            r12.sendLineUpDataToWeb()
            com.tt.miniapp.base.MiniAppContext r1 = r12.miniAppContext
            java.lang.Class<com.tt.miniapp.jsbridge.JscCoreService> r0 = com.tt.miniapp.jsbridge.JscCoreService.class
            com.bytedance.bdp.appbase.context.service.ContextService r2 = r1.getService(r0)
            com.tt.miniapp.jsbridge.JscCoreService r2 = (com.tt.miniapp.jsbridge.JscCoreService) r2
            java.lang.String r1 = r12.getMPageUrl()
            int r0 = r12.getWebViewId()
            r2.sendLineUpDataToJsc(r1, r0, r5)
            com.tt.miniapp.base.MiniAppContext r1 = r12.miniAppContext
            java.lang.Class<com.tt.miniapp.lineup.LineUpService> r0 = com.tt.miniapp.lineup.LineUpService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.tt.miniapp.lineup.LineUpService r0 = (com.tt.miniapp.lineup.LineUpService) r0
            r0.reportLineUpStart()
        La0:
            java.lang.String r2 = "reLaunch"
            java.lang.String r1 = "redirectTo"
            java.lang.String r0 = "navigateTo"
            java.lang.String[] r0 = new java.lang.String[]{r0, r3, r2, r1}
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            boolean r0 = r0.contains(r5)
            if (r0 == 0) goto Lc5
            com.tt.miniapp.base.MiniAppContext r1 = r12.miniAppContext
            java.lang.Class<com.tt.miniapp.business.ui.InnerConfigNaviToolStatusUiService> r0 = com.tt.miniapp.business.ui.InnerConfigNaviToolStatusUiService.class
            com.bytedance.bdp.appbase.context.service.ContextService r1 = r1.getService(r0)
            com.tt.miniapp.business.ui.InnerConfigNaviToolStatusUiService r1 = (com.tt.miniapp.business.ui.InnerConfigNaviToolStatusUiService) r1
            int r0 = r12.getWebViewId()
            r1.onAppRoute(r0)
        Lc5:
            com.tt.miniapp.jsbridge.RouteData r2 = new com.tt.miniapp.jsbridge.RouteData
            int r3 = r12.getWebViewId()
            java.lang.String r4 = r12.getMPageUrl()
            com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType r6 = com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType.WEB
            com.tt.miniapp.view.webcore.NestWebView r0 = r12.mWebView
            java.lang.String r7 = r0.getRouteId()
            long r9 = java.lang.System.currentTimeMillis()
            r11 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r11)
            com.tt.miniapp.base.MiniAppContext r1 = r12.miniAppContext
            java.lang.Class<com.tt.miniapp.jsbridge.JscCoreService> r0 = com.tt.miniapp.jsbridge.JscCoreService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.tt.miniapp.jsbridge.JscCoreService r0 = (com.tt.miniapp.jsbridge.JscCoreService) r0
            com.bytedance.bdp.appbase.chain.Chain r0 = r0.sendOnAppRoute(r2)
            r0.start()
            return
        Lf1:
            if (r8 == 0) goto La0
            goto L75
        Lf4:
            r8 = 0
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase.sendOnAppRoute(java.lang.String):void");
    }

    public final void onDOMReady(DomReadyInfo domReadyInfo) {
        String strRelease;
        this.domReadyInfo = domReadyInfo;
        SchemaInfo.VersionType versionType = this.mApp.getAppInfo().getVersionType();
        boolean zEquals = TextUtils.equals(getMOpenType(), "appLaunch");
        AppConfig appConfigCache = ((AbsPkgSource) this.miniAppContext.getService(AbsPkgSource.class)).getAppConfigCache();
        Intrinsics.checkNotNull(appConfigCache);
        BdpAppContext bdpAppContext = this.mApp;
        String mPageContent = getMPageContent();
        TTWebViewService tTWebViewService = (TTWebViewService) this.mApp.getService(TTWebViewService.class);
        String mPageContent2 = getMPageContent();
        if (mPageContent2 == null) {
            mPageContent2 = "";
        }
        InnerEventHelper.mpPageLoadResult(bdpAppContext, mPageContent, zEquals ? 1 : 0, tTWebViewService.getDependence(appConfigCache, mPageContent2), isTTWebView(), getMPageQuery(), "standard", "success", TimeMeter.stop(this.mPageLoadStartTime), CharacterUtils.empty(), versionType);
        ((PerformanceService) this.mApp.getService(PerformanceService.class)).completePageRender(getMPageUrl());
        if (RobotAuditPathRequest.shouldRequestRobotAudit(versionType)) {
            if (TextUtils.isEmpty(getMPageQuery())) {
                strRelease = getMPageContent();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getMPageContent());
                sb.append('?');
                sb.append(getMPageQuery());
                strRelease = StringBuilderCache.release(sb);
            }
            RobotAuditPathRequest.requestRobotAudit(this.mApp.getAppInfo().getAppId(), strRelease);
        }
        MpTimeLineReporterService mpTimeLineReporterService = (MpTimeLineReporterService) this.mApp.getService(MpTimeLineReporterService.class);
        for (TLPoint tLPoint : this.mWebView.tlPointCache.getPoints()) {
            mpTimeLineReporterService.addPoint(tLPoint.name, tLPoint.timestamp, tLPoint.cpuTime, tLPoint.extra);
        }
        String pluginName = PluginFileManager.getPluginName(getMPageUrl());
        if (!TextUtils.isEmpty(pluginName) && !zEquals) {
            InnerEventHelper.pluginSubPageLoadResult(this.mApp, pluginName, 1, "success", PluginRouteRecorder.INSTANCE.getRouteDuration(getRouteId()), "webview");
        }
    }

    public final void logError(String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (th == null) {
            this.mWebView.logError("NativeNestWebViewLoadBase", msg);
        } else {
            this.mWebView.logError("NativeNestWebViewLoadBase", msg, th);
        }
    }

    public static boolean com_tt_miniapp_view_webcore_NativeNestWebViewLoadBase_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(NativeNestWebViewLoadBase nativeNestWebViewLoadBase, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(nativeNestWebViewLoadBase.com_tt_miniapp_view_webcore_NativeNestWebViewLoadBase__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, nativeNestWebViewLoadBase);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.web8.NativeNestWebViewLoadBase", "com_tt_miniapp_view_webcore_NativeNestWebViewLoadBase_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeNestWebViewLoadBase(MiniAppContext miniAppContext, InterfaceC472760IZb debugger, NestWebView webView, PageRouteParams routeParams, AppbrandViewWindowBase.LoadingViewDelegate loadingViewDelegate) {
        super(miniAppContext, debugger, loadingViewDelegate);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
        Intrinsics.checkNotNullParameter(debugger, "debugger");
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(routeParams, "routeParams");
        this.miniAppContext = miniAppContext;
        this.mWebView = webView;
        PageRouteParams routeParams2 = webView.getRouteParams();
        this.routeParams = routeParams2 != null ? routeParams2 : routeParams;
        this.isLineUpPage$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 683));
        this.mPerformanceService = (PerformanceService) miniAppContext.getService(PerformanceService.class);
        this.isWebViewEnableTrace$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 684));
        this.hasSetRouteParams = new AtomicBoolean(false);
    }
}
