package com.bytedance.sysoptimizer;

import android.content.Context;
import android.os.Build;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class JitCodeCacheShrinker {
    public static String TAG = "OPTIMIZER-JitCodeCacheShrinker";
    public static boolean mOptimized;

    public static native boolean native_shrink(int i, int i2);

    public static boolean loadOptimizerOnNeed(Context context) {
        return SysOptimizer.loadOptimizerLibrary(context);
    }

    public static synchronized void shrink(Context context, int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29 && i2 <= 33) {
            if (mOptimized) {
                return;
            }
            if (loadOptimizerOnNeed(context)) {
                try {
                    ByteHook.init();
                    mOptimized = native_shrink(i2, i);
                } catch (UnsatisfiedLinkError e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.JitCodeCacheShrinker", "shrink", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                }
            }
        }
    }
}
