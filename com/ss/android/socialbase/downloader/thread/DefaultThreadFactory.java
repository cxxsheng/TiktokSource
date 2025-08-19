package com.ss.android.socialbase.downloader.thread;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public class DefaultThreadFactory implements ThreadFactory {
    public final boolean ignoreStatusCheck;
    public final String threadName;
    public final AtomicInteger threadSeq;

    public DefaultThreadFactory(String str) {
        this(str, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        int iIncrementAndGet = this.threadSeq.incrementAndGet();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.threadName);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(iIncrementAndGet);
        TransmitThread transmitThread = new TransmitThread(runnable, StringBuilderCache.release(sb));
        if (!this.ignoreStatusCheck) {
            if (transmitThread.isDaemon()) {
                transmitThread.setDaemon(false);
            }
            if (transmitThread.getPriority() != 5) {
                ThreadMethodProxy.setPriority(transmitThread, 5);
            }
        }
        return transmitThread;
    }

    public DefaultThreadFactory(String str, boolean z) {
        this.threadSeq = new AtomicInteger();
        this.threadName = str;
        this.ignoreStatusCheck = z;
    }
}
