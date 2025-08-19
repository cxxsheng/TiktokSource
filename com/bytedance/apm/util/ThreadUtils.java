package com.bytedance.apm.util;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes54.dex */
public class ThreadUtils {
    public static boolean isMainThread() {
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            return true;
        }
        return false;
    }

    public static void sleepSafely(long j) throws InterruptedException {
        try {
            Thread.sleep(j);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.ThreadUtils", "sleepSafely", "java/lang/InterruptedException", ProfileManager.VERSION);
        }
    }
}
