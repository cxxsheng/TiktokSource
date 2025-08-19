package com.bytedance.jarvis.trace.lock;

import X.AbstractC1239610iFo;
import X.C1260390inK;
import X.C1261010ioK;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.trace.SimpleNativePerfMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Modifier;

/* loaded from: classes21.dex */
public final class LockMonitor extends SimpleNativePerfMonitor<LockMonitorConfig, C1261010ioK> {
    public static final LockMonitor INSTANCE = new LockMonitor(C1260390inK.LIZ());

    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor
    public long getCollectorBufferCapacity() {
        return 512L;
    }

    @Override // X.AbstractC1260740int
    public String getName() {
        return "cprf_jarvis_lock";
    }

    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor
    public int getType() {
        return 5;
    }

    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor
    public long[] getAsyncConfigs() {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long[] jArr = new long[7];
        Class cls = Long.TYPE;
        if (isNativeMethod(Object.class, "wait", cls, Integer.TYPE)) {
            j = 1;
        } else {
            j = 0;
        }
        jArr[0] = j;
        if (isNativeMethod(Object.class, "notify", new Class[0])) {
            j2 = 1;
        } else {
            j2 = 0;
        }
        jArr[1] = j2;
        if (isNativeMethod(Object.class, "notifyAll", new Class[0])) {
            j3 = 1;
        } else {
            j3 = 0;
        }
        jArr[2] = j3;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("sun.misc.Unsafe");
            Class cls2 = Boolean.TYPE;
            if (isNativeMethod(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "park", cls2, cls)) {
                j4 = 1;
            } else {
                j4 = 0;
            }
            jArr[3] = j4;
            if (isNativeMethod(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "unpark", Object.class)) {
                j5 = 1;
            } else {
                j5 = 0;
            }
            jArr[4] = j5;
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("jdk.internal.misc.Unsafe");
            if (isNativeMethod(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2, "park", cls2, cls)) {
                j6 = 1;
            } else {
                j6 = 0;
            }
            jArr[5] = j6;
            if (isNativeMethod(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2, "unpark", Object.class)) {
                j7 = 1;
            } else {
                j7 = 0;
            }
            jArr[6] = j7;
            return jArr;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.tra2.loc20.LockMonitor", "getAsyncConfigs", "java/lang/Exception", ProfileManager.VERSION);
            jArr[3] = 0;
            jArr[4] = 0;
            jArr[5] = 0;
            jArr[6] = 0;
            return jArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor
    public long[] getConfigs() {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        LockMonitorConfig lockMonitorConfig = (LockMonitorConfig) getMonitorConfig();
        long[] jArr = new long[7];
        if (lockMonitorConfig != null) {
            jArr[0] = lockMonitorConfig.getBlockTimeMsThreshold();
            long j6 = 1;
            if (lockMonitorConfig.isWithStackTrace()) {
                j = 1;
            } else {
                j = 0;
            }
            jArr[1] = j;
            Class cls = Long.TYPE;
            if (isNativeMethod(Object.class, "wait", cls, Integer.TYPE)) {
                j2 = 1;
            } else {
                j2 = 0;
            }
            jArr[2] = j2;
            if (isNativeMethod(Object.class, "notify", new Class[0])) {
                j3 = 1;
            } else {
                j3 = 0;
            }
            jArr[3] = j3;
            if (isNativeMethod(Object.class, "notifyAll", new Class[0])) {
                j4 = 1;
            } else {
                j4 = 0;
            }
            jArr[4] = j4;
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("sun.misc.Unsafe");
                if (isNativeMethod(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "park", Boolean.TYPE, cls)) {
                    j5 = 1;
                } else {
                    j5 = 0;
                }
                jArr[5] = j5;
                if (!isNativeMethod(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "unpark", Object.class)) {
                    j6 = 0;
                }
                jArr[6] = j6;
                return jArr;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ja.tra2.loc20.LockMonitor", "getConfigs", "java/lang/Exception", ProfileManager.VERSION);
                jArr[5] = 0;
                jArr[6] = 0;
            }
        }
        return jArr;
    }

    public LockMonitor(Context context) {
        super(context, true);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0ioK] */
    @Override // com.bytedance.jarvis.trace.SimpleNativePerfMonitor
    public C1261010ioK wrapNativeCollectResult(final Object obj) {
        getName();
        return new AbstractC1239610iFo(obj) { // from class: X.0ioK
        };
    }

    public static boolean isNativeMethod(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            return Modifier.isNative(cls.getMethod(str, clsArr).getModifiers());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.tra2.loc20.LockMonitor", "isNativeMethod", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
