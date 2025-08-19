package com.bytedance.sysoptimizer;

import X.C1278600jGh;
import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.shadowhook.ShadowHook;

/* loaded from: classes21.dex */
public class ABufferFix {
    public static boolean sOptimized;

    public static native boolean nStart(int i, boolean z, boolean z2, boolean z3);

    public static synchronized void start(Context context, boolean z, boolean z2, boolean z3) {
        if (sOptimized) {
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            C1278600jGh c1278600jGh = new C1278600jGh();
            c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
            c1278600jGh.LIZIZ = true;
            ShadowHook.init(c1278600jGh.LIZ());
            try {
                try {
                    nStart(i, z, z2, z3);
                    sOptimized = true;
                } catch (UnsatisfiedLinkError e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.ABufferFix", "st", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                }
            } catch (NoSuchMethodError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.ABufferFix", "st", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            }
        }
    }
}
