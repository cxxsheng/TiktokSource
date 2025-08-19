package com.lynx.tasm.performance.longtasktiming;

import com.lynx.tasm.LynxBooleanOption;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxEnvKey;

/* loaded from: classes46.dex */
public class LynxLongTaskMonitor {
    public static boolean sEnable = LynxEnv.getBooleanFromExternalEnv(LynxEnvKey.ENABLE_LONG_TASK_TIMING, false);
    public static volatile boolean sIsNativeLibraryLoaded = false;

    public static native void nativeDidProcessTask();

    public static native void nativeUpdateLongTaskTimingIfNeed(String str, String str2, String str3);

    public static native void nativeWillProcessTask(String str, String str2, String str3, int i);

    public static void didProcessTask() {
        if (canExecute()) {
            nativeDidProcessTask();
        }
    }

    public static boolean canExecute() {
        if (sEnable) {
            if (!sIsNativeLibraryLoaded) {
                sIsNativeLibraryLoaded = LynxEnv.inst().isNativeLibraryLoaded();
            }
            return sIsNativeLibraryLoaded;
        }
        return false;
    }

    public static boolean willProcessTask(String str, int i, LynxBooleanOption lynxBooleanOption) {
        return willProcessTask("platform_func_task", str, null, i, lynxBooleanOption);
    }

    public static void updateLongTaskTimingIfNeed(String str, String str2, String str3) {
        if (canExecute()) {
            nativeUpdateLongTaskTimingIfNeed(str, str2, str3);
        }
    }

    public static boolean willProcessTask(String str, String str2, String str3, int i, LynxBooleanOption lynxBooleanOption) {
        if (lynxBooleanOption != LynxBooleanOption.FALSE && canExecute()) {
            nativeWillProcessTask(str, str2, str3, i);
            return true;
        }
        return false;
    }
}
