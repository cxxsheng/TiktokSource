package com.bytedance.pangle.d;

import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public final class e {
    public static Executor a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool(new ThreadFactory() { // from class: com.bytedance.pangle.d.e.1
        public final AtomicInteger a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new TransmitThread(runnable, "pangle-Fast-" + this.a.getAndIncrement());
        }
    });
    public static final Object b = new Object();
    public static Handler c = null;

    public static Handler a() {
        Handler handler;
        synchronized (b) {
            if (c == null) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "e_a_c");
                c = transmitHandler;
            }
            handler = c;
        }
        return handler;
    }

    public static void a(Runnable runnable) {
        a.execute(runnable);
    }

    public static ExecutorService a(int i) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(i, new ThreadFactory() { // from class: com.bytedance.pangle.d.e.2
            public final AtomicInteger a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new TransmitThread(runnable, "pangle-Install-" + this.a.getAndIncrement());
            }
        });
    }

    public static void b(Runnable runnable) {
        if (a().getLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            a().post(runnable);
        }
    }
}
