package com.bytedance.crash.npth_repair.nativeCrash;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.npth_repair.NpthRepair;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes14.dex */
public class ScudoVmaLeakFixer {
    public static boolean LIZ;
    public static int LIZIZ;

    public static native int nFixScudoVmaLeak();

    public static synchronized int LIZ() {
        if (NpthRepair.LIZJ == 0) {
            if (LIZ) {
                return -2;
            }
            LIZ = true;
            try {
                LIZIZ = nFixScudoVmaLeak();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.npth_repair.nativeCrash.ScudoVmaLeakFixer", "doFixCrash", "java/lang/Throwable", ProfileManager.VERSION);
                LIZIZ = -4;
            }
            return LIZIZ;
        }
        return -1;
    }
}
