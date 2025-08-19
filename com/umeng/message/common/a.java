package com.umeng.message.common;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public class a {
    public static volatile ScheduledThreadPoolExecutor a;
    public static final ThreadFactory b = new ThreadFactory() { // from class: com.umeng.message.common.a.1
        public final AtomicInteger a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UPush-");
            sb.append(this.a.incrementAndGet());
            return new TransmitThread(runnable, StringBuilderCache.release(sb));
        }
    };

    /* renamed from: com.umeng.message.common.a$a, reason: collision with other inner class name */
    public static class RunnableC0476a implements Runnable {
        public CallbackRunnable _d_p;
        public final Runnable a;

        @Override // java.lang.Runnable
        public void run() {
            try {
                Runnable runnable = this.a;
                if (runnable != null) {
                    runnable.run();
                }
            } catch (Throwable th) {
                UPLog.e("Executors", "error:", th.getMessage());
            }
        }

        public RunnableC0476a(Runnable runnable) {
            this.a = runnable;
        }
    }

    public static ScheduledThreadPoolExecutor a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new TransmitScheduledThreadPoolExecutor(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors(), 4)), b);
                    a.setKeepAliveTime(3L, TimeUnit.SECONDS);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(a, true);
                }
            }
        }
        return a;
    }

    public static Runnable c(Runnable runnable) {
        return new RunnableC0476a(runnable);
    }

    public static Future<?> b(Runnable runnable) {
        try {
            return a().submit(c(runnable));
        } catch (Throwable th) {
            UPLog.e("Executors", "submit error:", th.getMessage());
            return null;
        }
    }

    public static void a(Runnable runnable) {
        try {
            a().execute(c(runnable));
        } catch (Throwable th) {
            UPLog.e("Executors", "execute error:", th.getMessage());
        }
    }

    public static ScheduledFuture<?> a(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            return a().schedule(runnable, j, timeUnit);
        } catch (Throwable th) {
            UPLog.e("Executors", "schedule error:", th.getMessage());
            return null;
        }
    }
}
