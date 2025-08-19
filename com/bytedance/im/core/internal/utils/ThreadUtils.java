package com.bytedance.im.core.internal.utils;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes21.dex */
public class ThreadUtils {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadUtils_<clinit>_handler");
        LIZ = transmitHandler;
    }

    public static boolean LIZIZ() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper() && ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            return true;
        }
        return false;
    }

    public static void LIZ() {
        if (LIZIZ()) {
            StringBuilder sb = new StringBuilder(100);
            StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
            for (int i = 1; i < stackTrace.length; i++) {
                sb.append(stackTrace[i].getClassName());
                sb.append(".");
                sb.append(stackTrace[i].getMethodName());
                sb.append("  lines = ");
                sb.append(stackTrace[i].getLineNumber());
                sb.append("\n");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("can not be call in main thread! trace = ");
            sb2.append(sb.toString());
            throw new Error(StringBuilderCache.release(sb2));
        }
    }

    public static void LIZJ(Runnable runnable) {
        LIZ.post(runnable);
    }
}
