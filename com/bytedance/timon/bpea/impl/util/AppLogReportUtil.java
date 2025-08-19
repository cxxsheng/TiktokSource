package com.bytedance.timon.bpea.impl.util;

import X.C471570IUm;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonbase.report.TMDataCollector;
import com.bytedance.timonbase.utils.TMThreadUtils;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class AppLogReportUtil {
    public static final ThreadLocal<JSONObject> LIZ = new ThreadLocal<>();
    public static final JSONObject LIZIZ = new JSONObject();
    public static boolean LIZJ;

    public static void LJFF() {
        if (!LIZJ) {
            return;
        }
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(AFLambdaS325S0000000_27.get$arr$(285));
    }

    public static void LJ(Object obj) {
        if (!LIZJ) {
            return;
        }
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(new ALambdaS858S0100000_27(obj, 82));
    }

    public static void LIZ(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        if (!LIZJ) {
            return;
        }
        JSONObject jSONObject4 = new JSONObject();
        C471570IUm.LIZ(jSONObject4, jSONObject);
        C471570IUm.LIZ(jSONObject4, jSONObject2);
        C471570IUm.LIZ(jSONObject4, jSONObject3);
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(new ALambdaS858S0100000_27(jSONObject4, 80));
    }

    public static void LIZJ(boolean z, String str, float f, float f2) throws JSONException {
        int i;
        if (!LIZJ) {
            return;
        }
        try {
            ThreadLocal<JSONObject> threadLocal = LIZ;
            JSONObject jSONObject = threadLocal.get();
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put("api_control_task_trace", str);
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("api_control_intercept", i);
            float f3 = 0;
            if (f > f3) {
                jSONObject.put("bpea_entry_start_cost", Float.valueOf(f));
            }
            if (f2 > f3) {
                jSONObject.put("bpea_check_cost", Float.valueOf(f2));
            }
            threadLocal.set(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.bp.im.uti.AppLogReportUtil", "recordApiMsgOnCallStart", "java/lang/Exception", ProfileManager.VERSION);
            TMDataCollector.INSTANCE.reportException("AppLogReportUtil_Exception", e, "recordApiMsgOnCallStart", MapsKt__MapsKt.emptyMap(), false);
        }
    }

    public static void LIZIZ(boolean z, boolean z2, float f, float f2, CertContext certContext) throws JSONException {
        String strCertType;
        String strCertToken;
        int i;
        if (!LIZJ) {
            return;
        }
        try {
            ThreadLocal<JSONObject> threadLocal = LIZ;
            JSONObject jSONObject = threadLocal.get();
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            String string = null;
            threadLocal.set(null);
            jSONObject.put("source", "legacy_bpea_check");
            jSONObject.put("api_name", certContext.getEntryToken());
            jSONObject.put("api_id", certContext.getApiId());
            Cert cert = certContext.getCert();
            if (cert != null) {
                strCertType = cert.certType();
            } else {
                strCertType = null;
            }
            jSONObject.put("bpea_cert_type", strCertType);
            Cert cert2 = certContext.getCert();
            if (cert2 != null) {
                strCertToken = cert2.certToken();
            } else {
                strCertToken = null;
            }
            jSONObject.put("bpea_cert_token", strCertToken);
            String[] entryDataTypes = certContext.getEntryDataTypes();
            if (entryDataTypes != null) {
                string = Arrays.toString(entryDataTypes);
                Intrinsics.checkNotNullExpressionValue(string, "java.util.Arrays.toString(this)");
            }
            jSONObject.put("bpea_entry_data_type", string);
            jSONObject.put("bpea_entry_domain", certContext.getDomain());
            jSONObject.put("bpea_entry_category", certContext.getEntryCategory());
            int i2 = 1;
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("api_control_switch", i);
            if (!z2) {
                i2 = 0;
            }
            jSONObject.put("api_control_intercept", i2);
            float f3 = 0;
            if (f > f3) {
                jSONObject.put("api_call_total_cost", Float.valueOf(f));
            }
            if (f2 > f3) {
                jSONObject.put("bpea_entry_end_cost", Float.valueOf(f2));
            }
            if (LIZJ) {
                jSONObject.put("source", "legacy_bpea_check");
                Lazy lazy = TMThreadUtils.LIZ;
                TMThreadUtils.LIZ(new ALambdaS858S0100000_27(jSONObject, 83));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.bp.im.uti.AppLogReportUtil", "recordApiMsgOnCallEnd", "java/lang/Exception", ProfileManager.VERSION);
            TMDataCollector.INSTANCE.reportException("AppLogReportUtil_Exception", e, "recordApiMsgOnCallEnd", MapsKt__MapsKt.emptyMap(), false);
        }
    }

    public static void LIZLLL(float f, String str, boolean z, String str2, int i, String str3) throws JSONException {
        int i2;
        if (!LIZJ) {
            return;
        }
        try {
            ThreadLocal<JSONObject> threadLocal = LIZ;
            JSONObject jSONObject = threadLocal.get();
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            if (!z) {
                jSONObject.put("api_control_task_trace", "helios");
            }
            jSONObject.put("monitor_check_cost", Float.valueOf(f));
            jSONObject.put("api_control_hit_rule", str3);
            if (z) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.put("is_cover_by_bpea", i2);
            jSONObject.put("api_id", i);
            jSONObject.put("data_types", str2);
            if (str != null) {
                jSONObject.put("cert_token", str);
            }
            if (!z) {
                Lazy lazy = TMThreadUtils.LIZ;
                TMThreadUtils.LIZ(new ALambdaS858S0100000_27(jSONObject, 81));
            } else {
                threadLocal.set(jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.bp.im.uti.AppLogReportUtil", "recordApiMsgOnMonitorEnd", "java/lang/Exception", ProfileManager.VERSION);
            TMDataCollector.INSTANCE.reportException("AppLogReportUtil_Exception", e, "recordApiMsgOnMonitorEnd", MapsKt__MapsKt.emptyMap(), false);
        }
    }
}
