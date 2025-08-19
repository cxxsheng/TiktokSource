package com.bytedance.ies.bullet.core.monitor;

import X.C1224980hsD;
import X.C1526940pjF;
import X.C1546710qF8;
import X.C1546750qFC;
import X.C823300WBh;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.monitor.BulletTracert;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.bullet.service.monitor.MonitorReportService;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.bullet.service.sdk.param.UrlParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class BulletTracert {
    public static final BulletTracert INSTANCE = new BulletTracert();
    public static final ConcurrentHashMap<String, C1546750qFC> LIZ = new ConcurrentHashMap<>();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, X.0qFC] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    public static C1546750qFC LIZ(String str, boolean z) {
        String str2;
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "uri");
            String strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(uri, "__x_session_id");
            if (strSafeGetQueryParameter == null) {
                strSafeGetQueryParameter = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(strSafeGetQueryParameter, "randomUUID().toString()");
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ConcurrentHashMap<String, C1546750qFC> concurrentHashMap = LIZ;
            ?? r0 = concurrentHashMap.get(strSafeGetQueryParameter);
            objectRef.element = r0;
            if (r0 == 0 && !z) {
                objectRef.element = new C1546750qFC(strSafeGetQueryParameter);
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Tracert createContext, monitorId ");
                sb.append(((C1546750qFC) objectRef.element).LIZ);
                sb.append(", schema ");
                sb.append(str);
                bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
                concurrentHashMap.put(strSafeGetQueryParameter, objectRef.element);
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "BulletTracert_getOrCreateContext");
                transmitHandler.postDelayed(new Runnable() { // from class: X.0qFL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1546750qFC c1546750qFC = objectRef.element;
                        if (c1546750qFC.LIZIZ == null) {
                            BulletTracert.LIZ.remove(c1546750qFC.LIZ);
                        }
                    }
                }, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
                return (C1546750qFC) objectRef.element;
            }
            BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Tracert getContext, disableCreate ");
            sb2.append(z);
            sb2.append(", monitorId ");
            C1546750qFC c1546750qFC = (C1546750qFC) objectRef.element;
            if (c1546750qFC != null) {
                str2 = c1546750qFC.LIZ;
            } else {
                str2 = null;
            }
            sb2.append(str2);
            sb2.append(", schema ");
            sb2.append(str);
            bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "");
            return (C1546750qFC) objectRef.element;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.co.mon.bul38", "gorccon5", "java/lang/Exception", ProfileManager.VERSION);
            BulletLogger.INSTANCE.printLog("invalid url in BulletTracert", LogLevel.I, "");
            return null;
        }
    }

    public static void LIZJ(long j, String schema, String key) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(key, "key");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(key, Long.valueOf(j));
        LIZIZ(schema, null, linkedHashMap);
    }

    public final boolean injectCategory(String schema, String key, String value) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(key, value);
        return LIZIZ(schema, linkedHashMap, null);
    }

    public static boolean LIZIZ(String schema, Map map, Map map2) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        C1546750qFC c1546750qFCLIZ = LIZ(schema, false);
        if (c1546750qFCLIZ == null) {
            return false;
        }
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        JSONObject jSONObject = new JSONObject(map);
        if (map2 == null) {
            map2 = MapsKt__MapsKt.emptyMap();
        }
        return c1546750qFCLIZ.LIZIZ(jSONObject, new JSONObject(map2));
    }

    public final String initTimeline(String schema, String tracertId, String sdkType) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(tracertId, "tracertId");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        boolean z = false;
        C1546750qFC c1546750qFCLIZ = LIZ(schema, false);
        if (c1546750qFCLIZ != null && c1546750qFCLIZ.LIZJ) {
            z = true;
        }
        if (!z && c1546750qFCLIZ != null) {
            c1546750qFCLIZ.LIZ(null, tracertId, sdkType);
            String str = c1546750qFCLIZ.LIZ;
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    public static void LIZLLL(String schema, String str, boolean z) throws JSONException {
        Uri uri;
        String str2;
        String str3 = str;
        Intrinsics.checkNotNullParameter(schema, "schema");
        C1546750qFC c1546750qFCLIZ = LIZ(schema, false);
        if (c1546750qFCLIZ != null) {
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Tracert triggerReport ");
            sb.append(c1546750qFCLIZ.LIZ);
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
            if (z) {
                JSONObject tracertCategory = c1546750qFCLIZ.LIZLLL;
                JSONObject tracertMetric = c1546750qFCLIZ.LJ;
                Intrinsics.checkNotNullParameter(tracertCategory, "tracertCategory");
                Intrinsics.checkNotNullParameter(tracertMetric, "tracertMetric");
                ReportInfo reportInfo = new ReportInfo("bdx_monitor_timeline_full", null, null, null, null, Boolean.FALSE, null, null);
                reportInfo.setPageIdentifier(null);
                JSONObject jSONObject = new JSONObject();
                C823300WBh.LIZIZ(jSONObject, tracertCategory);
                jSONObject.put("view_from", "reuse");
                reportInfo.setCategory(jSONObject);
                JSONObject jSONObject2 = new JSONObject();
                C823300WBh.LIZIZ(jSONObject2, tracertMetric);
                jSONObject2.put("full_time", Math.max(0L, System.currentTimeMillis() - jSONObject2.optLong("entry_start_timestamp")));
                reportInfo.setMetrics(jSONObject2);
                IMonitorReportService iMonitorReportServiceLIZ = (IMonitorReportService) ServiceCenter.Companion.instance().get("default_bid", IMonitorReportService.class);
                if (iMonitorReportServiceLIZ == null) {
                    MonitorReportService.Companion.getClass();
                    iMonitorReportServiceLIZ = C1526940pjF.LIZ();
                }
                iMonitorReportServiceLIZ.report(reportInfo);
            } else {
                Regex regex = C1546710qF8.LIZ;
                JSONObject tracertCategory2 = c1546750qFCLIZ.LIZLLL;
                JSONObject tracertMetric2 = c1546750qFCLIZ.LJ;
                AbsBulletMonitorCallback.ErrStage errStage = AbsBulletMonitorCallback.ErrStage.Business;
                if (str3 == null) {
                    str3 = "";
                }
                Intrinsics.checkNotNullParameter(tracertCategory2, "tracertCategory");
                Intrinsics.checkNotNullParameter(tracertMetric2, "tracertMetric");
                Intrinsics.checkNotNullParameter(errStage, "errStage");
                ReportInfo reportInfo2 = new ReportInfo("bdx_monitor_container_load_url", null, null, null, null, Boolean.FALSE, null, null);
                try {
                    uri = Uri.parse(schema);
                    if (!Intrinsics.areEqual(uri.getScheme(), "sslocal")) {
                        str2 = "default_bid";
                    } else {
                        str2 = "BDUG_BID";
                    }
                    Uri value = new UrlParam(SchemaService.Companion.getInstance().generateSchemaData(str2, uri), "url").getValue();
                    if (value != null) {
                        uri = value;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.mon.rel5.rel14", "trpascwitbid", "java/lang/Exception", ProfileManager.VERSION);
                    uri = Uri.EMPTY;
                    Intrinsics.checkNotNullExpressionValue(uri, "{\n            Uri.EMPTY\n        }");
                }
                reportInfo2.setPageIdentifier(new C1224980hsD(uri));
                JSONObject jSONObject3 = new JSONObject();
                C823300WBh.LIZIZ(jSONObject3, tracertCategory2);
                reportInfo2.setCategory(jSONObject3);
                JSONObject jSONObject4 = new JSONObject();
                C823300WBh.LIZIZ(jSONObject4, tracertMetric2);
                reportInfo2.setMetrics(jSONObject4);
                C1546710qF8.LJIIIIZZ(reportInfo2, errStage, str3, false);
                IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get("default_bid", IMonitorReportService.class);
                if (iMonitorReportService != null) {
                    iMonitorReportService.report(reportInfo2);
                }
            }
            c1546750qFCLIZ.LIZJ = false;
        }
    }
}
