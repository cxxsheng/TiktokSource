package com.bytedance.jarvis.trace.stack;

import X.AbstractC1239610iFo;
import X.C1260390inK;
import X.C1260630ini;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.trace.SimpleNativePerfMonitor;
import com.bytedance.jarvis.trace.lock.LockMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Random;

/* loaded from: classes21.dex */
public class SamplingMonitor extends SimpleNativePerfMonitor<SamplingMonitorConfig, C1260630ini> {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final SamplingMonitor INSTANCE = new SamplingMonitor(C1260390inK.LIZ());

    public static native void nativeCaptureMainThreadOnce();

    @Override // X.AbstractC1260740int
    public String getName() {
        return "cprf_jarvis_sampling";
    }

    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor
    public int getType() {
        return 7;
    }

    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor, X.AbstractC1260730ins
    public void start() {
        super.start();
    }

    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor, X.AbstractC1260730ins
    public void stop() {
        super.stop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor
    public long getCollectorBufferCapacity() {
        return ((SamplingMonitorConfig) getMonitorConfig()).getBufferSize();
    }

    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor
    public long[] getAsyncConfigs() {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long[] jArr = new long[7];
        Class cls = Long.TYPE;
        long j7 = 1;
        if (LockMonitor.isNativeMethod(Object.class, "wait", cls, Integer.TYPE)) {
            j = 1;
        } else {
            j = 0;
        }
        jArr[0] = j;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("sun.misc.Unsafe");
            if (LockMonitor.isNativeMethod(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "park", Boolean.TYPE, cls)) {
                j5 = 1;
            } else {
                j5 = 0;
            }
            jArr[1] = j5;
            if (LockMonitor.isNativeMethod(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "unpark", Object.class)) {
                j6 = 1;
            } else {
                j6 = 0;
            }
            jArr[2] = j6;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.tra2.stack.SamplingMonitor", "getAsyncConfigs", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("jdk.internal.misc.Unsafe");
            if (LockMonitor.isNativeMethod(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2, "park", Boolean.TYPE, Long.TYPE)) {
                j3 = 1;
            } else {
                j3 = 0;
            }
            jArr[3] = j3;
            if (LockMonitor.isNativeMethod(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2, "unpark", Object.class)) {
                j4 = 1;
            } else {
                j4 = 0;
            }
            jArr[4] = j4;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ja.tra2.stack.SamplingMonitor", "getAsyncConfigs", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (LockMonitor.isNativeMethod(Object.class, "notify", new Class[0])) {
            j2 = 1;
        } else {
            j2 = 0;
        }
        jArr[5] = j2;
        if (!LockMonitor.isNativeMethod(Object.class, "notifyAll", new Class[0])) {
            j7 = 0;
        }
        jArr[6] = j7;
        return jArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor
    public long[] getConfigs() {
        int nativeSamplingType;
        long j;
        long j2;
        long j3;
        long j4;
        SamplingMonitorConfig samplingMonitorConfig = (SamplingMonitorConfig) getMonitorConfig();
        if (samplingMonitorConfig.getNativeSamplingRate() > 0.0d && new Random().nextDouble() < samplingMonitorConfig.getNativeSamplingRate()) {
            nativeSamplingType = samplingMonitorConfig.getNativeSamplingType();
        } else {
            nativeSamplingType = 0;
        }
        long[] jArr = new long[17];
        jArr[0] = samplingMonitorConfig.getMainThreadInterval();
        jArr[1] = samplingMonitorConfig.getOtherThreadInterval();
        jArr[2] = nativeSamplingType;
        jArr[3] = samplingMonitorConfig.getMainThreadNativeInterval();
        jArr[4] = samplingMonitorConfig.getOtherThreadNativeInterval();
        jArr[5] = samplingMonitorConfig.getClockType();
        jArr[6] = samplingMonitorConfig.getStackWalkKind();
        long j5 = 1;
        if (!samplingMonitorConfig.isDisableObjectAllocation()) {
            j = 1;
        } else {
            j = 0;
        }
        jArr[7] = j;
        if (samplingMonitorConfig.isEnableRusage()) {
            j2 = 1;
        } else {
            j2 = 0;
        }
        jArr[8] = j2;
        if (samplingMonitorConfig.isEnableWakeup()) {
            j3 = 1;
        } else {
            j3 = 0;
        }
        jArr[9] = j3;
        if (samplingMonitorConfig.isEnableThreadNames()) {
            j4 = 1;
        } else {
            j4 = 0;
        }
        jArr[10] = j4;
        if (!samplingMonitorConfig.isShadowPause()) {
            j5 = 0;
        }
        jArr[11] = j5;
        jArr[12] = samplingMonitorConfig.getClockResolution();
        jArr[13] = samplingMonitorConfig.getThreadStateInterval();
        jArr[14] = samplingMonitorConfig.getThreadStateBufferSize();
        jArr[15] = samplingMonitorConfig.getFrameThresholdMs();
        jArr[16] = samplingMonitorConfig.getFrameInfoBufferSize();
        return jArr;
    }

    public SamplingMonitor(Context context) {
        super(context, true);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0ini] */
    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor
    public C1260630ini wrapNativeCollectResult(Object obj) {
        final byte[] bArr = (byte[]) obj;
        return new AbstractC1239610iFo(bArr) { // from class: X.0ini
        };
    }

    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor, X.AbstractC1260720inr
    public void onFlush(String str, String str2) {
        nativeCaptureMainThreadOnce();
        super.onFlush(str, str2);
    }
}
