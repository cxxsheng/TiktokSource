package com.bytedance.sysoptimizer;

import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class VivoPerfFrameInfoManagerImplOptimizer {
    public static boolean sOptimized;

    public static native boolean optimize();

    public static synchronized void fix(Context context) {
        if (sOptimized) {
            return;
        }
        String strTrim = Build.MODEL.toLowerCase().trim();
        if (Build.VERSION.SDK_INT >= 27 && ((strTrim.contains("vivo") || strTrim.contains("oppo")) && SysOptimizer.loadOptimizerLibrary(context))) {
            try {
                try {
                    optimize();
                    sOptimized = true;
                } catch (UnsatisfiedLinkError e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.VivoPerfFrameInfoManagerImplOptimizer", "fix", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                }
            } catch (NoSuchMethodError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.VivoPerfFrameInfoManagerImplOptimizer", "fix", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            }
        }
    }
}
