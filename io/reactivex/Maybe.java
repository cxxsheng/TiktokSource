package io.reactivex;

import X.AbstractC1629590sOo;
import X.C1365170lWK;
import X.C1629430sOY;
import X.C1629570sOm;
import X.C1629690sOy;
import X.C1629800sP9;
import X.C1630870sQs;
import X.C1631380sRh;
import X.C1632140sSv;
import X.C19882812k3;
import X.C925940a5t;
import X.C934070aJ0;
import X.InterfaceC1358750lLy;
import X.InterfaceC1629370sOS;
import X.InterfaceC1630900sQv;
import X.InterfaceC1632170sSy;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.maybe.MaybeCache;
import io.reactivex.internal.operators.maybe.MaybeCallbackObserver;
import io.reactivex.internal.operators.maybe.MaybeCreate;
import io.reactivex.internal.operators.maybe.MaybeDelay;
import io.reactivex.internal.operators.maybe.MaybeDoFinally;
import io.reactivex.internal.operators.maybe.MaybeFlatMapCompletable;
import io.reactivex.internal.operators.maybe.MaybeObserveOn;
import io.reactivex.internal.operators.maybe.MaybeSubscribeOn;
import io.reactivex.internal.operators.maybe.MaybeTimeoutMaybe;
import io.reactivex.internal.operators.maybe.MaybeTimer;
import io.reactivex.internal.operators.maybe.MaybeToFlowable;
import io.reactivex.internal.operators.maybe.MaybeToObservable;
import io.reactivex.internal.operators.maybe.MaybeZipArray;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;

