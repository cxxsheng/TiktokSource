package com.bytedance.sysoptimizer;

import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class NougatJitCompileOptimizer {
    public static boolean sOptimized;

    public static native void optimize();

    public static synchronized void fix(Context context) {
        if (sOptimized) {
            return;
        }
        if (Build.VERSION.SDK_INT != 24) {
            return;
        }
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            try {
                try {
                    optimize();
                    sOptimized = true;
                } catch (NoSuchMethodError e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.NougatJitCompileOptimizer", "fix", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                }
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.NougatJitCompileOptimizer", "fix", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
    }
}
