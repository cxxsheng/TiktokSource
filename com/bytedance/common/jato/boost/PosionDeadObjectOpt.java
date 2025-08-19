package com.bytedance.common.jato.boost;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class PosionDeadObjectOpt {
    public static volatile boolean sBypassPoisonDeadObjectsInited;

    public static native int nBypassPoisonDeadObjects();

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static int bypassPoisonDeadObjects() {
        int i = Build.VERSION.SDK_INT;
        int iNBypassPoisonDeadObjects = -1;
        if (i >= 29 && i <= 33) {
            if (sBypassPoisonDeadObjectsInited) {
                return -1;
            }
            try {
                iNBypassPoisonDeadObjects = nBypassPoisonDeadObjects();
                sBypassPoisonDeadObjectsInited = true;
                return iNBypassPoisonDeadObjects;
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.boo3.PosionDeadObjectOpt", "bypassPoisonDeadObjects", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return iNBypassPoisonDeadObjects;
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.com.jat5.boo3.PosionDeadObjectOpt", "bypassPoisonDeadObjects", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        return iNBypassPoisonDeadObjects;
    }
}
