package com.bytedance.sysoptimizer;

import android.app.Application;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class SmEditTextLeakOpt {
    public static final String TAG = SmEditTextLeakOpt.class.getName();

    public static void optimize(Application application) {
        try {
            "samsung".equalsIgnoreCase(Build.MANUFACTURER);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sys2.SmEditTextLeakOpt", "optimize", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
