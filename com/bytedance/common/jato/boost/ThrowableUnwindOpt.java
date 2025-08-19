package com.bytedance.common.jato.boost;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class ThrowableUnwindOpt {
    public static native boolean optimizeFileExistUnwind();

    public static void doOptimize() {
        if (Build.VERSION.SDK_INT <= 28) {
            return;
        }
        JatoNativeLoader.loadLibrary();
        try {
            optimizeFileExistUnwind();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.boo3.ThrowableUnwindOpt", "doOptimize", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
