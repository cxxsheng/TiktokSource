package com.ss.android.ugc.nimbleworker;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.nimbleworker.core.ScheduleManager;
import com.ss.android.ugc.nimbleworker.debug.DebugFile;
import com.ss.android.ugc.nimbleworker.runtime.RuntimeStageFactory;
import com.ss.android.ugc.nimbleworker.scheduler.config.SchedulerConfig;
import com.ss.android.ugc.nimbleworker.scheduler.helper.HandlerSessionHelper;
import com.ss.android.ugc.nimbleworker.scheduler.helper.ScheduleTaskHelper;
import com.ss.android.ugc.nimbleworker.scheduler.helper.SessionHelper;
import com.ss.android.ugc.nimbleworker.scheduler.helper.WorkerHelper;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategy;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategyHelper;
import com.ss.android.ugc.nimbleworker.stage.IStage;
import com.ss.android.ugc.nimbleworker.task.BackgroundTask;
import com.ss.android.ugc.nimbleworker.task.ResourceInfo;
import com.ss.android.ugc.nimbleworker.task.RunnableTrickScheduledFuture;
import com.ss.android.ugc.nimbleworker.task.RunnableTrickTask;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes21.dex */
public final class NimbleWorker {
    public static final ThreadLocal<SessionRecord> recordLocal = new ThreadLocal<>();
    public static volatile StageTaskTransformer transformer;

    public interface StageTaskTransformer {
        void execute(Task<?> task);
    }

    public static ResourceType handleResourceType(String str, ResourceInfo resourceInfo) {
        return null;
    }

    public static class SchedulerManagerInstance {
        public static ScheduleManager manager;

        public static ScheduleManager get() {
            return manager;
        }

        public static void init(NimbleConfig nimbleConfig) {
            manager = new ScheduleManager(nimbleConfig);
        }
    }

    public static class SessionRecord {
        public String key;
        public SessionRecord next;
        public SessionRecord prev;
        public long sessionKey;
        public long sessionLevel;
        public long sessionParent;
        public long sessionStrategy;

        public SessionRecord() {
            this.sessionParent = -1L;
            this.sessionKey = -1L;
            this.sessionLevel = -1L;
            this.sessionStrategy = -1L;
        }

        public SessionRecord pop() {
            SessionRecord sessionRecord = this.prev;
            if (sessionRecord == null) {
                return null;
            }
            sessionRecord.next = null;
            this.prev = null;
            return sessionRecord;
        }

        public void push(SessionRecord sessionRecord) {
            sessionRecord.prev = this;
            this.next = sessionRecord;
        }
    }

    public static void notifyStateChanged() {
        ScheduleManager scheduleManager = SchedulerManagerInstance.get();
        if (scheduleManager == null) {
            return;
        }
        scheduleManager.notifyStateChanged();
    }

