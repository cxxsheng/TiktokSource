package com.ss.android.ugc.bytex.pthread.base.convergence.scheduler;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes21.dex */
public final class DispatchScheduler implements Scheduler {
    public final Scheduler[] schedulers;

    public DispatchScheduler(Scheduler[] schedulerArr) {
        this.schedulers = schedulerArr;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.scheduler.Scheduler
    public boolean scheduling(int i, PriorityRunnable priorityRunnable) {
        for (Scheduler scheduler : this.schedulers) {
            if (scheduler.scheduling(i, priorityRunnable)) {
                return true;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the runnable scheduling fail: ");
        sb.append(priorityRunnable);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }
}
