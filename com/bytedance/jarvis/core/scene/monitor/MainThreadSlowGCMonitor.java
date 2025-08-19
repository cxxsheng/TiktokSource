package com.bytedance.jarvis.core.scene.monitor;

import X.C1260320inD;
import X.C440490H8y;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.core.scene.monitor.MainThreadSlowGCMonitor;
import com.bytedance.jarvis.scene.MainThreadSlowGCMonitorConfig;
import com.bytedance.jarvis.trace.stack.SamplingMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class MainThreadSlowGCMonitor {
    public static MainThreadSlowGCMonitor INSTANCE = new MainThreadSlowGCMonitor();
    public MainThreadSlowGCMonitorConfig config;

    public static native void nativeUpdateConfig(boolean z, long j, double d);

    public void start() {
    }

    public void stop() {
        nativeUpdateConfig(false, Long.MAX_VALUE, 0.0d);
    }

    public void updateMonitorConfig(MainThreadSlowGCMonitorConfig mainThreadSlowGCMonitorConfig) {
        if (mainThreadSlowGCMonitorConfig == null) {
            nativeUpdateConfig(false, Long.MAX_VALUE, 0.0d);
        } else if (this.config != mainThreadSlowGCMonitorConfig) {
            nativeUpdateConfig(mainThreadSlowGCMonitorConfig.isOpen(), mainThreadSlowGCMonitorConfig.getSlowGCThresholdMs(), mainThreadSlowGCMonitorConfig.getSamplingRate());
        }
        this.config = mainThreadSlowGCMonitorConfig;
    }

    public static void report(final long j, final long j2) {
        C440490H8y.LIZ().post(new Runnable() { // from class: X.0inf
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                MainThreadSlowGCMonitor.lambda$report$0(j, j2);
            }
        });
    }

    public static /* synthetic */ void lambda$report$0(long j, long j2) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strLIZIZ = C1260320inD.LIZIZ();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("gcDurationNs", j);
            jSONObject.put("gcCPUDurationNs", j2);
            MainThreadSlowGCMonitorConfig mainThreadSlowGCMonitorConfig = INSTANCE.config;
            if (mainThreadSlowGCMonitorConfig != null) {
                jSONObject.put("samplingRate", mainThreadSlowGCMonitorConfig.getSamplingRate());
            }
            SamplingMonitor.INSTANCE.flush(strLIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C1260320inD.LIZ(20102, jCurrentTimeMillis, jSONObject)));
            C1260320inD.LIZLLL(20102, jCurrentTimeMillis, strLIZIZ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.co.sce.mon.mai26", "lam32", "org/json/JSONException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }
}
