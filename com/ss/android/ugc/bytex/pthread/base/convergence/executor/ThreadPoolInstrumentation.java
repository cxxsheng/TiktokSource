package com.ss.android.ugc.bytex.pthread.base.convergence.executor;

import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes21.dex */
public final class ThreadPoolInstrumentation implements Instrumentation {
    public final ThreadPoolExecutor executor;
    public final boolean isCachePool;
    public final String name;
    public final AtomicInteger totalThreadCount;

    public ThreadPoolInstrumentation(String str, ThreadPoolExecutor threadPoolExecutor, AtomicInteger atomicInteger, boolean z) {
        this.name = str;
        this.executor = threadPoolExecutor;
        this.totalThreadCount = atomicInteger;
        this.isCachePool = z;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
    public Map<String, String> extra() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
    public int getMaxThreadSize() {
        return this.isCachePool ? this.executor.getMaximumPoolSize() : this.executor.getCorePoolSize();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
    public String getName() {
        return this.name;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
    public int getPendingSize() {
        return this.executor.getQueue().size();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
    public int getReleaseSize() {
        return this.totalThreadCount.get() - this.executor.getPoolSize();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
    public int getThreadSize() {
        return this.executor.getPoolSize();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.Instrumentation
    public int getWaiterSize() {
        return this.executor.getPoolSize() - this.executor.getActiveCount();
    }
}
