package com.ss.android.ugc.nimbleworker.task;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.business.dynamic.DynamicConditionConfig;
import com.ss.android.ugc.aweme.lego.tracer.TaskSessionTracer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.core.ScheduleManager;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategyType;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes21.dex */
public class RunnableTrickScheduledFuture<V> implements ScheduledFuture<V>, RunnableFuture<V> {
    public CallbackRunnable _d_p;
    public Callable<V> callable;
    public final Executor executor;
    public final String key;
    public final ScheduleManager manager;
    public long nextNanoTime;
    public final Object origin;
    public V out;
    public Throwable outT;
    public final long period;
    public final AtomicReference<Thread> runner;
    public final long sessionKey;
    public final long sessionLevel;
    public final long sessionParent;
    public final long sessionStrategy;
    public final AtomicInteger state;
    public final AtomicReference<WaitNode> waiters;

    public static final class WaitNode {
        public volatile WaitNode next;
        public volatile Thread thread = ThreadMethodProxy.currentThread();
    }

    public String key() {
        return this.key;
    }

    /* loaded from: classes16.dex */
    public static class RunnableAdapter<T> implements Callable<T> {
        public final T result;
        public final Runnable runnable;

        @Override // java.util.concurrent.Callable
        public T call() {
            this.runnable.run();
            return this.result;
        }

        public RunnableAdapter(Runnable runnable, T t2) {
            this.runnable = runnable;
            this.result = t2;
        }

