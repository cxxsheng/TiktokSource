package com.ss.android.ugc.nimbleworker.core;

import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.business.dynamic.DynamicConditionConfig;
import com.ss.android.ugc.aweme.lego.tracer.TaskSessionTracer;
import com.ss.android.ugc.nimbleworker.NimbleConfig;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Task;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.android.ugc.nimbleworker.core.job.CheckWaitingJob;
import com.ss.android.ugc.nimbleworker.core.job.Job;
import com.ss.android.ugc.nimbleworker.core.job.RescheduleJob;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;
import com.ss.android.ugc.nimbleworker.scheduler.Instrumentation;
import com.ss.android.ugc.nimbleworker.scheduler.Scheduler;
import com.ss.android.ugc.nimbleworker.scheduler.SchedulerFactory;
import com.ss.android.ugc.nimbleworker.scheduler.config.SchedulerConfig;
import com.ss.android.ugc.nimbleworker.scheduler.helper.LockHelper;
import com.ss.android.ugc.nimbleworker.scheduler.helper.ScheduleTaskHelper;
import com.ss.android.ugc.nimbleworker.scheduler.helper.WorkerHelper;
import com.ss.android.ugc.nimbleworker.scheduler.serial.SerialControl;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategyType;
import com.ss.android.ugc.nimbleworker.scheduler.task.ScheduleTaskWrapper;
import com.ss.android.ugc.nimbleworker.scheduler.task.SimpleTaskWrapper;
import com.ss.android.ugc.nimbleworker.task.RunnableScheduleWrapper;
import com.ss.android.ugc.nimbleworker.task.RunnableTrickRunnableWrapper;
import com.ss.android.ugc.nimbleworker.task.RunnableTrickScheduledFuture;
import com.ss.android.ugc.nimbleworker.task.RunnableTrickTask;
import com.ss.android.ugc.nimbleworker.task.RunnableTrickTaskWrapper;
import com.ss.android.ugc.nimbleworker.task.RunnableTrickWorkerWrapper;
import com.ss.android.ugc.nimbleworker.task.RunnableWorkerWrapper;
import com.ss.android.ugc.nimbleworker.task.StageCheckPointTask;
import java.util.EnumMap;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes21.dex */
public final class ScheduleManager implements ScheduleObserver {
    public final Dispatcher dispatcher;
    public final ImmediatelyExecutors executors;
    public final ConcurrentLinkedQueue<Job> jobs;
    public final LockHelper lockHelper;
    public final Schedulers schedulers;
    public final PreparedTaskCache taskCache;

    @Override // com.ss.android.ugc.nimbleworker.core.ScheduleObserver
    public void notifyConfigUpdate() {
        this.dispatcher.dispatch();
    }

    @Override // com.ss.android.ugc.nimbleworker.core.ScheduleObserver
    public void notifyWorkFinished() {
        this.dispatcher.dispatch();
    }

    @Override // com.ss.android.ugc.nimbleworker.core.ScheduleObserver
    public void notifyStateChanged() {
        this.jobs.offer(new CheckWaitingJob(this.taskCache));
        this.dispatcher.dispatch();
    }

