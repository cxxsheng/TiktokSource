package com.ss.avframework.utils;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.engine.MediaEngineFactory;
import java.io.File;
import java.io.IOException;

/* loaded from: classes8.dex */
public class Monitor {
    public static String cpuName;
    public static TEBundle sMonitorDataBase = new TEBundle();
    public static boolean sInitLogDone = false;
    public static boolean sEnableCPULoadWithTop = false;

    /* renamed from: com_ss_avframework_utils_Monitor_-1340151646_java_lang_Runtime_exec, reason: not valid java name */
    public static Process m1006x35e6441f(Runtime runtime, String[] strArr) throws IOException {
        if (HeliosOptimize.shouldSkip(102900, runtime)) {
            return runtime.exec(strArr);
        }
        Object[] objArr = {strArr};
        if (HeliosOptimize.shouldSkip(102900, runtime, objArr)) {
            return runtime.exec(strArr);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "([Ljava/lang/String;)Ljava/lang/Process;");
        extraInfo.setHashTokenValue(-1340151646);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102900, "java/lang/Runtime", "exec", runtime, objArr, "java.lang.Process", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102900, "java/lang/Runtime", "exec", runtime, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (Process) resultPreInvoke.getReturnValue();
        }
        Process processExec = runtime.exec(strArr);
        heliosApiHook.postInvoke(102900, "java/lang/Runtime", "exec", runtime, objArr, processExec, extraInfo, true);
        return processExec;
    }

    public static native void nativeDisableLogFile(boolean z);

    public static native double nativeGetAppPrecentageOnCPU();

    public static native long nativeGetAppRSSKB();

    public static native long nativeGetAppVSSKB();

    public static native double nativeGetCPUPrecentage();

    public static native double nativeGetSystemPrecentageOnCPU();

    public static native int nativeGetThreadCount();

    public static native double nativeGetUserPrecentageOnCPU();

    public static native boolean nativeInitLogFile(String str, int i);

    public static native boolean nativeIsDisableLogFile();

    public static native void nativeWriteLog(String str, int i, String str2);

    public static String getCpuName() {
        return cpuName;
    }

    public Monitor() {
        MediaEngineFactory.getVersion();
    }

    public static double getAppPrecentageOnCPU() {
        return nativeGetAppPrecentageOnCPU() * 100.0d;
    }

    public static long getAppRSSKB() {
        return nativeGetAppRSSKB();
    }

    public static long getAppVSSKB() {
        return nativeGetAppVSSKB();
    }

    public static double getCPUPrecentage() {
        return nativeGetCPUPrecentage() * 100.0d;
    }

    public static double getSystemPrecentageOnCPU() {
        return nativeGetSystemPrecentageOnCPU() * 100.0d;
    }

    public static int getThreadCount() {
        return nativeGetThreadCount();
    }

    public static double getUserPrecentageOnCPU() {
        return nativeGetUserPrecentageOnCPU() * 100.0d;
    }

    public static boolean isDisableLogFile() {
        return nativeIsDisableLogFile();
    }

    public static void disableLogFile(boolean z) {
        nativeDisableLogFile(z);
    }

    public static void enableCPULoadStaticsWithTop(boolean z) {
        sEnableCPULoadWithTop = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x009e A[PHI: r19
      0x009e: PHI (r19v8 double) = (r19v6 double), (r19v6 double), (r19v6 double), (r19v10 double) binds: [B:15:0x007c, B:17:0x0080, B:19:0x0088, B:21:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.avframework.utils.TEBundle staticsCPUInfoOnTop(long r26) throws java.lang.InterruptedException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.utils.Monitor.staticsCPUInfoOnTop(long):com.ss.avframework.utils.TEBundle");
    }

    public static void initLogFile(Context context, int i) throws IOException {
        if (context == null) {
            return;
        }
        if (sInitLogDone) {
            nativeInitLogFile("", i);
            return;
        }
        String str = null;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir == null) {
            return;
        }
        if (!fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.exists()) {
            try {
                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.createNewFile();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.ut.Monitor", "initLogFile", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.exists()) {
            new StringBuilder();
            String strC = O.C(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath(), "/live_core.bin");
            File file = new File(strC);
            if (file.exists()) {
                new StringBuilder();
                try {
                    file.renameTo(new File(O.C(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath(), "/live_core.old.bin")));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.av.ut.Monitor", "initLogFile", "java/lang/Throwable", ProfileManager.VERSION);
                }
                file = new File(strC);
            }
            if (!file.exists()) {
                try {
                    file.createNewFile();
                    str = strC;
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.av.ut.Monitor", "initLogFile", "java/io/IOException", ProfileManager.VERSION);
                }
            } else {
                str = strC;
            }
        }
        if (!TextUtils.isEmpty(str)) {
            sInitLogDone = nativeInitLogFile(str, i);
        }
    }

    public static void writeLog(String str, int i, String str2) {
        nativeWriteLog(str, i, str2);
    }
}
