package com.ss.android.ugc.aweme.base.utils;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.SoftReference;

/* loaded from: classes5.dex */
public class ThreadUtils {
    public static SoftReference<Handler> LIZ;

    public static Handler getMainThreadHandler() {
        Handler handler;
        SoftReference<Handler> softReference = LIZ;
        if (softReference != null && (handler = softReference.get()) != null) {
            return handler;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadUtils_getMainThreadHandler_handler");
        LIZ = new SoftReference<>(transmitHandler);
        return transmitHandler;
    }

    public static void LIZ(Runnable runnable) {
        QmiHandler.removeCallbacks2(getMainThreadHandler(), runnable);
    }

    public static void runOnUiThread(Runnable runnable) {
        getMainThreadHandler().post(runnable);
    }

    public static void LIZIZ(Runnable runnable) {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            runnable.run();
        } else {
            getMainThreadHandler().post(runnable);
        }
    }

    public static void LIZJ(long j, Runnable runnable) {
        getMainThreadHandler().postDelayed(runnable, j);
    }
}
