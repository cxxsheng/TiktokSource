package com.bytedance.sysoptimizer;

import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class ONativeCryptoCRLOptimizer {
    public static boolean sOptimized;

    public static native boolean optimize();

    public static synchronized void fix(Context context) {
        if (sOptimized) {
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if ((i == 27 || i == 26) && SysOptimizer.loadOptimizerLibrary(context)) {
            try {
                try {
                    optimize();
                    sOptimized = true;
                } catch (UnsatisfiedLinkError e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.ONativeCryptoCRLOptimizer", "fix", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                }
            } catch (NoSuchMethodError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.ONativeCryptoCRLOptimizer", "fix", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            }
        }
    }
}
