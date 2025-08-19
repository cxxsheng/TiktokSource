package com.bytedance.crash.npth_repair.nativeCrash;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.npth_repair.NpthRepair;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes14.dex */
public class ArtDumpNativeStackFixer {
    public static boolean LIZ;
    public static int LIZIZ;

    public static native int nStartFixDumpNativeStack();

    public static native void nStopFixDumpNativeStack();

    public static synchronized int LIZ() {
        if (NpthRepair.LIZJ == 0) {
            if (LIZ) {
                return -2;
            }
            LIZ = true;
            try {
                LIZIZ = nStartFixDumpNativeStack();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.npth_repair.nativeCrash.ArtDumpNativeStackFixer", "doFixCrash", "java/lang/Throwable", ProfileManager.VERSION);
                LIZIZ = -4;
            }
            return LIZIZ;
        }
        return -1;
    }
}
