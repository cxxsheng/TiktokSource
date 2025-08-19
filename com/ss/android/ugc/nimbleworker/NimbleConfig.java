package com.ss.android.ugc.nimbleworker;

import com.ss.android.ugc.nimbleworker.scheduler.config.IntervalSchedulerConfig;
import com.ss.android.ugc.nimbleworker.scheduler.helper.LockHelper;
import java.util.concurrent.Executor;

/* loaded from: classes21.dex */
public interface NimbleConfig {

    public interface EnvConfig {
        IntervalSchedulerConfig getHigh0Config();

        IntervalSchedulerConfig getHigh1Config();

        IntervalSchedulerConfig getNormalDefaultConfig();

        IntervalSchedulerConfig getNormalLowConfig();
    }

    public interface ExecutorProvider {
        Executor getCpuExecutor();

        Executor getLocalIOExecutor();

        Executor getRemoteIOExecutor();

        Executor getThreadHighExecutor();

        Executor getThreadLowExecutor();

        Executor getThreadNormalExecutor();

        Executor getThreadRealtimeExecutor();
    }

    EnvConfig getEnvConfig();

    ExecutorProvider getExecutorProvider();

    Executor getLoopRunner();

    int getMainTid();

    LockHelper.IThreadScheduler getThreadScheduler();
}
