package com.bytedance.crash.npth_repair.nativeCrash;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.npth_repair.NpthRepair;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes14.dex */
public class DvmSuspendTimeOpt {
    public static boolean LIZ;
    public static int LIZIZ;

    public static native int nSuspendTimeOpt();

    public static synchronized int LIZ() {
        if (NpthRepair.LIZJ == 0) {
            if (LIZ) {
                return -2;
            }
            LIZ = true;
            try {
                LIZIZ = nSuspendTimeOpt();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.npth_repair.nativeCrash.DvmSuspendTimeOpt", "doFixCrash", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                LIZIZ = -4;
            }
            return LIZIZ;
        }
        return -1;
    }
}
