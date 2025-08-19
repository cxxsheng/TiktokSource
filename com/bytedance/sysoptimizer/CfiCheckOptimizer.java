package com.bytedance.sysoptimizer;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class CfiCheckOptimizer {
    public static boolean mOptimized;

    public static native boolean disableCfiCheck();

    public static boolean loadOptimizerOnNeed(Context context) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29 && i <= 30 && Process.is64Bit()) {
            return SysOptimizer.loadOptimizerLibrary(context);
        }
        return false;
    }

    public static synchronized boolean optimize(Context context) {
        if (mOptimized) {
            return true;
        }
        if (loadOptimizerOnNeed(context)) {
            try {
                boolean zDisableCfiCheck = disableCfiCheck();
                mOptimized = zDisableCfiCheck;
                return zDisableCfiCheck;
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.CfiCheckOptimizer", "optimize", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
