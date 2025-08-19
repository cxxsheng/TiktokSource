package com.bytedance.unisus.uniservice.task;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public final class UnisusThreadFactory implements ThreadFactory {
    public final AtomicInteger count = new AtomicInteger(0);
    public final String type;

    public UnisusThreadFactory(String str) {
        this.type = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        int iIncrementAndGet = this.count.incrementAndGet();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unisus-");
        sb.append(this.type);
        sb.append('-');
        sb.append(iIncrementAndGet);
        TransmitThread transmitThread = new TransmitThread(runnable, StringBuilderCache.release(sb));
        if (transmitThread.isDaemon()) {
            transmitThread.setDaemon(false);
        }
        if (transmitThread.getPriority() != 5) {
            ThreadMethodProxy.setPriority(transmitThread, 5);
        }
        return transmitThread;
    }
}
