package com.ss.android.ugc.aweme.crossplatform.monitor;

import X.C01Z8;
import X.C1293540jen;
import X.C1551080qMB;
import X.C1555040qSZ;
import X.C350601Hp;
import X.InterfaceC1555060qSb;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.MonitorSdkBulletConfig;
import com.ss.android.ugc.aweme.global.config.settings.pojo.HybridMonitorConfig;
import com.ss.android.ugc.aweme.hybrid.monitor.StatelessMonitor;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class MonitorSessionManager {
    public static final Lazy<MonitorSessionManager> LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(305));
    public final Thread.UncaughtExceptionHandler LIZ;
    public final List<String> LIZIZ;
    public final Map<String, C1555040qSZ> LIZJ;
    public final Regex LIZLLL;
    public final Lazy LJ;
    public final C1293540jen LJFF;
    public final C1551080qMB LJI;

    public static HybridMonitorConfig LIZIZ() {
        try {
            return C01Z8.LIZIZ.LIZ.getHybridMonitorConfig();
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cro1.mon.mon11", "ghymocon", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0qMB] */
    public MonitorSessionManager() {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = new Thread.UncaughtExceptionHandler() { // from class: X.0qM9
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable throwable) {
                Intrinsics.checkNotNullParameter(thread, "thread");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.LIZ.LIZ;
                if (uncaughtExceptionHandler2 != null) {
                    uncaughtExceptionHandler2.uncaughtException(thread, throwable);
                }
            }
        };
        this.LIZ = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
        this.LIZIZ = new ArrayList();
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new Regex("Chrome/(\\d+.\\d+.\\d+.\\d+)");
        this.LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS862S0100000_31(this, 372));
        this.LJFF = new C1293540jen();
        this.LJI = new InterfaceC1555060qSb() { // from class: X.0qMB
            public String LIZ = "";
            public String LIZIZ = "";
            public Boolean LIZJ;

            @Override // X.InterfaceC1555060qSb
            public final boolean LIZLLL() {
                MonitorSdkBulletConfig monitorSdkBulletConfigLIZ = C350601Hp.LIZ();
                if (monitorSdkBulletConfigLIZ != null && monitorSdkBulletConfigLIZ.getTotalEnable()) {
                    return monitorSdkBulletConfigLIZ.getFetchErrorMonitorEnable();
                }
                return false;
            }

            @Override // X.InterfaceC1555060qSb
            public final boolean LJI() {
                MonitorSdkBulletConfig monitorSdkBulletConfigLIZ = C350601Hp.LIZ();
                if (monitorSdkBulletConfigLIZ != null && monitorSdkBulletConfigLIZ.getTotalEnable()) {
                    return monitorSdkBulletConfigLIZ.getEnableMainFrameError();
                }
                return false;
            }

            @Override // X.InterfaceC1555060qSb
            public final boolean LJIIIIZZ() {
                MonitorSdkBulletConfig monitorSdkBulletConfigLIZ = C350601Hp.LIZ();
                if (monitorSdkBulletConfigLIZ != null && monitorSdkBulletConfigLIZ.getTotalEnable()) {
                    return monitorSdkBulletConfigLIZ.getEnableLoadLatestPageData();
                }
                return false;
            }

            @Override // X.InterfaceC1555060qSb
            public final boolean LJIIIZ() {
                MonitorSdkBulletConfig monitorSdkBulletConfigLIZ = C350601Hp.LIZ();
                if (monitorSdkBulletConfigLIZ != null && monitorSdkBulletConfigLIZ.getTotalEnable()) {
                    return monitorSdkBulletConfigLIZ.getJsbErrorMonitorEnable();
                }
                return false;
            }

            @Override // X.InterfaceC1555060qSb
            public final String getWebViewType() {
                String str;
                if (this.LIZIZ.length() == 0) {
                    if (TTWebSdk.isTTWebView()) {
                        str = "TTWebView";
                    } else {
                        str = "SystemWebView";
                    }
                    this.LIZIZ = str;
                }
                return this.LIZIZ;
            }

            @Override // X.InterfaceC1555060qSb
            public final boolean isTTWebView() {
                if (this.LIZJ == null) {
                    this.LIZJ = Boolean.valueOf(TTWebSdk.isTTWebView());
                }
                Boolean bool = this.LIZJ;
                Intrinsics.checkNotNull(bool, "null cannot be cast to non-null type kotlin.Boolean");
                return bool.booleanValue();
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
            @Override // X.InterfaceC1555060qSb
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String LIZJ() throws org.json.JSONException {
                /*
                    r5 = this;
                    java.lang.String r0 = r5.LIZ
                    int r0 = r0.length()
                    if (r0 <= 0) goto Le
                    r0 = 1
                L9:
                    if (r0 == 0) goto L10
                    java.lang.String r0 = r5.LIZ
                    return r0
                Le:
                    r0 = 0
                    goto L9
                L10:
                    com.ss.android.ugc.aweme.crossplatform.monitor.MonitorSessionManager r0 = r5.LIZLLL
                    r0.getClass()
                    com.ss.android.ugc.aweme.global.config.settings.pojo.HybridMonitorConfig r0 = com.ss.android.ugc.aweme.crossplatform.monitor.MonitorSessionManager.LIZIZ()
                    if (r0 == 0) goto L32
                    java.lang.String r0 = r0.getSlardarSdkConfig()     // Catch: com.bytedance.ies.NullValueException -> L20
                    goto L30
                L20:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.cro1.mon.MonitorSessionManager$settings$1"
                    java.lang.String r2 = "getSlardarSdkConfig"
                    java.lang.String r1 = "com/bytedance/ies/NullValueException"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.String r0 = LIZ()
                L30:
                    if (r0 != 0) goto L36
                L32:
                    java.lang.String r0 = LIZ()
                L36:
                    r5.LIZ = r0
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1551080qMB.LIZJ():java.lang.String");
            }

            @Override // X.InterfaceC1555060qSb
            public final List<String> LJ() {
                List<String> listEmptyList;
                String[] strArr;
                try {
                    strArr = (String[]) ABManager.getInstance().getValue(true, "webview_cache_urls", 31744);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cro1.pla.we.web78", "gwevcamodcom12", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                if (strArr != null) {
                    listEmptyList = Arrays.asList(strArr);
                } else {
                    listEmptyList = Collections.emptyList();
                }
                Intrinsics.checkNotNullExpressionValue(listEmptyList, "getWebViewCacheModelCompat(...)");
                return listEmptyList;
            }

            @Override // X.InterfaceC1555060qSb
            public final boolean LJII() {
                MonitorSdkBulletConfig monitorSdkBulletConfigLIZ = C350601Hp.LIZ();
                if (monitorSdkBulletConfigLIZ != null && monitorSdkBulletConfigLIZ.getTotalEnable()) {
                    monitorSdkBulletConfigLIZ.getBlankMonitorEnable();
                }
                MonitorSdkBulletConfig monitorSdkBulletConfigLIZ2 = C350601Hp.LIZ();
                if (monitorSdkBulletConfigLIZ2 == null || !monitorSdkBulletConfigLIZ2.getTotalEnable() || !monitorSdkBulletConfigLIZ2.getBlankMonitorEnable()) {
                    return false;
                }
                if (!ABManager.getInstance().getBooleanValue(true, "webview_monitor_enable", 31744, false)) {
                    try {
                        return !SettingsManager.getInstance().getBooleanValue("douplus_blank_monitor_enable", true) ? false : false;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.dou66", "ena", "java/lang/Throwable", ProfileManager.VERSION);
                        return false;
                    }
                }
                return true;
            }

            public static String LIZ() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("webview_is_need_monitor", true);
                jSONObject.put("webview_classes", new JSONArray());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("bid", "ies");
                jSONObject.put("commonReportConfig", jSONObject2);
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("interval", 8000L);
                jSONObject3.put("FPSMonitor", jSONObject4);
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("interval", 8000L);
                jSONObject3.put("MemoryMonitor", jSONObject5);
                jSONObject.put("apmReportConfig", jSONObject3);
                JSONObject jSONObject6 = new JSONObject();
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("interval", 10L);
                JSONArray jSONArray = new JSONArray();
                jSONArray.put("DOMContentLoaded");
                jSONObject7.put("checkPoint", jSONArray);
                jSONObject6.put("PerformanceMonitor", jSONObject7);
                jSONObject.put("performanceReportConfig", jSONObject6);
                JSONObject jSONObject8 = new JSONObject();
                JSONObject jSONObject9 = new JSONObject();
                jSONObject9.put("ignore", new JSONArray());
                jSONObject8.put("StaticErrorMonitor", jSONObject9);
                jSONObject.put("errorMsgReportConfig", jSONObject8);
                JSONObject jSONObject10 = new JSONObject();
                JSONObject jSONObject11 = new JSONObject();
                jSONObject11.put("slowSession", 8000L);
                jSONObject11.put("sampleRate", 0.1d);
                jSONObject10.put("StaticPerformanceMonitor", jSONObject11);
                jSONObject.put("resourceTimingReportConfig", jSONObject10);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
        };
    }

    public final C1555040qSZ LIZ(boolean z) {
        C1555040qSZ c1555040qSZ = new C1555040qSZ(this.LJFF, this.LJI);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        c1555040qSZ.LJIIJJI(string, z);
        this.LIZJ.put(c1555040qSZ.LJIJJLI(), c1555040qSZ);
        ((ArrayList) this.LIZIZ).add(c1555040qSZ.LJIJJLI());
        return c1555040qSZ;
    }

    public final boolean LIZLLL(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            if (!LIZJ(uri)) {
                MonitorSdkBulletConfig monitorSdkBulletConfigLIZ = C350601Hp.LIZ();
                if (monitorSdkBulletConfigLIZ == null || !monitorSdkBulletConfigLIZ.getTotalEnable()) {
                    return false;
                }
                if (!monitorSdkBulletConfigLIZ.getPerfMonitorEnable()) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cro1.mon.mon11", "ispermoena", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final boolean LIZJ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            if (!uri.getBooleanQueryParameter("monitor_enabled", false)) {
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Iterator it = ((List) this.LJ.getValue()).iterator();
                while (it.hasNext()) {
                    if (new Regex((String) it.next()).containsMatchIn(string)) {
                    }
                }
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cro1.mon.mon11", "ispermoena", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static void LJ(MonitorSessionManager monitorSessionManager, String triggerFrom, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        monitorSessionManager.getClass();
        Intrinsics.checkNotNullParameter(triggerFrom, "triggerFrom");
        StatelessMonitor value = StatelessMonitor.LIZ.getValue();
        String appId = String.valueOf(AppContextManager.INSTANCE.getAppId());
        C1293540jen reporter = monitorSessionManager.LJFF;
        jSONObject.put("trigger", triggerFrom);
        value.getClass();
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        try {
            StatelessMonitor.LIZ(appId, reporter, jSONObject, jSONObject2, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hy.mon.sta54", "r", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("stateless", "true");
            linkedHashMap.put("eventName", "hybrid_monitor_gecko_event");
            reporter.LJFF(e, "hybrid report failed", linkedHashMap);
        }
    }
}
