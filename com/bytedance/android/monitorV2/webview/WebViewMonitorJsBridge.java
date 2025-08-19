package com.bytedance.android.monitorV2.webview;

import X.C1GVT;
import X.RunnableC2337631GVq;
import Y.ARunnableS48S1200000_51;
import android.os.Handler;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.ValidationReport;
import com.bytedance.android.monitorV2.constant.MonitorGlobalSp;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.monitorV2.event.CustomEvent;
import com.bytedance.android.monitorV2.exception.HybridCrashHelper;
import com.bytedance.android.monitorV2.executor.HybridMonitorExecutor;
import com.bytedance.android.monitorV2.hybridSetting.entity.HybridSettingInitConfig;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.android.monitorV2.webview.NavigationDataManager;
import com.bytedance.android.monitorV2.webview.WebViewDataManager;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.PerformerBox;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class WebViewMonitorJsBridge {
    public Handler mainHandler;
    public WebViewDataManager webViewDataManager;

    @JavascriptInterface
    public String getVersion() {
        return "9.2.0";
    }

    public NavigationDataManager getNavigationManager() {
        return this.webViewDataManager.LJI;
    }

    @JavascriptInterface
    public void injectJS() {
        MonitorLog.i("WebViewMonitorJsBridge", "inject js");
        this.mainHandler.post(new Runnable() { // from class: X.1GVu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                NavigationDataManager navigationManager = this.a.getNavigationManager();
                if (navigationManager != null) {
                    navigationManager.LJFF = true;
                    navigationManager.LJJ.LJIIIZ = jCurrentTimeMillis;
                    navigationManager.LJIIIZ();
                }
            }
        });
    }

    @JavascriptInterface
    public String getInfo() throws JSONException {
        MonitorLog.i("WebViewMonitorJsBridge", "getInfo");
        JSONObject jSONObject = new JSONObject();
        JsonUtils.safePut(jSONObject, "need_report", Boolean.valueOf(MonitorGlobalSp.LIZ()));
        JsonUtils.safePut(jSONObject, "sdk_version", "9.2.0");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    @JavascriptInterface
    public void reportPiaInfo(final String str) {
        this.mainHandler.post(new Runnable() { // from class: X.1GVp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    JSONObject jSONObjectSafeToJsonOb = JsonUtils.safeToJsonOb(str);
                    WebViewMonitorHelper.getInstance().LIZIZ(this.b.webViewDataManager.LIZLLL(), JsonUtils.safeOptStr(jSONObjectSafeToJsonOb, "type"), JsonUtils.safeOptJsonObj(jSONObjectSafeToJsonOb, "category"), JsonUtils.safeOptJsonObj(jSONObjectSafeToJsonOb, "metrics"));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.WebViewMonitorJsBridge$9", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    ExceptionUtil.handleException(th);
                }
            }
        });
    }

    public WebViewMonitorJsBridge(WebViewDataManager webViewDataManager) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WebViewMonitorJsBridge_<init>_mainHandler");
        this.mainHandler = transmitHandler;
        this.webViewDataManager = webViewDataManager;
    }

    @JavascriptInterface
    public void batch(final String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("batch: ");
        sb.append(str);
        MonitorLog.i("WebViewMonitorJsBridge", StringBuilderCache.release(sb));
        this.mainHandler.post(new Runnable() { // from class: X.19nL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        this.b.webViewDataManager.LJFF(JSONArrayProtectorUtils.getJSONObject(jSONArray, i));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.mon1.we.WebViewMonitorJsBridge$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
    }

    @JavascriptInterface
    public void reportPageLatestData(String str) {
        MonitorLog.i("WebViewMonitorJsBridge", "report latest page data");
        HybridMonitorExecutor.INSTANCE.submit(new RunnableC2337631GVq(this, str));
    }

    @JavascriptInterface
    public void sendInitTimeInfo(final String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendInitTimeInfo: ");
        sb.append(str);
        MonitorLog.i("WebViewMonitorJsBridge", StringBuilderCache.release(sb));
        this.mainHandler.post(new Runnable() { // from class: X.1GVv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws NumberFormatException {
                long j;
                NavigationDataManager navigationManager = this.b.getNavigationManager();
                if (navigationManager != null) {
                    String str2 = str;
                    C2337701GVx c2337701GVx = navigationManager.LJJ;
                    if (c2337701GVx.LIZ.LIZ != 0) {
                        c2337701GVx.LJIILIIL = true;
                        try {
                            j = Long.parseLong(str2);
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.mon1.we.ca.im.web83", "umointid", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            ExceptionUtil.handleException(e);
                            j = 0;
                        }
                        long j2 = j - c2337701GVx.LIZ.LIZ;
                        c2337701GVx.LJIIL = j2;
                        if (j2 < 0) {
                            c2337701GVx.LJIIL = 0L;
                        }
                        MonitorLog.d("WebPerfReportData", " updateMonitorInitTimeData : " + c2337701GVx.LJIIL);
                    }
                    navigationManager.LJIIIZ();
                }
            }
        });
    }

    @JavascriptInterface
    public void terminatedPreCollect(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("terminatedPreCollect: ");
        sb.append(str);
        MonitorLog.i("WebViewMonitorJsBridge", StringBuilderCache.release(sb));
        this.mainHandler.post(new Runnable() { // from class: X.1GVw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NavigationDataManager navigationManager = this.a.getNavigationManager();
                if (navigationManager != null) {
                    navigationManager.LJIIJ.LIZIZ.LIZLLL();
                }
            }
        });
    }

    @JavascriptInterface
    public void config(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config: ");
        sb.append(str);
        MonitorLog.i("WebViewMonitorJsBridge", StringBuilderCache.release(sb));
        JSONObject jSONObjectSafeToJsonOb = JsonUtils.safeToJsonOb(str);
        String strSafeOptStr = JsonUtils.safeOptStr(jSONObjectSafeToJsonOb, "bid");
        NavigationDataManager navigationManager = getNavigationManager();
        this.mainHandler.post(new ARunnableS48S1200000_51(navigationManager, strSafeOptStr, jSONObjectSafeToJsonOb, 1));
        if (navigationManager != null && !strSafeOptStr.isEmpty()) {
            String str2 = HybridCrashHelper.LIZ;
            HybridCrashHelper.LIZ(navigationManager.LIZIZ, strSafeOptStr);
        }
    }

    @JavascriptInterface
    public void reportVerifiedData(String str) throws JSONException {
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportVerifiedData");
        sb.append(str);
        MonitorLog.i("WebViewMonitorJsBridge", StringBuilderCache.release(sb));
        if (MonitorGlobalSp.LIZ()) {
            JSONObject jsonObject = JsonUtils.safeToJsonOb(str);
            HybridSettingInitConfig hybridSettingInitConfig = ValidationReport.LIZ;
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            HybridSettingInitConfig hybridSettingInitConfig2 = ValidationReport.LIZ;
            if (hybridSettingInitConfig2 != null) {
                str2 = hybridSettingInitConfig2.LJFF;
            } else {
                str2 = null;
            }
            JsonUtils.safePut(jsonObject, "device_id", str2);
            JsonUtils.safePut(jsonObject, "timestamp", System.currentTimeMillis());
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsonObject.toString()");
            ValidationReport.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }

    @JavascriptInterface
    public void cover(final String str, final String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cover: eventType: ");
        sb.append(str2);
        MonitorLog.i("WebViewMonitorJsBridge", StringBuilderCache.release(sb));
        this.mainHandler.post(new Runnable() { // from class: X.1GVo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NavigationDataManager navigationDataManager;
                try {
                    JSONObject json = JsonUtils.safeToJsonOb(str);
                    JsonUtils.safeOptStr(json, "url");
                    WebViewDataManager webViewDataManager = this.c.webViewDataManager;
                    String eventType = str2;
                    webViewDataManager.getClass();
                    Intrinsics.checkNotNullParameter(json, "json");
                    Intrinsics.checkNotNullParameter(eventType, "eventType");
                    if (Intrinsics.areEqual(eventType, PerformerBox.TYPE) && (navigationDataManager = webViewDataManager.LJI) != null) {
                        navigationDataManager.LIZ(json);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.WebViewMonitorJsBridge$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    ExceptionUtil.handleException(th);
                }
            }
        });
    }

    @JavascriptInterface
    public void reportDirectly(final String str, final String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportDirectly: eventType: ");
        sb.append(str2);
        MonitorLog.i("WebViewMonitorJsBridge", StringBuilderCache.release(sb));
        this.mainHandler.post(new Runnable() { // from class: X.1GVn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    JSONObject jSONObjectSafeToJsonOb = JsonUtils.safeToJsonOb(str);
                    NavigationDataManager navigationManager = this.c.getNavigationManager();
                    if (navigationManager != null) {
                        navigationManager.LJI(str2, jSONObjectSafeToJsonOb);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.WebViewMonitorJsBridge$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    ExceptionUtil.handleException(th);
                }
            }
        });
    }

    public static void lambda$config$0(NavigationDataManager navigationDataManager, String str, JSONObject jSONObject) throws JSONException {
        if (navigationDataManager != null) {
            if (navigationDataManager.LIZLLL.isEmpty()) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                navigationDataManager.LIZLLL = str;
            }
            JSONObject mergedObj = JsonUtils.merge(navigationDataManager.LJ, C1GVT.LIZ(jSONObject));
            Intrinsics.checkNotNullExpressionValue(mergedObj, "mergedObj");
            navigationDataManager.LJ = mergedObj;
        }
    }

    @JavascriptInterface
    public void customReport(String str, String str2, String str3, boolean z, String str4, String str5, String str6) throws NumberFormatException {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("customReport: event: ");
        sb.append(str);
        MonitorLog.i("WebViewMonitorJsBridge", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(str4)) {
            if (z) {
                i = 2;
            } else {
                i = 0;
            }
        } else {
            i = Integer.parseInt(str4);
        }
        try {
            JSONObject jSONObjectSafeToJsonOb = JsonUtils.safeToJsonOb(str3);
            JSONObject jSONObjectSafeToJsonOb2 = JsonUtils.safeToJsonOb(str2);
            JSONObject jSONObjectSafeToJsonOb3 = JsonUtils.safeToJsonOb(str5);
            JSONObject jSONObjectSafeToJsonOb4 = JsonUtils.safeToJsonOb(str6);
            CustomInfo.Builder builder = new CustomInfo.Builder(str);
            builder.setCategory(jSONObjectSafeToJsonOb);
            builder.setMetric(jSONObjectSafeToJsonOb2);
            builder.setExtra(jSONObjectSafeToJsonOb3);
            builder.setTiming(jSONObjectSafeToJsonOb4);
            builder.setSample(i);
            final CustomEvent customEvent = new CustomEvent(builder.build());
            this.mainHandler.post(new Runnable() { // from class: X.1GVt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    NavigationDataManager navigationManager = this.b.getNavigationManager();
                    if (navigationManager != null) {
                        navigationManager.LJFF(customEvent);
                    }
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web60", "cusr", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
    }
}
