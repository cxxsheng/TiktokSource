package com.ss.android.ugc.bytex.pthread.base.convergence.executor;

import com.ss.android.ugc.bytex.pthread.base.convergence.core.LightLinkedBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes21.dex */
public final class ThreadExpandablePool implements ExpandablePool {
    public final ThreadPoolExecutor executor;
    public final boolean isCacheExecutor;

    public ThreadExpandablePool(ThreadPoolExecutor threadPoolExecutor, boolean z) {
        this.executor = threadPoolExecutor;
        this.isCacheExecutor = z;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.ExecuteContext
    public long getConsumeCount() {
        return this.executor.getCompletedTaskCount();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.ExecuteContext
    public int getMaxPoolSize() {
        return this.isCacheExecutor ? this.executor.getMaximumPoolSize() : this.executor.getCorePoolSize();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.ExecuteContext
    public int getPendingCount() {
        return this.executor.getQueue().size();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.ExecuteContext
    public int getPoolSize() {
        return this.executor.getPoolSize();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.dredge.ExecuteContext
    public int getWaiterCount() {
        return this.executor.getPoolSize() - this.executor.getActiveCount();
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.PrestartableExecutor
    public void prestart(int i) {
        for (int i2 = 0; i2 < i && this.executor.prestartCoreThread(); i2++) {
        }
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.ExpandablePool
    public void setMaxPoolSize(int i) {
        if (!this.isCacheExecutor) {
            if (i > this.executor.getCorePoolSize()) {
                this.executor.setMaximumPoolSize(i);
                this.executor.setCorePoolSize(i);
                return;
            }
            this.executor.setCorePoolSize(i);
        }
        this.executor.setMaximumPoolSize(i);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.ExpandablePool
    public void signalNotEmpty() {
        BlockingQueue<Runnable> queue = this.executor.getQueue();
        if (queue instanceof LightLinkedBlockingQueue) {
            ((LightLinkedBlockingQueue) queue).trySignalNotEmpty();
        }
    }
}
