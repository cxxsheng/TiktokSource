package com.bytedance.sysoptimizer;

import X.C1278600jGh;
import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.shadowhook.ShadowHook;

/* loaded from: classes21.dex */
public class GcTimeCollect {
    public static boolean sInited;
    public static final Object sMutex = new Object();

    public static native int startCollect(boolean z);

    public static boolean isTargetOSVersion() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 24 && i <= 33) {
            return true;
        }
        return false;
    }

    public static boolean GcTimeCollectHook(Context context) {
        boolean z;
        synchronized (sMutex) {
            boolean z2 = false;
            if (sInited) {
                return false;
            }
            if (!isTargetOSVersion()) {
                return false;
            }
            try {
                if (SysOptimizer.loadOptimizerLibrary(context)) {
                    C1278600jGh c1278600jGh = new C1278600jGh();
                    c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
                    c1278600jGh.LIZIZ = true;
                    ShadowHook.init(c1278600jGh.LIZ());
                    sInited = true;
                    z = true;
                } else {
                    z = false;
                }
                if (startCollect(true) == 0) {
                    z2 = z;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.GcTimeCollect", "GcTimeCollectHook", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return z2;
        }
    }
}
