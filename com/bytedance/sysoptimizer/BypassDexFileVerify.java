package com.bytedance.sysoptimizer;

import X.C1278600jGh;
import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.shadowhook.ShadowHook;

/* loaded from: classes21.dex */
public class BypassDexFileVerify {
    public static boolean sInited;

    public static native int bypassVerifyNative();

    public static boolean isTargetOSVersion() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 24 && i <= 27) {
            return true;
        }
        return false;
    }

    public static synchronized int bypassVerify(Context context) {
        int iBypassVerifyNative = -1;
        if (sInited) {
            return -1;
        }
        if (!isTargetOSVersion()) {
            return -1;
        }
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            C1278600jGh c1278600jGh = new C1278600jGh();
            c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
            c1278600jGh.LIZIZ = true;
            ShadowHook.init(c1278600jGh.LIZ());
            try {
                iBypassVerifyNative = bypassVerifyNative();
                sInited = true;
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.BypassDexFileVerify", "bypassVerify", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.BypassDexFileVerify", "bypassVerify", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
        return iBypassVerifyNative;
    }
}
