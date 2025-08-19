package com.bytedance.sysoptimizer;

import X.C1278600jGh;
import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.shadowhook.ShadowHook;

/* loaded from: classes21.dex */
public class DetachCurrentThreadOpt {
    public static boolean sOptimized;

    public static native boolean optimize();

    public static boolean isTargetOSVersion() {
        if (Build.VERSION.SDK_INT <= 23) {
            return true;
        }
        return false;
    }

    public static synchronized void fix(Context context) {
        if (sOptimized) {
            return;
        }
        if (!isTargetOSVersion()) {
            return;
        }
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            C1278600jGh c1278600jGh = new C1278600jGh();
            c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
            c1278600jGh.LIZIZ = true;
            ShadowHook.init(c1278600jGh.LIZ());
            try {
                optimize();
                sOptimized = true;
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.DetachCurrentThreadOpt", "fix", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.DetachCurrentThreadOpt", "fix", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
    }

    public static void fix(Context context, int i) {
        fix(context);
    }
}