    /* renamed from: com.ss.android.ugc.nimbleworker.core.ScheduleManager$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$android$ugc$nimbleworker$ResourceType;

        static {
            int[] iArr = new int[ResourceType.values().length];
            $SwitchMap$com$ss$android$ugc$nimbleworker$ResourceType = iArr;
            try {
                iArr[ResourceType.MAIN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ni.co.ScheduleManager$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$nimbleworker$ResourceType[ResourceType.MIXED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.ni.co.ScheduleManager$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$nimbleworker$ResourceType[ResourceType.LOCAL_IO.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.ni.co.ScheduleManager$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$nimbleworker$ResourceType[ResourceType.REMOTE_IO.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.ni.co.ScheduleManager$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$nimbleworker$ResourceType[ResourceType.THREAD_LOW.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.ni.co.ScheduleManager$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$nimbleworker$ResourceType[ResourceType.THREAD_HIGH.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.a.u.ni.co.ScheduleManager$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$nimbleworker$ResourceType[ResourceType.THREAD_REALTIME.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.s.a.u.ni.co.ScheduleManager$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$nimbleworker$ResourceType[ResourceType.THREAD_NORMAL.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.s.a.u.ni.co.ScheduleManager$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$android$ugc$nimbleworker$ResourceType[ResourceType.DIRECT.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
                CatcherTrace.reportThrowable(e9, "c.s.a.u.ni.co.ScheduleManager$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    public static class ImmediatelyExecutors {
        public final ScheduleExecutorProvider executors;

        public ImmediatelyExecutors(ScheduleExecutorProvider scheduleExecutorProvider) {
            this.executors = scheduleExecutorProvider;
        }

        public Executor get(ResourceType resourceType) {
            switch (AnonymousClass1.$SwitchMap$com$ss$android$ugc$nimbleworker$ResourceType[resourceType.ordinal()]) {
                case 1:
                    return DefaultExecutors.getMainExecutor();
                case 2:
                    return this.executors.getCpuExecutor();
                case 3:
                    return this.executors.getLocalIOExecutor();
                case 4:
                    return this.executors.getRemoteIOExecutor();
                case 5:
                    return this.executors.getThreadLowExecutor();
                case 6:
                    return this.executors.getThreadHighExecutor();
                case 7:
                    return this.executors.getThreadRealtimeExecutor();
                default:
                    return this.executors.getThreadNormalExecutor();
            }
        }
    }

    public void checkPointEndLock(int i) {
        this.lockHelper.checkPointEndLock(i);
    }

    public void checkPointStartLock(int i) {
        this.lockHelper.checkPointStartLock(i);
    }

    public void executeEnqueue(CacheWrapper cacheWrapper) {
        this.dispatcher.enqueueTaskWithLoop(cacheWrapper);
    }

    @Override // com.ss.android.ugc.nimbleworker.core.ScheduleObserver
    public void notifyTaskChanged(CacheWrapper cacheWrapper) {
        this.dispatcher.enqueueTaskWithLoop(cacheWrapper);
    }

    public void setStageCheckPoint(int i) {
        this.dispatcher.enqueueTask(new StageCheckPointTask(i));
    }

    public boolean shouldIntercept(String str) {
        return ScheduleTaskHelper.getInstance().hasConfig(str);
    }

    public void reschedule(Set<Integer> set) {
        this.jobs.offer(new RescheduleJob(this, set, this.taskCache));
        this.dispatcher.dispatch();
    }

    public static class Schedulers {
        public final EnvSchedulerConfig config;
        public final ScheduleExecutorProvider executors;
        public final ScheduleObserver observer;
        public final EnumMap<ScheduleType, Scheduler> schedulers = new EnumMap<>(ScheduleType.class);

        public Scheduler get(ScheduleType scheduleType) {
            Scheduler schedulerCreate;
            Scheduler scheduler = this.schedulers.get(scheduleType);
            if (scheduler == null) {
                synchronized (this) {
                    schedulerCreate = this.schedulers.get(scheduleType);
                    if (schedulerCreate == null) {
                        schedulerCreate = SchedulerFactory.create(scheduleType, this.executors, this.config, this.observer);
                        this.schedulers.put((EnumMap<ScheduleType, Scheduler>) scheduleType, (ScheduleType) schedulerCreate);
                    }
                }
                return schedulerCreate;
            }
            return scheduler;
        }

        public Schedulers(ScheduleExecutorProvider scheduleExecutorProvider, EnvSchedulerConfig envSchedulerConfig, ScheduleObserver scheduleObserver) {
            this.executors = scheduleExecutorProvider;
            this.config = envSchedulerConfig;
            this.observer = scheduleObserver;
        }
    }

    public ScheduleManager(NimbleConfig nimbleConfig) {
        ScheduleContext scheduleContext = new ScheduleContext();
        PreparedTaskCache preparedTaskCache = new PreparedTaskCache(scheduleContext);
        this.taskCache = preparedTaskCache;
        ScheduleExecutorProvider scheduleExecutorProvider = new ScheduleExecutorProvider(nimbleConfig.getExecutorProvider());
        this.executors = new ImmediatelyExecutors(scheduleExecutorProvider);
        Schedulers schedulers = new Schedulers(scheduleExecutorProvider, new EnvSchedulerConfig(nimbleConfig.getEnvConfig()), this);
        this.schedulers = schedulers;
        ConcurrentLinkedQueue<Job> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
        this.jobs = concurrentLinkedQueue;
        this.dispatcher = new Dispatcher(scheduleContext, nimbleConfig.getLoopRunner(), schedulers, concurrentLinkedQueue, preparedTaskCache);
        this.lockHelper = new LockHelper(nimbleConfig.getMainTid(), nimbleConfig.getThreadScheduler());
    }

    public void executeReal(final CacheWrapper cacheWrapper) {
        final ScheduleType scheduleType = cacheWrapper.getScheduleType();
        if (scheduleType == ScheduleType.IMMEDIATELY) {
            Instrumentation.get().incrementRunningTaskCount(scheduleType);
            final long jUptimeMillis = SystemClock.uptimeMillis();
            final ResourceType resourceType = cacheWrapper.getResourceType();
            if (resourceType == ResourceType.MAIN && Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                lambda$executeReal$1(cacheWrapper, scheduleType, resourceType, jUptimeMillis);
                return;
            }
            if (resourceType == ResourceType.DIRECT) {
                Executor executor = cacheWrapper.getExecutor();
                if (executor != null) {
                    cacheWrapper.setRunnableProvider(new CacheWrapper.RunnableProvider() { // from class: X.0iCH
                        @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper.RunnableProvider
                        public final void run() {
                            this.LIZ.lambda$executeReal$0(cacheWrapper, scheduleType, resourceType, jUptimeMillis);
                        }
                    });
                    try {
                        executor.execute(cacheWrapper);
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.ni.co.sch14", "exerea1", "java/lang/Exception", ProfileManager.VERSION);
                        Instrumentation.get().decrementRunningTaskCount(scheduleType);
                        return;
                    }
                }
                lambda$executeReal$1(cacheWrapper, scheduleType, resourceType, jUptimeMillis);
                return;
            }
            cacheWrapper.setRunnableProvider(new CacheWrapper.RunnableProvider() { // from class: X.0iCI
                @Override // com.ss.android.ugc.nimbleworker.core.task.CacheWrapper.RunnableProvider
                public final void run() {
                    this.LIZ.lambda$executeReal$1(cacheWrapper, scheduleType, resourceType, jUptimeMillis);
                }
            });
            try {
                this.executors.get(resourceType).execute(cacheWrapper);
                return;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.ni.co.sch14", "exerea1", "java/lang/Exception", ProfileManager.VERSION);
                Instrumentation.get().decrementRunningTaskCount(scheduleType);
                return;
            }
        }
        this.dispatcher.enqueueTaskWithLoop(cacheWrapper);
    }

    public void execute(RunnableTrickTask runnableTrickTask) {
        CacheWrapper cacheWrapper = RunnableTrickTaskWrapper.get(runnableTrickTask);
        TaskSessionTracer.Companion companion = TaskSessionTracer.Companion;
        if (companion.getEnable()) {
            companion.commit(cacheWrapper);
        }
        DynamicConditionConfig dynamicConditionConfig = DynamicConditionConfig.INSTANCE;
        if (dynamicConditionConfig.getEnable()) {
            dynamicConditionConfig.commit(cacheWrapper);
        }
        executeEnqueue(cacheWrapper);
    }

    public void resetScheduler(ScheduleType scheduleType, SchedulerConfig schedulerConfig) {
        Scheduler scheduler = this.schedulers.get(scheduleType);
        if (scheduler != null) {
            scheduler.reset(schedulerConfig);
        }
    }

    public void updateScheduler(ScheduleType scheduleType, SchedulerConfig schedulerConfig) {
        Scheduler scheduler = this.schedulers.get(scheduleType);
        if (scheduler != null) {
            scheduler.update(schedulerConfig);
        }
    }

    public boolean execute(String str, Runnable runnable) {
        CacheWrapper cacheWrapper = RunnableTrickRunnableWrapper.get(str, runnable);
        TaskSessionTracer.Companion companion = TaskSessionTracer.Companion;
        if (companion.getEnable()) {
            companion.commit(cacheWrapper);
        }
        DynamicConditionConfig dynamicConditionConfig = DynamicConditionConfig.INSTANCE;
        if (dynamicConditionConfig.getEnable()) {
            dynamicConditionConfig.commit(cacheWrapper);
        }
        executeEnqueue(cacheWrapper);
        return true;
    }

    public static int checkImmediatelyTask(CacheWrapper cacheWrapper, ScheduleType scheduleType) {
        if (cacheWrapper.getScheduleType() != scheduleType) {
            return -2;
        }
        int state = cacheWrapper.getState();
        if ((state & 2) > 0) {
            return -1;
        }
        if ((state & 1) > 0 && SerialControl.CC.tryAcquire(cacheWrapper.getSerial())) {
            return 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: executeRun, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$executeReal$1(CacheWrapper cacheWrapper, ScheduleType scheduleType, ResourceType resourceType, long j) {
        int iCheckImmediatelyTask = checkImmediatelyTask(cacheWrapper, scheduleType);
        if (iCheckImmediatelyTask != -2 && iCheckImmediatelyTask != 0) {
            if (iCheckImmediatelyTask == 1) {
                WorkerHelper.getInstance().doWork(scheduleType, resourceType, cacheWrapper);
                SerialControl.CC.release(cacheWrapper.getSerial());
                Instrumentation.get().record(scheduleType, j, SystemClock.uptimeMillis(), 0L, 0L);
            }
        } else {
            this.dispatcher.enqueueTaskWithLoop(cacheWrapper);
        }
        Instrumentation.get().decrementRunningTaskCount(scheduleType);
    }

    public boolean execute(Worker<?> worker, long j, long j2, Executor executor) {
        CacheWrapper cacheWrapper = RunnableWorkerWrapper.get(worker, ScheduleType.IMMEDIATELY, ResourceType.DIRECT);
        TaskSessionTracer.Companion companion = TaskSessionTracer.Companion;
        if (companion.getEnable()) {
            companion.commitStrategy(cacheWrapper, j, j2, true, companion.getStrategyAll());
        }
        DynamicConditionConfig dynamicConditionConfig = DynamicConditionConfig.INSTANCE;
        if (dynamicConditionConfig.getEnable()) {
            dynamicConditionConfig.commit(cacheWrapper);
        }
        cacheWrapper.setExecutor(executor);
        executeEnqueue(cacheWrapper);
        return true;
    }

    public void execute(Task<?> task, int i, int i2, String str) {
        CacheWrapper simpleTaskWrapper;
        if (task == null) {
            return;
        }
        if (ScheduleTaskHelper.getInstance().hasConfig(task.key())) {
            simpleTaskWrapper = new ScheduleTaskWrapper(task, WorkerHelper.getInstance().getSerial(i), i2, str);
        } else {
            simpleTaskWrapper = new SimpleTaskWrapper(task, WorkerHelper.getInstance().getSerial(i), i2, str);
        }
        TaskSessionTracer.Companion companion = TaskSessionTracer.Companion;
        if (companion.getEnable()) {
            companion.commit(simpleTaskWrapper);
        }
        DynamicConditionConfig dynamicConditionConfig = DynamicConditionConfig.INSTANCE;
        if (dynamicConditionConfig.getEnable()) {
            dynamicConditionConfig.commit(simpleTaskWrapper);
        }
        executeReal(simpleTaskWrapper);
    }

    public boolean execute(String str, Worker<?> worker, long j, long j2, Executor executor) {
        CacheWrapper cacheWrapper = RunnableTrickWorkerWrapper.get(str, worker);
        TaskSessionTracer.Companion companion = TaskSessionTracer.Companion;
        if (companion.getEnable()) {
            companion.commitStrategy(cacheWrapper, j, j2, true, SessionStrategyType.OVERRIDE.getValue());
        }
        DynamicConditionConfig dynamicConditionConfig = DynamicConditionConfig.INSTANCE;
        if (dynamicConditionConfig.getEnable()) {
            dynamicConditionConfig.commit(cacheWrapper);
        }
        cacheWrapper.setExecutor(executor);
        executeEnqueue(cacheWrapper);
        return true;
    }

    public boolean execute(Runnable runnable, long j, long j2, long j3, long j4, Object obj, Executor executor) {
        CacheWrapper cacheWrapper = RunnableScheduleWrapper.get(null, runnable, ScheduleType.IMMEDIATELY, ResourceType.DIRECT, 0L, obj);
        TaskSessionTracer.Companion companion = TaskSessionTracer.Companion;
        if (companion.getEnable()) {
            companion.commitSessionAndStrategy(cacheWrapper, j, j2, j3, j4, true, companion.getStrategyAll());
        }
        DynamicConditionConfig dynamicConditionConfig = DynamicConditionConfig.INSTANCE;
        if (dynamicConditionConfig.getEnable()) {
            dynamicConditionConfig.commit(cacheWrapper);
        }
        cacheWrapper.setExecutor(executor);
        executeEnqueue(cacheWrapper);
        return true;
    }

    public <T> RunnableTrickScheduledFuture<T> getScheduledFuture(String str, Callable<T> callable, long j, long j2, TimeUnit timeUnit, long j3, long j4, long j5, long j6, Object obj, Executor executor) {
        if (timeUnit == null) {
            return null;
        }
        return new RunnableTrickScheduledFuture<>(str, callable, j, j2, timeUnit, this, j3, j4, j5, j6, obj, executor);
    }

    public <T> RunnableTrickScheduledFuture<T> getScheduledFuture(String str, Runnable runnable, T t2, long j, long j2, TimeUnit timeUnit, long j3, long j4, long j5, long j6, Object obj, Executor executor) {
        if (timeUnit == null) {
            return null;
        }
        return new RunnableTrickScheduledFuture<>(str, runnable, t2, j, j2, timeUnit, this, j3, j4, j5, j6, obj, executor);
    }
}
