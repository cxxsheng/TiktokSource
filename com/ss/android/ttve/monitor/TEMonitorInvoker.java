package com.ss.android.ttve.monitor;

import X.C1763970vtY;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class TEMonitorInvoker {
    public static native Map<String, String> nativeGetMap();

    public static native Map<String, String> nativeGetMapByType(int i);

    public static native void nativeInit();

    public static native void nativeMonitorPerf(int i);

    public static native void nativeMonitorPerfWithType(int i);

    public static native void nativePerfDouble(int i, String str, double d);

    public static native void nativePerfDouble(String str, double d);

    public static native void nativePerfLong(int i, String str, long j);

    public static native void nativePerfLong(String str, long j);

    public static native void nativePerfRational(String str, float f, float f2);

    public static native void nativePerfString(int i, String str, String str2);

    public static native void nativePerfString(String str, String str2);

    public static native void nativeReset();

    public static native void nativeReset(int i);

    static {
        TENativeLibsLoader.loadBase();
    }

    public static void onNativeCallback_onMonitorLogMap(String str, String str2, HashMap map) {
        C1763970vtY.LIZLLL(str, str2, map);
    }

    public static void onNativeCallback_onMonitorLogFloat(String str, String str2, float f) {
        if (!C1763970vtY.LIZJ) {
            HashMap map = new HashMap();
            map.put(str2, Float.valueOf(f));
            C1763970vtY.LIZLLL(str, str2, map);
        }
    }

    public static void onNativeCallback_onMonitorLogInt(String str, String str2, long j) {
        if (!C1763970vtY.LIZJ) {
            HashMap map = new HashMap();
            map.put(str2, Long.valueOf(j));
            C1763970vtY.LIZLLL(str, str2, map);
        }
    }

    public static void onNativeCallback_onMonitorLogJson(String str, String str2, String str3) throws JSONException, NumberFormatException {
        JSONObject jSONObject;
        if (!C1763970vtY.LIZJ) {
            try {
                jSONObject = new JSONObject(str3);
                try {
                    jSONObject.put("service", str2);
                } catch (JSONException e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.ttve.mon.TEMonitor", "monitorTELogJson", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    C1763970vtY.LJIIIIZZ(C1763970vtY.LIZ, str, jSONObject);
                }
            } catch (JSONException e2) {
                e = e2;
                jSONObject = null;
            }
            C1763970vtY.LJIIIIZZ(C1763970vtY.LIZ, str, jSONObject);
        }
    }
}
