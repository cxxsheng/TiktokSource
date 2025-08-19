package com.bytedance.vmsdk.log;

import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;

/* loaded from: classes21.dex */
public class VLog {
    public static long alogNativePtr = 0;
    public static int[] sNativeLevelMap = null;
    public static int sNativeMinLogLevel = 6;
    public static int sTryCounts;

    public static native void nativeInitALogNative(long j, boolean z);

    public static native void nativeInternalLog(int i, String str, String str2);

    public static native void nativeSetNativeMinLogLevel(int i);

    public static long getALogPtr() {
        return alogNativePtr;
    }

    public static void initALogLazy() {
        loadALogDependency();
    }

    public static void onEnvReady() {
        setMinimumLoggingLevel(4);
    }

    public static boolean detectALogDependence() {
        long aLogNativeAddress = ALogReflect.getALogNativeAddress();
        if (aLogNativeAddress != 0) {
            initALog(aLogNativeAddress);
            return true;
        }
        int i = sTryCounts + 1;
        sTryCounts = i;
        if (i == 120) {
            return true;
        }
        return false;
    }

    public static void init() {
        try {
            onEnvReady();
            long aLogNativeAddress = ALogReflect.getALogNativeAddress();
            if (aLogNativeAddress != 0) {
                initALog(aLogNativeAddress);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.vms.log.VLog", "in", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void initNativeLogLevelMap() {
        if (sNativeLevelMap == null) {
            sNativeLevelMap = new int[]{0, 0, -1, 0, 0, 1, 2, 3};
        }
    }

    public static void loadALogDependency() {
        if (!detectALogDependence()) {
            new PthreadTimer("msdk/log/VLog").schedule(new TransmitTimerTask() { // from class: com.bytedance.vmsdk.log.VLog.1
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    try {
                        StackCarrier.replay(this);
                        com_bytedance_vmsdk_log_VLog$1_fork_by_async_run();
                    } finally {
                        StackCarrier.restore(this);
                    }
                }

                public void com_bytedance_vmsdk_log_VLog$1_fork_by_async_run() {
                    if (VLog.detectALogDependence()) {
                        cancel();
                    }
                }
            }, 0L, 500L);
        }
    }

    public static void initALog(long j) {
        boolean z;
        if (Build.VERSION.SDK_INT > 24) {
            z = true;
        } else {
            z = false;
        }
        alogNativePtr = j;
        nativeInitALogNative(j, z);
    }

    public static void setMinimumLoggingLevel(int i) {
        try {
            initNativeLogLevelMap();
            nativeSetNativeMinLogLevel(sNativeLevelMap[i]);
            if (sNativeMinLogLevel != i) {
                sNativeMinLogLevel = i;
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.b.vms.log.VLog", "setMinimumLoggingLevel", "java/lang/ArrayIndexOutOfBoundsException", ProfileManager.VERSION);
            sNativeMinLogLevel = 6;
            nativeSetNativeMinLogLevel(sNativeLevelMap[6]);
        }
    }

    public static void d(String str, String str2) {
        internalLog(3, str, str2);
    }

    public static void e(String str, String str2) {
        internalLog(6, str, str2);
    }

    public static void i(String str, String str2) {
        internalLog(4, str, str2);
    }

    public static void v(String str, String str2) {
        internalLog(2, str, str2);
    }

    public static void w(String str, String str2) {
        internalLog(5, str, str2);
    }

    public static void internalLog(int i, String str, String str2) {
        try {
            nativeInternalLog(i, str, str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.vms.log.VLog", "internalLog", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
