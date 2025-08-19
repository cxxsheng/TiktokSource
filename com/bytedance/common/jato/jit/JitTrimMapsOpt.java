package com.bytedance.common.jato.jit;

import android.os.Build;
import android.os.Process;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class JitTrimMapsOpt {
    public static volatile boolean sJitTrimMapsOptInited;

    public static native int nEnable(int i);

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static int enable(int i) {
        int iNEnable = -1;
        if (sJitTrimMapsOptInited) {
            return -1;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29 && i2 <= 34) {
            if (i <= 0 || !Process.is64Bit()) {
                return -1;
            }
            try {
                iNEnable = nEnable(i);
                sJitTrimMapsOptInited = true;
                return iNEnable;
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.jit.JitTrimMapsOpt", "ena", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                return iNEnable;
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.com.jat5.jit.JitTrimMapsOpt", "ena", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
        return iNEnable;
    }
}
