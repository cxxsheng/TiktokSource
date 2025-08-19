package com.bytedance.jarvis.core.scene.monitor;

import X.C1260320inD;
import X.C1260650ink;
import X.C440490H8y;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.core.scene.monitor.SpikeAllocationMonitor;
import com.bytedance.jarvis.scene.SpikeAllocationMonitorConfig;
import com.bytedance.jarvis.trace.stack.SamplingMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class SpikeAllocationMonitor {
    public static SpikeAllocationMonitor INSTANCE = new SpikeAllocationMonitor();
    public SpikeAllocationMonitorConfig config;

    public static native void nativeUpdateConfig(boolean z, int i, int i2, double d);

    public void start() {
        if (SpikeCheckThread.LIZ.compareAndSet(false, true)) {
            ThreadMethodProxy.start(SpikeCheckThread.LIZIZ);
        }
    }

    public void stop() {
        nativeUpdateConfig(false, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, 0.0d);
    }

    public void updateMonitorConfig(SpikeAllocationMonitorConfig spikeAllocationMonitorConfig) {
        if (spikeAllocationMonitorConfig == null) {
            nativeUpdateConfig(false, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, 0.0d);
        } else if (this.config != spikeAllocationMonitorConfig) {
            nativeUpdateConfig(spikeAllocationMonitorConfig.isOpen(), spikeAllocationMonitorConfig.getSpikeThresholdMB(), spikeAllocationMonitorConfig.getMaxCombo(), spikeAllocationMonitorConfig.getSamplingRate());
        }
        this.config = spikeAllocationMonitorConfig;
        if (spikeAllocationMonitorConfig != null && spikeAllocationMonitorConfig.isOpen()) {
            start();
        }
    }

    public static void report(final long j, final long j2, final long j3) {
        C440490H8y.LIZ().post(new Runnable() { // from class: X.0ing
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                SpikeAllocationMonitor.lambda$report$0(j3, j, j2);
            }
        });
    }

    public static /* synthetic */ void lambda$report$0(long j, long j2, long j3) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strLIZIZ = C1260320inD.LIZIZ();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("bytes", j);
            SpikeAllocationMonitorConfig spikeAllocationMonitorConfig = INSTANCE.config;
            if (spikeAllocationMonitorConfig != null) {
                jSONObject.put("samplingRate", spikeAllocationMonitorConfig.getSamplingRate());
            }
            SamplingMonitor.INSTANCE.flushPart(strLIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C1260320inD.LIZ(20101, jCurrentTimeMillis, jSONObject)), new C1260650ink(j2), new C1260650ink(j3));
            C1260320inD.LIZLLL(20101, jCurrentTimeMillis, strLIZIZ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.co.sce.mon.spi3", "lam32", "org/json/JSONException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }
}
