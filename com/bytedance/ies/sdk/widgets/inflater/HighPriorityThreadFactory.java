package com.bytedance.ies.sdk.widgets.inflater;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public class HighPriorityThreadFactory implements ThreadFactory {
    public static final AtomicInteger poolNumber = new AtomicInteger(1);
    public final ThreadGroup group;
    public final String namePrefix;
    public final AtomicInteger threadNumber = new AtomicInteger(1);

    public HighPriorityThreadFactory() {
        ThreadGroup threadGroup;
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            threadGroup = securityManager.getThreadGroup();
        } else {
            threadGroup = ThreadMethodProxy.currentThread().getThreadGroup();
        }
        this.group = threadGroup;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("p-pool-");
        sb.append(poolNumber.getAndIncrement());
        sb.append("-thread-");
        this.namePrefix = StringBuilderCache.release(sb);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        ThreadGroup threadGroup = this.group;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.namePrefix);
        sb.append(this.threadNumber.getAndIncrement());
        TransmitThread transmitThread = new TransmitThread(threadGroup, runnable, StringBuilderCache.release(sb), 0L);
        if (transmitThread.isDaemon()) {
            transmitThread.setDaemon(false);
        }
        if (transmitThread.getPriority() != 10) {
            ThreadMethodProxy.setPriority(transmitThread, 10);
        }
        return transmitThread;
    }
}
