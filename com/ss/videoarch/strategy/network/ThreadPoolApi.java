package com.ss.videoarch.strategy.network;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public class ThreadPoolApi {
    public final ThreadPoolExecutor threadPool = new TransmitThreadPoolExecutor(3, 5, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NetWorkThreadFactory());

    public static class NetWorkThreadFactory implements ThreadFactory {
        public final String mPrefix;
        public final ThreadGroup mThreadGroup;
        public final AtomicInteger mThreadNumber;

        public NetWorkThreadFactory() {
            ThreadGroup threadGroup;
            this.mThreadNumber = new AtomicInteger(1);
            SecurityManager securityManager = System.getSecurityManager();
            if (securityManager != null) {
                threadGroup = securityManager.getThreadGroup();
            } else {
                threadGroup = ThreadMethodProxy.currentThread().getThreadGroup();
            }
            this.mThreadGroup = threadGroup;
            this.mPrefix = "live-strategy-network-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            ThreadGroup threadGroup = this.mThreadGroup;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mPrefix);
            sb.append(this.mThreadNumber.getAndIncrement());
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

    public void execute(Runnable runnable) {
        this.threadPool.execute(runnable);
    }
}
