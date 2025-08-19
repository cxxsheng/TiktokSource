package com.ss.android.ugc.nimbleworker.scheduler;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.nimbleworker.NimbleConfig;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.core.ScheduleContext;
import com.ss.android.ugc.nimbleworker.core.ScheduleObserver;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;
import com.ss.android.ugc.nimbleworker.scheduler.BaseScheduler;
import com.ss.android.ugc.nimbleworker.scheduler.config.SchedulerDynamic;
import com.ss.android.ugc.nimbleworker.scheduler.helper.WorkerHelper;
import com.ss.android.ugc.nimbleworker.scheduler.serial.SerialControl;

/* loaded from: classes21.dex */
public class DefaultScheduler extends BaseScheduler {
    @Override // com.ss.android.ugc.nimbleworker.scheduler.Scheduler
    public long delay(ScheduleContext scheduleContext, CacheWrapper cacheWrapper) {
        return delay();
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.Scheduler
    public long schedule(ScheduleContext scheduleContext, final CacheWrapper cacheWrapper) {
        final BaseScheduler.RunnableState runnableState = this.env.current;
        if (cacheWrapper == null) {
            runnableState.endTime = SystemClock.uptimeMillis();
            this.env.cache(runnableState);
            this.env.current = null;
            return 0L;
        }
        Instrumentation.get().incrementRunningTaskCount(this.type);
        final ResourceType resourceType = cacheWrapper.getResourceType();
        cacheWrapper.setRunnableProvider(new CacheWrapper.RunnableProvider() { // from class: X.0iCJ
            @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper.RunnableProvider
            public final void run() {
                this.LIZ.lambda$schedule$0(cacheWrapper, resourceType, runnableState);
            }
        });
        try {
            schedule(resourceType, cacheWrapper);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ni.sch5.def58", "sch3", "java/lang/Exception", ProfileManager.VERSION);
            runnableState.endTime = SystemClock.uptimeMillis();
            this.env.cache(runnableState);
            Instrumentation.get().decrementRunningTaskCount(this.type);
        }
        this.env.current = null;
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$schedule$0(CacheWrapper cacheWrapper, ResourceType resourceType, BaseScheduler.RunnableState runnableState) {
        boolean z;
        ScheduleObserver scheduleObserver;
        ScheduleType scheduleType = this.type;
        if (scheduleType == ScheduleType.IMMEDIATELY && scheduleType != cacheWrapper.getScheduleType() && (scheduleObserver = this.observer) != null) {
            scheduleObserver.notifyTaskChanged(cacheWrapper);
            z = false;
        } else {
            WorkerHelper.getInstance().doWork(this.type, resourceType, cacheWrapper);
            z = true;
        }
        SerialControl.CC.release(cacheWrapper.getSerial());
        runnableState.endTime = SystemClock.uptimeMillis();
        if (z) {
            Instrumentation.get().record(this.type, runnableState.startTime, runnableState.endTime, 0L, 0L);
        }
        this.env.cache(runnableState);
        Instrumentation.get().decrementRunningTaskCount(this.type);
        ScheduleObserver scheduleObserver2 = this.observer;
        if (scheduleObserver2 != null) {
            scheduleObserver2.notifyWorkFinished();
        }
    }

    public DefaultScheduler(ScheduleType scheduleType, long j, long j2, long j3, int i, SchedulerDynamic schedulerDynamic, NimbleConfig.ExecutorProvider executorProvider, ScheduleObserver scheduleObserver) {
        super(scheduleType, j, j2, j3, i, schedulerDynamic, executorProvider, scheduleObserver);
    }
}
