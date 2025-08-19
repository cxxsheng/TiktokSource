package com.tt.miniapp.monitor;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.SystemClock;
import android.util.ArrayMap;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.media.MediaService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.report.usability.UsabilityReportService;
import com.tt.miniapp.report.usability.model.DiagnoseType;
import com.tt.miniapp.util.BlankViewUtil;
import com.tt.miniapp.util.NetUtil;
import com.tt.miniapp.view.webcore.BaseWebView;
import com.tt.miniapp.view.webcore.NativeNestWebView;
import com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase;
import com.tt.miniapp.view.webcore.NestWebView;
import com.tt.miniapphost.util.JsonBuilder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS101S0100100_11;
import kotlin.jvm.internal.ALambdaS109S1300000_11;
import kotlin.jvm.internal.ALambdaS172S0400000_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS71S0500000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class WebViewBlankDetector {
    public static final Companion Companion = new Companion();
    public static final Object mLock = new Object();
    public ArrayMap<String, Integer> mDetectedRecord = new ArrayMap<>();
    public final Lazy detectorConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(566));

    @JvmStatic
    public static final Chain<BlankViewUtil.DetectResult> detectBlankView(BdpAppContext bdpAppContext) {
        return Companion.detectBlankView(bdpAppContext);
    }

    @JvmStatic
    public static final Chain<BlankViewUtil.DetectResult> detectBlankView(BdpAppContext bdpAppContext, View view, AppbrandSinglePage appbrandSinglePage, BlankViewUtil.DetectorConfig detectorConfig, BlankViewUtil.DetectResult detectResult) {
        return Companion.detectBlankView(bdpAppContext, view, appbrandSinglePage, detectorConfig, detectResult);
    }

    private final BlankViewUtil.DetectorConfig getDetectorConfig() {
        return (BlankViewUtil.DetectorConfig) this.detectorConfig$delegate.getValue();
    }

    public final void cleanDetectedRecord() {
        synchronized (this.mDetectedRecord) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_clear(this.mDetectedRecord);
        }
    }

    public static final class Companion {
        @JvmStatic
        public final Chain<BlankViewUtil.DetectResult> detectBlankView(BdpAppContext appContext) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            if (Build.VERSION.SDK_INT >= 26) {
                int[] iArr = {0, 0};
                Chain<Object> chainCreate = Chain.Companion.create();
                chainCreate.runOnMain();
                return chainCreate.join(new ALambdaS587S0200000_11(appContext, iArr, 250)).join(new ALambdaS587S0200000_11(iArr, appContext, 251));
            }
            return Chain.Companion.create().map(AFLambdaS424S0000000_11.get$arr$(211));
        }

        public final Chain<Bitmap> getScreenshotFromMainThread(BdpAppContext appContext, BlankViewUtil.DetectResult detectResult) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(detectResult, "detectResult");
            AbsentValue absentValue = new AbsentValue();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.trace("screenshot start");
            chainCreate.runOnMain();
            return chainCreate.map(new ALambdaS331S0300000_11(appContext, (BdpAppContext) detectResult, (BlankViewUtil.DetectResult) absentValue, (AbsentValue<Bitmap>) 165)).waitIfAbsent(absentValue, PageSessionHandleDelay.DEFAULT).certain(new ALambdaS101S0100100_11(detectResult, jElapsedRealtime, 4));
        }

        public final Chain<Bitmap> getScreenshotByPixelCpy(BdpAppContext bdpAppContext, View view, BlankViewUtil.DetectResult detectResult) {
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.trace("screenshot start");
            chainCreate.runOnIO();
            return chainCreate.map(new ALambdaS331S0300000_11(bdpAppContext, view, detectResult, 164));
        }

        public final Chain<Bitmap> getScreenshot(BdpAppContext bdpAppContext, View view, BlankViewUtil.DetectResult detectResult, String str) {
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.trace("screenshot start");
            chainCreate.runOnMain();
            return chainCreate.map(new ALambdaS109S1300000_11(str, bdpAppContext, view, detectResult, 13));
        }

        @JvmStatic
        public final Chain<BlankViewUtil.DetectResult> detectBlankView(BdpAppContext appContext, View targetView, AppbrandSinglePage currentPage, BlankViewUtil.DetectorConfig detectorConfig, BlankViewUtil.DetectResult detectResult) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(targetView, "targetView");
            Intrinsics.checkNotNullParameter(currentPage, "currentPage");
            Intrinsics.checkNotNullParameter(detectorConfig, "detectorConfig");
            Intrinsics.checkNotNullParameter(detectResult, "detectResult");
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.trace("miniapp detectBlankView start");
            Object obj = WebViewBlankDetector.mLock;
            chainCreate.lock(obj);
            Chain<BlankViewUtil.DetectResult> chainJoin = chainCreate.map(new ALambdaS587S0200000_11(targetView, detectResult, 249)).join(new ALambdaS71S0500000_11(appContext, (BdpAppContext) detectResult, (BlankViewUtil.DetectResult) objectRef, (Ref.ObjectRef<int[]>) detectorConfig, (BlankViewUtil.DetectorConfig) currentPage, (AppbrandSinglePage) 13)).join(new ALambdaS172S0400000_11(detectorConfig, (BlankViewUtil.DetectorConfig) appContext, (BdpAppContext) objectRef, (Ref.ObjectRef<int[]>) detectResult, (BlankViewUtil.DetectResult) 38)).join(new ALambdaS172S0400000_11(appContext, (BdpAppContext) detectorConfig, (BlankViewUtil.DetectorConfig) detectResult, (BlankViewUtil.DetectResult) objectRef, (Ref.ObjectRef<int[]>) 39));
            chainJoin.unlock(obj);
            return chainJoin;
        }
    }

    public final void reportBlankDetectEvent(final BdpAppContext bdpAppContext, final HashMap<String, Object> map) {
        final LoadStateManager loadStateManager = (LoadStateManager) bdpAppContext.getService(LoadStateManager.class);
        final String netType = NetUtil.getNetType(bdpAppContext.getApplicationContext());
        final String str = BlankViewUtil.mLastErrorLog;
        if (str == null) {
            str = "";
        }
        Event.Builder builder = Event.builder("mp_blank_screen_detect", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.monitor.WebViewBlankDetector.reportBlankDetectEvent.1
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                Set<Map.Entry<String, Object>> setEntrySet = map.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "params.entries");
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    kv((String) entry.getKey(), entry.getValue());
                }
                kv("load_state", loadStateManager.getLoadState());
                kv("blank_js_error", str);
                kv("pkg_status", Integer.valueOf(InnerEventHelper.getLocalPkg(bdpAppContext)));
                kv("page_skeleton_showing", Integer.valueOf(loadStateManager.pageSkeletonShowing));
                kv("net_type", netType);
            }
        });
        builder.flush();
    }

    public final Pair<String, String> getNextRouteParams(BdpAppContext bdpAppContext, AppbrandSinglePage appbrandSinglePage) {
        String pagePath;
        BaseRenderView renderView;
        AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) bdpAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
        if (topNormalViewWindow == null || Intrinsics.areEqual(topNormalViewWindow.getCurrentPage(), appbrandSinglePage)) {
            return null;
        }
        AppbrandSinglePage currentPage = topNormalViewWindow.getCurrentPage();
        if (currentPage != null) {
            pagePath = currentPage.getPagePath();
        } else {
            pagePath = null;
        }
        AppbrandSinglePage currentPage2 = topNormalViewWindow.getCurrentPage();
        if (currentPage2 != null) {
            renderView = currentPage2.getRenderView();
        } else {
            renderView = null;
        }
        if (!(renderView instanceof NativeNestWebView)) {
            return null;
        }
        return new Pair<>(pagePath, ((NativeNestWebViewLoadBase) renderView).getOpenType());
    }

    public final void detectTopView(BdpAppContext appContext, AppbrandSinglePage pageView, boolean z, boolean z2, boolean z3) {
        JSONObject settingJson;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(pageView, "pageView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detectTopView, ");
        sb.append(z);
        sb.append(", ");
        sb.append(z2);
        sb.append(" , ");
        sb.append(z3);
        BdpLogger.i("WebViewBlankDetector", StringBuilderCache.release(sb));
        boolean z4 = !z3;
        if (z3 && !getDetectorConfig().getDetectClose().getEnable()) {
            return;
        }
        if (z4 && !getDetectorConfig().getDetectDisappear().getEnable()) {
            return;
        }
        if (!getDetectorConfig().getModeFullBlank().getEnable() && !getDetectorConfig().getModePartialBlank().getEnable()) {
            return;
        }
        if (((MediaService) appContext.getService(MediaService.class)).isGlobalFullScreen()) {
            BdpLogger.i("WebViewBlankDetector", "videoContext is FullScreen");
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        BaseRenderView renderView = pageView.getRenderView();
        if (renderView == null) {
            return;
        }
        if (!(renderView instanceof NativeNestWebView) && (((settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_lynx_page_blank_detect")) == null || !settingJson.optBoolean("enable")) && !getDetectorConfig().getLynxPageEnabled())) {
            return;
        }
        String pageUrl = pageView.getPageUrl();
        synchronized (this.mDetectedRecord) {
            Integer num = this.mDetectedRecord.get(pageUrl);
            if (num != null && num.intValue() == 1) {
                return;
            }
            detectByNative(appContext, pageView, renderView, z, z2, jElapsedRealtime, z3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, android.view.View] */
    private final void detectByNative(final BdpAppContext bdpAppContext, final AppbrandSinglePage appbrandSinglePage, final BaseRenderView baseRenderView, final boolean z, final boolean z2, final long j, final boolean z3) {
        final long stayDuration;
        BdpLogger.i("WebViewBlankDetector", "detectByNative");
        if (!BdpPool.isOnMain()) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? TargetRenderView = baseRenderView.targetRenderView();
        if (TargetRenderView == 0) {
            return;
        }
        objectRef.element = TargetRenderView;
        final boolean zIsPageDomReady = baseRenderView.isPageDomReady();
        AppbrandSinglePage page = baseRenderView.getPage();
        if (page != null) {
            stayDuration = page.getStayDuration();
        } else {
            stayDuration = 0;
        }
        final BlankViewUtil.DetectResult detectResult = new BlankViewUtil.DetectResult(false, false, false, false, "", null, null, null, null, null, "", -1L, -1L, -1L, -1L, -1L, false, -1, null);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        BdpLogger.i("WebViewBlankDetector", "Set start detect");
        T t2 = objectRef.element;
        if (t2 instanceof NestWebView) {
            ((NestWebView) t2).setDetectingBlankScreen(true);
        }
        Companion.detectBlankView(bdpAppContext, (View) objectRef.element, appbrandSinglePage, getDetectorConfig(), detectResult).certain(new Function3<Flow, BlankViewUtil.DetectResult, Throwable, Unit>() { // from class: com.tt.miniapp.monitor.WebViewBlankDetector.detectByNative.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX WARN: Removed duplicated region for block: B:99:0x038c  */
            @Override // kotlin.jvm.functions.Function3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.bdp.appbase.chain.Flow r24, com.tt.miniapp.util.BlankViewUtil.DetectResult r25, java.lang.Throwable r26) {
                /*
                    Method dump skipped, instructions count: 948
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.monitor.WebViewBlankDetector.AnonymousClass1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }).start();
    }

    public final void triggerUsabilityReport(BdpAppContext bdpAppContext, long j, BlankViewUtil.DetectResult detectResult, AppbrandSinglePage appbrandSinglePage, NativeNestWebView nativeNestWebView, int i, int i2) {
        DiagnoseType diagnoseType;
        BaseWebView webView;
        NestWebView nestWebView;
        if (!detectResult.isFullBlank() && !detectResult.isPartialBlank()) {
            BdpLogger.i("WebViewBlankDetector", "Not full, no need to report usability events");
            return;
        }
        UsabilityReportService usabilityReportService = (UsabilityReportService) bdpAppContext.getService(UsabilityReportService.class);
        if (!usabilityReportService.isEnabled()) {
            return;
        }
        if (j < usabilityReportService.getMinPageStayDuration()) {
            BdpLogger.i("WebViewBlankDetector", "Stay duration not enough, give up usability report");
            return;
        }
        if (detectResult.isFullBlank()) {
            diagnoseType = DiagnoseType.BLANK;
        } else {
            diagnoseType = DiagnoseType.PARTIAL_BLANK;
        }
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("type", diagnoseType);
        jsonBuilder.put("routeId", nativeNestWebView.getRouteId());
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonBuilder.build());
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JsonBuilder().put(\"type\"…uteId).build().toString()");
        ((JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)).sendMsgToJsCore("onFrontCollectPoint", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        WebViewManager.IRender render = ((WebViewManager) bdpAppContext.getService(WebViewManager.class)).getRender(nativeNestWebView.getWebViewId());
        if (render != null) {
            webView = render.getWebView();
        } else {
            webView = null;
        }
        if ((webView instanceof NestWebView) && (nestWebView = (NestWebView) webView) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ttJSBridge.subscribeHandler('");
            sb.append("onFrontCollectPoint");
            sb.append("',");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            sb.append(')');
            nestWebView.forceEvaluateJavascript(StringBuilderCache.release(sb), true, null);
        }
    }
}
