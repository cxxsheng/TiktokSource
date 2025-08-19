package com.bytedance.common.jato.interpreter;

import android.os.Build;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes37.dex */
public class InterpreterBridge {
    public static String TAG = "InterpreterBridge";
    public static volatile boolean sIsLoadError;
    public static volatile boolean sIsLoaded;
    public static JatoListener sMonitor;

    public static native void chaOptInternal();

    public static native int initInterpreterBridgeInternal(int i);

    public static native void nterpGetShortyOptInternal();

    public static void chaOpt() {
        if (!Process.is64Bit()) {
            return;
        }
        chaOptInternal();
    }

    public static boolean checkEnable() {
        if (sIsLoaded && !sIsLoadError) {
            return true;
        }
        return false;
    }

    public static void nterpGetShortyOpt() {
        if (!Process.is64Bit()) {
            return;
        }
        nterpGetShortyOptInternal();
    }

    public static void initInterpreterBridge() {
        int i = Build.VERSION.SDK_INT;
        if (i <= 33 && i >= 24 && !sIsLoaded && !sIsLoadError) {
            try {
                int iInitInterpreterBridgeInternal = initInterpreterBridgeInternal(i);
                if (iInitInterpreterBridgeInternal != 0) {
                    JatoListener jatoListener = sMonitor;
                    if (jatoListener != null) {
                        jatoListener.onDebugInfo("InterpreterBridge init failed:" + iInitInterpreterBridgeInternal);
                    }
                    sIsLoadError = true;
                }
                sIsLoaded = true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.jat5.interpreter.InterpreterBridge", "initInterpreterBridge", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public static void setMonitor(JatoListener jatoListener) {
        sMonitor = jatoListener;
    }
}
