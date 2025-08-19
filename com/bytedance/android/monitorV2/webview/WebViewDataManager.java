package com.bytedance.android.monitorV2.webview;

import O.O;
import X.C1103410ei8;
import X.C1546900qFR;
import X.C1563800qgh;
import X.C1778070wGI;
import X.C1778080wGJ;
import X.C1778120wGN;
import X.C1778130wGO;
import X.C1GX9;
import X.C1GXD;
import X.C1GXL;
import X.C1GYI;
import X.C2337951GWw;
import X.C2338421GYr;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.InternalWatcher;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.CustomEvent;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import com.bytedance.android.monitorV2.hybridSetting.entity.SwitchConfig;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.util.ConvertUtil;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.android.monitorV2.util.ExtensionKt;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.NavigationDataManager;
import com.bytedance.android.monitorV2.webview.WebViewDataManager;
import com.bytedance.android.monitorV2.webview.base.IWebBlankCallback;
import com.bytedance.android.monitorV2.webview.ttweb.TTUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.anniex.SLAnnieXMonitor;
import com.bytedance.ttnet.TTNetInit;
import com.coremedia.iso.boxes.PerformerBox;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class WebViewDataManager {
    public final WeakReference<WebView> LIZ;
    public final C1GXD LIZIZ;
    public final String LIZJ;
    public String LIZLLL;
    public final SwitchConfig LJ;
    public final Lazy LJFF;
    public NavigationDataManager LJI;
    public WebViewLifeState LJII;
    public C1GXL LJIIIIZZ;
    public NavigationDataManager LJIIIZ;
    public final HashMap<WebViewLifeState, C2338421GYr> LJIIJ;
    public int LJIIJJI;
    public final HashMap<String, Long> LJIIL;
    public final TransmitHandler LJIILIIL;
    public final HashMap<String, Integer> LJIILJJIL;
    public final String LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public final Lazy LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;
    public final HashMap<String, Boolean> LJJ;

    public final C1GYI LIZIZ() {
        return (C1GYI) this.LJIJJLI.getValue();
    }

    public final IWebViewMonitorHelper.Config LIZJ() {
        return (IWebViewMonitorHelper.Config) this.LJFF.getValue();
    }

    public final WebView LIZLLL() {
        WebView webView = this.LIZ.get();
        if (webView == null) {
            MonitorLog.e(this.LIZJ, "get webView from weakRef: null");
        }
        return webView;
    }

    public final void LJIIIZ() {
        WebViewMonitorJsBridge webViewMonitorJsBridge = new WebViewMonitorJsBridge(this);
        WebView webViewLIZLLL = LIZLLL();
        if (webViewLIZLLL != null) {
            if (!webViewLIZLLL.getSettings().getJavaScriptEnabled()) {
                webViewLIZLLL.getSettings().setJavaScriptEnabled(true);
            }
            MonitorLog.i(this.LIZJ, "registerJsInterface");
            webViewLIZLLL.addJavascriptInterface(webViewMonitorJsBridge, "iesJsBridgeTransferMonitor");
            webViewLIZLLL.addJavascriptInterface(new Object(this) { // from class: X.1GXM
                public final WebViewDataManager LIZ;
                public final String LIZIZ;

                public final String LIZ() {
                    String str;
                    IWebViewMonitorHelper.Config configLIZJ = this.LIZ.LIZJ();
                    if (configLIZJ == null || (str = configLIZJ.LJIILIIL) == null) {
                        return "";
                    }
                    return str;
                }

                {
                    Intrinsics.checkNotNullParameter(this, "webViewDataManager");
                    this.LIZ = this;
                    this.LIZIZ = "SLMonitorWebViewBridge";
                }

                @JavascriptInterface
                public final void reportPerformance(String reportString) {
                    Intrinsics.checkNotNullParameter(reportString, "reportString");
                    try {
                        MonitorLog.i(this.LIZIZ, O.C("sessionId: ", LIZ(), ", reportPerformance"));
                        C1547190qFu.LIZ.LIZ(LIZ()).LJFF(reportString);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ann1.mon.sal1.SLMonitorWebViewBridge", "reportPerformance", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }

                @JavascriptInterface
                public final void config(String configString) {
                    Object objCreateFailure;
                    Intrinsics.checkNotNullParameter(configString, "configString");
                    try {
                        String str = this.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("sessionId: ");
                        sb.append(LIZ());
                        sb.append(", config: ");
                        sb.append(configString);
                        MonitorLog.i(str, StringBuilderCache.release(sb));
                        JSONObject jsonObject = JsonUtils.safeToJsonOb(configString);
                        SLAnnieXMonitor sLAnnieXMonitorLIZ = C1547190qFu.LIZ.LIZ(LIZ());
                        Intrinsics.checkNotNullExpressionValue(jsonObject, "jsonObject");
                        sLAnnieXMonitorLIZ.LJ(C396501Zg.LIZIZ(jsonObject), null);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ann1.mon.sal1.SLMonitorWebViewBridge", "con", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        String str2 = this.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("config failed, exception is ");
                        sb2.append(thM1869exceptionOrNullimpl);
                        MonitorLog.e(str2, StringBuilderCache.release(sb2));
                    }
                }

                @JavascriptInterface
                public final void reportJSError(String reportString) {
                    Object objCreateFailure;
                    Intrinsics.checkNotNullParameter(reportString, "reportString");
                    try {
                        MonitorLog.i(this.LIZIZ, "sessionId: " + LIZ() + ", reportJSError: " + reportString);
                        C1547190qFu.LIZ.LIZ(LIZ()).LJIJI(reportString);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ann1.mon.sal1.SLMonitorWebViewBridge", "reportJSError", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        MonitorLog.e(this.LIZIZ, "reportJSError failed, exception is " + thM1869exceptionOrNullimpl);
                    }
                }
            }, "hybridMonitor");
        }
    }

    public final void LJ() {
        Object objCreateFailure;
        CommonEvent commonEventLIZ;
        int iOrdinal;
        C1778080wGJ c1778080wGJ;
        int i;
        boolean z;
        IWebBlankCallback iWebBlankCallback;
        int i2;
        NavigationDataManager navigationDataManager;
        String str;
        NavigationDataManager navigationDataManager2;
        BidInfo.BidConfig bidConfig;
        try {
            commonEventLIZ = C2337951GWw.LIZ("blank", null);
            if (C1563800qgh.LIZJ && (navigationDataManager = this.LJI) != null && navigationDataManager.LJIILIIL) {
                NavigationDataManager navigationDataManager3 = this.LJI;
                if (navigationDataManager3 != null) {
                    str = navigationDataManager3.LJIIJJI;
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(str, BidInfo.DEFAULT) && (navigationDataManager2 = this.LJI) != null && (bidConfig = navigationDataManager2.LJIIL) != null) {
                    if (!ConvertUtil.isReportForWebSample("blank", bidConfig)) {
                        commonEventLIZ.LIZJ();
                        MonitorLog.i(this.LIZJ, "WebView blank detect canceled due to sampling");
                        return;
                    }
                    commonEventLIZ.LJIIIZ = true;
                }
            }
            NavigationDataManager navigationDataManager4 = this.LJI;
            if (navigationDataManager4 != null) {
                InternalWatcher.LIZ(navigationDataManager4.LJI.navigationId, "blank_check", null, null);
            }
            WebViewLifeState webViewLifeState = this.LJII;
            if (webViewLifeState != null) {
                iOrdinal = webViewLifeState.ordinal();
            } else {
                iOrdinal = WebViewLifeState.CREATED.ordinal();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web18", "hbla1det1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (iOrdinal >= WebViewLifeState.DESTROYED.ordinal()) {
            commonEventLIZ.onEventTerminated(HybridEvent.TerminateType.INVALID_CASE);
            return;
        }
        WebView webViewLIZLLL = LIZLLL();
        if (webViewLIZLLL == null) {
            commonEventLIZ.onEventTerminated(HybridEvent.TerminateType.INVALID_CASE);
            return;
        }
        if (webViewLIZLLL.getUrl() != null && !Intrinsics.areEqual(webViewLIZLLL.getUrl(), "about:blank")) {
            HashMap<String, Boolean> map = this.LJJ;
            String url = webViewLIZLLL.getUrl();
            Intrinsics.checkNotNull(url);
            Boolean bool = map.get(url);
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool2)) {
                commonEventLIZ.onEventTerminated(HybridEvent.TerminateType.EVENT_REPEATED);
                return;
            }
            HashMap<String, Boolean> map2 = this.LJJ;
            String url2 = webViewLIZLLL.getUrl();
            Intrinsics.checkNotNull(url2);
            map2.put(url2, bool2);
            if (!this.LJ.isWebEnableBlank()) {
                commonEventLIZ.onEventTerminated(HybridEvent.TerminateType.SWITCH_OFF);
                return;
            }
            NavigationDataManager navigationDataManager5 = this.LJI;
            if (navigationDataManager5 != null) {
                for (String str2 : LIZIZ().LIZJ()) {
                    String str3 = navigationDataManager5.LIZIZ;
                    if (str3 == null) {
                        str3 = "";
                    }
                    if (StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) str2, false, 2, (Object) null)) {
                        commonEventLIZ.onEventTerminated(HybridEvent.TerminateType.INVALID_CASE);
                        return;
                    }
                }
                if (System.currentTimeMillis() - navigationDataManager5.LIZJ < LIZIZ().LIZIZ()) {
                    commonEventLIZ.onEventTerminated(HybridEvent.TerminateType.INVALID_CASE);
                    return;
                }
            }
            if (LIZIZ().LIZLLL()) {
                if (!C1563800qgh.LIZIZ && LIZIZ().LIZ() != 1) {
                    MonitorLog.i(this.LIZJ, "final pixel detect");
                    c1778080wGJ = C1778070wGI.LIZIZ(webViewLIZLLL);
                } else {
                    String str4 = this.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("kernel detect is blank: ");
                    sb.append(this.LJIIZILJ);
                    MonitorLog.i(str4, StringBuilderCache.release(sb));
                    c1778080wGJ = new C1778080wGJ();
                    if (this.LJIIZILJ) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    c1778080wGJ.LIZ = i2;
                }
            } else {
                c1778080wGJ = new C1778080wGJ();
                C1778130wGO c1778130wGOLIZ = C1778120wGN.LIZ(webViewLIZLLL);
                c1778080wGJ.LIZ = c1778130wGOLIZ.LIZ;
                c1778080wGJ.LIZLLL = c1778130wGOLIZ.LIZIZ;
                c1778080wGJ.LJ = c1778130wGOLIZ.LIZJ;
                c1778080wGJ.LJFF = c1778130wGOLIZ.LIZLLL;
            }
            JSONObject jSONObject = new JSONObject();
            JsonUtils.safePut(jSONObject, "event_type", "blank");
            if (c1778080wGJ.LIZ == 1) {
                i = 1;
            } else {
                i = 0;
            }
            JsonUtils.safePut(jSONObject, "is_blank", i);
            JsonUtils.safePut(jSONObject, "detect_type", LIZIZ().LIZ());
            JsonUtils.safePut(jSONObject, "cost_time", c1778080wGJ.LIZLLL);
            JsonUtils.safePut(jSONObject, "collect_time", c1778080wGJ.LIZJ);
            JsonUtils.safePut(jSONObject, "calculate_time", c1778080wGJ.LIZIZ);
            if (c1778080wGJ.LIZ == 3) {
                JsonUtils.safePut(jSONObject, "error_code", c1778080wGJ.LJ);
                JsonUtils.safePut(jSONObject, "error_msg", c1778080wGJ.LJFF);
            }
            IWebViewMonitorHelper.Config configLIZJ = LIZJ();
            if (configLIZJ != null && (iWebBlankCallback = configLIZJ.LJIIIZ) != null) {
                iWebBlankCallback.onDetectCost(webViewLIZLLL, c1778080wGJ.LIZLLL);
                iWebBlankCallback.onDetectResult(webViewLIZLLL, c1778080wGJ.LIZ);
            }
            JsonUtils.safePut(jSONObject, "detect_start_time", System.currentTimeMillis() - c1778080wGJ.LIZLLL);
            NavigationDataManager navigationDataManager6 = this.LJI;
            if (navigationDataManager6 != null) {
                JsonUtils.safePut(jSONObject, "page_stay_duration", System.currentTimeMillis() - navigationDataManager6.LIZJ);
            }
            try {
                int i3 = TTNetInit.getNetworkQuality().LIZIZ;
                int i4 = TTNetInit.getNetworkQuality().LIZ;
                JSONObject jSONObject2 = new JSONObject();
                if (i3 != 0) {
                    JsonUtils.safePut(jSONObject2, "http_rtt_ms", i3);
                }
                if (i4 != 0) {
                    JsonUtils.safePut(jSONObject2, "transport_rtt_ms", i4);
                }
                JsonUtils.safePut(jSONObject, "assist_info", jSONObject2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.mon1.we.web18", "hbla1det1", "java/lang/Throwable", ProfileManager.VERSION);
                MonitorLog.i(this.LIZJ, "CronetEngine is not created maybe");
            }
            NavigationDataManager navigationDataManager7 = this.LJI;
            if (navigationDataManager7 != null) {
                JsonUtils.merge(jSONObject, navigationDataManager7.LJIIIZ.toJsonObject());
            }
            NavigationDataManager navigationDataManager8 = this.LJI;
            if (navigationDataManager8 != null) {
                navigationDataManager8.LJII(commonEventLIZ, jSONObject);
            }
            NavigationDataManager navigationDataManager9 = this.LJI;
            if (navigationDataManager9 != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int i5 = c1778080wGJ.LIZ;
                if (i5 != 1) {
                    if (i5 != 2) {
                        linkedHashMap.put("error_error_msg", "code:" + c1778080wGJ.LJ + ", msg:" + c1778080wGJ.LJFF);
                        linkedHashMap.put("error_desc", "web blank check fail");
                        InternalWatcher.LIZ(navigationDataManager9.LJI.navigationId, "internal_error", linkedHashMap, null);
                    } else {
                        linkedHashMap.put("result", "0");
                        InternalWatcher.LIZ(navigationDataManager9.LJI.navigationId, "blank_result", linkedHashMap, null);
                    }
                } else {
                    linkedHashMap.put("result", ProfileManager.VERSION);
                    InternalWatcher.LIZ(navigationDataManager9.LJI.navigationId, "blank_result", linkedHashMap, null);
                }
            }
            LJIIIIZZ(webViewLIZLLL);
            String str5 = this.LIZJ;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("handleBlankDetect: session: ");
            sb2.append(this.LIZLLL);
            sb2.append(", webView url: ");
            sb2.append(webViewLIZLLL.getUrl());
            sb2.append(", result: ");
            if (c1778080wGJ.LIZ == 1) {
                z = true;
            } else {
                z = false;
            }
            sb2.append(z);
            MonitorLog.d(str5, sb2.toString());
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ExceptionUtil.handleException(thM1869exceptionOrNullimpl);
                return;
            }
            return;
        }
        commonEventLIZ.onEventTerminated(HybridEvent.TerminateType.INVALID_CASE);
    }

    public final void LJI(WebViewLifeState webViewLifeState) {
        this.LJII = webViewLifeState;
        this.LJIIJ.put(webViewLifeState, new C2338421GYr(System.currentTimeMillis()));
    }

    public final void LJII(boolean z) {
        String str;
        WebView webViewLIZLLL = LIZLLL();
        if (webViewLIZLLL == null) {
            return;
        }
        if (z) {
            str = "true";
        } else {
            str = "false";
        }
        String str2 = String.format(" javascript: (function () {\n                    var target = {}\n                    if (typeof SlardarHybrid !== 'undefined' && typeof jsIESLiveTimingMonitor !== 'undefined'){\n                    var performacess = SlardarHybrid('getLatestPerformance');\n                    var resourcess = SlardarHybrid('getLatestResource');\n                    var cacheData = SlardarHybrid('flushCacheData');\n                    target.performance = performacess;\n                    target.resource = resourcess;\n                    target.cacheData = cacheData;\n                    target.needReport = %s;\n                    jsIESLiveTimingMonitor.reportPageLatestData(target);}\n                })()", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        webViewLIZLLL.evaluateJavascript(str2, null);
    }

    public final void LIZ(boolean z) {
        C1GX9 c1gx9;
        Object objOpt;
        JSONArray jSONArray;
        if (!z || this.LJIJI) {
            return;
        }
        this.LJIJI = true;
        LJII(true);
        WebView webViewLIZLLL = LIZLLL();
        if (webViewLIZLLL != null) {
            Lazy lazy = TTUtils.LIZ;
            JSONObject jSONObjectLIZIZ = TTUtils.LIZIZ(webViewLIZLLL, TTUtils.MetricsArgs.Errors);
            NavigationDataManager navigationDataManager = this.LJI;
            if (navigationDataManager != null) {
                C1103410ei8 c1103410ei8 = new C1103410ei8(jSONObjectLIZIZ);
                C1546900qFR c1546900qFR = navigationDataManager.LJIIIZ;
                String str = "";
                String strLJ = c1103410ei8.LJ("webview_error.render_status", "");
                if (strLJ == null) {
                    strLJ = "";
                }
                c1546900qFR.getClass();
                c1546900qFR.LJIIJ = strLJ;
                C1546900qFR c1546900qFR2 = navigationDataManager.LJIIIZ;
                String strLJ2 = c1103410ei8.LJ("webview_error.dom_state", "");
                if (strLJ2 == null) {
                    strLJ2 = "";
                }
                c1546900qFR2.getClass();
                c1546900qFR2.LJIIJJI = strLJ2;
                C1546900qFR c1546900qFR3 = navigationDataManager.LJIIIZ;
                String strLJ3 = c1103410ei8.LJ("webview_error.rendering_phase", "");
                if (strLJ3 == null) {
                    strLJ3 = "";
                }
                c1546900qFR3.getClass();
                c1546900qFR3.LJIIL = strLJ3;
                C1546900qFR c1546900qFR4 = navigationDataManager.LJIIIZ;
                String strLJ4 = c1103410ei8.LJ("webview_error.js_hang", "");
                if (strLJ4 != null) {
                    str = strLJ4;
                }
                c1546900qFR4.getClass();
                c1546900qFR4.LJIILIIL = str;
                JSONObject jObj$default = ExtensionKt.getJObj$default(jSONObjectLIZIZ, "webview_error", null, 2, null);
                if (jObj$default != null && (objOpt = jObj$default.opt("js_error")) != null && (objOpt instanceof JSONArray) && (jSONArray = (JSONArray) objOpt) != null) {
                    navigationDataManager.LJIIIZ.LIZLLL += jSONArray.length();
                }
            }
            if (((Boolean) this.LJIL.getValue()).booleanValue()) {
                String str2 = this.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("KernelErrorInfo: WebView: ");
                sb.append(webViewLIZLLL);
                sb.append(", Url: ");
                sb.append(webViewLIZLLL.getUrl());
                sb.append(", KernelInfo: ");
                sb.append(jSONObjectLIZIZ);
                MonitorLog.i(str2, StringBuilderCache.release(sb));
            }
        }
        LJ();
        NavigationDataManager navigationDataManager2 = this.LJI;
        if (navigationDataManager2 != null && (c1gx9 = navigationDataManager2.LJIIJ) != null) {
            c1gx9.LIZIZ.LIZLLL();
        }
        this.LJIILIIL.postDelayed(new Runnable() { // from class: X.1GVs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NavigationDataManager navigationDataManager3 = this.a.LJI;
                if (navigationDataManager3 != null) {
                    navigationDataManager3.LIZLLL();
                }
            }
        }, 150L);
    }

    public final void LJFF(JSONObject jSONObject) {
        String str;
        if (jSONObject == null) {
            return;
        }
        String strSafeOptStr = JsonUtils.safeOptStr(jSONObject, "serviceType");
        if (Intrinsics.areEqual(strSafeOptStr, "")) {
            NavigationDataManager navigationDataManager = this.LJI;
            if (navigationDataManager != null) {
                JSONObject jSONObjectSafeToJsonOb = JsonUtils.safeToJsonOb(JsonUtils.safeOptStr(jSONObject, "category"));
                JSONObject jSONObjectSafeToJsonOb2 = JsonUtils.safeToJsonOb(JsonUtils.safeOptStr(jSONObject, "metrics"));
                JSONObject jSONObjectSafeToJsonOb3 = JsonUtils.safeToJsonOb(JsonUtils.safeOptStr(jSONObject, "timing"));
                JSONObject jSONObjectSafeToJsonOb4 = JsonUtils.safeToJsonOb(JsonUtils.safeOptStr(jSONObject, MiPushMessage.KEY_EXTRA));
                String strSafeOptStr2 = JsonUtils.safeOptStr(jSONObject, "bid");
                int iSafeOptInt = JsonUtils.safeOptInt(jSONObject, "level");
                int iSafeOptInt2 = JsonUtils.safeOptInt(jSONObject, "canSample");
                boolean zSafeOptBool = JsonUtils.safeOptBool(jSONObject, "canSample", Boolean.TRUE);
                if (!jSONObject.has("level")) {
                    if (jSONObject.has("canSample") && (iSafeOptInt2 == 0 || !zSafeOptBool)) {
                        iSafeOptInt = 0;
                    } else {
                        iSafeOptInt = 2;
                    }
                }
                CustomInfo.Builder builder = new CustomInfo.Builder(JsonUtils.safeOptStr(jSONObject, "eventName"));
                builder.setCategory(jSONObjectSafeToJsonOb);
                builder.setExtra(jSONObjectSafeToJsonOb4);
                builder.setTiming(jSONObjectSafeToJsonOb3);
                builder.setMetric(jSONObjectSafeToJsonOb2);
                builder.setSample(iSafeOptInt);
                CustomInfo customInfo = builder.build();
                if (!TextUtils.isEmpty(strSafeOptStr2)) {
                    customInfo.setBid(strSafeOptStr2);
                }
                Intrinsics.checkNotNullExpressionValue(customInfo, "customInfo");
                CustomEvent customEvent = new CustomEvent(customInfo);
                Map<String, Object> map = customEvent.LJ;
                IWebViewMonitorHelper.Config configLIZJ = navigationDataManager.LIZ.LIZJ();
                if (configLIZJ != null) {
                    str = configLIZJ.LJI;
                } else {
                    str = null;
                }
                map.put("config_bid", str);
                customEvent.LJ.put("jsb_bid", navigationDataManager.LIZLLL);
                customEvent.LIZIZ();
                navigationDataManager.LJFF(customEvent);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(strSafeOptStr, PerformerBox.TYPE)) {
            JsonUtils.safeOptStr(jSONObject, "url");
            NavigationDataManager navigationDataManager2 = this.LJI;
            if (navigationDataManager2 == null) {
                return;
            }
            navigationDataManager2.LIZ(jSONObject);
            return;
        }
        NavigationDataManager navigationDataManager3 = this.LJI;
        if (navigationDataManager3 == null) {
            return;
        }
        navigationDataManager3.LJI(strSafeOptStr, jSONObject);
    }

    public final void LJIIIIZZ(WebView webView) throws JSONException {
        boolean z;
        long jCurrentTimeMillis;
        JSONObject jSONObject = new JSONObject();
        boolean z2 = false;
        if (webView.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        jSONObject.put("hm_webView_visibility", z);
        if (this.LJIIJJI > 1) {
            z2 = true;
        }
        jSONObject.put("hm_webView_reuse", z2);
        jSONObject.put("hm_webView_load", this.LJIIJJI);
        JSONObject jSONObject2 = new JSONObject();
        C2338421GYr c2338421GYr = this.LJIIJ.get(WebViewLifeState.CREATED);
        if (c2338421GYr != null) {
            jCurrentTimeMillis = c2338421GYr.LIZ;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        jSONObject2.put("hm_webView_sd", System.currentTimeMillis() - jCurrentTimeMillis);
        jSONObject2.put("hm_webView_width", webView.getWidth());
        jSONObject2.put("hm_webView_height", webView.getHeight());
        boolean z3 = this.LJIIZILJ;
        C1GYI detectConfig = LIZIZ();
        Intrinsics.checkNotNullParameter(detectConfig, "detectConfig");
        if (webView.getWidth() > 0 && webView.getHeight() > 0) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("is_blank", z3);
            jSONObject3.put("use_monitor_detect", detectConfig.LIZLLL());
            jSONObject3.put("detect_type", detectConfig.LIZ());
            jSONObject3.put("stay_duration", detectConfig.LIZIZ());
            IWebViewMonitorHelper webViewMonitorHelper = WebViewMonitorHelper.getInstance();
            CustomInfo.Builder builder = new CustomInfo.Builder("ttwebview_blank_detect_from_monitor");
            builder.setCategory(JsonUtils.merge(jSONObject, jSONObject3));
            builder.setMetric(jSONObject2);
            builder.setSample(1);
            webViewMonitorHelper.customReport(webView, builder.build());
        }
    }

    public WebViewDataManager(WeakReference<WebView> webViewRef, C1GXD webViewMonitorHelperImpl) {
        WebSettings settings;
        Intrinsics.checkNotNullParameter(webViewRef, "webViewRef");
        Intrinsics.checkNotNullParameter(webViewMonitorHelperImpl, "webViewMonitorHelperImpl");
        this.LIZ = webViewRef;
        this.LIZIZ = webViewMonitorHelperImpl;
        this.LIZJ = "WebViewDataManager";
        String str = "";
        this.LIZLLL = "";
        SwitchConfig switchConfig = HybridMultiMonitor.getInstance().getHybridSettingManager().getSwitch();
        Intrinsics.checkNotNullExpressionValue(switchConfig, "getInstance().hybridSettingManager.switch");
        this.LJ = switchConfig;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 155));
        this.LJIIJ = new HashMap<>();
        this.LJIIL = new HashMap<>();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WebViewDataManager_<init>_mainHandler");
        this.LJIILIIL = transmitHandler;
        this.LJIILJJIL = new HashMap<>();
        try {
            WebView webViewLIZLLL = LIZLLL();
            String userAgentString = (webViewLIZLLL == null || (settings = webViewLIZLLL.getSettings()) == null || (userAgentString = settings.getUserAgentString()) == null) ? "" : userAgentString;
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) userAgentString, "Chrome/", 0, false, 6, (Object) null);
            String strSubstring = userAgentString.substring(iIndexOf$default != -1 ? iIndexOf$default + 7 : iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{" "}, false, 0, 6, (Object) null);
            if (!listSplit$default.isEmpty()) {
                str = (String) listSplit$default.get(0);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web18", "gwevve", "java/lang/Throwable", ProfileManager.VERSION);
        }
        this.LJIILL = str;
        this.LJIILLIIL = true;
        this.LJIIZILJ = true;
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 156));
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(57));
        this.LJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(58));
        this.LJJ = new HashMap<>();
    }
}
