package io.reactivex.internal.schedulers;

import X.AbstractC1633840sVf;
import X.CallableC1281430jLG;
import com.GlobalProxyLancet;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.schedulers.ScheduledRunnable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class SingleScheduler extends Scheduler {
    public static final ScheduledExecutorService SHUTDOWN;
    public static final RxThreadFactory SINGLE_THREAD_FACTORY;
    public final AtomicReference<ScheduledExecutorService> executor;
    public final ThreadFactory threadFactory;

    public SingleScheduler() {
        this(SINGLE_THREAD_FACTORY);
    }

    @Override // io.reactivex.Scheduler
    public AbstractC1633840sVf createWorker() {
        final ScheduledExecutorService scheduledExecutorService = this.executor.get();
        return new AbstractC1633840sVf(scheduledExecutorService) { // from class: X.0sVs
            public final ScheduledExecutorService a;
            public final CompositeDisposable b = new CompositeDisposable();
            public volatile boolean c;

            @Override // io.reactivex.disposables.Disposable
            public final boolean isDisposed() {
                return this.c;
            }

            @Override // io.reactivex.disposables.Disposable
            public final void dispose() {
                if (!this.c) {
                    this.c = true;
                    this.b.dispose();
                }
            }

            {
                this.a = scheduledExecutorService;
            }

            @Override // X.AbstractC1633840sVf
            public final Disposable LIZJ(Runnable runnable, long j, TimeUnit timeUnit) {
                Future<?> futureSchedule;
                if (this.c) {
                    return EmptyDisposable.INSTANCE;
                }
                ObjectHelper.requireNonNull(runnable, "run is null");
                ScheduledRunnable scheduledRunnable = new ScheduledRunnable(runnable, this.b);
                this.b.add(scheduledRunnable);
                try {
                    if (j <= 0) {
                        futureSchedule = this.a.submit((Callable) scheduledRunnable);
                    } else {
                        futureSchedule = this.a.schedule((Callable) scheduledRunnable, j, timeUnit);
                    }
                    scheduledRunnable.setFuture(futureSchedule);
                    return scheduledRunnable;
                } catch (RejectedExecutionException e) {
                    dispose();
                    RxJavaPlugins.LIZJ(e);
                    return EmptyDisposable.INSTANCE;
                }
            }
        };
    }

    @Override // io.reactivex.Scheduler
    public void shutdown() {
        ScheduledExecutorService andSet;
        ScheduledExecutorService scheduledExecutorService = this.executor.get();
        ScheduledExecutorService scheduledExecutorService2 = SHUTDOWN;
        if (scheduledExecutorService != scheduledExecutorService2 && (andSet = this.executor.getAndSet(scheduledExecutorService2)) != scheduledExecutorService2) {
            andSet.shutdownNow();
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(0);
        SHUTDOWN = scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool;
        scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool.shutdown();
        SINGLE_THREAD_FACTORY = new RxThreadFactory("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);
    }

    @Override // io.reactivex.Scheduler
    public void start() {
        ScheduledExecutorService scheduledExecutorServiceCreateExecutor = null;
        while (true) {
            ScheduledExecutorService scheduledExecutorService = this.executor.get();
            if (scheduledExecutorService != SHUTDOWN) {
                if (scheduledExecutorServiceCreateExecutor != null) {
                    scheduledExecutorServiceCreateExecutor.shutdown();
                    return;
                }
                return;
            } else {
                if (scheduledExecutorServiceCreateExecutor == null) {
                    scheduledExecutorServiceCreateExecutor = createExecutor(this.threadFactory);
                }
                AtomicReference<ScheduledExecutorService> atomicReference = this.executor;
                while (!atomicReference.compareAndSet(scheduledExecutorService, scheduledExecutorServiceCreateExecutor)) {
                    if (atomicReference.get() != scheduledExecutorService) {
                        break;
                    }
                }
                return;
            }
        }
    }

    public static ScheduledExecutorService createExecutor(ThreadFactory threadFactory) {
        return SchedulerPoolFactory.create(threadFactory);
    }

    public SingleScheduler(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.executor = atomicReference;
        this.threadFactory = threadFactory;
        atomicReference.lazySet(createExecutor(threadFactory));
    }

    @Override // io.reactivex.Scheduler
    public Disposable scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        Future<?> futureSchedule;
        ObjectHelper.requireNonNull(runnable, "run is null");
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnable);
        try {
            if (j <= 0) {
                futureSchedule = this.executor.get().submit(scheduledDirectTask);
            } else {
                futureSchedule = this.executor.get().schedule(scheduledDirectTask, j, timeUnit);
            }
            scheduledDirectTask.setFuture(futureSchedule);
            return scheduledDirectTask;
        } catch (RejectedExecutionException e) {
            RxJavaPlugins.LIZJ(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // io.reactivex.Scheduler
    public Disposable schedulePeriodicallyDirect(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Future<?> futureSchedule;
        ObjectHelper.requireNonNull(runnable, "run is null");
        if (j2 <= 0) {
            ScheduledExecutorService scheduledExecutorService = this.executor.get();
            CallableC1281430jLG callableC1281430jLG = new CallableC1281430jLG(runnable, scheduledExecutorService);
            try {
                if (j <= 0) {
                    futureSchedule = scheduledExecutorService.submit(callableC1281430jLG);
                } else {
                    futureSchedule = scheduledExecutorService.schedule(callableC1281430jLG, j, timeUnit);
                }
                callableC1281430jLG.LIZ(futureSchedule);
                return callableC1281430jLG;
            } catch (RejectedExecutionException e) {
                RxJavaPlugins.LIZJ(e);
                return EmptyDisposable.INSTANCE;
            }
        }
        ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(runnable);
        try {
            scheduledDirectPeriodicTask.setFuture(this.executor.get().scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e2) {
            RxJavaPlugins.LIZJ(e2);
            return EmptyDisposable.INSTANCE;
        }
    }
}
