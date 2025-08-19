package com.bytedance.common.jato.boost;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class HiddenApiOpt {
    public static native boolean nOptimize();

    public static void doOptimize() {
        if (Build.VERSION.SDK_INT <= 30) {
            return;
        }
        JatoNativeLoader.loadLibrary();
        try {
            nOptimize();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.boo3.HiddenApiOpt", "doOptimize", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
