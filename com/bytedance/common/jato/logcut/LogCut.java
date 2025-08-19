package com.bytedance.common.jato.logcut;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes21.dex */
public class LogCut {
    public static int LOGCUT_ALL_LOG = 20002;
    public static int LOGCUT_JNI_LOG = 20001;
    public static int LOGCUT_NATIVE_LOG = 20000;
    public static String TAG = "LogCut";
    public static volatile boolean sIsLoadError = false;
    public static volatile boolean sIsLoaded = false;
    public static JatoListener sMonitor = null;
    public static int sType = 20002;

    public static native int initLogCutInternal(int i, int i2);

    public static native void logCutStartInternal();

    public static native void logCutStopInternal();

    public static boolean checkEnable() {
        if (sIsLoaded && !sIsLoadError) {
            return true;
        }
        return false;
    }

    public static void logCutStart() {
        if (checkEnable()) {
            logCutStartInternal();
        }
    }

    public static void logCutStop() {
        if (checkEnable()) {
            logCutStopInternal();
        }
    }

    public static void setMonitor(JatoListener jatoListener) {
        sMonitor = jatoListener;
    }

    public static void initLogCut(int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 32) {
            return;
        }
        if (sType != i) {
            sIsLoaded = false;
            sIsLoadError = false;
        }
        if (!sIsLoaded && !sIsLoadError) {
            try {
                int iInitLogCutInternal = initLogCutInternal(i, i2);
                if (iInitLogCutInternal != 0) {
                    JatoListener jatoListener = sMonitor;
                    if (jatoListener != null) {
                        jatoListener.onDebugInfo("logcut init failed:" + iInitLogCutInternal);
                    }
                    sIsLoadError = true;
                }
                sIsLoaded = true;
                sType = i;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.jat5.logcut.LogCut", "initLogCut", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }
}
