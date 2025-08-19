package com.ss.android.ugc.bytex.pthread.base.convergence.handler.impl;

import android.os.HandlerThread;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.BusyLevel;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandlerThreadPool;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes21.dex */
public final class HandlerThreadPool implements IHandlerThreadPool {
    public final AtomicInteger threadCount = new AtomicInteger();
    public final List<ReuseHandlerThread>[] pool = new List[BusyLevel.values().length];

    private final ReuseHandlerThread createNewThread(List<ReuseHandlerThread> list, BusyLevel busyLevel, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#Reuse-");
        sb.append(busyLevel.name());
        sb.append('-');
        sb.append(this.threadCount.incrementAndGet());
        ReuseHandlerThread reuseHandlerThread = new ReuseHandlerThread(StringBuilderCache.release(sb), busyLevel.getReuseCount());
        reuseHandlerThread.start();
        synchronized (list) {
            list.add(reuseHandlerThread);
        }
        return reuseHandlerThread;
    }

    private final List<ReuseHandlerThread> getThreadQueue(BusyLevel busyLevel) {
        List<ReuseHandlerThread> list = this.pool[busyLevel.ordinal()];
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this.pool) {
            List<ReuseHandlerThread> list2 = this.pool[busyLevel.ordinal()];
            if (list2 != null) {
                return list2;
            }
            this.pool[busyLevel.ordinal()] = arrayList;
            return arrayList;
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.handler.IHandlerThreadPool
    public HandlerThread obtain(BusyLevel busyLevel, String str) {
        List<ReuseHandlerThread> threadQueue = getThreadQueue(busyLevel);
        synchronized (threadQueue) {
            for (ReuseHandlerThread reuseHandlerThread : threadQueue) {
                if (reuseHandlerThread.reuse(str)) {
                    return reuseHandlerThread;
                }
            }
            return createNewThread(threadQueue, busyLevel, str);
        }
    }
}
