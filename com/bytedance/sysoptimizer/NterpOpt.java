package com.bytedance.sysoptimizer;

import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class NterpOpt {
    public static boolean sOptimized;

    public static native boolean optimize();

    public static synchronized void fix(Context context) {
        if (sOptimized) {
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && i <= 33 && SysOptimizer.loadOptimizerLibrary(context)) {
            try {
                try {
                    optimize();
                    sOptimized = true;
                } catch (UnsatisfiedLinkError e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.NterpOpt", "fix", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                }
            } catch (NoSuchMethodError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.NterpOpt", "fix", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            }
        }
    }
}
