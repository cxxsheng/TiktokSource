package io.reactivex.internal.schedulers;

import X.AbstractC1632920sUB;
import X.AbstractC1633840sVf;
import X.C1633040sUN;
import X.C1633870sVi;
import X.C1633900sVl;
import X.InterfaceC1629260sOH;
import X.RunnableC1633890sVk;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.schedulers.SchedulerWhen;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.processors.UnicastProcessor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;

/* loaded from: classes27.dex */
public final class SchedulerWhen extends Scheduler implements Disposable {
    public static final C1633900sVl d = new Disposable() { // from class: X.0sVl
        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return false;
        }
    };
    public static final EmptyDisposable e = EmptyDisposable.INSTANCE;
    public final Scheduler a;
    public final AbstractC1632920sUB<Flowable<Completable>> b;
    public final Disposable c;

    public static abstract class ScheduledAction extends AtomicReference<Disposable> implements Disposable {
        public abstract Disposable callActual(AbstractC1633840sVf abstractC1633840sVf, InterfaceC1629260sOH interfaceC1629260sOH);

        public ScheduledAction() {
            super(SchedulerWhen.d);
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return get().isDisposed();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            Disposable disposable;
            EmptyDisposable emptyDisposable = SchedulerWhen.e;
            do {
                disposable = get();
                if (disposable == SchedulerWhen.e) {
                    return;
                }
            } while (!compareAndSet(disposable, emptyDisposable));
            if (disposable != SchedulerWhen.d) {
                disposable.dispose();
            }
        }

        public void call(AbstractC1633840sVf abstractC1633840sVf, InterfaceC1629260sOH interfaceC1629260sOH) {
            C1633900sVl c1633900sVl;
            Disposable disposable = get();
            if (disposable == SchedulerWhen.e || disposable != (c1633900sVl = SchedulerWhen.d)) {
                return;
            }
            Disposable disposableCallActual = callActual(abstractC1633840sVf, interfaceC1629260sOH);
            if (!compareAndSet(c1633900sVl, disposableCallActual)) {
                disposableCallActual.dispose();
            }
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.c.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.c.isDisposed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0sUN] */
    @Override // io.reactivex.Scheduler
    public final AbstractC1633840sVf createWorker() {
        final AbstractC1633840sVf abstractC1633840sVfCreateWorker = this.a.createWorker();
        final UnicastProcessor unicastProcessor = new UnicastProcessor(Flowable.a);
        if (!(unicastProcessor instanceof C1633040sUN)) {
            unicastProcessor = new C1633040sUN(unicastProcessor);
        }
        Publisher map = unicastProcessor.map(new C1633870sVi(abstractC1633840sVfCreateWorker));
        AbstractC1633840sVf abstractC1633840sVf = new AbstractC1633840sVf(unicastProcessor, abstractC1633840sVfCreateWorker) { // from class: X.0sVg
            public final AtomicBoolean a = new AtomicBoolean();
            public final AbstractC1632920sUB<SchedulerWhen.ScheduledAction> b;
            public final AbstractC1633840sVf c;

            @Override // io.reactivex.disposables.Disposable
            public final boolean isDisposed() {
                return this.a.get();
            }

            @Override // io.reactivex.disposables.Disposable
            public final void dispose() {
                if (this.a.compareAndSet(false, true)) {
                    this.b.onComplete();
                    this.c.dispose();
                }
            }

            @Override // X.AbstractC1633840sVf
            public final Disposable LIZIZ(Runnable runnable) {
                SchedulerWhen.ImmediateAction immediateAction = new SchedulerWhen.ImmediateAction(runnable);
                this.b.onNext(immediateAction);
                return immediateAction;
            }

            {
                this.b = unicastProcessor;
                this.c = abstractC1633840sVfCreateWorker;
            }

            @Override // X.AbstractC1633840sVf
            public final Disposable LIZJ(Runnable runnable, long j, TimeUnit timeUnit) {
                SchedulerWhen.DelayedAction delayedAction = new SchedulerWhen.DelayedAction(runnable, j, timeUnit);
                this.b.onNext(delayedAction);
                return delayedAction;
            }
        };
        this.b.onNext(map);
        return abstractC1633840sVf;
    }

    public static class ImmediateAction extends ScheduledAction {
        public final Runnable action;

        public ImmediateAction(Runnable runnable) {
            this.action = runnable;
        }

        @Override // io.reactivex.internal.schedulers.SchedulerWhen.ScheduledAction
        public Disposable callActual(AbstractC1633840sVf abstractC1633840sVf, InterfaceC1629260sOH interfaceC1629260sOH) {
            return abstractC1633840sVf.LIZIZ(new RunnableC1633890sVk(this.action, interfaceC1629260sOH));
        }
    }

    public static class DelayedAction extends ScheduledAction {
        public final Runnable action;
        public final long delayTime;
        public final TimeUnit unit;

        @Override // io.reactivex.internal.schedulers.SchedulerWhen.ScheduledAction
        public Disposable callActual(AbstractC1633840sVf abstractC1633840sVf, InterfaceC1629260sOH interfaceC1629260sOH) {
            return abstractC1633840sVf.LIZJ(new RunnableC1633890sVk(this.action, interfaceC1629260sOH), this.delayTime, this.unit);
        }

        public DelayedAction(Runnable runnable, long j, TimeUnit timeUnit) {
            this.action = runnable;
            this.delayTime = j;
            this.unit = timeUnit;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0sUN] */
    /* JADX WARN: Type inference failed for: r3v0, types: [io.reactivex.functions.Function, io.reactivex.functions.Function<io.reactivex.Flowable<io.reactivex.Flowable<io.reactivex.Completable>>, io.reactivex.Completable>] */
    public SchedulerWhen(Function<Flowable<Flowable<Completable>>, Completable> function, Scheduler scheduler) {
        this.a = scheduler;
        UnicastProcessor unicastProcessor = new UnicastProcessor(Flowable.a);
        unicastProcessor = unicastProcessor instanceof C1633040sUN ? unicastProcessor : new C1633040sUN(unicastProcessor);
        this.b = unicastProcessor;
        try {
            this.c = ((Completable) function.apply(unicastProcessor)).subscribe();
        } catch (Throwable th) {
            throw ExceptionHelper.wrapOrThrow(th);
        }
    }
}
