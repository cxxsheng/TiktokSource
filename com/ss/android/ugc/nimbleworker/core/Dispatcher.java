package com.ss.android.ugc.nimbleworker.core;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Task;
import com.ss.android.ugc.nimbleworker.core.ScheduleManager;
import com.ss.android.ugc.nimbleworker.core.job.CheckWaitingJob;
import com.ss.android.ugc.nimbleworker.core.job.Job;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;
import com.ss.android.ugc.nimbleworker.experiment.NimbleWorkerExperiment;
import com.ss.android.ugc.nimbleworker.scheduler.serial.SerialControl;
import com.ss.android.ugc.nimbleworker.task.IgnoreSessionWrapper;
import com.ss.android.ugc.nimbleworker.task.StageCheckPointTask;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes21.dex */
public final class Dispatcher {
    public final ScheduleContext context;
    public volatile DispatchRunnable currentLoop;
    public final ConcurrentLinkedQueue<Job> jobs;
    public final Executor loopRunner;
    public final ScheduleManager.Schedulers schedulers;
    public final PreparedTaskCache taskCache;
    public final AtomicBoolean running = new AtomicBoolean(false);
    public final ConcurrentLinkedQueue<CacheWrapper> checkCache = new ConcurrentLinkedQueue<>();
    public final Object lock = new Object();
    public volatile int defaultOrder = 0;

    public void dispatch() {
        startLoop();
    }

    public class DispatchRunnable implements Runnable, IgnoreSessionWrapper {
        public CallbackRunnable _d_p;
        public volatile Thread cThread;

        public void continueRun() {
            Thread thread = this.cThread;
            if (thread != null) {
                LockSupport.unpark(ThreadMethodProxy.getAttachThread(thread));
            }
        }

        private void doJobs() {
            synchronized (Dispatcher.this.lock) {
                boolean z = false;
                while (true) {
                    Job jobPoll = Dispatcher.this.jobs.poll();
                    if (jobPoll != null) {
                        if (jobPoll instanceof CheckWaitingJob) {
                            if (!z) {
                                z = true;
                            }
                        }
                        jobPoll.doWork();
                    }
                }
            }
        }

        private Task<?> findOneActiveTask() {
            CacheWrapper cacheWrapperPeek = Dispatcher.this.checkCache.peek();
            if (cacheWrapperPeek != null) {
                return cacheWrapperPeek;
            }
            for (ScheduleType scheduleType : ScheduleType.ScheduleTypeCache.values()) {
                CacheWrapper cacheWrapperFindActiveTask = Dispatcher.this.taskCache.findActiveTask(scheduleType);
                if (cacheWrapperFindActiveTask != null) {
                    SerialControl.CC.release(cacheWrapperFindActiveTask.getSerial());
                    return cacheWrapperFindActiveTask;
                }
            }
            return null;
        }

