package com.bytedance.sysoptimizer;

import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class WmOverFlowOptimizer {
    public static boolean mOptimized;

    public static native boolean optimize();

    public static synchronized void fix(Context context) {
        if (mOptimized) {
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (i > 23 && i <= 25) {
            if (SysOptimizer.loadOptimizerLibrary(context)) {
                try {
                    optimize();
                    mOptimized = true;
                } catch (NoSuchMethodError e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.WmOverFlowOptimizer", "fix", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                } catch (UnsatisfiedLinkError e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.sys2.WmOverFlowOptimizer", "fix", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                }
            }
        }
    }
}
