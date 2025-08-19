package com.hihonor.push.sdk;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class b1 {
    public static final b1 d = new b1();
    public volatile Executor a;
    public volatile ExecutorService b;
    public final Object c = new Object();

    public static ExecutorService c() {
        return d.b();
    }

    public static Executor a() {
        b1 b1Var = d;
        if (b1Var.a == null) {
            synchronized (b1Var.c) {
                if (b1Var.a == null) {
                    b1Var.a = new a();
                }
            }
        }
        return b1Var.a;
    }

    public final ExecutorService b() {
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(1, 10, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
        return transmitThreadPoolExecutor;
    }

    /* loaded from: classes45.dex */
    public static class a implements Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).post(runnable);
        }
    }

    public static void a(Runnable runnable) {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            runnable.run();
        } else {
            a().execute(runnable);
        }
    }
}
