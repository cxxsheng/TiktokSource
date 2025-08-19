package com.ss.android.ugc.nimbleworker.scheduler;

import com.ss.android.ugc.nimbleworker.NimbleConfig;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.core.ScheduleObserver;
import com.ss.android.ugc.nimbleworker.scheduler.BaseScheduler;
import com.ss.android.ugc.nimbleworker.scheduler.config.SchedulerDynamic;
import com.ss.android.ugc.nimbleworker.scheduler.config.SchedulerResult;

/* loaded from: classes21.dex */
public class EnvScheduler extends DefaultScheduler {
    public final SchedulerResult result;

    @Override // com.ss.android.ugc.nimbleworker.scheduler.BaseScheduler
    public boolean updateEnvScheduleParams(BaseScheduler.RunnableState runnableState) {
        long j;
        if (this.dynamic != null) {
            if (runnableState == null) {
                j = -1;
            } else if (runnableState.startTime < 0) {
                j = 0;
            } else {
                j = runnableState.endTime - runnableState.startTime;
            }
            SchedulerResult schedulerResult = this.result;
            schedulerResult.interval = this.sparseTime;
            schedulerResult.expiration = this.expirationTime;
            schedulerResult.limit = this.capacity;
            this.dynamic.transform(j, schedulerResult);
            SchedulerResult schedulerResult2 = this.result;
            this.sparseTime = schedulerResult2.interval;
            this.expirationTime = schedulerResult2.expiration;
            this.capacity = schedulerResult2.limit;
            return true;
        }
        return false;
    }

    public EnvScheduler(ScheduleType scheduleType, long j, long j2, long j3, int i, SchedulerDynamic schedulerDynamic, NimbleConfig.ExecutorProvider executorProvider, ScheduleObserver scheduleObserver) {
        super(scheduleType, j, j2, j3, i, schedulerDynamic, executorProvider, scheduleObserver);
        this.result = new SchedulerResult();
    }
}