        public static <T> RunnableAdapter<T> get(Runnable runnable, T t2) {
            return new RunnableAdapter<>(runnable, t2);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        if (this.state.get() >= 4) {
            return true;
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        if (this.state.get() != 0) {
            return true;
        }
        return false;
    }

    private void setNextNanoTime() {
        long j = this.period;
        if (j > 0) {
            setNextNanoTimePeriod(j);
        } else {
            setNextNanoTimeDelay(-j);
        }
    }

    @Override // java.util.concurrent.Future
    public V get() throws InterruptedException {
        int iAwaitDone = this.state.get();
        if (iAwaitDone <= 1) {
            iAwaitDone = awaitDone(false, 0L);
        }
        return report(iAwaitDone);
    }

    private void finishCompletion() {
        while (true) {
            WaitNode waitNode = this.waiters.get();
            if (waitNode == null) {
                break;
            }
            AtomicReference<WaitNode> atomicReference = this.waiters;
            while (!atomicReference.compareAndSet(waitNode, null)) {
                if (atomicReference.get() != waitNode) {
                    break;
                }
            }
            while (true) {
                Thread thread = waitNode.thread;
                if (thread != null) {
                    waitNode.thread = null;
                    LockSupport.unpark(ThreadMethodProxy.getAttachThread(thread));
                }
                WaitNode waitNode2 = waitNode.next;
                if (waitNode2 == null) {
                    break;
                }
                waitNode.next = null;
                waitNode = waitNode2;
            }
        }
        this.callable = null;
    }

    public void execute() {
        CacheWrapper cacheWrapper;
        String str = this.key;
        if (str != null) {
            cacheWrapper = RunnableTrickScheduledWrapper.get(str, null, this, this.nextNanoTime, this.origin);
            TaskSessionTracer.Companion companion = TaskSessionTracer.Companion;
            if (companion.getEnable()) {
                companion.commitSessionAndStrategy(cacheWrapper, this.sessionParent, this.sessionKey, this.sessionLevel, this.sessionStrategy, true, SessionStrategyType.OVERRIDE.getValue());
            }
        } else {
            cacheWrapper = RunnableScheduleWrapper.get(null, this, ScheduleType.IMMEDIATELY, ResourceType.DIRECT, this.nextNanoTime, this.origin);
            TaskSessionTracer.Companion companion2 = TaskSessionTracer.Companion;
            if (companion2.getEnable()) {
                companion2.commitSessionAndStrategy(cacheWrapper, this.sessionParent, this.sessionKey, this.sessionLevel, this.sessionStrategy, true, companion2.getStrategyAll());
            }
        }
        DynamicConditionConfig dynamicConditionConfig = DynamicConditionConfig.INSTANCE;
        if (dynamicConditionConfig.getEnable()) {
            dynamicConditionConfig.commit(cacheWrapper);
        }
        cacheWrapper.setExecutor(this.executor);
        this.manager.executeEnqueue(cacheWrapper);
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        int i;
        if (this.state.get() == 0) {
            AtomicReference<Thread> atomicReference = this.runner;
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            do {
                boolean z = false;
                if (atomicReference.compareAndSet(null, threadCurrentThread)) {
                    int i2 = this.state.get();
                    try {
                        Callable<V> callable = this.callable;
                        if (callable != null && i2 == 0) {
                            try {
                                if (this.period == 0) {
                                    setResult(callable.call());
                                } else {
                                    callable.call();
                                }
                                z = true;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.ni.ta.run4", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                setException(th);
                            }
                        }
                        if (z && i == 0 && this.period != 0) {
                            setNextNanoTime();
                            execute();
                            return;
                        }
                        return;
                    } finally {
                        this.runner.set(null);
                        i = this.state.get();
                        if (i >= 5) {
                            handlePossibleCancellationInterrupt(i);
                        }
                    }
                }
            } while (atomicReference.get() == null);
        }
    }

    private void setNextNanoTimeDelay(long j) {
        this.nextNanoTime = System.nanoTime() + j;
    }

    private void handlePossibleCancellationInterrupt(int i) {
        if (i == 5) {
            while (this.state.get() == 5) {
                Thread.yield();
            }
        }
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        return timeUnit.convert(this.nextNanoTime - System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    private V report(int i) throws ExecutionException {
        if (i == 2) {
            return this.out;
        }
        if (i >= 4) {
            throw new CancellationException();
        }
        throw new ExecutionException(this.outT);
    }

    private void setException(Throwable th) {
        if (this.state.compareAndSet(0, 1)) {
            this.outT = th;
            this.state.set(3);
            finishCompletion();
        }
    }

    private void setNextNanoTimePeriod(long j) {
        this.nextNanoTime += j;
        long jNanoTime = System.nanoTime();
        if (this.nextNanoTime < jNanoTime) {
            this.nextNanoTime = jNanoTime;
        }
    }

    private void setResult(V v) {
        if (this.state.compareAndSet(0, 1)) {
            this.out = v;
            this.state.set(2);
            finishCompletion();
        }
    }

    private void removeWaiter(WaitNode waitNode) {
        if (waitNode != null) {
            waitNode.thread = null;
            while (true) {
                WaitNode waitNode2 = this.waiters.get();
                WaitNode waitNode3 = null;
                while (waitNode2 != null) {
                    WaitNode waitNode4 = waitNode2.next;
                    if (waitNode2.thread != null) {
                        waitNode3 = waitNode2;
                    } else if (waitNode3 != null) {
                        waitNode3.next = waitNode4;
                        if (waitNode3.thread == null) {
                            break;
                        }
                    } else {
                        AtomicReference<WaitNode> atomicReference = this.waiters;
                        while (!atomicReference.compareAndSet(waitNode2, waitNode4)) {
                            if (atomicReference.get() != waitNode2) {
                                break;
                            }
                        }
                    }
                    waitNode2 = waitNode4;
                }
                return;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        int i;
        if (this.state.get() == 0) {
            AtomicInteger atomicInteger = this.state;
            if (z) {
                i = 5;
            } else {
                i = 4;
            }
            if (atomicInteger.compareAndSet(0, i)) {
                if (z) {
                    try {
                        try {
                            Thread thread = this.runner.get();
                            if (thread != null) {
                                thread.interrupt();
                            }
                            this.state.set(6);
                        } catch (Throwable th) {
                            this.state.set(6);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        finishCompletion();
                        throw th2;
                    }
                }
                finishCompletion();
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Comparable
    public int compareTo(Delayed delayed) {
        if (this == delayed) {
            return 0;
        }
        if (delayed instanceof RunnableTrickScheduledFuture) {
            return Long.compare(this.nextNanoTime, ((RunnableTrickScheduledFuture) delayed).nextNanoTime);
        }
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        return Long.compare(getDelay(timeUnit), delayed.getDelay(timeUnit));
    }

    @Override // java.util.concurrent.Future
    public V get(long j, TimeUnit timeUnit) throws TimeoutException {
        if (timeUnit != null) {
            int iAwaitDone = this.state.get();
            if (iAwaitDone <= 1 && (iAwaitDone = awaitDone(true, timeUnit.toNanos(j))) <= 1) {
                throw new TimeoutException();
            }
            return report(iAwaitDone);
        }
        throw null;
    }

    private int awaitDone(boolean z, long j) throws InterruptedException {
        long j2;
        long jNanoTime = 0;
        WaitNode waitNode = null;
        while (true) {
            boolean z2 = false;
            while (true) {
                int i = this.state.get();
                if (i > 1) {
                    if (waitNode != null) {
                        waitNode.thread = null;
                    }
                    return i;
                }
                if (i == 1) {
                    Thread.yield();
                } else if (!Thread.interrupted()) {
                    if (waitNode == null) {
                        if (z && j <= 0) {
                            return i;
                        }
                        waitNode = new WaitNode();
                    } else if (!z2) {
                        waitNode.next = this.waiters.get();
                        AtomicReference<WaitNode> atomicReference = this.waiters;
                        WaitNode waitNode2 = waitNode.next;
                        while (!atomicReference.compareAndSet(waitNode2, waitNode)) {
                            if (atomicReference.get() != waitNode2) {
                                break;
                            }
                        }
                        z2 = true;
                    } else if (z) {
                        if (jNanoTime == 0) {
                            jNanoTime = System.nanoTime();
                            if (jNanoTime == 0) {
                                jNanoTime = 1;
                            }
                            j2 = j;
                        } else {
                            long jNanoTime2 = System.nanoTime() - jNanoTime;
                            if (jNanoTime2 >= j) {
                                removeWaiter(waitNode);
                                return this.state.get();
                            }
                            j2 = j - jNanoTime2;
                        }
                        if (this.state.get() < 1) {
                            LockSupport.parkNanos(this, j2);
                        }
                    } else {
                        LockSupport.park(this);
                    }
                } else {
                    removeWaiter(waitNode);
                    throw new InterruptedException();
                }
            }
        }
    }

    public RunnableTrickScheduledFuture(String str, Callable<V> callable, long j, TimeUnit timeUnit, ScheduleManager scheduleManager, long j2, long j3, long j4, long j5, Executor executor) {
        this(str, callable, j, 0L, timeUnit, scheduleManager, j2, j3, j4, j5, callable, executor);
    }

    public RunnableTrickScheduledFuture(String str, Callable<V> callable, long j, long j2, TimeUnit timeUnit, ScheduleManager scheduleManager, long j3, long j4, long j5, long j6, Executor executor) {
        this(str, callable, j, j2, timeUnit, scheduleManager, j3, j4, j5, j6, callable, executor);
    }

    public RunnableTrickScheduledFuture(String str, Runnable runnable, V v, long j, long j2, TimeUnit timeUnit, ScheduleManager scheduleManager, long j3, long j4, long j5, long j6, Executor executor) {
        this(str, RunnableAdapter.get(runnable, v), j, j2, timeUnit, scheduleManager, j3, j4, j5, j6, runnable, executor);
    }

    public RunnableTrickScheduledFuture(String str, Callable<V> callable, long j, long j2, TimeUnit timeUnit, ScheduleManager scheduleManager, long j3, long j4, long j5, long j6, Object obj, Executor executor) {
        this.state = new AtomicInteger(0);
        this.runner = new AtomicReference<>();
        this.waiters = new AtomicReference<>();
        this.key = str;
        this.callable = callable;
        if (j > 0) {
            this.nextNanoTime = System.nanoTime() + timeUnit.toNanos(j);
        }
        if (j2 != 0) {
            this.period = timeUnit.toNanos(j2);
        } else {
            this.period = 0L;
        }
        this.manager = scheduleManager;
        this.sessionParent = j3;
        this.sessionKey = j4;
        this.sessionLevel = j5;
        this.sessionStrategy = j6;
        this.origin = obj;
        this.executor = executor;
    }

    public RunnableTrickScheduledFuture(String str, Runnable runnable, V v, long j, long j2, TimeUnit timeUnit, ScheduleManager scheduleManager, long j3, long j4, long j5, long j6, Object obj, Executor executor) {
        this(str, RunnableAdapter.get(runnable, v), j, j2, timeUnit, scheduleManager, j3, j4, j5, j6, obj, executor);
    }
}