        private void flushCheckCache() {
            synchronized (Dispatcher.this.lock) {
                while (true) {
                    CacheWrapper cacheWrapperPoll = Dispatcher.this.checkCache.poll();
                    if (cacheWrapperPoll != null) {
                        if (cacheWrapperPoll instanceof StageCheckPointTask) {
                            Dispatcher.this.defaultOrder = cacheWrapperPoll.getOrder();
                        } else {
                            cacheWrapperPoll.setOrder(Dispatcher.this.defaultOrder);
                            Condition condition = cacheWrapperPoll.getCondition();
                            if (condition != null && condition.needReschedule()) {
                                cacheWrapperPoll.setReschedule(condition.getId());
                            }
                            Dispatcher.this.taskCache.enqueueTask(cacheWrapperPoll);
                        }
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.cThread = ThreadMethodProxy.currentThread();
            while (true) {
                if (!Thread.interrupted()) {
                    doJobs();
                    flushCheckCache();
                    long jScheduleOnce = scheduleOnce();
                    if (jScheduleOnce < Long.MAX_VALUE && jScheduleOnce <= 30000) {
                        if (jScheduleOnce > 0) {
                        }
                        if (!NimbleWorkerExperiment.threadSwitchRevert && findOneActiveTask() == null && Dispatcher.this.jobs.size() == 0) {
                            LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(30000L));
                        }
                    } else {
                        jScheduleOnce = 30000;
                    }
                    LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(jScheduleOnce));
                    if (!NimbleWorkerExperiment.threadSwitchRevert) {
                    }
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0027 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private long scheduleOnce() {
            /*
                r15 = this;
                com.ss.android.ugc.nimbleworker.ScheduleType[] r4 = com.ss.android.ugc.nimbleworker.ScheduleType.ScheduleTypeCache.values()
                int r3 = r4.length
                r13 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r2 = 0
            Lb:
                if (r2 >= r3) goto Lc0
                r6 = r4[r2]
                com.ss.android.ugc.nimbleworker.core.Dispatcher r0 = com.ss.android.ugc.nimbleworker.core.Dispatcher.this
                com.ss.android.ugc.nimbleworker.core.ScheduleManager$Schedulers r0 = r0.schedulers
                com.ss.android.ugc.nimbleworker.scheduler.Scheduler r5 = r0.get(r6)
                if (r5 == 0) goto Laa
                com.ss.android.ugc.nimbleworker.core.Dispatcher r0 = com.ss.android.ugc.nimbleworker.core.Dispatcher.this
                com.ss.android.ugc.nimbleworker.core.PreparedTaskCache r0 = r0.taskCache
                com.ss.android.ugc.nimbleworker.core.task.CacheWrapper r7 = r0.findActiveTask(r6)
                if (r7 != 0) goto L2a
                r0 = 1
                r5.sync(r0)
            L27:
                int r2 = r2 + 1
                goto Lb
            L2a:
                int r0 = r7.getState()
                r0 = r0 & 2
                r11 = 0
                if (r0 <= 0) goto L4b
                com.ss.android.ugc.nimbleworker.core.Dispatcher r0 = com.ss.android.ugc.nimbleworker.core.Dispatcher.this
                com.ss.android.ugc.nimbleworker.core.PreparedTaskCache r0 = r0.taskCache
                r0.dequeueActiveTask(r6, r7)
                com.ss.android.ugc.nimbleworker.scheduler.serial.SerialControl r0 = r7.getSerial()
                com.ss.android.ugc.nimbleworker.scheduler.serial.SerialControl.CC.release(r0)
                r8 = 0
            L44:
                r11 = r8
            L45:
                int r0 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                if (r0 >= 0) goto L27
                r13 = r11
                goto L27
            L4b:
                long r8 = r7.getStartNanoTime()
                int r0 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
                if (r0 <= 0) goto L8c
                java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.NANOSECONDS
                long r0 = r7.getStartNanoTime()
                long r8 = java.lang.System.nanoTime()
                long r0 = r0 - r8
                long r8 = r10.toMillis(r0)
                int r0 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
                if (r0 > 0) goto L6e
                com.ss.android.ugc.nimbleworker.core.Dispatcher r0 = com.ss.android.ugc.nimbleworker.core.Dispatcher.this
                com.ss.android.ugc.nimbleworker.core.ScheduleContext r0 = r0.context
                long r8 = r5.delay(r0, r7)
            L6e:
                int r0 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
                if (r0 != 0) goto L95
                com.ss.android.ugc.nimbleworker.core.Dispatcher r0 = com.ss.android.ugc.nimbleworker.core.Dispatcher.this
                com.ss.android.ugc.nimbleworker.core.PreparedTaskCache r0 = r0.taskCache
                com.ss.android.ugc.nimbleworker.core.task.CacheWrapper r1 = r0.dequeueActiveTask(r6, r7)
                if (r1 != 0) goto L9d
                com.ss.android.ugc.nimbleworker.scheduler.serial.SerialControl r0 = r7.getSerial()
                com.ss.android.ugc.nimbleworker.scheduler.serial.SerialControl.CC.release(r0)
                com.ss.android.ugc.nimbleworker.core.Dispatcher r0 = com.ss.android.ugc.nimbleworker.core.Dispatcher.this
                com.ss.android.ugc.nimbleworker.core.ScheduleContext r1 = r0.context
                r0 = 0
                r5.schedule(r1, r0)
                goto L27
            L8c:
                com.ss.android.ugc.nimbleworker.core.Dispatcher r0 = com.ss.android.ugc.nimbleworker.core.Dispatcher.this
                com.ss.android.ugc.nimbleworker.core.ScheduleContext r0 = r0.context
                long r8 = r5.delay(r0, r7)
                goto L6e
            L95:
                com.ss.android.ugc.nimbleworker.scheduler.serial.SerialControl r0 = r7.getSerial()
                com.ss.android.ugc.nimbleworker.scheduler.serial.SerialControl.CC.release(r0)
                goto La5
            L9d:
                com.ss.android.ugc.nimbleworker.core.Dispatcher r0 = com.ss.android.ugc.nimbleworker.core.Dispatcher.this
                com.ss.android.ugc.nimbleworker.core.ScheduleContext r0 = r0.context
                long r8 = r5.schedule(r0, r1)
            La5:
                int r0 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
                if (r0 >= 0) goto L44
                goto L45
            Laa:
                java.lang.RuntimeException r2 = new java.lang.RuntimeException
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "No scheduler for type "
                r1.append(r0)
                r1.append(r6)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                r2.<init>(r0)
                throw r2
            Lc0:
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.nimbleworker.core.Dispatcher.DispatchRunnable.scheduleOnce():long");
        }

        public DispatchRunnable() {
        }
    }

    private void checkAndStart() {
        if (this.loopRunner != null) {
            this.currentLoop = new DispatchRunnable();
            this.loopRunner.execute(this.currentLoop);
            return;
        }
        throw new RuntimeException("Set loop runner before start loop!");
    }

    private void startLoop() {
        DispatchRunnable dispatchRunnable = this.currentLoop;
        if (dispatchRunnable != null) {
            dispatchRunnable.continueRun();
        }
        if (this.running.compareAndSet(false, true)) {
            checkAndStart();
        }
    }

    public void enqueueTask(CacheWrapper cacheWrapper) {
        if (cacheWrapper != null) {
            this.checkCache.offer(cacheWrapper);
        }
    }

    public void enqueueTaskWithLoop(CacheWrapper cacheWrapper) {
        enqueueTask(cacheWrapper);
        startLoop();
    }

    public Dispatcher(ScheduleContext scheduleContext, Executor executor, ScheduleManager.Schedulers schedulers, ConcurrentLinkedQueue<Job> concurrentLinkedQueue, PreparedTaskCache preparedTaskCache) {
        this.context = scheduleContext;
        this.loopRunner = executor;
        this.schedulers = schedulers;
        this.jobs = concurrentLinkedQueue;
        this.taskCache = preparedTaskCache;
    }
}
