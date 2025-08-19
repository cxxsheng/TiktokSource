package com.ss.android.ugc.aweme.lancet;

import X.C1257260iiH;
import X.C1257290iiK;
import X.C1279150jHa;
import X.C1279160jHb;
import X.C1279170jHc;
import X.C433501fe;
import X.C709802j7;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import me.ele.lancet.base.Origin;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ALogLancet {
    public static volatile boolean sDisabled;

    public static void disableALogTemporarily() {
        sDisabled = true;
    }

    public static void enableALog() {
        sDisabled = false;
    }

    public static class AlogMonitor {
        public static volatile long lastTime;
        public static final ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
        public static final ConcurrentHashMap<String, Boolean> reportedTooLarge = new ConcurrentHashMap<>();
        public static final ConcurrentHashMap<String, Boolean> reportedTooFrequent = new ConcurrentHashMap<>();
        public static Boolean isInMiuiProcess = null;

        public static boolean isMiuiProcess() {
            if (isInMiuiProcess == null) {
                isInMiuiProcess = Boolean.valueOf(C709802j7.LIZ().endsWith(":widgetProvider"));
            }
            return isInMiuiProcess.booleanValue();
        }

        public static JSONObject category(String str, String str2) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", str);
                jSONObject.put("alog_tag", str2);
                return jSONObject;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.alo4", "cat", "org/json/JSONException", ProfileManager.VERSION);
                return jSONObject;
            }
        }

        public static JSONObject metric(String str, int i) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(str, i);
                return jSONObject;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.alo4", "met3", "org/json/JSONException", ProfileManager.VERSION);
                return jSONObject;
            }
        }

        /* JADX WARN: Type inference failed for: r0v42, types: [X.0jHd] */
        public static void monitor(String str, String str2) {
            C1279160jHb c1279160jHb;
            if (C1279170jHc.LIZIZ == null) {
                if (C1279170jHc.LIZJ == null) {
                    C1279170jHc.LIZJ = new Runnable() { // from class: X.0jHd
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ABManager aBManager = ABManager.getInstance();
                            C1279160jHb c1279160jHb2 = C1279170jHc.LIZ;
                            C1279160jHb c1279160jHb3 = (C1279160jHb) aBManager.getValueSafely(true, "alog_monitor_ab", 31744, C1279160jHb.class, c1279160jHb2);
                            if (c1279160jHb3 != null) {
                                c1279160jHb2 = c1279160jHb3;
                            }
                            C1279170jHc.LIZIZ = c1279160jHb2;
                        }
                    };
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "ALogMonitorAB_getConfig");
                    transmitHandler.postDelayed(C1279170jHc.LIZJ, 60000L);
                }
                c1279160jHb = C1279170jHc.LIZ;
            } else {
                c1279160jHb = C1279170jHc.LIZIZ;
            }
            if (c1279160jHb.LIZLLL() && str != null && str2 != null) {
                if (str2.length() >= c1279160jHb.LIZJ()) {
                    ConcurrentHashMap<String, Boolean> concurrentHashMap = reportedTooLarge;
                    if (!concurrentHashMap.containsKey(str)) {
                        ApmAgent.monitorEvent("dy_alog_metrics", category("msg_too_large", str), metric("msg_size", str2.length()), new JSONObject());
                        concurrentHashMap.put(str, Boolean.TRUE);
                    }
                }
                if (reportedTooFrequent.containsKey(str)) {
                    return;
                }
                ConcurrentHashMap<String, Integer> concurrentHashMap2 = map;
                Integer num = concurrentHashMap2.get(str);
                if (num == null) {
                    concurrentHashMap2.put(str, 1);
                } else {
                    concurrentHashMap2.put(str, Integer.valueOf(num.intValue() + 1));
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (lastTime == 0) {
                    lastTime = jUptimeMillis;
                    return;
                }
                long j = jUptimeMillis - lastTime;
                if (j < c1279160jHb.LIZIZ()) {
                    return;
                }
                float f = j / 60000.0f;
                int iLIZ = (int) (c1279160jHb.LIZ() * f);
                HashMap map2 = new HashMap();
                for (Map.Entry<String, Integer> entry : concurrentHashMap2.entrySet()) {
                    if (entry.getValue().intValue() >= iLIZ) {
                        reportedTooFrequent.put(entry.getKey(), Boolean.TRUE);
                        map2.put(entry.getKey(), entry.getValue());
                    }
                }
                map.clear();
                lastTime = SystemClock.uptimeMillis();
                Iterator it = map2.entrySet().iterator();
                while (it.hasNext()) {
                    ApmAgent.monitorEvent("dy_alog_metrics", category("tag_too_frequent", (String) ((Map.Entry) it.next()).getKey()), metric("frequency", (int) (((Integer) r3.getValue()).intValue() / f)), new JSONObject());
                }
            }
        }
    }

    public static void changeLevel(int i) {
        if (AlogMonitor.isMiuiProcess()) {
            Origin.callVoid();
            return;
        }
        if (C1279150jHa.LIZ == -1) {
            C1279150jHa.LIZ = i;
        }
        Origin.callVoid();
    }

    public static void d(String str, String str2) {
        if (AlogMonitor.isMiuiProcess()) {
            Origin.callVoid();
        } else {
            if (sDisabled) {
                return;
            }
            if (C1257260iiH.LIZ()) {
                str2 = clipMsg(str, str2);
            }
            AlogMonitor.monitor(str, str2);
            Origin.callVoid();
        }
    }

    public static void e(String str, String str2) {
        if (AlogMonitor.isMiuiProcess()) {
            Origin.callVoid();
        } else {
            if (sDisabled) {
                return;
            }
            if (C1257260iiH.LIZ()) {
                str2 = clipMsg(str, str2);
            }
            AlogMonitor.monitor(str, str2);
            Origin.callVoid();
        }
    }

    public static void i(String str, String str2) {
        if (AlogMonitor.isMiuiProcess()) {
            Origin.callVoid();
        } else {
            if (sDisabled) {
                return;
            }
            if (C1257260iiH.LIZ()) {
                str2 = clipMsg(str, str2);
            }
            AlogMonitor.monitor(str, str2);
            Origin.callVoid();
        }
    }

    public static void w(String str, String str2) {
        if (AlogMonitor.isMiuiProcess()) {
            Origin.callVoid();
        } else {
            if (sDisabled) {
                return;
            }
            if (C1257260iiH.LIZ()) {
                str2 = clipMsg(str, str2);
            }
            AlogMonitor.monitor(str, str2);
            Origin.callVoid();
        }
    }

    public static String clipMsg(String str, String str2) {
        C1257290iiK c1257290iiK;
        int i;
        if (str != null && str2 != null && ((C433501fe.LIZJ == null || !C433501fe.LIZJ.contains(str)) && (c1257290iiK = C1257260iiH.LIZIZ) != null && (i = c1257290iiK.LIZIZ * 1024) > 0 && str2.length() > i)) {
            return str2.substring(0, i);
        }
        return str2;
    }
}
