package com.bytedance.bdp.appbase.base.bdptask;

import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.lang.Thread;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* loaded from: classes48.dex */
public interface BdpPoolService extends IBdpService {
    <T> void cancelAll(List<? extends Future<T>> list);

    void cancelGroup(GroupConfig groupConfig, boolean z);

    void cancelRunnable(Runnable runnable, boolean z);

    void cancelTask(int i, boolean z);

    void cancelTask(BdpTask bdpTask, boolean z);

    int execute(BdpTask bdpTask);

    Object futureGet(int i);

    Object futureGet(int i, long j, TimeUnit timeUnit);

    int getMaxConcurrentAndReset(BdpTask.TaskType taskType);

    PoolStatus getPoolStatus(BdpTask.TaskType taskType);

    BdpTask getThreadTask();

    Thread.UncaughtExceptionHandler getUncaughtExceptionHandler();

    <T> List<Future<T>> invokeAll(BdpTask bdpTask);

    void preStartPoolThreads();

    void setTaskExecuteStatusListener(TaskExecuteStatusListener taskExecuteStatusListener);

    void setUncaughtExceptionHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler);

    void triggerMainTask();

    void updateLifecycle(int i);
}