    public static void sessionEnd() {
        long j;
        long j2;
        ThreadLocal<SessionRecord> threadLocal = recordLocal;
        SessionRecord sessionRecord = threadLocal.get();
        if (sessionRecord != null) {
            threadLocal.set(sessionRecord.pop());
            if (sessionRecord.sessionLevel <= HandlerSessionHelper.sessionLimit) {
                SessionHelper.recycle(SessionHelper.sessionEnd());
            }
            if (LocalConfig.enableDebug) {
                SessionHelper.RecordPtr recordPtrRecordEnd = SessionHelper.recordEnd();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Run Method(");
                sb.append(sessionRecord.key);
                sb.append("), sessionParent(");
                sb.append(sessionRecord.sessionParent);
                sb.append("), sessionKey(");
                sb.append(sessionRecord.sessionKey);
                sb.append("), duration(");
                long j3 = 0;
                if (recordPtrRecordEnd != null) {
                    j = recordPtrRecordEnd.duration;
                } else {
                    j = 0;
                }
                sb.append(j);
                sb.append("), cpuDuration(");
                if (recordPtrRecordEnd != null) {
                    j2 = recordPtrRecordEnd.cpuDuration;
                } else {
                    j2 = 0;
                }
                sb.append(j2);
                sb.append("), startTime(");
                if (recordPtrRecordEnd != null) {
                    j3 = recordPtrRecordEnd.start;
                }
                sb.append(j3);
                sb.append(")");
                DebugFile.d("NimbleLocalSession", StringBuilderCache.release(sb));
            }
        }
    }

    public static void init(NimbleConfig nimbleConfig) {
        SchedulerManagerInstance.init(nimbleConfig);
    }

    public static void setStageTaskTransformer(StageTaskTransformer stageTaskTransformer) {
        transformer = stageTaskTransformer;
    }

    public static void addTaskTracer(WorkerHelper.Tracer tracer) {
        WorkerHelper.getInstance().addTracer(tracer);
    }

    public static void setTaskScheduleProvider(ScheduleTaskHelper.Provider provider) {
        ScheduleTaskHelper.getInstance().setProvider(provider);
    }

    public static void checkPointEndLock(int i) {
        ScheduleManager scheduleManager = SchedulerManagerInstance.get();
        if (scheduleManager == null) {
            return;
        }
        scheduleManager.checkPointEndLock(i);
    }

    public static void checkPointStartLock(int i) {
        ScheduleManager scheduleManager = SchedulerManagerInstance.get();
        if (scheduleManager == null) {
            return;
        }
        scheduleManager.checkPointStartLock(i);
    }

    public static void reschedule(Set<Integer> set) {
        ScheduleManager scheduleManager = SchedulerManagerInstance.get();
        if (scheduleManager == null) {
            return;
        }
        scheduleManager.reschedule(set);
    }

    public static void setStageCheckPoint(int i) {
        ScheduleManager scheduleManager = SchedulerManagerInstance.get();
        if (scheduleManager == null) {
            return;
        }
        scheduleManager.setStageCheckPoint(i);
    }

    public static boolean shouldIntercept(String str) {
        ScheduleManager scheduleManager = SchedulerManagerInstance.get();
        if (scheduleManager == null) {
            return false;
        }
        return scheduleManager.shouldIntercept(str);
    }

    public static void present(String str) {
        List<Task<?>> listTasks;
        IStage stage = RuntimeStageFactory.getInstance().getStage(str);
        if (stage != null && (listTasks = stage.tasks()) != null) {
            for (Task<?> task : listTasks) {
                if (task != null) {
                    if (transformer != null) {
                        transformer.execute(task);
                    } else {
                        execute(task);
                    }
                }
            }
        }
    }

    public static void sessionStart(String str) {
        SessionRecord sessionRecord = new SessionRecord();
        sessionRecord.key = str;
        SessionHelper.SessionPtr sessionPtrSessionLocal = SessionHelper.sessionLocal();
        if (sessionPtrSessionLocal != null) {
            long j = sessionPtrSessionLocal.session;
            sessionRecord.sessionParent = j;
            sessionRecord.sessionKey = SessionHelper.autoSessionKey(j);
        } else {
            long jAutoSessionKey = SessionHelper.autoSessionKey();
            sessionRecord.sessionParent = jAutoSessionKey;
            sessionRecord.sessionKey = jAutoSessionKey;
        }
        SessionStrategy sessionStrategy = ScheduleTaskHelper.getInstance().getSessionStrategy(str);
        if (sessionStrategy != null) {
            sessionRecord.sessionLevel = 1L;
            sessionRecord.sessionStrategy = sessionStrategy.id();
        } else if (sessionPtrSessionLocal != null) {
            sessionRecord.sessionLevel = sessionPtrSessionLocal.level;
            sessionRecord.sessionStrategy = sessionPtrSessionLocal.strategy;
        } else {
            sessionRecord.sessionLevel = 1L;
            sessionRecord.sessionStrategy = -1L;
        }
        if (LocalConfig.enableDebug) {
            SessionHelper.recordStart(sessionRecord.sessionKey);
        }
        if (sessionRecord.sessionLevel <= HandlerSessionHelper.levelLimit) {
            if (sessionStrategy != null) {
                SessionStrategyHelper.record(sessionStrategy);
            }
        } else {
            sessionRecord.sessionStrategy = -1L;
        }
        if (sessionRecord.sessionLevel <= HandlerSessionHelper.sessionLimit) {
            SessionHelper.sessionStart(sessionRecord.sessionKey, sessionRecord.sessionLevel, sessionRecord.sessionStrategy);
        }
        ThreadLocal<SessionRecord> threadLocal = recordLocal;
        SessionRecord sessionRecord2 = threadLocal.get();
        if (sessionRecord2 != null) {
            sessionRecord2.push(sessionRecord);
        }
        threadLocal.set(sessionRecord);
    }

    public static void execute(RunnableTrickTask runnableTrickTask) {
        ScheduleManager scheduleManager = SchedulerManagerInstance.get();
        if (scheduleManager == null) {
            runnableTrickTask.run();
        } else {
            scheduleManager.execute(runnableTrickTask);
        }
    }

    public static void execute(Task<?> task) {
        execute(task, 0, 0, (String) null);
    }

    public static void executeInBackground(Worker<?> worker, ResourceType resourceType) {
        execute(new BackgroundTask(worker, resourceType));
    }

    public static void resetScheduler(ScheduleType scheduleType, SchedulerConfig schedulerConfig) {
        ScheduleManager scheduleManager = SchedulerManagerInstance.get();
        if (scheduleManager == null) {
            return;
        }
        scheduleManager.resetScheduler(scheduleType, schedulerConfig);
    }

    public static void updateScheduler(ScheduleType scheduleType, SchedulerConfig schedulerConfig) {
        ScheduleManager scheduleManager = SchedulerManagerInstance.get();
        if (scheduleManager == null) {
            return;
        }
        scheduleManager.updateScheduler(scheduleType, schedulerConfig);
    }

    public static void executeInBackground(Runnable runnable, ResourceType resourceType) {
        execute(new BackgroundTask(runnable, resourceType));
    }

    public static boolean execute(String str, Runnable runnable) {
        ScheduleManager scheduleManager = SchedulerManagerInstance.get();
        if (scheduleManager == null) {
            return false;
        }
        return scheduleManager.execute(str, runnable);
    }

    public static void execute(Task<?> task, int i) {
        execute(task, i, 0, (String) null);
    }

    public static void execute(Task<?> task, int i, int i2) {
        execute(task, i, i2, (String) null);
    }

    public static boolean execute(Worker worker, long j, long j2, Executor executor) {
        ScheduleManager scheduleManager = SchedulerManagerInstance.get();
        if (scheduleManager == null) {
            return false;
        }
        return scheduleManager.execute((Worker<?>) worker, j, j2, executor);
    }

    public static void execute(Task<?> task, int i, int i2, String str) {
        ScheduleManager scheduleManager = SchedulerManagerInstance.get();
        if (scheduleManager == null) {
            return;
        }
        scheduleManager.execute(task, i, i2, str);
    }

    public static boolean execute(String str, Worker worker, long j, long j2, Executor executor) {
        ScheduleManager scheduleManager = SchedulerManagerInstance.get();
        if (scheduleManager == null) {
            return false;
        }
        return scheduleManager.execute(str, worker, j, j2, executor);
    }

    public static boolean execute(Runnable runnable, long j, long j2, long j3, long j4, Object obj, Executor executor) {
        ScheduleManager scheduleManager = SchedulerManagerInstance.get();
        if (scheduleManager == null) {
            return false;
        }
        return scheduleManager.execute(runnable, j, j2, j3, j4, obj, executor);
    }

    public static <T> RunnableTrickScheduledFuture<T> getScheduledFuture(String str, Callable<T> callable, long j, long j2, TimeUnit timeUnit, long j3, long j4, long j5, long j6, Object obj, Executor executor) {
        ScheduleManager scheduleManager = SchedulerManagerInstance.get();
        if (scheduleManager == null) {
            return null;
        }
        return scheduleManager.getScheduledFuture(str, callable, j, j2, timeUnit, j3, j4, j5, j6, obj, executor);
    }

    public static <T> RunnableTrickScheduledFuture<T> getScheduledFuture(String str, Runnable runnable, T t2, long j, long j2, TimeUnit timeUnit, long j3, long j4, long j5, long j6, Object obj, Executor executor) {
        ScheduleManager scheduleManager = SchedulerManagerInstance.get();
        if (scheduleManager == null) {
            return null;
        }
        return scheduleManager.getScheduledFuture(str, runnable, t2, j, j2, timeUnit, j3, j4, j5, j6, obj, executor);
    }
}
