package com.loc;

import com.GlobalProxyLancet;
import com.loc.cu;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes41.dex */
public abstract class cv {
    public ThreadPoolExecutor a;
    public ConcurrentHashMap<cu, Future<?>> c = new ConcurrentHashMap<>();
    public cu.a b = new cu.a() { // from class: com.loc.cv.1
        @Override // com.loc.cu.a
        public final void a(cu cuVar) {
            cv.this.a(cuVar);
        }
    };

    private synchronized void a(cu cuVar, Future<?> future) {
        try {
            this.c.put(cuVar, future);
        } catch (Throwable th) {
            aw.b(th, "TPool", "addQueue");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    private synchronized boolean c(cu cuVar) {
        boolean zContainsKey;
        try {
            zContainsKey = this.c.containsKey(cuVar);
        } catch (Throwable th) {
            aw.b(th, "TPool", "contain");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            zContainsKey = false;
        }
        return zContainsKey;
    }

    public final synchronized void a(cu cuVar) {
        try {
            this.c.remove(cuVar);
        } catch (Throwable th) {
            aw.b(th, "TPool", "removeQueue");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final Executor b() {
        return this.a;
    }

    public final void b(cu cuVar) {
        ThreadPoolExecutor threadPoolExecutor;
        if (c(cuVar) || (threadPoolExecutor = this.a) == null || threadPoolExecutor.isShutdown()) {
            return;
        }
        cuVar.e = this.b;
        try {
            Future<?> futureSubmit = this.a.submit(cuVar);
            if (futureSubmit == null) {
                return;
            }
            a(cuVar, futureSubmit);
        } catch (RejectedExecutionException e) {
            aw.b(e, "TPool", "addTask");
        }
    }
}
