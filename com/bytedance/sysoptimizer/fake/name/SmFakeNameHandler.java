package com.bytedance.sysoptimizer.fake.name;

import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.SysOptimizer;

/* loaded from: classes.dex */
public class SmFakeNameHandler {
    public static String TAG = "SYSOPTIMIZER";
    public static volatile boolean inited;

    public static boolean inAndroid5x() {
        return false;
    }

    public static native void replace(int i);

    public static boolean shouldFix() {
        if (inAndroid5x() && Build.MODEL.startsWith("SM-")) {
            return true;
        }
        return false;
    }

    public static synchronized void start(Context context) {
        if (!shouldFix()) {
            return;
        }
        if (inited) {
            return;
        }
        inited = true;
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            try {
                replace(Build.VERSION.SDK_INT);
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.fak1.name.SmFakeNameHandler", "st", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.fak1.name.SmFakeNameHandler", "st", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
    }
}
