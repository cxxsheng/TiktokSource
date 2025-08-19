package com.bytedance.sysoptimizer;

import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes21.dex */
public class ArtOptimizer {
    public static String TAG = "SYSOPTIMIZER";
    public static boolean mOptimized;

    public static native boolean disableDumpOatFile(int i);

    public static native boolean increaseSuspendTime(int i);

    public static boolean loadOptimizerOnNeed(Context context) {
        if (Build.VERSION.SDK_INT > 23) {
            return false;
        }
        return SysOptimizer.loadOptimizerLibrary(context);
    }

    public static synchronized boolean disableDumpOatFileForANR(Context context) {
        if (mOptimized) {
            return true;
        }
        int i = Build.VERSION.SDK_INT;
        if (i != 29 || !SysOptimizer.loadOptimizerLibrary(context)) {
            return false;
        }
        try {
            boolean zDisableDumpOatFile = disableDumpOatFile(i);
            mOptimized = zDisableDumpOatFile;
            return zDisableDumpOatFile;
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.sys2.ArtOptimizer", "disableDumpOatFileForANR", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            return false;
        }
    }

    public static synchronized boolean optSuspendTimeout(Context context) {
        if (mOptimized) {
            return true;
        }
        if (!loadOptimizerOnNeed(context)) {
            return false;
        }
        try {
            boolean zIncreaseSuspendTime = increaseSuspendTime(Build.VERSION.SDK_INT);
            mOptimized = zIncreaseSuspendTime;
            return zIncreaseSuspendTime;
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.sys2.ArtOptimizer", "optSuspendTimeout", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            return false;
        }
    }
}
