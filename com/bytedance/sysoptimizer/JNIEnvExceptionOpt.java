package com.bytedance.sysoptimizer;

import android.content.Context;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes.dex */
public class JNIEnvExceptionOpt {
    public static volatile boolean sInit;
    public static IThrowableConsumer sThrowableConsumer;

    public interface IThrowableConsumer {
        boolean consume(Thread thread, Throwable th);
    }

    public static native int nStart();

    public static boolean consume(Throwable th) {
        IThrowableConsumer iThrowableConsumer = sThrowableConsumer;
        if (iThrowableConsumer == null) {
            return false;
        }
        return iThrowableConsumer.consume(ThreadMethodProxy.currentThread(), th);
    }

    public static int start(Context context, IThrowableConsumer iThrowableConsumer) {
        if (sInit) {
            return 1;
        }
        if (SysOptimizer.loadOptimizerLibrary(context) && !sInit) {
            sThrowableConsumer = iThrowableConsumer;
            int iNStart = nStart();
            sInit = true;
            return iNStart;
        }
        return -1;
    }
}
