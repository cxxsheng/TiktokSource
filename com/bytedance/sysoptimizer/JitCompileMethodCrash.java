package com.bytedance.sysoptimizer;

import X.C1278600jGh;
import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.shadowhook.ShadowHook;

/* loaded from: classes21.dex */
public class JitCompileMethodCrash {
    public static String TAG = "OPTIMIZER-JIT";
    public static boolean mOptimized;

    public static native boolean optimize(int i);

    public static boolean loadOptimizerOnNeed(Context context) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26 && i <= 31) {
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
                C1278600jGh c1278600jGh = new C1278600jGh();
                c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
                c1278600jGh.LIZIZ = true;
                ShadowHook.init(c1278600jGh.LIZ());
                boolean zOptimize = optimize(Build.VERSION.SDK_INT);
                mOptimized = zOptimize;
                return zOptimize;
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.JitCompileMethodCrash", "optimize", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
