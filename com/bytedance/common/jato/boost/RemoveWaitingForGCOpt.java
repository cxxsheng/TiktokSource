package com.bytedance.common.jato.boost;

import android.os.Build;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class RemoveWaitingForGCOpt {
    public static volatile boolean sInited;

    public static native boolean nEnable(boolean z);

    public static boolean enable(boolean z) {
        int i;
        if (!sInited && (i = Build.VERSION.SDK_INT) >= 29 && i <= 34) {
            JatoNativeLoader.loadLibrary();
            try {
                sInited = true;
                return nEnable(z);
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.boo3.RemoveWaitingForGCOpt", "ena", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                return false;
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.com.jat5.boo3.RemoveWaitingForGCOpt", "ena", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
