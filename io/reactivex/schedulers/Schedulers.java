package io.reactivex.schedulers;

import com.ss.android.ugc.aweme.thread.ThreadPoolInjector;
import io.reactivex.Scheduler;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.schedulers.ExecutorScheduler;
import io.reactivex.internal.schedulers.SchedulerPoolFactory;
import io.reactivex.internal.schedulers.TrampolineScheduler;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class Schedulers {
    public static final Scheduler COMPUTATION;
    public static final Scheduler IO;
    public static final Scheduler NEW_THREAD;
    public static final Scheduler SINGLE;
    public static final Scheduler TRAMPOLINE;

    public static Scheduler computation() {
        return COMPUTATION;
    }

    public static Scheduler newThread() {
        return NEW_THREAD;
    }

    public static Scheduler single() {
        return SINGLE;
    }

    public static Scheduler trampoline() {
        return TRAMPOLINE;
    }

    public Schedulers() {
        throw new IllegalStateException("No instances!");
    }

    static {
        Callable<Scheduler> callable = new Callable<Scheduler>() { // from class: X.0sW3
            @Override // java.util.concurrent.Callable
            public final Scheduler call() {
                return C1634100sW5.LIZ;
            }
        };
        ObjectHelper.requireNonNull(callable, "Scheduler Callable can't be null");
        SINGLE = RxJavaPlugins.LIZ(callable);
        Callable<Scheduler> callable2 = new Callable<Scheduler>() { // from class: X.0sVx
            @Override // java.util.concurrent.Callable
            public final Scheduler call() {
                return C1634010sVw.LIZ;
            }
        };
        ObjectHelper.requireNonNull(callable2, "Scheduler Callable can't be null");
        COMPUTATION = RxJavaPlugins.LIZ(callable2);
        Callable<Scheduler> callable3 = new Callable<Scheduler>() { // from class: X.0sW4
            @Override // java.util.concurrent.Callable
            public final Scheduler call() {
                return C1634110sW6.LIZ;
            }
        };
        ObjectHelper.requireNonNull(callable3, "Scheduler Callable can't be null");
        IO = RxJavaPlugins.LIZ(callable3);
        TRAMPOLINE = TrampolineScheduler.a;
        Callable<Scheduler> callable4 = new Callable<Scheduler>() { // from class: X.0sW2
            @Override // java.util.concurrent.Callable
            public final Scheduler call() {
                return C1634060sW1.LIZ;
            }
        };
        ObjectHelper.requireNonNull(callable4, "Scheduler Callable can't be null");
        NEW_THREAD = RxJavaPlugins.LIZ(callable4);
    }

    public static Scheduler io() {
        Scheduler scheduler = IO;
        AtomicBoolean atomicBoolean = RxJavaPlugins.LIZJ;
        if (!atomicBoolean.get()) {
            synchronized (atomicBoolean) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    Function<? super Scheduler, ? extends Scheduler> ioSchedulerHandler = ThreadPoolInjector.getIoSchedulerHandler();
                    Intrinsics.checkNotNullExpressionValue(ioSchedulerHandler, "getIoSchedulerHandler(...)");
                    RxJavaPlugins.LIZIZ = ioSchedulerHandler;
                }
            }
        }
        Function<? super Scheduler, ? extends Scheduler> function = RxJavaPlugins.LIZIZ;
        if (function != null) {
            try {
                return function.apply(scheduler);
            } catch (Throwable th) {
                throw ExceptionHelper.wrapOrThrow(th);
            }
        }
        return scheduler;
    }

    public static void shutdown() {
        computation().shutdown();
        io().shutdown();
        newThread().shutdown();
        single().shutdown();
        trampoline().shutdown();
        SchedulerPoolFactory.shutdown();
    }

    public static void start() {
        computation().start();
        io().start();
        newThread().start();
        single().start();
        trampoline().start();
        SchedulerPoolFactory.start();
    }

    public static Scheduler from(Executor executor) {
        return new ExecutorScheduler(executor, false);
    }

    public static Scheduler from(Executor executor, boolean z) {
        return new ExecutorScheduler(executor, z);
    }
}
