package io.reactivex.observables;

import X.C1631520sRv;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.observable.ObservableRefCount;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes27.dex */
public abstract class ConnectableObservable<T> extends Observable<T> {
    public abstract void connect(Consumer<? super Disposable> consumer);

    public final Disposable connect() {
        C1631520sRv c1631520sRv = new C1631520sRv();
        connect(c1631520sRv);
        return c1631520sRv.a;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public Observable<T> refCount() {
        ObservableRefCount observableRefCount = new ObservableRefCount(this, 1, 0L, TimeUnit.NANOSECONDS, Schedulers.trampoline());
        RxJavaPlugins.onAssembly(observableRefCount);
        return observableRefCount;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> refCount(int i) {
        return refCount(i, 0L, TimeUnit.NANOSECONDS, Schedulers.trampoline());
    }

    public Observable<T> autoConnect(final int i, final Consumer<? super Disposable> consumer) {
        if (i <= 0) {
            connect(consumer);
            return this;
        }
        Observable<T> observable = new Observable<T>(this, i, consumer) { // from class: X.0sPk
            public final ConnectableObservable<? extends T> a;
            public final int b;
            public final Consumer<? super Disposable> c;
            public final AtomicInteger d = new AtomicInteger();

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super T> observer) {
                this.a.subscribe((Observer<? super Object>) observer);
                if (this.d.incrementAndGet() == this.b) {
                    this.a.connect(this.c);
                }
            }

            {
                this.a = this;
                this.b = i;
                this.c = consumer;
            }
        };
        RxJavaPlugins.onAssembly(observable);
        return observable;
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<T> refCount(long j, TimeUnit timeUnit) {
        return refCount(1, j, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> refCount(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return refCount(1, j, timeUnit, scheduler);
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<T> refCount(int i, long j, TimeUnit timeUnit) {
        return refCount(i, j, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> refCount(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.LIZIZ(i, "subscriberCount");
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObservableRefCount observableRefCount = new ObservableRefCount(this, i, j, timeUnit, scheduler);
        RxJavaPlugins.onAssembly(observableRefCount);
        return observableRefCount;
    }
}
