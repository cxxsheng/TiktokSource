package io.reactivex;

import X.AbstractC1633840sVf;
import X.RunnableC1633860sVh;
import X.RunnableC1633940sVp;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.schedulers.SchedulerWhen;
import java.util.concurrent.TimeUnit;

/* loaded from: classes27.dex */
public abstract class Scheduler {
    public static final long CLOCK_DRIFT_TOLERANCE_NANOSECONDS = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    public abstract AbstractC1633840sVf createWorker();

    public void shutdown() {
    }

    public void start() {
    }

    public static long clockDriftTolerance() {
        return CLOCK_DRIFT_TOLERANCE_NANOSECONDS;
    }

    public <S extends Scheduler & Disposable> S when(Function<Flowable<Flowable<Completable>>, Completable> function) {
        return new SchedulerWhen(function, this);
    }

    public long now(TimeUnit timeUnit) {
        return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
    }

    public Disposable scheduleDirect(Runnable runnable) {
        return scheduleDirect(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public Disposable scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        AbstractC1633840sVf abstractC1633840sVfCreateWorker = createWorker();
        ObjectHelper.requireNonNull(runnable, "run is null");
        RunnableC1633940sVp runnableC1633940sVp = new RunnableC1633940sVp(runnable, abstractC1633840sVfCreateWorker);
        abstractC1633840sVfCreateWorker.LIZJ(runnableC1633940sVp, j, timeUnit);
        return runnableC1633940sVp;
    }

    public Disposable schedulePeriodicallyDirect(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        AbstractC1633840sVf abstractC1633840sVfCreateWorker = createWorker();
        ObjectHelper.requireNonNull(runnable, "run is null");
        RunnableC1633860sVh runnableC1633860sVh = new RunnableC1633860sVh(runnable, abstractC1633840sVfCreateWorker);
        Disposable disposableLIZLLL = abstractC1633840sVfCreateWorker.LIZLLL(runnableC1633860sVh, j, j2, timeUnit);
        if (disposableLIZLLL == EmptyDisposable.INSTANCE) {
            return disposableLIZLLL;
        }
        return runnableC1633860sVh;
    }
}