/* loaded from: classes27.dex */
public abstract class Maybe<T> implements MaybeSource<T> {
    public abstract void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS);

    @SchedulerSupport("none")
    @CheckReturnValue
    public final C1629570sOm LJIIIZ() {
        return LJIIJ(Functions.LJII);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Maybe<T> cache() {
        return new MaybeCache(this);
    }

    @SchedulerSupport("none")
    public final Disposable LJIIL() {
        return LJIILIIL(Functions.LIZLLL, Functions.LJFF, Functions.LIZJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport("none")
    @CheckReturnValue
    public final C1630870sQs LJIIJJI() {
        Flowable<T> maybeToFlowable;
        C1632140sSv c1632140sSv = Functions.LJII;
        if (this instanceof InterfaceC1630900sQv) {
            maybeToFlowable = ((InterfaceC1630900sQv) this).LIZ();
        } else {
            maybeToFlowable = new MaybeToFlowable<>(this);
        }
        return new C1630870sQs(maybeToFlowable.LJJIIJ(2L, c1632140sSv));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> LJIILLIIL() {
        if (this instanceof InterfaceC1358750lLy) {
            return ((InterfaceC1358750lLy) this).LIZJ();
        }
        MaybeToObservable maybeToObservable = new MaybeToObservable(this);
        RxJavaPlugins.onAssembly(maybeToObservable);
        return maybeToObservable;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static C1629430sOY LJIIIIZZ(final Throwable th) {
        ObjectHelper.requireNonNull(th, "exception is null");
        return new Maybe<T>(th) { // from class: X.0sOY
            public final Throwable a;

            {
                this.a = th;
            }

            @Override // io.reactivex.Maybe
            public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
                interfaceC1629370sOS.onSubscribe(EmptyDisposable.INSTANCE);
                interfaceC1629370sOS.onError(this.a);
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Maybe<T> create(MaybeOnSubscribe<T> maybeOnSubscribe) {
        ObjectHelper.requireNonNull(maybeOnSubscribe, "onSubscribe is null");
        return new MaybeCreate(maybeOnSubscribe);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Maybe<T> just(T t2) {
        ObjectHelper.requireNonNull(t2, "item is null");
        return new C1629690sOy(t2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Object LJFF(C1631380sRh c1631380sRh) {
        ObjectHelper.requireNonNull(c1631380sRh, "converter is null");
        return c1631380sRh.LIZJ(this);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final C1629570sOm LJIIJ(final Predicate predicate) {
        ObjectHelper.requireNonNull(predicate, "predicate is null");
        return new AbstractC1629590sOo<T, T>(this, predicate) { // from class: X.0sOm
            public final Predicate<? super Throwable> b;

            @Override // io.reactivex.Maybe
            public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
                this.a.LIZLLL(new C1629440sOZ(interfaceC1629370sOS, this.b));
            }

            {
                this.b = predicate;
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Maybe<T> doFinally(Action action) {
        ObjectHelper.requireNonNull(action, "onFinally is null");
        return new MaybeDoFinally(this, action);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable flatMapCompletable(Function<? super T, ? extends CompletableSource> function) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        return new MaybeFlatMapCompletable(this, function);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Maybe<R> map(final Function<? super T, ? extends R> function) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        return new AbstractC1629590sOo<T, R>(this, function) { // from class: X.0sPF
            public final Function<? super T, ? extends R> b;

            @Override // io.reactivex.Maybe
            public final void LJIILJJIL(InterfaceC1629370sOS<? super R> interfaceC1629370sOS) {
                this.a.LIZLLL(new C1629850sPE(interfaceC1629370sOS, this.b));
            }

            {
                this.b = function;
            }
        };
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Maybe<T> observeOn(Scheduler scheduler) {
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return new MaybeObserveOn(this, scheduler);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Maybe<T> onErrorReturn(final Function<? super Throwable, ? extends T> function) {
        ObjectHelper.requireNonNull(function, "valueSupplier is null");
        return new AbstractC1629590sOo<T, T>(this, function) { // from class: X.0sOl
            public final Function<? super Throwable, ? extends T> b;

            @Override // io.reactivex.Maybe
            public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
                this.a.LIZLLL(new C1629420sOX(interfaceC1629370sOS, this.b));
            }

            {
                this.b = function;
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Disposable subscribe(Consumer<? super T> consumer) {
        return LJIILIIL(consumer, Functions.LJFF, Functions.LIZJ);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Maybe<T> subscribeOn(Scheduler scheduler) {
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return new MaybeSubscribeOn(this, scheduler);
    }

    @Override // io.reactivex.MaybeSource
    @SchedulerSupport("none")
    public final void LIZLLL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
        ObjectHelper.requireNonNull(interfaceC1629370sOS, "observer is null");
        ObjectHelper.requireNonNull(interfaceC1629370sOS, "The RxJavaPlugins.onSubscribe hook returned a null MaybeObserver. Please check the handler provided to RxJavaPlugins.setOnMaybeSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            LJIILJJIL(interfaceC1629370sOS);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Maybe<R> LJI(InterfaceC1632170sSy<? super T, ? extends R> interfaceC1632170sSy) {
        ObjectHelper.requireNonNull(interfaceC1632170sSy, "transformer is null");
        final MaybeSource<? extends R> maybeSourceLIZJ = interfaceC1632170sSy.LIZJ(this);
        if (maybeSourceLIZJ instanceof Maybe) {
            return (Maybe) maybeSourceLIZJ;
        }
        ObjectHelper.requireNonNull(maybeSourceLIZJ, "onSubscribe is null");
        return new AbstractC1629590sOo<T, T>(maybeSourceLIZJ) { // from class: X.0sOp
            @Override // io.reactivex.Maybe
            public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
                this.a.LIZLLL(interfaceC1629370sOS);
            }
        };
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final void LJII(TimeUnit timeUnit) {
        Scheduler schedulerComputation = Schedulers.computation();
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(schedulerComputation, "scheduler is null");
        new MaybeDelay(this, Math.max(0L, 2L), timeUnit, schedulerComputation);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Maybe<T> doOnComplete(Action action) {
        C925940a5t c925940a5t = Functions.LIZLLL;
        ObjectHelper.requireNonNull(action, "onComplete is null");
        return new C1629800sP9(this, c925940a5t, c925940a5t, c925940a5t, action, Functions.LIZJ);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Maybe<T> doOnDispose(Action action) {
        C925940a5t c925940a5t = Functions.LIZLLL;
        C934070aJ0 c934070aJ0 = Functions.LIZJ;
        ObjectHelper.requireNonNull(action, "onDispose is null");
        return new C1629800sP9(this, c925940a5t, c925940a5t, c925940a5t, c934070aJ0, action);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Maybe<T> doOnError(Consumer<? super Throwable> consumer) {
        C925940a5t c925940a5t = Functions.LIZLLL;
        ObjectHelper.requireNonNull(consumer, "onError is null");
        C934070aJ0 c934070aJ0 = Functions.LIZJ;
        return new C1629800sP9(this, c925940a5t, c925940a5t, consumer, c934070aJ0, c934070aJ0);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Maybe<T> doOnSubscribe(Consumer<? super Disposable> consumer) {
        ObjectHelper.requireNonNull(consumer, "onSubscribe is null");
        C925940a5t c925940a5t = Functions.LIZLLL;
        C934070aJ0 c934070aJ0 = Functions.LIZJ;
        return new C1629800sP9(this, consumer, c925940a5t, c925940a5t, c934070aJ0, c934070aJ0);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Maybe<T> doOnSuccess(Consumer<? super T> consumer) {
        C925940a5t c925940a5t = Functions.LIZLLL;
        ObjectHelper.requireNonNull(consumer, "onSubscribe is null");
        C934070aJ0 c934070aJ0 = Functions.LIZJ;
        return new C1629800sP9(this, c925940a5t, consumer, c925940a5t, c934070aJ0, c934070aJ0);
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final MaybeTimeoutMaybe LJIILL(TimeUnit timeUnit) {
        Scheduler schedulerComputation = Schedulers.computation();
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(schedulerComputation, "scheduler is null");
        MaybeTimer maybeTimer = new MaybeTimer(Math.max(0L, 3L), timeUnit, schedulerComputation);
        ObjectHelper.requireNonNull(maybeTimer, "timeoutIndicator is null");
        return new MaybeTimeoutMaybe(this, maybeTimer);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Disposable subscribe(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2) {
        return LJIILIIL(consumer, consumer2, Functions.LIZJ);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Disposable LJIILIIL(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action) {
        ObjectHelper.requireNonNull(consumer, "onSuccess is null");
        ObjectHelper.requireNonNull(consumer2, "onError is null");
        ObjectHelper.requireNonNull(action, "onComplete is null");
        MaybeCallbackObserver maybeCallbackObserver = new MaybeCallbackObserver(consumer, consumer2, action);
        LIZLLL(maybeCallbackObserver);
        return maybeCallbackObserver;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, R> Maybe<R> zip(MaybeSource<? extends T1> maybeSource, MaybeSource<? extends T2> maybeSource2, BiFunction<? super T1, ? super T2, ? extends R> biFunction) {
        ObjectHelper.requireNonNull(maybeSource, "source1 is null");
        ObjectHelper.requireNonNull(maybeSource2, "source2 is null");
        C1365170lWK c1365170lWKLIZIZ = Functions.LIZIZ(biFunction);
        MaybeSource[] maybeSourceArr = {maybeSource, maybeSource2};
        ObjectHelper.requireNonNull(maybeSourceArr, "sources is null");
        ObjectHelper.requireNonNull(c1365170lWKLIZIZ, "zipper is null");
        return new MaybeZipArray(c1365170lWKLIZIZ, maybeSourceArr);
    }
}
