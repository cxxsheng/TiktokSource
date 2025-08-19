package com.ss.android.ugc.bytex.pthread.base.convergence.scheduler;

import java.util.concurrent.Executor;

/* loaded from: classes21.dex */
public final class PriorityScheduler implements Scheduler {
    public final Executor executor;
    public final int priority;

    public PriorityScheduler(int i, Executor executor) {
        this.priority = i;
        this.executor = executor;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.Scheduler
    public boolean scheduling(int i, PriorityRunnable priorityRunnable) {
        int iPriorityAffinity = priorityRunnable.priorityAffinity();
        int i2 = this.priority;
        if (iPriorityAffinity < i2 || iPriorityAffinity >= PriorityProvider.Companion.progressive(i2)) {
            return false;
        }
        this.executor.execute(priorityRunnable);
        return true;
    }
}
