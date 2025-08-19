package com.bytedance.common.jato.boost;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class MalloptOptimizer {
    public static boolean sInited;

    public static native boolean nMalloptOptimize(int i);

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static synchronized void optimize(int i) {
        if (sInited) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28) {
            return;
        }
        try {
            if (nMalloptOptimize(i)) {
                sInited = true;
            }
        } catch (NoSuchMethodError e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.boo3.MalloptOptimizer", "optimize", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (UnsatisfiedLinkError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.com.jat5.boo3.MalloptOptimizer", "optimize", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }
}
