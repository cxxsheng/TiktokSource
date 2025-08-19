package com.bytedance.jarvis.core.scene.monitor;

import X.C1260320inD;
import X.C1260650ink;
import X.C1261420ioz;
import X.C440490H8y;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.core.scene.monitor.SpikeCPUTimeMonitor;
import com.bytedance.jarvis.scene.SpikeCPUTimeMonitorConfig;
import com.bytedance.jarvis.trace.stack.SamplingMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class SpikeCPUTimeMonitor {
    public static SpikeCPUTimeMonitor INSTANCE = new SpikeCPUTimeMonitor();
    public SpikeCPUTimeMonitorConfig config;

    public static native void nativeUpdateConfig(boolean z, float f, int i, double d);

    public void start() {
        if (SpikeCheckThread.LIZ.compareAndSet(false, true)) {
            ThreadMethodProxy.start(SpikeCheckThread.LIZIZ);
        }
    }

    public void stop() {
        nativeUpdateConfig(false, 127.0f, UserPublishActiveness.INVALID_VALUE, 0.0d);
    }

    public void updateMonitorConfig(SpikeCPUTimeMonitorConfig spikeCPUTimeMonitorConfig) {
        if (spikeCPUTimeMonitorConfig == null) {
            nativeUpdateConfig(false, 2.14748365E9f, UserPublishActiveness.INVALID_VALUE, 0.0d);
        } else if (this.config != spikeCPUTimeMonitorConfig) {
            nativeUpdateConfig(spikeCPUTimeMonitorConfig.isOpen(), spikeCPUTimeMonitorConfig.getSpikeThresholdRate(), spikeCPUTimeMonitorConfig.getMaxCombo(), spikeCPUTimeMonitorConfig.getSamplingRate());
        }
        this.config = spikeCPUTimeMonitorConfig;
        if (spikeCPUTimeMonitorConfig != null && spikeCPUTimeMonitorConfig.isOpen()) {
            start();
        }
    }

    public static void report(final long j, final long j2, final long j3, final long j4, final int i) {
        Activity activity;
        WeakReference<Activity> weakReference = C1261420ioz.LIZ().a;
        final String name = null;
        if (weakReference != null && (activity = weakReference.get()) != null) {
            name = activity.getClass().getName();
        }
        C440490H8y.LIZ().post(new Runnable() { // from class: X.0inh
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                SpikeCPUTimeMonitor.lambda$report$0(j3, j4, i, name, j, j2);
            }
        });
    }

    public static /* synthetic */ void lambda$report$0(long j, long j2, int i, String str, long j3, long j4) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strLIZIZ = C1260320inD.LIZIZ();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("wallTime", j);
            jSONObject.put("cpuTime", j2);
            jSONObject.put("cores", i);
            jSONObject.put("activity", str);
            SpikeCPUTimeMonitorConfig spikeCPUTimeMonitorConfig = INSTANCE.config;
            if (spikeCPUTimeMonitorConfig != null) {
                jSONObject.put("samplingRate", spikeCPUTimeMonitorConfig.getSamplingRate());
            }
            SamplingMonitor.INSTANCE.flushPart(strLIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C1260320inD.LIZ(20201, jCurrentTimeMillis, jSONObject)), new C1260650ink(j3), new C1260650ink(j4));
            C1260320inD.LIZLLL(20201, jCurrentTimeMillis, strLIZIZ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.co.sce.mon.spi2", "lam32", "org/json/JSONException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }
}
