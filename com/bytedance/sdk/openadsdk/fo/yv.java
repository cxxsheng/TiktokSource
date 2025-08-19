package com.bytedance.sdk.openadsdk.fo;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.api.fo;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public class yv {
    public static volatile yv fo;
    public volatile ThreadPoolExecutor yv = new TransmitThreadPoolExecutor(3, 3, 5, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0128yv(), new RejectedExecutionHandler() { // from class: com.bytedance.sdk.openadsdk.fo.yv.1
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            fo.b("TTThreadManager", "TTThreadManager rejectedExecution:  ");
        }
    });

    /* renamed from: com.bytedance.sdk.openadsdk.fo.yv$yv, reason: collision with other inner class name */
    public static class ThreadFactoryC0128yv implements ThreadFactory {
        public final AtomicInteger fo;
        public final ThreadGroup yv;
        public final String z;

        public ThreadFactoryC0128yv() {
            this("csj_g_pl_mgr");
        }

        public ThreadFactoryC0128yv(String str) {
            this.fo = new AtomicInteger(1);
            this.yv = new ThreadGroup("csj_g_pl_mgr");
            this.z = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            ThreadGroup threadGroup = this.yv;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.z);
            sb.append(this.fo.getAndIncrement());
            TransmitThread transmitThread = new TransmitThread(threadGroup, runnable, StringBuilderCache.release(sb), 0L);
            if (transmitThread.isDaemon()) {
                transmitThread.setDaemon(false);
            }
            if (transmitThread.getPriority() != 5) {
                ThreadMethodProxy.setPriority(transmitThread, 5);
            }
            return transmitThread;
        }
    }

    public static yv yv() {
        if (fo == null) {
            synchronized (yv.class) {
                fo = new yv();
            }
        }
        return fo;
    }

    public yv() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(this.yv, true);
    }

    public void yv(Runnable runnable) {
        if (runnable != null) {
            try {
                this.yv.execute(runnable);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.fo.yv", "yv", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }
}
