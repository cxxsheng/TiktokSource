package io.reactivex.internal.schedulers;

import X.AbstractC1633840sVf;
import X.InterfaceC1633950sVq;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.schedulers.ExecutorScheduler;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class ExecutorScheduler extends Scheduler {
    public static final Scheduler c = Schedulers.single();
    public final boolean a;
    public final Executor b;

    public static final class ExecutorWorker extends AbstractC1633840sVf implements Runnable {
        public CallbackRunnable _d_p;
        public final boolean a;
        public final Executor b;
        public volatile boolean d;
        public final AtomicInteger e = new AtomicInteger();
        public final CompositeDisposable f = new CompositeDisposable();
        public final MpscLinkedQueue<Runnable> c = new MpscLinkedQueue<>();

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.d;
        }

        public static final class BooleanRunnable extends AtomicBoolean implements Runnable, Disposable {
            public static final long serialVersionUID = -2421395018820541164L;
            public CallbackRunnable _d_p;
            public final Runnable actual;

            @Override // io.reactivex.disposables.Disposable
            public void dispose() {
                lazySet(true);
            }

            @Override // io.reactivex.disposables.Disposable
            public boolean isDisposed() {
                return get();
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get()) {
                    return;
                }
                try {
                    this.actual.run();
                } finally {
                    lazySet(true);
                }
            }

            public BooleanRunnable(Runnable runnable) {
                this.actual = runnable;
            }
        }

        public static final class InterruptibleRunnable extends AtomicInteger implements Runnable, Disposable {
            public static final long serialVersionUID = -3603436687413320876L;
            public CallbackRunnable _d_p;
            public final Runnable run;
            public final InterfaceC1633950sVq tasks;
            public volatile Thread thread;

            public void cleanup() {
                InterfaceC1633950sVq interfaceC1633950sVq = this.tasks;
                if (interfaceC1633950sVq != null) {
                    interfaceC1633950sVq.delete(this);
                }
            }

            @Override // io.reactivex.disposables.Disposable
            public boolean isDisposed() {
                if (get() >= 2) {
                    return true;
                }
                return false;
            }

            @Override // io.reactivex.disposables.Disposable
            public void dispose() {
                while (true) {
                    int i = get();
                    if (i < 2) {
                        if (i == 0) {
                            if (compareAndSet(0, 4)) {
                                cleanup();
                                return;
                            }
                        } else if (compareAndSet(1, 3)) {
                            Thread thread = this.thread;
                            if (thread != null) {
                                thread.interrupt();
                                this.thread = null;
                            }
                            set(4);
                            cleanup();
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get() == 0) {
                    this.thread = ThreadMethodProxy.currentThread();
                    if (compareAndSet(0, 1)) {
                        try {
                            this.run.run();
                            this.thread = null;
                            if (compareAndSet(1, 2)) {
                                cleanup();
                                return;
                            }
                            while (get() == 3) {
                                Thread.yield();
                            }
                            Thread.interrupted();
                            return;
                        } catch (Throwable th) {
                            this.thread = null;
                            if (compareAndSet(1, 2)) {
                                cleanup();
                                throw th;
                            }
                            while (get() == 3) {
                                Thread.yield();
                            }
                            Thread.interrupted();
                            throw th;
                        }
                    }
                    this.thread = null;
                }
            }

            public InterruptibleRunnable(Runnable runnable, InterfaceC1633950sVq interfaceC1633950sVq) {
                this.run = runnable;
                this.tasks = interfaceC1633950sVq;
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (!this.d) {
                this.d = true;
                this.f.dispose();
                if (this.e.getAndIncrement() == 0) {
                    this.c.clear();
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            MpscLinkedQueue<Runnable> mpscLinkedQueue = this.c;
            int iAddAndGet = 1;
            while (!this.d) {
                do {
                    Runnable runnablePoll = mpscLinkedQueue.poll();
                    if (runnablePoll == null) {
                        if (this.d) {
                            mpscLinkedQueue.clear();
                            return;
                        } else {
                            iAddAndGet = this.e.addAndGet(-iAddAndGet);
                            if (iAddAndGet == 0) {
                                return;
                            }
                        }
                    } else {
                        runnablePoll.run();
                    }
                } while (!this.d);
                mpscLinkedQueue.clear();
                return;
            }
            mpscLinkedQueue.clear();
        }

        @Override // X.AbstractC1633840sVf
        public final Disposable LIZIZ(Runnable runnable) {
            Disposable booleanRunnable;
            if (this.d) {
                return EmptyDisposable.INSTANCE;
            }
            ObjectHelper.requireNonNull(runnable, "run is null");
            if (this.a) {
                booleanRunnable = new InterruptibleRunnable(runnable, this.f);
                this.f.add(booleanRunnable);
            } else {
                booleanRunnable = new BooleanRunnable(runnable);
            }
            this.c.offer(booleanRunnable);
            if (this.e.getAndIncrement() == 0) {
                try {
                    this.b.execute(this);
                    return booleanRunnable;
                } catch (RejectedExecutionException e) {
                    this.d = true;
                    this.c.clear();
                    RxJavaPlugins.LIZJ(e);
                    return EmptyDisposable.INSTANCE;
                }
            }
            return booleanRunnable;
        }

        public ExecutorWorker(Executor executor, boolean z) {
            this.b = executor;
            this.a = z;
        }

        @Override // X.AbstractC1633840sVf
        public final Disposable LIZJ(final Runnable runnable, long j, TimeUnit timeUnit) {
            if (j <= 0) {
                return LIZIZ(runnable);
            }
            if (this.d) {
                return EmptyDisposable.INSTANCE;
            }
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            final SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            ObjectHelper.requireNonNull(runnable, "run is null");
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(new Runnable(sequentialDisposable2, runnable) { // from class: X.0sVn
                public CallbackRunnable _d_p;
                public final SequentialDisposable a;
                public final Runnable b;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.replace(this.c.LIZIZ(this.b));
                }

                {
                    this.a = sequentialDisposable2;
                    this.b = runnable;
                }
            }, this.f);
            this.f.add(scheduledRunnable);
            Executor executor = this.b;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    scheduledRunnable.setFuture(((ScheduledExecutorService) executor).schedule((Callable) scheduledRunnable, j, timeUnit));
                } catch (RejectedExecutionException e) {
                    this.d = true;
                    RxJavaPlugins.LIZJ(e);
                    return EmptyDisposable.INSTANCE;
                }
            } else {
                final Disposable disposableScheduleDirect = ExecutorScheduler.c.scheduleDirect(scheduledRunnable, j, timeUnit);
                scheduledRunnable.setFuture(new Future<Object>(disposableScheduleDirect) { // from class: X.0gT7
                    public final Disposable a;

                    @Override // java.util.concurrent.Future
                    public final Object get() {
                        return null;
                    }

                    @Override // java.util.concurrent.Future
                    public final Object get(long j2, TimeUnit timeUnit2) {
                        return null;
                    }

                    @Override // java.util.concurrent.Future
                    public final boolean isCancelled() {
                        return false;
                    }

                    @Override // java.util.concurrent.Future
                    public final boolean isDone() {
                        return false;
                    }

                    {
                        this.a = disposableScheduleDirect;
                    }

                    @Override // java.util.concurrent.Future
                    public final boolean cancel(boolean z) {
                        this.a.dispose();
                        return false;
                    }
                });
            }
            sequentialDisposable.replace(scheduledRunnable);
            return sequentialDisposable2;
        }
    }

    public static final class DelayedRunnable extends AtomicReference<Runnable> implements Runnable, Disposable {
        public static final long serialVersionUID = -4101336210206799084L;
        public CallbackRunnable _d_p;
        public final SequentialDisposable direct;
        public final SequentialDisposable timed;

        public Runnable getWrappedRunnable() {
            Runnable runnable = get();
            if (runnable == null) {
                return Functions.LIZIZ;
            }
            return runnable;
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            if (get() == null) {
                return true;
            }
            return false;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (getAndSet(null) != null) {
                this.timed.dispose();
                this.direct.dispose();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = get();
            if (runnable != null) {
                try {
                    runnable.run();
                    lazySet(null);
                    SequentialDisposable sequentialDisposable = this.timed;
                    DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
                    sequentialDisposable.lazySet(disposableHelper);
                    this.direct.lazySet(disposableHelper);
                } catch (Throwable th) {
                    lazySet(null);
                    this.timed.lazySet(DisposableHelper.DISPOSED);
                    this.direct.lazySet(DisposableHelper.DISPOSED);
                    throw th;
                }
            }
        }

        public DelayedRunnable(Runnable runnable) {
            super(runnable);
            this.timed = new SequentialDisposable();
            this.direct = new SequentialDisposable();
        }
    }

    @Override // io.reactivex.Scheduler
    public final AbstractC1633840sVf createWorker() {
        return new ExecutorWorker(this.b, this.a);
    }

    @Override // io.reactivex.Scheduler
    public final Disposable scheduleDirect(Runnable runnable) {
        ObjectHelper.requireNonNull(runnable, "run is null");
        try {
            if (this.b instanceof ExecutorService) {
                ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnable);
                scheduledDirectTask.setFuture(((ExecutorService) this.b).submit(scheduledDirectTask));
                return scheduledDirectTask;
            }
            if (this.a) {
                ExecutorWorker.InterruptibleRunnable interruptibleRunnable = new ExecutorWorker.InterruptibleRunnable(runnable, null);
                this.b.execute(interruptibleRunnable);
                return interruptibleRunnable;
            }
            ExecutorWorker.BooleanRunnable booleanRunnable = new ExecutorWorker.BooleanRunnable(runnable);
            this.b.execute(booleanRunnable);
            return booleanRunnable;
        } catch (RejectedExecutionException e) {
            RxJavaPlugins.LIZJ(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    public ExecutorScheduler(Executor executor, boolean z) {
        this.b = executor;
        this.a = z;
    }

    @Override // io.reactivex.Scheduler
    public final Disposable scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        ObjectHelper.requireNonNull(runnable, "run is null");
        if (this.b instanceof ScheduledExecutorService) {
            try {
                ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnable);
                scheduledDirectTask.setFuture(((ScheduledExecutorService) this.b).schedule(scheduledDirectTask, j, timeUnit));
                return scheduledDirectTask;
            } catch (RejectedExecutionException e) {
                RxJavaPlugins.LIZJ(e);
                return EmptyDisposable.INSTANCE;
            }
        }
        final DelayedRunnable delayedRunnable = new DelayedRunnable(runnable);
        delayedRunnable.timed.replace(c.scheduleDirect(new Runnable(delayedRunnable) { // from class: X.0sUp
            public CallbackRunnable _d_p;
            public final ExecutorScheduler.DelayedRunnable a;

            @Override // java.lang.Runnable
            public final void run() {
                ExecutorScheduler.DelayedRunnable delayedRunnable2 = this.a;
                delayedRunnable2.direct.replace(this.b.scheduleDirect(delayedRunnable2));
            }

            {
                this.a = delayedRunnable;
            }
        }, j, timeUnit));
        return delayedRunnable;
    }

    @Override // io.reactivex.Scheduler
    public final Disposable schedulePeriodicallyDirect(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        if (this.b instanceof ScheduledExecutorService) {
            ObjectHelper.requireNonNull(runnable, "run is null");
            try {
                ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(runnable);
                scheduledDirectPeriodicTask.setFuture(((ScheduledExecutorService) this.b).scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
                return scheduledDirectPeriodicTask;
            } catch (RejectedExecutionException e) {
                RxJavaPlugins.LIZJ(e);
                return EmptyDisposable.INSTANCE;
            }
        }
        return super.schedulePeriodicallyDirect(runnable, j, j2, timeUnit);
    }
}
