package com.ss.android.ugc.bytex.pthread.base.convergence.scheduler;

import com.ss.android.ugc.bytex.pthread.base.convergence.executor.DefaultThreadPoolExecutor;
import java.util.concurrent.Executor;

/* loaded from: classes21.dex */
public final class DirectScheduler implements Scheduler {
    public final Executor executor;
    public final Executor[] executorOfType;

    public DirectScheduler(Executor executor) {
        this.executor = executor;
        this.executorOfType = new Executor[9];
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.Scheduler
    public boolean scheduling(int i, PriorityRunnable priorityRunnable) {
        Executor executor = this.executorOfType[i];
        if (executor == null) {
            executor = this.executor;
        }
        executor.execute(priorityRunnable);
        return true;
    }

    public final void setExecutor(int i, Executor executor) {
        this.executorOfType[i] = executor;
    }

    public DirectScheduler() {
        this(new DefaultThreadPoolExecutor());
    }
}
