package io.reactivex;

import X.AbstractC359310Dw6;
import X.C0G7J;
import X.C1606540rnd;
import X.C1618970s7g;
import X.C1628550sN8;
import X.C1628740sNR;
import X.C1628850sNc;
import X.C1628860sNd;
import X.C1628880sNf;
import X.C1628930sNk;
import X.C1629010sNs;
import X.C1629060sNx;
import X.C1629080sNz;
import X.C1629090sO0;
import X.C1629240sOF;
import X.C1629350sOQ;
import X.C1629640sOt;
import X.C1629660sOv;
import X.C1629700sOz;
import X.C1629760sP5;
import X.C1629830sPC;
import X.C1629930sPM;
import X.C1629940sPN;
import X.C1630140sPh;
import X.C1630180sPl;
import X.C1630370sQ4;
import X.C1630400sQ7;
import X.C1630460sQD;
import X.C1630590sQQ;
import X.C1630600sQR;
import X.C1630750sQg;
import X.C1630930sQy;
import X.C1630940sQz;
import X.C1630950sR0;
import X.C1630960sR1;
import X.C1631000sR5;
import X.C1631010sR6;
import X.C1631130sRI;
import X.C1631680sSB;
import X.C1631770sSK;
import X.C1631820sSP;
import X.C1631850sSS;
import X.C1631990sSg;
import X.C1632050sSm;
import X.C1632240sT5;
import X.C1632420sTN;
import X.C1632480sTT;
import X.C1632560sTb;
import X.C1632660sTl;
import X.C1632680sTn;
import X.C1632710sTq;
import X.C1632800sTz;
import X.C1632820sU1;
import X.C1632930sUC;
import X.C1632940sUD;
import X.C1637230sb8;
import X.C19882812k3;
import X.C925940a5t;
import X.C934070aJ0;
import X.CallableC1630120sPf;
import X.CallableC1632010sSi;
import X.CallableC1632030sSk;
import X.CallableC1632810sU0;
import X.InterfaceC1631190sRO;
import X.InterfaceC1631200sRP;
import X.InterfaceC1631210sRQ;
import X.InterfaceC1631320sRb;
import X.InterfaceC1632220sT3;
import X.InterfaceC1632750sTu;
import X.InterfaceC289510BGg;
import X.InterfaceCallableC1629710sP0;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Emitter;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.SingleObserver;
import io.reactivex.annotations.BackpressureKind;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Function3;
import io.reactivex.functions.Function4;
import io.reactivex.functions.Function5;
import io.reactivex.functions.Function7;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BlockingMultiObserver;
import io.reactivex.internal.observers.ForEachWhileObserver;
import io.reactivex.internal.observers.FutureObserver;
import io.reactivex.internal.observers.LambdaObserver;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureBuffer;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureDrop;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureError;
import io.reactivex.internal.operators.mixed.ObservableConcatMapCompletable;
import io.reactivex.internal.operators.mixed.ObservableConcatMapMaybe;
import io.reactivex.internal.operators.mixed.ObservableConcatMapSingle;
import io.reactivex.internal.operators.mixed.ObservableSwitchMapCompletable;
import io.reactivex.internal.operators.mixed.ObservableSwitchMapMaybe;
import io.reactivex.internal.operators.mixed.ObservableSwitchMapSingle;
import io.reactivex.internal.operators.observable.AbstractObservableWithUpstream;
import io.reactivex.internal.operators.observable.BlockingObservableIterable;
import io.reactivex.internal.operators.observable.ObservableAmb;
import io.reactivex.internal.operators.observable.ObservableBuffer;
import io.reactivex.internal.operators.observable.ObservableBufferBoundary;
import io.reactivex.internal.operators.observable.ObservableBufferBoundarySupplier;
import io.reactivex.internal.operators.observable.ObservableCache;
import io.reactivex.internal.operators.observable.ObservableCombineLatest;
import io.reactivex.internal.operators.observable.ObservableConcatMap;
import io.reactivex.internal.operators.observable.ObservableConcatMapEager;
import io.reactivex.internal.operators.observable.ObservableConcatWithCompletable;
import io.reactivex.internal.operators.observable.ObservableConcatWithMaybe;
import io.reactivex.internal.operators.observable.ObservableConcatWithSingle;
import io.reactivex.internal.operators.observable.ObservableCreate;
import io.reactivex.internal.operators.observable.ObservableDebounceTimed;
import io.reactivex.internal.operators.observable.ObservableDoFinally;
import io.reactivex.internal.operators.observable.ObservableFlatMap;
import io.reactivex.internal.operators.observable.ObservableFlatMapCompletableCompletable;
import io.reactivex.internal.operators.observable.ObservableFlatMapMaybe;
import io.reactivex.internal.operators.observable.ObservableFlatMapSingle;
import io.reactivex.internal.operators.observable.ObservableGenerate;
import io.reactivex.internal.operators.observable.ObservableGroupBy;
import io.reactivex.internal.operators.observable.ObservableGroupJoin;
import io.reactivex.internal.operators.observable.ObservableInterval;
import io.reactivex.internal.operators.observable.ObservableIntervalRange;
import io.reactivex.internal.operators.observable.ObservableJoin;
import io.reactivex.internal.operators.observable.ObservableMergeWithCompletable;
import io.reactivex.internal.operators.observable.ObservableMergeWithMaybe;
import io.reactivex.internal.operators.observable.ObservableMergeWithSingle;
import io.reactivex.internal.operators.observable.ObservableObserveOn;
import io.reactivex.internal.operators.observable.ObservablePublish;
import io.reactivex.internal.operators.observable.ObservablePublishSelector;
import io.reactivex.internal.operators.observable.ObservableRange;
import io.reactivex.internal.operators.observable.ObservableRangeLong;
import io.reactivex.internal.operators.observable.ObservableRepeat;
import io.reactivex.internal.operators.observable.ObservableRepeatUntil;
import io.reactivex.internal.operators.observable.ObservableRepeatWhen;
import io.reactivex.internal.operators.observable.ObservableReplay;
import io.reactivex.internal.operators.observable.ObservableRetryBiPredicate;
import io.reactivex.internal.operators.observable.ObservableRetryPredicate;
import io.reactivex.internal.operators.observable.ObservableRetryWhen;
import io.reactivex.internal.operators.observable.ObservableSampleTimed;
import io.reactivex.internal.operators.observable.ObservableSampleWithObservable;
import io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle;
import io.reactivex.internal.operators.observable.ObservableSkipLast;
import io.reactivex.internal.operators.observable.ObservableSkipLastTimed;
import io.reactivex.internal.operators.observable.ObservableSubscribeOn;
import io.reactivex.internal.operators.observable.ObservableSwitchMap;
import io.reactivex.internal.operators.observable.ObservableTakeLast;
import io.reactivex.internal.operators.observable.ObservableTakeLastTimed;
import io.reactivex.internal.operators.observable.ObservableTakeUntil;
import io.reactivex.internal.operators.observable.ObservableThrottleFirstTimed;
import io.reactivex.internal.operators.observable.ObservableThrottleLatest;
import io.reactivex.internal.operators.observable.ObservableTimeout;
import io.reactivex.internal.operators.observable.ObservableTimeoutTimed;
import io.reactivex.internal.operators.observable.ObservableTimer;
import io.reactivex.internal.operators.observable.ObservableUnsubscribeOn;
import io.reactivex.internal.operators.observable.ObservableUsing;
import io.reactivex.internal.operators.observable.ObservableWindow;
import io.reactivex.internal.operators.observable.ObservableWindowBoundary;
import io.reactivex.internal.operators.observable.ObservableWindowBoundarySupplier;
import io.reactivex.internal.operators.observable.ObservableWithLatestFrom;
import io.reactivex.internal.operators.observable.ObservableWithLatestFromMany;
import io.reactivex.internal.operators.observable.ObservableZip;
import io.reactivex.internal.util.ArrayListSupplier;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.HashMapSupplier;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.observers.TestObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Publisher;

/* loaded from: classes27.dex */
public abstract class Observable<T> implements ObservableSource<T> {
    public abstract void subscribeActual(Observer<? super T> observer);

    public static int bufferSize() {
        return Flowable.a;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, R> Observable<R> combineLatest(Iterable<? extends ObservableSource<? extends T>> iterable, Function<? super Object[], ? extends R> function, int i) {
        ObjectHelper.requireNonNull(iterable, "sources is null");
        ObjectHelper.requireNonNull(function, "combiner is null");
        ObjectHelper.LIZIZ(i, "bufferSize");
        ObservableCombineLatest observableCombineLatest = new ObservableCombineLatest(null, iterable, function, i << 1, false);
        RxJavaPlugins.onAssembly(observableCombineLatest);
        return observableCombineLatest;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, R> Observable<R> combineLatest(ObservableSource<? extends T>[] observableSourceArr, Function<? super Object[], ? extends R> function) {
        return combineLatest(observableSourceArr, function, bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, R> Observable<R> combineLatest(ObservableSource<? extends T>[] observableSourceArr, Function<? super Object[], ? extends R> function, int i) {
        ObjectHelper.requireNonNull(observableSourceArr, "sources is null");
        if (observableSourceArr.length == 0) {
            return empty();
        }
        ObjectHelper.requireNonNull(function, "combiner is null");
        ObjectHelper.LIZIZ(i, "bufferSize");
        ObservableCombineLatest observableCombineLatest = new ObservableCombineLatest(observableSourceArr, null, function, i << 1, false);
        RxJavaPlugins.onAssembly(observableCombineLatest);
        return observableCombineLatest;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, T3, T4, R> Observable<R> combineLatest(ObservableSource<? extends T1> observableSource, ObservableSource<? extends T2> observableSource2, ObservableSource<? extends T3> observableSource3, ObservableSource<? extends T4> observableSource4, Function4<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> function4) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        ObjectHelper.requireNonNull(observableSource3, "source3 is null");
        ObjectHelper.requireNonNull(observableSource4, "source4 is null");
        ObjectHelper.requireNonNull(function4, "f is null");
        return combineLatest(new C1631000sR5(function4), bufferSize(), observableSource, observableSource2, observableSource3, observableSource4);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> just(T t2, T t3, T t4) {
        ObjectHelper.requireNonNull(t2, "The first item is null");
        ObjectHelper.requireNonNull(t3, "The second item is null");
        ObjectHelper.requireNonNull(t4, "The third item is null");
        return fromArray(t2, t3, t4);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> just(T t2, T t3, T t4, T t5) {
        ObjectHelper.requireNonNull(t2, "The first item is null");
        ObjectHelper.requireNonNull(t3, "The second item is null");
        ObjectHelper.requireNonNull(t4, "The third item is null");
        ObjectHelper.requireNonNull(t5, "The fourth item is null");
        return fromArray(t2, t3, t4, t5);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, R> Observable<R> zip(Iterable<? extends ObservableSource<? extends T>> iterable, Function<? super Object[], ? extends R> function) {
        ObjectHelper.requireNonNull(function, "zipper is null");
        ObjectHelper.requireNonNull(iterable, "sources is null");
        ObservableZip observableZip = new ObservableZip(null, iterable, function, bufferSize(), false);
        RxJavaPlugins.onAssembly(observableZip);
        return observableZip;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, R> Observable<R> zip(ObservableSource<? extends ObservableSource<? extends T>> observableSource, final Function<? super Object[], ? extends R> function) {
        ObjectHelper.requireNonNull(function, "zipper is null");
        ObjectHelper.requireNonNull(observableSource, "sources is null");
        Observable<R> observableFlatMap = new C1629940sPN(observableSource).flatMap(new Function<List<ObservableSource<? extends T>>, ObservableSource<? extends R>>(function) { // from class: X.0sQV
            public final Function<? super Object[], ? extends R> a;

            {
                this.a = function;
            }

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return Observable.zipIterable((Iterable) obj, this.a, false, Observable.bufferSize());
            }
        });
        RxJavaPlugins.onAssembly(observableFlatMap);
        return observableFlatMap;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, R> Observable<R> zip(ObservableSource<? extends T1> observableSource, ObservableSource<? extends T2> observableSource2, BiFunction<? super T1, ? super T2, ? extends R> biFunction, boolean z) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        return zipArray(Functions.LIZIZ(biFunction), z, bufferSize(), observableSource, observableSource2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, R> Observable<R> zip(ObservableSource<? extends T1> observableSource, ObservableSource<? extends T2> observableSource2, BiFunction<? super T1, ? super T2, ? extends R> biFunction, boolean z, int i) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        return zipArray(Functions.LIZIZ(biFunction), z, i, observableSource, observableSource2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, T3, R> Observable<R> zip(ObservableSource<? extends T1> observableSource, ObservableSource<? extends T2> observableSource2, ObservableSource<? extends T3> observableSource3, Function3<? super T1, ? super T2, ? super T3, ? extends R> function3) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        ObjectHelper.requireNonNull(observableSource3, "source3 is null");
        ObjectHelper.requireNonNull(function3, "f is null");
        return zipArray(new C1630400sQ7(function3), false, bufferSize(), observableSource, observableSource2, observableSource3);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<List<T>> buffer(int i, int i2) {
        return (Observable<List<T>>) buffer(i, i2, ArrayListSupplier.asCallable());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U extends Collection<? super T>> Observable<U> buffer(int i, int i2, Callable<U> callable) {
        ObjectHelper.LIZIZ(i, "count");
        ObjectHelper.LIZIZ(i2, FreeSpaceBox.TYPE);
        ObjectHelper.requireNonNull(callable, "bufferSupplier is null");
        ObservableBuffer observableBuffer = new ObservableBuffer(this, i, i2, callable);
        RxJavaPlugins.onAssembly(observableBuffer);
        return observableBuffer;
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final <U extends Collection<? super T>> Observable<U> buffer(long j, long j2, TimeUnit timeUnit, Scheduler scheduler, Callable<U> callable) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObjectHelper.requireNonNull(callable, "bufferSupplier is null");
        C1632930sUC c1632930sUC = new C1632930sUC(this, j, j2, timeUnit, scheduler, callable, UserPublishActiveness.INVALID_VALUE, false);
        RxJavaPlugins.onAssembly(c1632930sUC);
        return c1632930sUC;
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final <U extends Collection<? super T>> Observable<U> buffer(long j, TimeUnit timeUnit, Scheduler scheduler, int i, Callable<U> callable, boolean z) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObjectHelper.requireNonNull(callable, "bufferSupplier is null");
        ObjectHelper.LIZIZ(i, "count");
        C1632930sUC c1632930sUC = new C1632930sUC(this, j, j, timeUnit, scheduler, callable, i, z);
        RxJavaPlugins.onAssembly(c1632930sUC);
        return c1632930sUC;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <TOpening, TClosing> Observable<List<T>> buffer(ObservableSource<? extends TOpening> observableSource, Function<? super TOpening, ? extends ObservableSource<? extends TClosing>> function) {
        return (Observable<List<T>>) buffer(observableSource, function, ArrayListSupplier.asCallable());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <TOpening, TClosing, U extends Collection<? super T>> Observable<U> buffer(ObservableSource<? extends TOpening> observableSource, Function<? super TOpening, ? extends ObservableSource<? extends TClosing>> function, Callable<U> callable) {
        ObjectHelper.requireNonNull(observableSource, "openingIndicator is null");
        ObjectHelper.requireNonNull(function, "closingIndicator is null");
        ObjectHelper.requireNonNull(callable, "bufferSupplier is null");
        ObservableBufferBoundary observableBufferBoundary = new ObservableBufferBoundary(this, observableSource, function, callable);
        RxJavaPlugins.onAssembly(observableBufferBoundary);
        return observableBufferBoundary;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <B> Observable<List<T>> buffer(ObservableSource<B> observableSource) {
        return (Observable<List<T>>) buffer(observableSource, ArrayListSupplier.asCallable());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <B, U extends Collection<? super T>> Observable<U> buffer(final ObservableSource<B> observableSource, final Callable<U> callable) {
        ObjectHelper.requireNonNull(observableSource, "boundary is null");
        ObjectHelper.requireNonNull(callable, "bufferSupplier is null");
        Observable<U> observable = new AbstractObservableWithUpstream<T, U>(this, observableSource, callable) { // from class: X.0sTo
            public final ObservableSource<B> a;
            public final Callable<U> b;

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super U> observer) {
                this.source.subscribe(new C1633630sVK(new C1633020sUL(observer), this.b, this.a));
            }

            {
                this.a = observableSource;
                this.b = callable;
            }
        };
        RxJavaPlugins.onAssembly(observable);
        return observable;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <B> Observable<List<T>> buffer(Callable<? extends ObservableSource<B>> callable) {
        return (Observable<List<T>>) buffer(callable, ArrayListSupplier.asCallable());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <B, U extends Collection<? super T>> Observable<U> buffer(Callable<? extends ObservableSource<B>> callable, Callable<U> callable2) {
        ObjectHelper.requireNonNull(callable, "boundarySupplier is null");
        ObjectHelper.requireNonNull(callable2, "bufferSupplier is null");
        ObservableBufferBoundarySupplier observableBufferBoundarySupplier = new ObservableBufferBoundarySupplier(this, callable, callable2);
        RxJavaPlugins.onAssembly(observableBufferBoundarySupplier);
        return observableBufferBoundarySupplier;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> flatMap(Function<? super T, ? extends ObservableSource<? extends R>> function, boolean z) {
        return flatMap(function, z, UserPublishActiveness.INVALID_VALUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> flatMap(Function<? super T, ? extends ObservableSource<? extends R>> function, boolean z, int i, int i2) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObjectHelper.LIZIZ(i, "maxConcurrency");
        ObjectHelper.LIZIZ(i2, "bufferSize");
        if (this instanceof InterfaceCallableC1629710sP0) {
            Object objCall = ((InterfaceCallableC1629710sP0) this).call();
            if (objCall == null) {
                return empty();
            }
            C1630600sQR c1630600sQR = new C1630600sQR(function, objCall);
            RxJavaPlugins.onAssembly(c1630600sQR);
            return c1630600sQR;
        }
        ObservableFlatMap observableFlatMap = new ObservableFlatMap(this, function, z, i, i2);
        RxJavaPlugins.onAssembly(observableFlatMap);
        return observableFlatMap;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> flatMap(Function<? super T, ? extends ObservableSource<? extends R>> function, int i) {
        return flatMap((Function) function, false, i, bufferSize());
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final <R> Observable<R> replay(Function<? super Observable<T>, ? extends ObservableSource<R>> function, final int i, final long j, final TimeUnit timeUnit, final Scheduler scheduler) {
        ObjectHelper.requireNonNull(function, "selector is null");
        ObjectHelper.LIZIZ(i, "bufferSize");
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return ObservableReplay.LIZLLL(function, new Callable<ConnectableObservable<T>>(this, i, j, timeUnit, scheduler) { // from class: X.0sSR
            public final Observable<T> a;
            public final int b;
            public final long c;
            public final TimeUnit d;
            public final Scheduler e;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.replay(this.b, this.c, this.d, this.e);
            }

            {
                this.a = this;
                this.b = i;
                this.c = j;
                this.d = timeUnit;
                this.e = scheduler;
            }
        });
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final <R> Observable<R> replay(Function<? super Observable<T>, ? extends ObservableSource<R>> function, int i, Scheduler scheduler) {
        ObjectHelper.requireNonNull(function, "selector is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObjectHelper.LIZIZ(i, "bufferSize");
        return ObservableReplay.LIZLLL(new C1629010sNs(function, scheduler), new CallableC1632030sSk(i, this));
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final <R> Observable<R> replay(Function<? super Observable<T>, ? extends ObservableSource<R>> function, final long j, final TimeUnit timeUnit, final Scheduler scheduler) {
        ObjectHelper.requireNonNull(function, "selector is null");
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return ObservableReplay.LIZLLL(function, new Callable<ConnectableObservable<T>>(this, j, timeUnit, scheduler) { // from class: X.0sPm
            public final Observable<T> a;
            public final long b;
            public final TimeUnit c;
            public final Scheduler d;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.replay(this.b, this.c, this.d);
            }

            {
                this.a = this;
                this.b = j;
                this.c = timeUnit;
                this.d = scheduler;
            }
        });
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final <R> Observable<R> replay(Function<? super Observable<T>, ? extends ObservableSource<R>> function, Scheduler scheduler) {
        ObjectHelper.requireNonNull(function, "selector is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return ObservableReplay.LIZLLL(new C1629010sNs(function, scheduler), new CallableC1632010sSi(this));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final ConnectableObservable<T> replay(final int i) {
        ObjectHelper.LIZIZ(i, "bufferSize");
        if (i == Integer.MAX_VALUE) {
            return ObservableReplay.LIZJ(this, ObservableReplay.e);
        }
        return ObservableReplay.LIZJ(this, new InterfaceC1632750sTu<T>(i) { // from class: X.0sTs
            public final int LIZ;

            @Override // X.InterfaceC1632750sTu
            public final InterfaceC1632720sTr<T> call() {
                return new ObservableReplay.SizeBoundReplayBuffer(this.LIZ);
            }

            {
                this.LIZ = i;
            }
        });
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final ConnectableObservable<T> replay(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.LIZIZ(i, "bufferSize");
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return ObservableReplay.LIZJ(this, new C1632710sTq(i, j, timeUnit, scheduler));
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final ConnectableObservable<T> replay(long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return ObservableReplay.LIZJ(this, new C1632710sTq(UserPublishActiveness.INVALID_VALUE, j, timeUnit, scheduler));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> takeLast(int i) {
        if (i < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("count >= 0 required but it was ");
            sb.append(i);
            throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
        }
        if (i == 0) {
            C1628550sN8 c1628550sN8 = new C1628550sN8(this);
            RxJavaPlugins.onAssembly(c1628550sN8);
            return c1628550sN8;
        }
        if (i == 1) {
            AbstractObservableWithUpstream<T, T> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, T>(this) { // from class: X.0sN4
                @Override // io.reactivex.Observable
                public final void subscribeActual(Observer<? super T> observer) {
                    this.source.subscribe(new C1628500sN3(observer));
                }
            };
            RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
            return abstractObservableWithUpstream;
        }
        ObservableTakeLast observableTakeLast = new ObservableTakeLast(this, i);
        RxJavaPlugins.onAssembly(observableTakeLast);
        return observableTakeLast;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<Observable<T>> window(long j, long j2, int i) {
        ObjectHelper.LIZJ(j, "count");
        ObjectHelper.LIZJ(j2, FreeSpaceBox.TYPE);
        ObjectHelper.LIZIZ(i, "bufferSize");
        ObservableWindow observableWindow = new ObservableWindow(this, j, j2, i);
        RxJavaPlugins.onAssembly(observableWindow);
        return observableWindow;
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<Observable<T>> window(long j, long j2, TimeUnit timeUnit, Scheduler scheduler, int i) {
        ObjectHelper.LIZJ(j, "timespan");
        ObjectHelper.LIZJ(j2, "timeskip");
        ObjectHelper.LIZIZ(i, "bufferSize");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        C1632940sUD c1632940sUD = new C1632940sUD(this, j, j2, timeUnit, scheduler, Long.MAX_VALUE, i, false);
        RxJavaPlugins.onAssembly(c1632940sUD);
        return c1632940sUD;
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<Observable<T>> window(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return window(j, timeUnit, scheduler, Long.MAX_VALUE, false);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<Observable<T>> window(long j, TimeUnit timeUnit, Scheduler scheduler, long j2) {
        return window(j, timeUnit, scheduler, j2, false);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<Observable<T>> window(long j, TimeUnit timeUnit, Scheduler scheduler, long j2, boolean z, int i) {
        ObjectHelper.LIZIZ(i, "bufferSize");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.LIZJ(j2, "count");
        C1632940sUD c1632940sUD = new C1632940sUD(this, j, j, timeUnit, scheduler, j2, i, z);
        RxJavaPlugins.onAssembly(c1632940sUD);
        return c1632940sUD;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <B> Observable<Observable<T>> window(ObservableSource<B> observableSource) {
        return window(observableSource, bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <B> Observable<Observable<T>> window(ObservableSource<B> observableSource, int i) {
        ObjectHelper.requireNonNull(observableSource, "boundary is null");
        ObjectHelper.LIZIZ(i, "bufferSize");
        ObservableWindowBoundary observableWindowBoundary = new ObservableWindowBoundary(this, observableSource, i);
        RxJavaPlugins.onAssembly(observableWindowBoundary);
        return observableWindowBoundary;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U, V> Observable<Observable<T>> window(ObservableSource<U> observableSource, Function<? super U, ? extends ObservableSource<V>> function) {
        return window(observableSource, function, bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U, V> Observable<Observable<T>> window(final ObservableSource<U> observableSource, final Function<? super U, ? extends ObservableSource<V>> function, final int i) {
        ObjectHelper.requireNonNull(observableSource, "openingIndicator is null");
        ObjectHelper.requireNonNull(function, "closingIndicator is null");
        ObjectHelper.LIZIZ(i, "bufferSize");
        AbstractObservableWithUpstream<T, Observable<T>> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, Observable<T>>(this, observableSource, function, i) { // from class: X.0sUr
            public final ObservableSource<B> a;
            public final Function<? super B, ? extends ObservableSource<V>> b;
            public final int c;

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super Observable<T>> observer) {
                this.source.subscribe(new C1633570sVE(new C1633020sUL(observer), this.a, this.b, this.c));
            }

            {
                this.a = observableSource;
                this.b = function;
                this.c = i;
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <B> Observable<Observable<T>> window(Callable<? extends ObservableSource<B>> callable) {
        return window(callable, bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <B> Observable<Observable<T>> window(Callable<? extends ObservableSource<B>> callable, int i) {
        ObjectHelper.requireNonNull(callable, "boundary is null");
        ObjectHelper.LIZIZ(i, "bufferSize");
        ObservableWindowBoundarySupplier observableWindowBoundarySupplier = new ObservableWindowBoundarySupplier(this, callable, i);
        RxJavaPlugins.onAssembly(observableWindowBoundarySupplier);
        return observableWindowBoundarySupplier;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> empty() {
        C1629700sOz c1629700sOz = C1629700sOz.a;
        RxJavaPlugins.onAssembly(c1629700sOz);
        return c1629700sOz;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> never() {
        C1606540rnd c1606540rnd = new Observable<Object>() { // from class: X.0rnd
            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super Object> observer) {
                observer.onSubscribe(EmptyDisposable.NEVER);
            }
        };
        RxJavaPlugins.onAssembly(c1606540rnd);
        return c1606540rnd;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Iterable<T> blockingLatest() {
        return new Iterable<T>(this) { // from class: X.0sSN
            public final ObservableSource<T> a;

            @Override // java.lang.Iterable
            public final Iterator<T> iterator() {
                C1631830sSQ c1631830sSQ = new C1631830sSQ();
                Observable.wrap(this.a).materialize().subscribe(c1631830sSQ);
                return c1631830sSQ;
            }

            {
                this.a = this;
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Iterable<T> blockingNext() {
        return new Iterable<T>(this) { // from class: X.0sTY
            public final ObservableSource<T> a;

            @Override // java.lang.Iterable
            public final Iterator<T> iterator() {
                return new Iterator<T>(this.a, new C1632540sTZ()) { // from class: X.0sTX
                    public final C1632540sTZ<T> a;
                    public final ObservableSource<T> b;
                    public T c;
                    public boolean d = true;
                    public boolean e = true;
                    public Throwable f;
                    public boolean g;

                    @Override // java.util.Iterator
                    public final void remove() {
                        throw new UnsupportedOperationException("Read only iterator");
                    }

                    @Override // java.util.Iterator
                    public final T next() {
                        Throwable th = this.f;
                        if (th == null) {
                            if (hasNext()) {
                                this.e = true;
                                return this.c;
                            }
                            throw new NoSuchElementException("No more elements");
                        }
                        throw ExceptionHelper.wrapOrThrow(th);
                    }

                    @Override // java.util.Iterator
                    public final boolean hasNext() {
                        Throwable th = this.f;
                        if (th == null) {
                            if (!this.d) {
                                return false;
                            }
                            if (this.e) {
                                if (!this.g) {
                                    this.g = true;
                                    this.a.c.set(1);
                                    new C1631770sSK(this.b).subscribe(this.a);
                                }
                                try {
                                    C1632540sTZ<T> c1632540sTZ = this.a;
                                    c1632540sTZ.c.set(1);
                                    BlockingHelper.verifyNonBlocking();
                                    C1631820sSP c1631820sSP = (C1631820sSP) ((ArrayBlockingQueue) c1632540sTZ.b).take();
                                    if (c1631820sSP.LJ()) {
                                        this.e = false;
                                        this.c = (T) c1631820sSP.LIZJ();
                                    } else {
                                        this.d = false;
                                        if (c1631820sSP.LIZ == null) {
                                            return false;
                                        }
                                        Throwable thLIZIZ = c1631820sSP.LIZIZ();
                                        this.f = thLIZIZ;
                                        throw ExceptionHelper.wrapOrThrow(thLIZIZ);
                                    }
                                } catch (InterruptedException e) {
                                    this.a.dispose();
                                    this.f = e;
                                    throw ExceptionHelper.wrapOrThrow(e);
                                }
                            }
                            return true;
                        }
                        throw ExceptionHelper.wrapOrThrow(th);
                    }

                    {
                        this.b = observableSource;
                        this.a = c1632540sTZ;
                    }
                };
            }

            {
                this.a = this;
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> cache() {
        return cacheWithInitialCapacity(16);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<Long> count() {
        return new C1628880sNf(this);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Maybe<T> firstElement() {
        return elementAt(0L);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> firstOrError() {
        return elementAtOrError(0L);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable ignoreElements() {
        return new C1629240sOF(this);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<Boolean> isEmpty() {
        return all(Functions.LJIIIIZZ);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Maybe<T> lastElement() {
        return new Maybe<T>(this) { // from class: X.0sOb
            public final ObservableSource<T> a;

            {
                this.a = this;
            }

            @Override // io.reactivex.Maybe
            public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
                this.a.subscribe(new C1629450sOa(interfaceC1629370sOS));
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> lastOrError() {
        return new C1629660sOv(this, null);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final ConnectableObservable<T> publish() {
        return ObservablePublish.create(this);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final ConnectableObservable<T> replay() {
        return ObservableReplay.LIZJ(this, ObservableReplay.e);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Maybe<T> singleElement() {
        return new Maybe<T>(this) { // from class: X.0sOr
            public final ObservableSource<T> a;

            {
                this.a = this;
            }

            @Override // io.reactivex.Maybe
            public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
                this.a.subscribe(new C1629610sOq(interfaceC1629370sOS));
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> singleOrError() {
        return new C1629640sOt(this, null);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<List<T>> toList() {
        return toList(16);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> distinctUntilChanged() {
        return distinctUntilChanged(Functions.identity());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> hide() {
        AbstractObservableWithUpstream<T, T> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, T>(this) { // from class: X.0sN6
            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super T> observer) {
                this.source.subscribe(new C1628520sN5(observer));
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<C1631820sSP<T>> materialize() {
        C1631770sSK c1631770sSK = new C1631770sSK(this);
        RxJavaPlugins.onAssembly(c1631770sSK);
        return c1631770sSK;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> onTerminateDetach() {
        AbstractObservableWithUpstream<T, T> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, T>(this) { // from class: X.0sQk
            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super T> observer) {
                this.source.subscribe(new C1630780sQj(observer));
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> repeat() {
        return repeat(Long.MAX_VALUE);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> serialize() {
        AbstractObservableWithUpstream<T, T> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, T>(this) { // from class: X.0sSb
            {
                super(this);
            }

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super T> observer) {
                this.source.subscribe(new C1633020sUL(observer));
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> share() {
        return publish().refCount();
    }

    @SchedulerSupport("none")
    public final Disposable subscribe() {
        C925940a5t c925940a5t = Functions.LIZLLL;
        return subscribe(c925940a5t, Functions.LJFF, Functions.LIZJ, c925940a5t);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final TestObserver<T> test() {
        TestObserver<T> testObserver = new TestObserver<>();
        subscribe(testObserver);
        return testObserver;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Future<T> toFuture() {
        FutureObserver futureObserver = new FutureObserver();
        subscribeWith(futureObserver);
        return futureObserver;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<List<T>> toSortedList() {
        return toSortedList(Functions.LJIIJ);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final T blockingFirst() {
        C1632680sTn c1632680sTn = new C1632680sTn();
        subscribe(c1632680sTn);
        T tLIZ = c1632680sTn.LIZ();
        if (tLIZ != null) {
            return tLIZ;
        }
        throw new NoSuchElementException();
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Iterable<T> blockingIterable() {
        return blockingIterable(bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final T blockingLast() {
        C1632660sTl c1632660sTl = new C1632660sTl();
        subscribe(c1632660sTl);
        T tLIZ = c1632660sTl.LIZ();
        if (tLIZ != null) {
            return tLIZ;
        }
        throw new NoSuchElementException();
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final T blockingSingle() {
        Maybe<T> maybeSingleElement = singleElement();
        maybeSingleElement.getClass();
        BlockingMultiObserver blockingMultiObserver = new BlockingMultiObserver();
        maybeSingleElement.LIZLLL(blockingMultiObserver);
        T t2 = (T) blockingMultiObserver.blockingGet();
        if (t2 != null) {
            return t2;
        }
        throw new NoSuchElementException();
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <T2> Observable<T2> dematerialize() {
        C1631680sSB c1631680sSB = new C1631680sSB(this, Functions.identity());
        RxJavaPlugins.onAssembly(c1631680sSB);
        return c1631680sSB;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> retry() {
        return retry(Long.MAX_VALUE, Functions.LJII);
    }

    @SchedulerSupport("none")
    public final void blockingSubscribe() throws InterruptedException {
        C1632050sSm c1632050sSm = new C1632050sSm();
        C925940a5t c925940a5t = Functions.LIZLLL;
        LambdaObserver lambdaObserver = new LambdaObserver(c925940a5t, c1632050sSm, c1632050sSm, c925940a5t);
        subscribe(lambdaObserver);
        if (c1632050sSm.getCount() != 0) {
            try {
                BlockingHelper.verifyNonBlocking();
                c1632050sSm.await();
            } catch (InterruptedException e) {
                lambdaObserver.dispose();
                ThreadMethodProxy.currentThread().interrupt();
                throw new IllegalStateException("Interrupted while waiting for subscription to complete.", e);
            }
        }
        Throwable th = c1632050sSm.a;
        if (th == null) {
        } else {
            throw ExceptionHelper.wrapOrThrow(th);
        }
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> distinct() {
        return distinct(Functions.identity(), Functions.createHashSet());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> sorted() {
        return toList().toObservable().map(new C1629830sPC(Functions.LIZ())).flatMapIterable(Functions.identity());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<C1632560sTb<T>> timeInterval() {
        return timeInterval(TimeUnit.MILLISECONDS, Schedulers.computation());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<C1632560sTb<T>> timestamp() {
        return timestamp(TimeUnit.MILLISECONDS, Schedulers.computation());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <E extends Observer<? super T>> E subscribeWith(E e) {
        subscribe(e);
        return e;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Iterable<T> blockingMostRecent(final T t2) {
        return new Iterable<T>(this, t2) { // from class: X.0sTV
            public final ObservableSource<T> a;
            public final T b;

            @Override // java.lang.Iterable
            public final Iterator<T> iterator() {
                final C1632490sTU c1632490sTU = new C1632490sTU(this.b);
                this.a.subscribe(c1632490sTU);
                return new Iterator<T>() { // from class: X.0sTW
                    public Object a;

                    @Override // java.util.Iterator
                    public final void remove() {
                        throw new UnsupportedOperationException("Read only iterator");
                    }

                    @Override // java.util.Iterator
                    public final boolean hasNext() {
                        this.a = c1632490sTU.b;
                        return !NotificationLite.isComplete(r0);
                    }

                    @Override // java.util.Iterator
                    public final T next() {
                        try {
                            if (this.a == null) {
                                this.a = c1632490sTU.b;
                            }
                            if (!NotificationLite.isComplete(this.a)) {
                                if (!NotificationLite.isError(this.a)) {
                                    T t3 = (T) this.a;
                                    NotificationLite.getValue(t3);
                                    return t3;
                                }
                                throw ExceptionHelper.wrapOrThrow(NotificationLite.getError(this.a));
                            }
                            throw new NoSuchElementException();
                        } finally {
                            this.a = null;
                        }
                    }
                };
            }

            {
                this.a = this;
                this.b = t2;
            }
        };
    }

    @SchedulerSupport("none")
    public final void blockingSubscribe(Observer<? super T> observer) {
        C1632480sTT.LIZIZ(observer, this);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<List<T>> buffer(int i) {
        return buffer(i, i);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> concatMap(Function<? super T, ? extends ObservableSource<? extends R>> function) {
        return concatMap(function, 2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable concatMapCompletable(Function<? super T, ? extends CompletableSource> function) {
        return concatMapCompletable(function, 2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable concatMapCompletableDelayError(Function<? super T, ? extends CompletableSource> function) {
        return concatMapCompletableDelayError(function, true, 2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> concatMapMaybe(Function<? super T, ? extends MaybeSource<? extends R>> function) {
        return concatMapMaybe(function, 2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> concatMapMaybeDelayError(Function<? super T, ? extends MaybeSource<? extends R>> function) {
        return concatMapMaybeDelayError(function, true, 2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> concatMapSingle(Function<? super T, ? extends SingleSource<? extends R>> function) {
        return concatMapSingle(function, 2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> concatMapSingleDelayError(Function<? super T, ? extends SingleSource<? extends R>> function) {
        return concatMapSingleDelayError(function, true, 2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> doOnDispose(Action action) {
        return doOnLifecycle(Functions.LIZLLL, action);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> doOnSubscribe(Consumer<? super Disposable> consumer) {
        return doOnLifecycle(consumer, Functions.LIZJ);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> first(T t2) {
        return elementAt(0L, t2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> flatMap(Function<? super T, ? extends ObservableSource<? extends R>> function) {
        return flatMap((Function) function, false);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable flatMapCompletable(Function<? super T, ? extends CompletableSource> function) {
        return flatMapCompletable(function, false);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> flatMapMaybe(Function<? super T, ? extends MaybeSource<? extends R>> function) {
        return flatMapMaybe(function, false);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> flatMapSingle(Function<? super T, ? extends SingleSource<? extends R>> function) {
        return flatMapSingle(function, false);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Disposable forEach(Consumer<? super T> consumer) {
        return subscribe(consumer);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> retry(long j) {
        return retry(j, Functions.LJII);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<C1632560sTb<T>> timeInterval(Scheduler scheduler) {
        return timeInterval(TimeUnit.MILLISECONDS, scheduler);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <V> Observable<T> timeout(Function<? super T, ? extends ObservableSource<V>> function) {
        return timeout0(null, function, null);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<C1632560sTb<T>> timestamp(Scheduler scheduler) {
        return timestamp(TimeUnit.MILLISECONDS, scheduler);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<List<T>> toSortedList(int i) {
        return toSortedList(Functions.LJIIJ, i);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> amb(Iterable<? extends ObservableSource<? extends T>> iterable) {
        ObjectHelper.requireNonNull(iterable, "sources is null");
        ObservableAmb observableAmb = new ObservableAmb(null, iterable);
        RxJavaPlugins.onAssembly(observableAmb);
        return observableAmb;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> concat(ObservableSource<? extends ObservableSource<? extends T>> observableSource) {
        return concat(observableSource, bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> concatArrayEager(ObservableSource<? extends T>... observableSourceArr) {
        return concatArrayEager(bufferSize(), bufferSize(), observableSourceArr);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> concatArrayEagerDelayError(ObservableSource<? extends T>... observableSourceArr) {
        return concatArrayEagerDelayError(bufferSize(), bufferSize(), observableSourceArr);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> concatDelayError(ObservableSource<? extends ObservableSource<? extends T>> observableSource) {
        return concatDelayError(observableSource, bufferSize(), true);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> concatEager(Iterable<? extends ObservableSource<? extends T>> iterable) {
        return concatEager(iterable, bufferSize(), bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> create(ObservableOnSubscribe<T> observableOnSubscribe) {
        ObjectHelper.requireNonNull(observableOnSubscribe, "source is null");
        ObservableCreate observableCreate = new ObservableCreate(observableOnSubscribe);
        RxJavaPlugins.onAssembly(observableCreate);
        return observableCreate;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> defer(final Callable<? extends ObservableSource<? extends T>> callable) {
        ObjectHelper.requireNonNull(callable, "supplier is null");
        Observable<T> observable = new Observable<T>(callable) { // from class: X.0sNT
            public final Callable<? extends ObservableSource<? extends T>> a;

            {
                this.a = callable;
            }

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super T> observer) throws Throwable {
                try {
                    ObservableSource<? extends T> observableSourceCall = this.a.call();
                    ObjectHelper.requireNonNull(observableSourceCall, "null ObservableSource supplied");
                    observableSourceCall.subscribe(observer);
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    EmptyDisposable.error(th, observer);
                }
            }
        };
        RxJavaPlugins.onAssembly(observable);
        return observable;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> error(final Callable<? extends Throwable> callable) {
        ObjectHelper.requireNonNull(callable, "errorSupplier is null");
        Observable<T> observable = new Observable<T>(callable) { // from class: X.0sNS
            public final Callable<? extends Throwable> a;

            {
                this.a = callable;
            }

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super T> observer) throws Throwable {
                try {
                    Throwable thCall = this.a.call();
                    ObjectHelper.requireNonNull(thCall, "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
                    th = thCall;
                } catch (Throwable th) {
                    th = th;
                    C19882812k3.LIZ(th);
                }
                EmptyDisposable.error(th, observer);
            }
        };
        RxJavaPlugins.onAssembly(observable);
        return observable;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> fromCallable(Callable<? extends T> callable) {
        ObjectHelper.requireNonNull(callable, "supplier is null");
        CallableC1632810sU0 callableC1632810sU0 = new CallableC1632810sU0(callable);
        RxJavaPlugins.onAssembly(callableC1632810sU0);
        return callableC1632810sU0;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> fromIterable(Iterable<? extends T> iterable) {
        ObjectHelper.requireNonNull(iterable, "source is null");
        C1629760sP5 c1629760sP5 = new C1629760sP5(iterable);
        RxJavaPlugins.onAssembly(c1629760sP5);
        return c1629760sP5;
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @CheckReturnValue
    public static <T> Observable<T> fromPublisher(Publisher<? extends T> publisher) {
        ObjectHelper.requireNonNull(publisher, "publisher is null");
        C1630750sQg c1630750sQg = new C1630750sQg(publisher);
        RxJavaPlugins.onAssembly(c1630750sQg);
        return c1630750sQg;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> just(T t2) {
        ObjectHelper.requireNonNull(t2, "The item is null");
        C1630590sQQ c1630590sQQ = new C1630590sQQ(t2);
        RxJavaPlugins.onAssembly(c1630590sQQ);
        return c1630590sQQ;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> mergeArray(ObservableSource<? extends T>... observableSourceArr) {
        return fromArray(observableSourceArr).flatMap(Functions.identity(), observableSourceArr.length);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> mergeArrayDelayError(ObservableSource<? extends T>... observableSourceArr) {
        return fromArray(observableSourceArr).flatMap(Functions.identity(), true, observableSourceArr.length);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> switchOnNext(ObservableSource<? extends ObservableSource<? extends T>> observableSource) {
        return switchOnNext(observableSource, bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> switchOnNextDelayError(ObservableSource<? extends ObservableSource<? extends T>> observableSource) {
        return switchOnNextDelayError(observableSource, bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<Boolean> all(Predicate<? super T> predicate) {
        ObjectHelper.requireNonNull(predicate, "predicate is null");
        return new C1628850sNc(this, predicate);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<Boolean> any(Predicate<? super T> predicate) {
        ObjectHelper.requireNonNull(predicate, "predicate is null");
        return new C1628860sNd(this, predicate);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> R as(InterfaceC289510BGg<T, ? extends R> interfaceC289510BGg) {
        ObjectHelper.requireNonNull(interfaceC289510BGg, "converter is null");
        return interfaceC289510BGg.apply(this);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final T blockingFirst(T t2) {
        C1632680sTn c1632680sTn = new C1632680sTn();
        subscribe(c1632680sTn);
        T tLIZ = c1632680sTn.LIZ();
        if (tLIZ != null) {
            return tLIZ;
        }
        return t2;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Iterable<T> blockingIterable(int i) {
        ObjectHelper.LIZIZ(i, "bufferSize");
        return new BlockingObservableIterable(this, i);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final T blockingLast(T t2) {
        C1632660sTl c1632660sTl = new C1632660sTl();
        subscribe(c1632660sTl);
        T tLIZ = c1632660sTl.LIZ();
        if (tLIZ != null) {
            return tLIZ;
        }
        return t2;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final T blockingSingle(T t2) {
        return single(t2).blockingGet();
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> cacheWithInitialCapacity(int i) {
        ObjectHelper.LIZIZ(i, "initialCapacity");
        ObservableCache observableCache = new ObservableCache(i, this);
        RxJavaPlugins.onAssembly(observableCache);
        return observableCache;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U> Observable<U> cast(Class<U> cls) {
        ObjectHelper.requireNonNull(cls, "clazz is null");
        return (Observable<U>) map(new C1631130sRI(cls));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> compose(ObservableTransformer<? super T, ? extends R> observableTransformer) {
        ObjectHelper.requireNonNull(observableTransformer, "composer is null");
        return wrap(observableTransformer.apply(this));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> concatMapDelayError(Function<? super T, ? extends ObservableSource<? extends R>> function) {
        return concatMapDelayError(function, bufferSize(), true);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> concatMapEager(Function<? super T, ? extends ObservableSource<? extends R>> function) {
        return concatMapEager(function, UserPublishActiveness.INVALID_VALUE, bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U> Observable<U> concatMapIterable(Function<? super T, ? extends Iterable<? extends U>> function) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        C1629080sNz c1629080sNz = new C1629080sNz(this, function);
        RxJavaPlugins.onAssembly(c1629080sNz);
        return c1629080sNz;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> concatWith(ObservableSource<? extends T> observableSource) {
        ObjectHelper.requireNonNull(observableSource, "other is null");
        return concat(this, observableSource);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<Boolean> contains(final Object obj) {
        ObjectHelper.requireNonNull(obj, "element is null");
        return any(new Predicate<T>(obj) { // from class: X.0sPA
            public final T a;

            {
                this.a = obj;
            }

            @Override // io.reactivex.functions.Predicate
            public final boolean test(T t2) {
                return ObjectHelper.LIZ(t2, this.a);
            }
        });
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> defaultIfEmpty(T t2) {
        ObjectHelper.requireNonNull(t2, "defaultItem is null");
        return switchIfEmpty(just(t2));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> dematerialize(Function<? super T, C1631820sSP<R>> function) {
        ObjectHelper.requireNonNull(function, "selector is null");
        C1631680sSB c1631680sSB = new C1631680sSB(this, function);
        RxJavaPlugins.onAssembly(c1631680sSB);
        return c1631680sSB;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <K> Observable<T> distinct(Function<? super T, K> function) {
        return distinct(function, Functions.createHashSet());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> doAfterNext(final Consumer<? super T> consumer) {
        ObjectHelper.requireNonNull(consumer, "onAfterNext is null");
        AbstractObservableWithUpstream<T, T> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, T>(this, consumer) { // from class: X.0sNN
            public final Consumer<? super T> a;

            @Override // io.reactivex.Observable
            public final void subscribeActual(final Observer<? super T> observer) {
                ObservableSource<T> observableSource = this.source;
                final Consumer<? super T> consumer2 = this.a;
                observableSource.subscribe(new AbstractC1633460sV3<T, T>(observer, consumer2) { // from class: X.0sV7
                    public final Consumer<? super T> f;

                    @Override // X.InterfaceC1630070sPa
                    public final T poll() {
                        T tPoll = this.c.poll();
                        if (tPoll != null) {
                            this.f.accept(tPoll);
                        }
                        return tPoll;
                    }

                    @Override // X.InterfaceC1632100sSr
                    public final int requestFusion(int i) {
                        return LIZIZ(i);
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(T t2) {
                        this.a.onNext(t2);
                        if (this.e == 0) {
                            try {
                                this.f.accept(t2);
                            } catch (Throwable th) {
                                LIZ(th);
                            }
                        }
                    }

                    {
                        this.f = consumer2;
                    }
                });
            }

            {
                this.a = consumer;
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> doAfterTerminate(Action action) {
        ObjectHelper.requireNonNull(action, "onFinally is null");
        C925940a5t c925940a5t = Functions.LIZLLL;
        return doOnEach(c925940a5t, c925940a5t, Functions.LIZJ, action);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> doFinally(Action action) {
        ObjectHelper.requireNonNull(action, "onFinally is null");
        ObservableDoFinally observableDoFinally = new ObservableDoFinally(this, action);
        RxJavaPlugins.onAssembly(observableDoFinally);
        return observableDoFinally;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> doOnComplete(Action action) {
        C925940a5t c925940a5t = Functions.LIZLLL;
        return doOnEach(c925940a5t, c925940a5t, action, Functions.LIZJ);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> doOnError(Consumer<? super Throwable> consumer) {
        C925940a5t c925940a5t = Functions.LIZLLL;
        C934070aJ0 c934070aJ0 = Functions.LIZJ;
        return doOnEach(c925940a5t, consumer, c934070aJ0, c934070aJ0);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> doOnNext(Consumer<? super T> consumer) {
        C925940a5t c925940a5t = Functions.LIZLLL;
        C934070aJ0 c934070aJ0 = Functions.LIZJ;
        return doOnEach(consumer, c925940a5t, c934070aJ0, c934070aJ0);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> filter(final Predicate<? super T> predicate) {
        ObjectHelper.requireNonNull(predicate, "predicate is null");
        AbstractObservableWithUpstream<T, T> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, T>(this, predicate) { // from class: X.0sNM
            public final Predicate<? super T> a;

            @Override // io.reactivex.Observable
            public final void subscribeActual(final Observer<? super T> observer) {
                ObservableSource<T> observableSource = this.source;
                final Predicate<? super T> predicate2 = this.a;
                observableSource.subscribe(new AbstractC1633460sV3<T, T>(observer, predicate2) { // from class: X.0sV6
                    public final Predicate<? super T> f;

                    @Override // X.InterfaceC1630070sPa
                    public final T poll() {
                        T tPoll;
                        do {
                            tPoll = this.c.poll();
                            if (tPoll == null) {
                                break;
                            }
                        } while (!this.f.test(tPoll));
                        return tPoll;
                    }

                    @Override // X.InterfaceC1632100sSr
                    public final int requestFusion(int i) {
                        return LIZIZ(i);
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(T t2) {
                        if (this.e == 0) {
                            try {
                                if (this.f.test(t2)) {
                                    this.a.onNext(t2);
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                LIZ(th);
                                return;
                            }
                        }
                        this.a.onNext(null);
                    }

                    {
                        this.f = predicate2;
                    }
                });
            }

            {
                this.a = predicate;
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U> Observable<U> flatMapIterable(Function<? super T, ? extends Iterable<? extends U>> function) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        C1629080sNz c1629080sNz = new C1629080sNz(this, function);
        RxJavaPlugins.onAssembly(c1629080sNz);
        return c1629080sNz;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Disposable forEachWhile(Predicate<? super T> predicate) {
        return forEachWhile(predicate, Functions.LJFF, Functions.LIZJ);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> last(T t2) {
        ObjectHelper.requireNonNull(t2, "defaultItem is null");
        return new C1629660sOv(this, t2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> lift(InterfaceC1631320sRb<? extends R, ? super T> interfaceC1631320sRb) {
        ObjectHelper.requireNonNull(interfaceC1631320sRb, "onLift is null");
        AbstractObservableWithUpstream<T, R> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, R>(this) { // from class: X.0sSI
            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super R> observer) throws Throwable {
                try {
                    throw null;
                } catch (NullPointerException e) {
                    throw e;
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    RxJavaPlugins.LIZJ(th);
                    NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
                    nullPointerException.initCause(th);
                    throw nullPointerException;
                }
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> map(Function<? super T, ? extends R> function) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        C1632420sTN c1632420sTN = new C1632420sTN(this, function);
        RxJavaPlugins.onAssembly(c1632420sTN);
        return c1632420sTN;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> mergeWith(ObservableSource<? extends T> observableSource) {
        ObjectHelper.requireNonNull(observableSource, "other is null");
        return merge(this, observableSource);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> onErrorResumeNext(ObservableSource<? extends T> observableSource) {
        ObjectHelper.requireNonNull(observableSource, "next is null");
        return onErrorResumeNext(new CallableC1630120sPf(observableSource));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> onErrorReturn(final Function<? super Throwable, ? extends T> function) {
        ObjectHelper.requireNonNull(function, "valueSupplier is null");
        AbstractObservableWithUpstream<T, T> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, T>(this, function) { // from class: X.0sNY
            public final Function<? super Throwable, ? extends T> a;

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super T> observer) {
                this.source.subscribe(new C1628820sNZ(observer, this.a));
            }

            {
                this.a = function;
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> onErrorReturnItem(T t2) {
        ObjectHelper.requireNonNull(t2, "item is null");
        return onErrorReturn(new CallableC1630120sPf(t2));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> publish(Function<? super Observable<T>, ? extends ObservableSource<R>> function) {
        ObjectHelper.requireNonNull(function, "selector is null");
        ObservablePublishSelector observablePublishSelector = new ObservablePublishSelector(this, function);
        RxJavaPlugins.onAssembly(observablePublishSelector);
        return observablePublishSelector;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Maybe<T> reduce(final BiFunction<T, T, T> biFunction) {
        ObjectHelper.requireNonNull(biFunction, "reducer is null");
        return new Maybe<T>(this, biFunction) { // from class: X.0sR7
            public final ObservableSource<T> a;
            public final BiFunction<T, T, T> b;

            @Override // io.reactivex.Maybe
            public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
                this.a.subscribe(new C1630990sR4(interfaceC1629370sOS, this.b));
            }

            {
                this.a = this;
                this.b = biFunction;
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> repeatUntil(InterfaceC1632220sT3 interfaceC1632220sT3) {
        ObjectHelper.requireNonNull(interfaceC1632220sT3, "stop is null");
        ObservableRepeatUntil observableRepeatUntil = new ObservableRepeatUntil(this, interfaceC1632220sT3);
        RxJavaPlugins.onAssembly(observableRepeatUntil);
        return observableRepeatUntil;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> repeatWhen(Function<? super Observable<Object>, ? extends ObservableSource<?>> function) {
        ObjectHelper.requireNonNull(function, "handler is null");
        ObservableRepeatWhen observableRepeatWhen = new ObservableRepeatWhen(this, function);
        RxJavaPlugins.onAssembly(observableRepeatWhen);
        return observableRepeatWhen;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> retry(BiPredicate<? super Integer, ? super Throwable> biPredicate) {
        ObjectHelper.requireNonNull(biPredicate, "predicate is null");
        ObservableRetryBiPredicate observableRetryBiPredicate = new ObservableRetryBiPredicate(this, biPredicate);
        RxJavaPlugins.onAssembly(observableRetryBiPredicate);
        return observableRetryBiPredicate;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> retryWhen(Function<? super Observable<Throwable>, ? extends ObservableSource<?>> function) {
        ObjectHelper.requireNonNull(function, "handler is null");
        ObservableRetryWhen observableRetryWhen = new ObservableRetryWhen(this, function);
        RxJavaPlugins.onAssembly(observableRetryWhen);
        return observableRetryWhen;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> single(T t2) {
        ObjectHelper.requireNonNull(t2, "defaultItem is null");
        return new C1629640sOt(this, t2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U> Observable<T> skipUntil(final ObservableSource<U> observableSource) {
        ObjectHelper.requireNonNull(observableSource, "other is null");
        AbstractObservableWithUpstream<T, T> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, T>(this, observableSource) { // from class: X.0sUG
            public final ObservableSource<U> a;

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super T> observer) {
                final C1633020sUL c1633020sUL = new C1633020sUL(observer);
                final ArrayCompositeDisposable arrayCompositeDisposable = new ArrayCompositeDisposable(2);
                c1633020sUL.onSubscribe(arrayCompositeDisposable);
                final C1632980sUH c1632980sUH = new C1632980sUH(c1633020sUL, arrayCompositeDisposable);
                this.a.subscribe(new Observer<U>(arrayCompositeDisposable, c1632980sUH, c1633020sUL) { // from class: X.0sUK
                    public final ArrayCompositeDisposable a;
                    public final C1632980sUH<T> b;
                    public final C1633020sUL<T> c;
                    public Disposable d;

                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                        this.b.d = true;
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable th) {
                        this.a.dispose();
                        this.c.onError(th);
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(U u) {
                        this.d.dispose();
                        this.b.d = true;
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable disposable) {
                        if (DisposableHelper.validate(this.d, disposable)) {
                            this.d = disposable;
                            this.a.setResource(1, disposable);
                        }
                    }

                    {
                        this.a = arrayCompositeDisposable;
                        this.b = c1632980sUH;
                        this.c = c1633020sUL;
                    }
                });
                this.source.subscribe(c1632980sUH);
            }

            {
                this.a = observableSource;
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> skipWhile(final Predicate<? super T> predicate) {
        ObjectHelper.requireNonNull(predicate, "predicate is null");
        AbstractObservableWithUpstream<T, T> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, T>(this, predicate) { // from class: X.0sNI
            public final Predicate<? super T> a;

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super T> observer) {
                this.source.subscribe(new C1628640sNH(observer, this.a));
            }

            {
                this.a = predicate;
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> subscribeOn(Scheduler scheduler) {
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObservableSubscribeOn observableSubscribeOn = new ObservableSubscribeOn(this, scheduler);
        RxJavaPlugins.onAssembly(observableSubscribeOn);
        return observableSubscribeOn;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> switchIfEmpty(final ObservableSource<? extends T> observableSource) {
        ObjectHelper.requireNonNull(observableSource, "other is null");
        AbstractObservableWithUpstream<T, T> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, T>(this, observableSource) { // from class: X.0sQG
            public final ObservableSource<? extends T> a;

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super T> observer) {
                C1630480sQF c1630480sQF = new C1630480sQF(observer, this.a);
                observer.onSubscribe(c1630480sQF.c);
                this.source.subscribe(c1630480sQF);
            }

            {
                this.a = observableSource;
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> switchMap(Function<? super T, ? extends ObservableSource<? extends R>> function) {
        return switchMap(function, bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable switchMapCompletable(Function<? super T, ? extends CompletableSource> function) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        return new ObservableSwitchMapCompletable(this, function, false);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable switchMapCompletableDelayError(Function<? super T, ? extends CompletableSource> function) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        return new ObservableSwitchMapCompletable(this, function, true);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> switchMapDelayError(Function<? super T, ? extends ObservableSource<? extends R>> function) {
        return switchMapDelayError(function, bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> switchMapMaybe(Function<? super T, ? extends MaybeSource<? extends R>> function) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObservableSwitchMapMaybe observableSwitchMapMaybe = new ObservableSwitchMapMaybe(this, function, false);
        RxJavaPlugins.onAssembly(observableSwitchMapMaybe);
        return observableSwitchMapMaybe;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> switchMapMaybeDelayError(Function<? super T, ? extends MaybeSource<? extends R>> function) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObservableSwitchMapMaybe observableSwitchMapMaybe = new ObservableSwitchMapMaybe(this, function, true);
        RxJavaPlugins.onAssembly(observableSwitchMapMaybe);
        return observableSwitchMapMaybe;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> switchMapSingle(Function<? super T, ? extends SingleSource<? extends R>> function) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObservableSwitchMapSingle observableSwitchMapSingle = new ObservableSwitchMapSingle(this, function, false);
        RxJavaPlugins.onAssembly(observableSwitchMapSingle);
        return observableSwitchMapSingle;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> switchMapSingleDelayError(Function<? super T, ? extends SingleSource<? extends R>> function) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObservableSwitchMapSingle observableSwitchMapSingle = new ObservableSwitchMapSingle(this, function, true);
        RxJavaPlugins.onAssembly(observableSwitchMapSingle);
        return observableSwitchMapSingle;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U> Observable<T> takeUntil(ObservableSource<U> observableSource) {
        ObjectHelper.requireNonNull(observableSource, "other is null");
        ObservableTakeUntil observableTakeUntil = new ObservableTakeUntil(this, observableSource);
        RxJavaPlugins.onAssembly(observableTakeUntil);
        return observableTakeUntil;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> takeWhile(final Predicate<? super T> predicate) {
        ObjectHelper.requireNonNull(predicate, "predicate is null");
        AbstractObservableWithUpstream<T, T> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, T>(this, predicate) { // from class: X.0sNG
            public final Predicate<? super T> a;

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super T> observer) {
                this.source.subscribe(new C1628620sNF(observer, this.a));
            }

            {
                this.a = predicate;
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<C1632560sTb<T>> timeInterval(TimeUnit timeUnit) {
        return timeInterval(timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<C1632560sTb<T>> timestamp(TimeUnit timeUnit) {
        return timestamp(timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U extends Collection<? super T>> Single<U> toList(Callable<U> callable) {
        ObjectHelper.requireNonNull(callable, "collectionSupplier is null");
        return new C1629930sPM(this, callable);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> unsubscribeOn(Scheduler scheduler) {
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObservableUnsubscribeOn observableUnsubscribeOn = new ObservableUnsubscribeOn(this, scheduler);
        RxJavaPlugins.onAssembly(observableUnsubscribeOn);
        return observableUnsubscribeOn;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> concatArrayDelayError(ObservableSource<? extends T>... observableSourceArr) {
        if (observableSourceArr.length == 0) {
            return empty();
        }
        if (observableSourceArr.length == 1) {
            return wrap(observableSourceArr[0]);
        }
        return concatDelayError(fromArray(observableSourceArr));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> concatDelayError(Iterable<? extends ObservableSource<? extends T>> iterable) {
        ObjectHelper.requireNonNull(iterable, "sources is null");
        return concatDelayError(fromIterable(iterable));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> concatEager(ObservableSource<? extends ObservableSource<? extends T>> observableSource) {
        return concatEager(observableSource, bufferSize(), bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> error(Throwable th) {
        ObjectHelper.requireNonNull(th, "e is null");
        return error(new CallableC1630120sPf(th));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> fromFuture(Future<? extends T> future) {
        ObjectHelper.requireNonNull(future, "future is null");
        C1632820sU1 c1632820sU1 = new C1632820sU1(future, 0L, null);
        RxJavaPlugins.onAssembly(c1632820sU1);
        return c1632820sU1;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> merge(ObservableSource<? extends ObservableSource<? extends T>> observableSource) {
        ObjectHelper.requireNonNull(observableSource, "sources is null");
        ObservableFlatMap observableFlatMap = new ObservableFlatMap(observableSource, Functions.identity(), false, UserPublishActiveness.INVALID_VALUE, bufferSize());
        RxJavaPlugins.onAssembly(observableFlatMap);
        return observableFlatMap;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> mergeDelayError(ObservableSource<? extends ObservableSource<? extends T>> observableSource) {
        ObjectHelper.requireNonNull(observableSource, "sources is null");
        ObservableFlatMap observableFlatMap = new ObservableFlatMap(observableSource, Functions.identity(), true, UserPublishActiveness.INVALID_VALUE, bufferSize());
        RxJavaPlugins.onAssembly(observableFlatMap);
        return observableFlatMap;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> unsafeCreate(ObservableSource<T> observableSource) {
        ObjectHelper.requireNonNull(observableSource, "source is null");
        ObjectHelper.requireNonNull(observableSource, "onSubscribe is null");
        if (!(observableSource instanceof Observable)) {
            C1618970s7g c1618970s7g = new C1618970s7g(observableSource);
            RxJavaPlugins.onAssembly(c1618970s7g);
            return c1618970s7g;
        }
        throw new IllegalArgumentException("unsafeCreate(Observable) should be upgraded");
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> wrap(ObservableSource<T> observableSource) {
        ObjectHelper.requireNonNull(observableSource, "source is null");
        if (observableSource instanceof Observable) {
            Observable<T> observable = (Observable) observableSource;
            RxJavaPlugins.onAssembly(observable);
            return observable;
        }
        C1618970s7g c1618970s7g = new C1618970s7g(observableSource);
        RxJavaPlugins.onAssembly(c1618970s7g);
        return c1618970s7g;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> ambWith(ObservableSource<? extends T> observableSource) {
        ObjectHelper.requireNonNull(observableSource, "other is null");
        return ambArray(this, observableSource);
    }

    @SchedulerSupport("none")
    public final void blockingSubscribe(Consumer<? super T> consumer) {
        C1632480sTT.LIZ(this, consumer, Functions.LJFF, Functions.LIZJ);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> concatWith(SingleSource<? extends T> singleSource) {
        ObjectHelper.requireNonNull(singleSource, "other is null");
        ObservableConcatWithSingle observableConcatWithSingle = new ObservableConcatWithSingle(this, singleSource);
        RxJavaPlugins.onAssembly(observableConcatWithSingle);
        return observableConcatWithSingle;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U> Observable<T> debounce(final Function<? super T, ? extends ObservableSource<U>> function) {
        ObjectHelper.requireNonNull(function, "debounceSelector is null");
        AbstractObservableWithUpstream<T, T> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, T>(this, function) { // from class: X.0sSc
            public final Function<? super T, ? extends ObservableSource<U>> a;

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super T> observer) {
                this.source.subscribe(new C1632460sTR(new C1633020sUL(observer), this.a));
            }

            {
                this.a = function;
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U> Observable<T> delaySubscription(ObservableSource<U> observableSource) {
        ObjectHelper.requireNonNull(observableSource, "other is null");
        C1632240sT5 c1632240sT5 = new C1632240sT5(this, observableSource);
        RxJavaPlugins.onAssembly(c1632240sT5);
        return c1632240sT5;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> distinctUntilChanged(BiPredicate<? super T, ? super T> biPredicate) {
        ObjectHelper.requireNonNull(biPredicate, "comparer is null");
        C1632800sTz c1632800sTz = new C1632800sTz(this, Functions.identity(), biPredicate);
        RxJavaPlugins.onAssembly(c1632800sTz);
        return c1632800sTz;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> doOnEach(final Consumer<? super C1631820sSP<T>> consumer) {
        ObjectHelper.requireNonNull(consumer, "consumer is null");
        return doOnEach(new Consumer<T>(consumer) { // from class: X.0sSO
            public final Consumer<? super C1631820sSP<T>> a;

            {
                this.a = consumer;
            }

            @Override // io.reactivex.functions.Consumer
            public final void accept(T t2) {
                Consumer<? super C1631820sSP<T>> consumer2 = this.a;
                ObjectHelper.requireNonNull(t2, "value is null");
                consumer2.accept(new C1631820sSP(t2));
            }
        }, new Consumer<Throwable>(consumer) { // from class: X.0sSa
            public final Consumer<? super C1631820sSP<T>> a;

            {
                this.a = consumer;
            }

            @Override // io.reactivex.functions.Consumer
            public final void accept(Throwable th) {
                this.a.accept(C1631820sSP.LIZ(th));
            }
        }, new Action(consumer) { // from class: X.0sSd
            public final Consumer<? super C1631820sSP<T>> a;

            @Override // io.reactivex.functions.Action
            public final void run() {
                this.a.accept(C1631820sSP.LIZIZ);
            }

            {
                this.a = consumer;
            }
        }, Functions.LIZJ);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> doOnTerminate(final Action action) {
        ObjectHelper.requireNonNull(action, "onTerminate is null");
        return doOnEach(Functions.LIZLLL, new Consumer<T>(action) { // from class: X.0sPR
            public final Action a;

            {
                this.a = action;
            }

            @Override // io.reactivex.functions.Consumer
            public final void accept(T t2) {
                this.a.run();
            }
        }, action, Functions.LIZJ);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> mergeWith(SingleSource<? extends T> singleSource) {
        ObjectHelper.requireNonNull(singleSource, "other is null");
        ObservableMergeWithSingle observableMergeWithSingle = new ObservableMergeWithSingle(this, singleSource);
        RxJavaPlugins.onAssembly(observableMergeWithSingle);
        return observableMergeWithSingle;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U> Observable<U> ofType(final Class<U> cls) {
        ObjectHelper.requireNonNull(cls, "clazz is null");
        return filter(new Predicate<T>(cls) { // from class: X.0sPB
            public final Class<U> a;

            {
                this.a = cls;
            }

            @Override // io.reactivex.functions.Predicate
            public final boolean test(T t2) {
                return this.a.isInstance(t2);
            }
        }).cast(cls);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> onErrorResumeNext(Function<? super Throwable, ? extends ObservableSource<? extends T>> function) {
        ObjectHelper.requireNonNull(function, "resumeFunction is null");
        C1630460sQD c1630460sQD = new C1630460sQD(this, function, false);
        RxJavaPlugins.onAssembly(c1630460sQD);
        return c1630460sQD;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> onExceptionResumeNext(ObservableSource<? extends T> observableSource) {
        ObjectHelper.requireNonNull(observableSource, "next is null");
        C1630460sQD c1630460sQD = new C1630460sQD(this, new CallableC1630120sPf(observableSource), true);
        RxJavaPlugins.onAssembly(c1630460sQD);
        return c1630460sQD;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> retryUntil(final InterfaceC1632220sT3 interfaceC1632220sT3) {
        ObjectHelper.requireNonNull(interfaceC1632220sT3, "stop is null");
        return retry(Long.MAX_VALUE, new Predicate<T>(interfaceC1632220sT3) { // from class: X.0sSn
            public final InterfaceC1632220sT3 a;

            {
                this.a = interfaceC1632220sT3;
            }

            @Override // io.reactivex.functions.Predicate
            public final boolean test(T t2) {
                return !this.a.getAsBoolean();
            }
        });
    }

    @SchedulerSupport("none")
    public final void safeSubscribe(Observer<? super T> observer) {
        ObjectHelper.requireNonNull(observer, "s is null");
        if (observer instanceof C1629090sO0) {
            subscribe(observer);
        } else {
            subscribe(new C1629090sO0(observer));
        }
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> scan(final BiFunction<T, T, T> biFunction) {
        ObjectHelper.requireNonNull(biFunction, "accumulator is null");
        AbstractObservableWithUpstream<T, T> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, T>(this, biFunction) { // from class: X.0sSL
            public final BiFunction<T, T, T> a;

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super T> observer) {
                this.source.subscribe(new C1631790sSM(observer, this.a));
            }

            {
                this.a = biFunction;
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> sorted(Comparator<? super T> comparator) {
        ObjectHelper.requireNonNull(comparator, "sortFunction is null");
        return toList().toObservable().map(new C1629830sPC(comparator)).flatMapIterable(Functions.identity());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> startWith(T t2) {
        ObjectHelper.requireNonNull(t2, "item is null");
        return concatArray(just(t2), this);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> startWithArray(T... tArr) {
        Observable observableFromArray = fromArray(tArr);
        if (observableFromArray == empty()) {
            RxJavaPlugins.onAssembly(this);
            return this;
        }
        return concatArray(observableFromArray, this);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> takeUntil(final Predicate<? super T> predicate) {
        ObjectHelper.requireNonNull(predicate, "predicate is null");
        AbstractObservableWithUpstream<T, T> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, T>(this, predicate) { // from class: X.0sNE
            public final Predicate<? super T> a;

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super T> observer) {
                this.source.subscribe(new C1628600sND(observer, this.a));
            }

            {
                this.a = predicate;
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final TestObserver<T> test(boolean z) {
        TestObserver<T> testObserver = new TestObserver<>();
        if (z) {
            testObserver.dispose();
        }
        subscribe(testObserver);
        return testObserver;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> R to(Function<? super Observable<T>, R> function) throws Throwable {
        try {
            ObjectHelper.requireNonNull(function, "converter is null");
            return function.apply(this);
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            throw ExceptionHelper.wrapOrThrow(th);
        }
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<List<T>> toList(int i) {
        ObjectHelper.LIZIZ(i, "capacityHint");
        return new C1629930sPM(this, i);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<List<T>> toSortedList(Comparator<? super T> comparator) {
        ObjectHelper.requireNonNull(comparator, "comparator is null");
        return (Single<List<T>>) toList().map(new C1629830sPC(comparator));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> ambArray(ObservableSource<? extends T>... observableSourceArr) {
        ObjectHelper.requireNonNull(observableSourceArr, "sources is null");
        int length = observableSourceArr.length;
        if (length == 0) {
            return empty();
        }
        if (length == 1) {
            return wrap(observableSourceArr[0]);
        }
        ObservableAmb observableAmb = new ObservableAmb(observableSourceArr, null);
        RxJavaPlugins.onAssembly(observableAmb);
        return observableAmb;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> concatArray(ObservableSource<? extends T>... observableSourceArr) {
        if (observableSourceArr.length == 0) {
            return empty();
        }
        if (observableSourceArr.length == 1) {
            return wrap(observableSourceArr[0]);
        }
        ObservableConcatMap observableConcatMap = new ObservableConcatMap(fromArray(observableSourceArr), Functions.identity(), bufferSize(), ErrorMode.BOUNDARY);
        RxJavaPlugins.onAssembly(observableConcatMap);
        return observableConcatMap;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> fromArray(final T... tArr) {
        ObjectHelper.requireNonNull(tArr, "items is null");
        if (tArr.length == 0) {
            return empty();
        }
        if (tArr.length == 1) {
            return just(tArr[0]);
        }
        Observable<T> observable = new Observable<T>(tArr) { // from class: X.0sQ9
            public final T[] a;

            {
                this.a = tArr;
            }

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super T> observer) {
                T[] tArr2 = this.a;
                C1630410sQ8 c1630410sQ8 = new C1630410sQ8(observer, tArr2);
                observer.onSubscribe(c1630410sQ8);
                if (c1630410sQ8.d) {
                    return;
                }
                int length = tArr2.length;
                for (int i = 0; i < length && !c1630410sQ8.e; i++) {
                    T t2 = tArr2[i];
                    if (t2 == null) {
                        Observer<? super T> observer2 = c1630410sQ8.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("The ");
                        sb.append(i);
                        sb.append("th element is null");
                        observer2.onError(new NullPointerException(StringBuilderCache.release(sb)));
                        return;
                    }
                    c1630410sQ8.a.onNext(t2);
                }
                if (c1630410sQ8.e) {
                    return;
                }
                c1630410sQ8.a.onComplete();
            }
        };
        RxJavaPlugins.onAssembly(observable);
        return observable;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> generate(final Consumer<Emitter<T>> consumer) {
        ObjectHelper.requireNonNull(consumer, "generator  is null");
        return generate(Functions.LJIIIZ, new BiFunction<S, Emitter<T>, S>(consumer) { // from class: X.0sSh
            public final Consumer<Emitter<T>> LIZ;

            {
                this.LIZ = consumer;
            }

            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                this.LIZ.accept(obj2);
                return obj;
            }
        }, Functions.LIZLLL);
    }

    @SchedulerSupport("none")
    public final void blockingForEach(Consumer<? super T> consumer) throws Throwable {
        Iterator<T> it = blockingIterable().iterator();
        while (it.hasNext()) {
            try {
                consumer.accept(it.next());
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                ((Disposable) it).dispose();
                throw ExceptionHelper.wrapOrThrow(th);
            }
        }
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> concatWith(CompletableSource completableSource) {
        ObjectHelper.requireNonNull(completableSource, "other is null");
        ObservableConcatWithCompletable observableConcatWithCompletable = new ObservableConcatWithCompletable(this, completableSource);
        RxJavaPlugins.onAssembly(observableConcatWithCompletable);
        return observableConcatWithCompletable;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <K> Observable<T> distinctUntilChanged(Function<? super T, K> function) {
        ObjectHelper.requireNonNull(function, "keySelector is null");
        C1632800sTz c1632800sTz = new C1632800sTz(this, function, ObjectHelper.equalsPredicate());
        RxJavaPlugins.onAssembly(c1632800sTz);
        return c1632800sTz;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> doOnEach(final Observer<? super T> observer) {
        ObjectHelper.requireNonNull(observer, "observer is null");
        return doOnEach(new Consumer<T>(observer) { // from class: X.05Kg
            public final Observer<T> a;

            {
                this.a = observer;
            }

            @Override // io.reactivex.functions.Consumer
            public final void accept(T t2) {
                this.a.onNext(t2);
            }
        }, new Consumer<Throwable>(observer) { // from class: X.0DVw
            public final Observer<T> a;

            {
                this.a = observer;
            }

            @Override // io.reactivex.functions.Consumer
            public final void accept(Throwable th) {
                this.a.onError(th);
            }
        }, new Action(observer) { // from class: X.0sPJ
            public final Observer<T> a;

            @Override // io.reactivex.functions.Action
            public final void run() {
                this.a.onComplete();
            }

            {
                this.a = observer;
            }
        }, Functions.LIZJ);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Maybe<T> elementAt(long j) {
        if (j >= 0) {
            return new C1629350sOQ(this, j);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("index >= 0 required but it was ");
        sb.append(j);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> elementAtOrError(long j) {
        if (j >= 0) {
            return new C1628930sNk(this, j, null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("index >= 0 required but it was ");
        sb.append(j);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> mergeWith(MaybeSource<? extends T> maybeSource) {
        ObjectHelper.requireNonNull(maybeSource, "other is null");
        ObservableMergeWithMaybe observableMergeWithMaybe = new ObservableMergeWithMaybe(this, maybeSource);
        RxJavaPlugins.onAssembly(observableMergeWithMaybe);
        return observableMergeWithMaybe;
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> observeOn(Scheduler scheduler) {
        return observeOn(scheduler, false, bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> repeat(long j) {
        if (j >= 0) {
            if (j == 0) {
                return empty();
            }
            ObservableRepeat observableRepeat = new ObservableRepeat(this, j);
            RxJavaPlugins.onAssembly(observableRepeat);
            return observableRepeat;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("times >= 0 required but it was ");
        sb.append(j);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> retry(Predicate<? super Throwable> predicate) {
        return retry(Long.MAX_VALUE, predicate);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> skip(final long j) {
        if (j <= 0) {
            RxJavaPlugins.onAssembly(this);
            return this;
        }
        AbstractObservableWithUpstream<T, T> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, T>(this, j) { // from class: X.0sNP
            public final long a;

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super T> observer) {
                this.source.subscribe(new C1628710sNO(observer, this.a));
            }

            {
                this.a = j;
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> startWith(Iterable<? extends T> iterable) {
        return concatArray(fromIterable(iterable), this);
    }

    @Override // io.reactivex.ObservableSource
    @SchedulerSupport("none")
    public final void subscribe(Observer<? super T> observer) {
        ObjectHelper.requireNonNull(observer, "observer is null");
        try {
            ObjectHelper.requireNonNull(observer, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            subscribeActual(observer);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            RxJavaPlugins.LIZJ(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> take(long j) {
        if (j >= 0) {
            C1628740sNR c1628740sNR = new C1628740sNR(this, j);
            RxJavaPlugins.onAssembly(c1628740sNR);
            return c1628740sNR;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("count >= 0 required but it was ");
        sb.append(j);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @CheckReturnValue
    public final Flowable<T> toFlowable(BackpressureStrategy backpressureStrategy) {
        Flowable<T> flowable = new Flowable<T>(this) { // from class: X.0sSY
            public final Observable<T> b;

            {
                this.b = this;
            }

            @Override // io.reactivex.Flowable
            public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
                this.b.subscribe(new C1631920sSZ(interfaceC1631510sRu));
            }
        };
        int i = C1637230sb8.LIZ[backpressureStrategy.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        int i2 = Flowable.a;
                        ObjectHelper.LIZIZ(i2, "bufferSize");
                        return new FlowableOnBackpressureBuffer(flowable, i2, true);
                    }
                    return new FlowableOnBackpressureError(flowable);
                }
                return flowable;
            }
            return flowable.LJJI();
        }
        return new FlowableOnBackpressureDrop(flowable);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> concatWith(MaybeSource<? extends T> maybeSource) {
        ObjectHelper.requireNonNull(maybeSource, "other is null");
        ObservableConcatWithMaybe observableConcatWithMaybe = new ObservableConcatWithMaybe(this, maybeSource);
        RxJavaPlugins.onAssembly(observableConcatWithMaybe);
        return observableConcatWithMaybe;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U> Observable<T> delay(final Function<? super T, ? extends ObservableSource<U>> function) {
        ObjectHelper.requireNonNull(function, "itemDelay is null");
        return (Observable<T>) flatMap(new Function<T, ObservableSource<T>>(function) { // from class: X.0sPg
            public final Function<? super T, ? extends ObservableSource<U>> a;

            {
                this.a = function;
            }

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                ObservableSource<U> observableSourceApply = this.a.apply(obj);
                ObjectHelper.requireNonNull(observableSourceApply, "The itemDelay returned a null ObservableSource");
                return new C1628740sNR(observableSourceApply, 1L).map(new CallableC1630120sPf(obj)).defaultIfEmpty(obj);
            }
        });
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <K> Observable<AbstractC359310Dw6<K, T>> groupBy(Function<? super T, ? extends K> function) {
        return (Observable<AbstractC359310Dw6<K, T>>) groupBy(function, Functions.identity(), false, bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> mergeWith(CompletableSource completableSource) {
        ObjectHelper.requireNonNull(completableSource, "other is null");
        ObservableMergeWithCompletable observableMergeWithCompletable = new ObservableMergeWithCompletable(this, completableSource);
        RxJavaPlugins.onAssembly(observableMergeWithCompletable);
        return observableMergeWithCompletable;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> startWith(ObservableSource<? extends T> observableSource) {
        ObjectHelper.requireNonNull(observableSource, "other is null");
        return concatArray(observableSource, this);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Disposable subscribe(Consumer<? super T> consumer) {
        return subscribe(consumer, Functions.LJFF, Functions.LIZJ, Functions.LIZLLL);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <K> Single<Map<K, T>> toMap(final Function<? super T, ? extends K> function) {
        ObjectHelper.requireNonNull(function, "keySelector is null");
        return (Single<Map<K, T>>) collect(HashMapSupplier.asCallable(), new BiConsumer<Map<K, T>, T>(function) { // from class: X.0sSe
            public final Function<? super T, ? extends K> a;

            {
                this.a = function;
            }

            @Override // io.reactivex.functions.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((Map) obj).put(this.a.apply(obj2), obj2);
            }
        });
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <K> Single<Map<K, Collection<T>>> toMultimap(Function<? super T, ? extends K> function) {
        return (Single<Map<K, Collection<T>>>) toMultimap(function, Functions.identity(), HashMapSupplier.asCallable(), ArrayListSupplier.asFunction());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> replay(Function<? super Observable<T>, ? extends ObservableSource<R>> function) {
        ObjectHelper.requireNonNull(function, "selector is null");
        return ObservableReplay.LIZLLL(function, new CallableC1632010sSi(this));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<Observable<T>> window(long j) {
        return window(j, j, bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> concat(Iterable<? extends ObservableSource<? extends T>> iterable) {
        ObjectHelper.requireNonNull(iterable, "sources is null");
        return fromIterable(iterable).concatMapDelayError(Functions.identity(), bufferSize(), false);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U> Observable<T> sample(ObservableSource<U> observableSource) {
        ObjectHelper.requireNonNull(observableSource, "sampler is null");
        ObservableSampleWithObservable observableSampleWithObservable = new ObservableSampleWithObservable(this, observableSource, false);
        RxJavaPlugins.onAssembly(observableSampleWithObservable);
        return observableSampleWithObservable;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> skipLast(int i) {
        if (i >= 0) {
            if (i == 0) {
                RxJavaPlugins.onAssembly(this);
                return this;
            }
            ObservableSkipLast observableSkipLast = new ObservableSkipLast(this, i);
            RxJavaPlugins.onAssembly(observableSkipLast);
            return observableSkipLast;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("count >= 0 required but it was ");
        sb.append(i);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> merge(Iterable<? extends ObservableSource<? extends T>> iterable) {
        return fromIterable(iterable).flatMap(Functions.identity());
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final ConnectableObservable<T> replay(Scheduler scheduler) {
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ConnectableObservable<T> connectableObservableReplay = replay();
        return new C1630180sPl(connectableObservableReplay, connectableObservableReplay.observeOn(scheduler));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> mergeDelayError(Iterable<? extends ObservableSource<? extends T>> iterable) {
        return fromIterable(iterable).flatMap(Functions.identity(), true);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, S> Observable<T> generate(Callable<S> callable, BiFunction<S, Emitter<T>, S> biFunction) {
        return generate(callable, biFunction, Functions.LIZLLL);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Disposable forEachWhile(Predicate<? super T> predicate, Consumer<? super Throwable> consumer) {
        return forEachWhile(predicate, consumer, Functions.LIZJ);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, R> Observable<R> combineLatest(Iterable<? extends ObservableSource<? extends T>> iterable, Function<? super Object[], ? extends R> function) {
        return combineLatest(iterable, function, bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, R> Observable<R> combineLatestDelayError(Iterable<? extends ObservableSource<? extends T>> iterable, Function<? super Object[], ? extends R> function) {
        return combineLatestDelayError(iterable, function, bufferSize());
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public static <T> Observable<T> fromFuture(Future<? extends T> future, Scheduler scheduler) {
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return fromFuture(future).subscribeOn(scheduler);
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public static Observable<Long> interval(long j, TimeUnit timeUnit) {
        return interval(j, j, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> merge(Iterable<? extends ObservableSource<? extends T>> iterable, int i) {
        return fromIterable(iterable).flatMap(Functions.identity(), i);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> mergeDelayError(Iterable<? extends ObservableSource<? extends T>> iterable, int i) {
        return fromIterable(iterable).flatMap(Functions.identity(), true, i);
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public static Observable<Long> timer(long j, TimeUnit timeUnit) {
        return timer(j, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("none")
    public final void blockingSubscribe(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2) {
        C1632480sTT.LIZ(this, consumer, consumer2, Functions.LIZJ);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U extends Collection<? super T>> Observable<U> buffer(int i, Callable<U> callable) {
        return buffer(i, i, callable);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U> Single<U> collect(Callable<? extends U> callable, BiConsumer<? super U, ? super T> biConsumer) {
        ObjectHelper.requireNonNull(callable, "initialValueSupplier is null");
        ObjectHelper.requireNonNull(biConsumer, "collector is null");
        return new C1630370sQ4(this, callable, biConsumer);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U> Single<U> collectInto(U u, BiConsumer<? super U, ? super T> biConsumer) {
        ObjectHelper.requireNonNull(u, "initialValue is null");
        return collect(new CallableC1630120sPf(u), biConsumer);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable concatMapCompletableDelayError(Function<? super T, ? extends CompletableSource> function, boolean z) {
        return concatMapCompletableDelayError(function, z, 2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> concatMapEagerDelayError(Function<? super T, ? extends ObservableSource<? extends R>> function, boolean z) {
        return concatMapEagerDelayError(function, UserPublishActiveness.INVALID_VALUE, bufferSize(), z);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> concatMapMaybeDelayError(Function<? super T, ? extends MaybeSource<? extends R>> function, boolean z) {
        return concatMapMaybeDelayError(function, z, 2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> concatMapSingleDelayError(Function<? super T, ? extends SingleSource<? extends R>> function, boolean z) {
        return concatMapSingleDelayError(function, z, 2);
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<T> debounce(long j, TimeUnit timeUnit) {
        return debounce(j, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<T> delaySubscription(long j, TimeUnit timeUnit) {
        return delaySubscription(j, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable flatMapCompletable(Function<? super T, ? extends CompletableSource> function, boolean z) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        return new ObservableFlatMapCompletableCompletable(this, function, z);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> flatMapMaybe(Function<? super T, ? extends MaybeSource<? extends R>> function, boolean z) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObservableFlatMapMaybe observableFlatMapMaybe = new ObservableFlatMapMaybe(this, function, z);
        RxJavaPlugins.onAssembly(observableFlatMapMaybe);
        return observableFlatMapMaybe;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> flatMapSingle(Function<? super T, ? extends SingleSource<? extends R>> function, boolean z) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObservableFlatMapSingle observableFlatMapSingle = new ObservableFlatMapSingle(this, function, z);
        RxJavaPlugins.onAssembly(observableFlatMapSingle);
        return observableFlatMapSingle;
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> observeOn(Scheduler scheduler, boolean z) {
        return observeOn(scheduler, z, bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Single<R> reduceWith(final Callable<R> callable, final BiFunction<R, ? super T, R> biFunction) {
        ObjectHelper.requireNonNull(callable, "seedSupplier is null");
        ObjectHelper.requireNonNull(biFunction, "reducer is null");
        return new Single<R>(this, callable, biFunction) { // from class: X.0sS5
            public final ObservableSource<T> a;
            public final Callable<R> b;
            public final BiFunction<R, ? super T, R> c;

            @Override // io.reactivex.Single
            public final void subscribeActual(SingleObserver<? super R> singleObserver) throws Throwable {
                try {
                    R rCall = this.b.call();
                    ObjectHelper.requireNonNull(rCall, "The seedSupplier returned a null value");
                    this.a.subscribe(new C1631630sS6(singleObserver, this.c, rCall));
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    EmptyDisposable.error(th, singleObserver);
                }
            }

            {
                this.a = this;
                this.b = callable;
                this.c = biFunction;
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> scan(R r, BiFunction<R, ? super T, R> biFunction) {
        ObjectHelper.requireNonNull(r, "seed is null");
        return scanWith(new CallableC1630120sPf(r), biFunction);
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<T> skip(long j, TimeUnit timeUnit) {
        return skipUntil(timer(j, timeUnit));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> take(long j, TimeUnit timeUnit) {
        return takeUntil(timer(j, timeUnit));
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<T> throttleFirst(long j, TimeUnit timeUnit) {
        return throttleFirst(j, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<T> throttleLast(long j, TimeUnit timeUnit) {
        return sample(j, timeUnit);
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<T> throttleWithTimeout(long j, TimeUnit timeUnit) {
        return debounce(j, timeUnit);
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<T> timeout(long j, TimeUnit timeUnit) {
        return timeout0(j, timeUnit, null, Schedulers.computation());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> concat(ObservableSource<? extends T> observableSource, ObservableSource<? extends T> observableSource2) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        return concatArray(observableSource, observableSource2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> just(T t2, T t3) {
        ObjectHelper.requireNonNull(t2, "The first item is null");
        ObjectHelper.requireNonNull(t3, "The second item is null");
        return fromArray(t2, t3);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> switchOnNext(ObservableSource<? extends ObservableSource<? extends T>> observableSource, int i) {
        ObjectHelper.requireNonNull(observableSource, "sources is null");
        ObjectHelper.LIZIZ(i, "bufferSize");
        ObservableSwitchMap observableSwitchMap = new ObservableSwitchMap(observableSource, Functions.identity(), i, false);
        RxJavaPlugins.onAssembly(observableSwitchMap);
        return observableSwitchMap;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> switchOnNextDelayError(ObservableSource<? extends ObservableSource<? extends T>> observableSource, int i) {
        ObjectHelper.requireNonNull(observableSource, "sources is null");
        ObjectHelper.LIZIZ(i, "prefetch");
        ObservableSwitchMap observableSwitchMap = new ObservableSwitchMap(observableSource, Functions.identity(), i, true);
        RxJavaPlugins.onAssembly(observableSwitchMap);
        return observableSwitchMap;
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<List<T>> buffer(long j, TimeUnit timeUnit) {
        return buffer(j, timeUnit, Schedulers.computation(), UserPublishActiveness.INVALID_VALUE);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable concatMapCompletable(Function<? super T, ? extends CompletableSource> function, int i) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObjectHelper.LIZIZ(i, "capacityHint");
        return new ObservableConcatMapCompletable(this, function, ErrorMode.IMMEDIATE, i);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U> Observable<U> concatMapIterable(Function<? super T, ? extends Iterable<? extends U>> function, int i) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObjectHelper.LIZIZ(i, "prefetch");
        return (Observable<U>) concatMap(new C1630140sPh(function), i);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> concatMapMaybe(Function<? super T, ? extends MaybeSource<? extends R>> function, int i) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObjectHelper.LIZIZ(i, "prefetch");
        ObservableConcatMapMaybe observableConcatMapMaybe = new ObservableConcatMapMaybe(this, function, ErrorMode.IMMEDIATE, i);
        RxJavaPlugins.onAssembly(observableConcatMapMaybe);
        return observableConcatMapMaybe;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> concatMapSingle(Function<? super T, ? extends SingleSource<? extends R>> function, int i) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObjectHelper.LIZIZ(i, "prefetch");
        ObservableConcatMapSingle observableConcatMapSingle = new ObservableConcatMapSingle(this, function, ErrorMode.IMMEDIATE, i);
        RxJavaPlugins.onAssembly(observableConcatMapSingle);
        return observableConcatMapSingle;
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<T> delay(long j, TimeUnit timeUnit) {
        return delay(j, timeUnit, Schedulers.computation(), false);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <K> Observable<T> distinct(final Function<? super T, K> function, final Callable<? extends Collection<? super K>> callable) {
        ObjectHelper.requireNonNull(function, "keySelector is null");
        ObjectHelper.requireNonNull(callable, "collectionSupplier is null");
        AbstractObservableWithUpstream<T, T> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, T>(this, function, callable) { // from class: X.0sPY
            public final Function<? super T, K> a;
            public final Callable<? extends Collection<? super K>> b;

            @Override // io.reactivex.Observable
            public final void subscribeActual(final Observer<? super T> observer) throws Throwable {
                try {
                    Collection<? super K> collectionCall = this.b.call();
                    ObjectHelper.requireNonNull(collectionCall, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
                    final Collection<? super K> collection = collectionCall;
                    ObservableSource<T> observableSource = this.source;
                    final Function<? super T, K> function2 = this.a;
                    observableSource.subscribe(new AbstractC1633460sV3<T, T>(observer, function2, collection) { // from class: X.0sV4
                        public final Collection<? super K> f;
                        public final Function<? super T, K> g;

                        @Override // X.AbstractC1633460sV3, X.InterfaceC1630070sPa
                        public final void clear() {
                            this.f.clear();
                            super.clear();
                        }

                        @Override // X.AbstractC1633460sV3, io.reactivex.Observer
                        public final void onComplete() {
                            if (!this.d) {
                                this.d = true;
                                this.f.clear();
                                this.a.onComplete();
                            }
                        }

                        @Override // X.InterfaceC1630070sPa
                        public final T poll() {
                            T tPoll;
                            Collection<? super K> collection2;
                            K kApply;
                            do {
                                tPoll = this.c.poll();
                                if (tPoll == null) {
                                    break;
                                }
                                collection2 = this.f;
                                kApply = this.g.apply(tPoll);
                                ObjectHelper.requireNonNull(kApply, "The keySelector returned a null key");
                            } while (!collection2.add(kApply));
                            return tPoll;
                        }

                        @Override // X.InterfaceC1632100sSr
                        public final int requestFusion(int i) {
                            return LIZIZ(i);
                        }

                        @Override // X.AbstractC1633460sV3, io.reactivex.Observer
                        public final void onError(Throwable th) {
                            if (this.d) {
                                RxJavaPlugins.LIZJ(th);
                                return;
                            }
                            this.d = true;
                            this.f.clear();
                            this.a.onError(th);
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(T t2) {
                            if (this.d) {
                                return;
                            }
                            if (this.e == 0) {
                                try {
                                    K kApply = this.g.apply(t2);
                                    ObjectHelper.requireNonNull(kApply, "The keySelector returned a null key");
                                    if (this.f.add(kApply)) {
                                        this.a.onNext(t2);
                                        return;
                                    }
                                    return;
                                } catch (Throwable th) {
                                    LIZ(th);
                                    return;
                                }
                            }
                            this.a.onNext(null);
                        }

                        {
                            this.g = function2;
                            this.f = collection;
                        }
                    });
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    EmptyDisposable.error(th, observer);
                }
            }

            {
                this.a = function;
                this.b = callable;
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> doOnLifecycle(final Consumer<? super Disposable> consumer, final Action action) {
        ObjectHelper.requireNonNull(consumer, "onSubscribe is null");
        ObjectHelper.requireNonNull(action, "onDispose is null");
        AbstractObservableWithUpstream<T, T> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, T>(this, consumer, action) { // from class: X.0sO6
            public final Consumer<? super Disposable> a;
            public final Action b;

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super T> observer) {
                this.source.subscribe(new C1629140sO5(observer, this.a, this.b));
            }

            {
                super(this);
                this.a = consumer;
                this.b = action;
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U, V> Observable<V> flatMapIterable(Function<? super T, ? extends Iterable<? extends U>> function, BiFunction<? super T, ? super U, ? extends V> biFunction) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObjectHelper.requireNonNull(biFunction, "resultSelector is null");
        return (Observable<V>) flatMap(new C1630140sPh(function), biFunction, false, bufferSize(), bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Single<R> reduce(final R r, final BiFunction<R, ? super T, R> biFunction) {
        ObjectHelper.requireNonNull(r, "seed is null");
        ObjectHelper.requireNonNull(biFunction, "reducer is null");
        return new Single<R>(this, r, biFunction) { // from class: X.0sSD
            public final ObservableSource<T> a;
            public final R b;
            public final BiFunction<R, ? super T, R> c;

            @Override // io.reactivex.Single
            public final void subscribeActual(SingleObserver<? super R> singleObserver) {
                this.a.subscribe(new C1631630sS6(singleObserver, this.c, this.b));
            }

            {
                this.a = this;
                this.b = r;
                this.c = biFunction;
            }
        };
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<T> sample(long j, TimeUnit timeUnit) {
        return sample(j, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> scanWith(final Callable<R> callable, final BiFunction<R, ? super T, R> biFunction) {
        ObjectHelper.requireNonNull(callable, "seedSupplier is null");
        ObjectHelper.requireNonNull(biFunction, "accumulator is null");
        AbstractObservableWithUpstream<T, R> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, R>(this, callable, biFunction) { // from class: X.0sS9
            public final BiFunction<R, ? super T, R> a;
            public final Callable<R> b;

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super R> observer) throws Throwable {
                try {
                    R rCall = this.b.call();
                    ObjectHelper.requireNonNull(rCall, "The seed supplied is null");
                    this.source.subscribe(new C1631650sS8(observer, this.a, rCall));
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    EmptyDisposable.error(th, observer);
                }
            }

            {
                this.a = biFunction;
                this.b = callable;
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<T> throttleLatest(long j, TimeUnit timeUnit) {
        return throttleLatest(j, timeUnit, Schedulers.computation(), false);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<C1632560sTb<T>> timeInterval(final TimeUnit timeUnit, final Scheduler scheduler) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        AbstractObservableWithUpstream<T, C1632560sTb<T>> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, C1632560sTb<T>>(this, timeUnit, scheduler) { // from class: X.0sSE
            public final Scheduler a;
            public final TimeUnit b;

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super C1632560sTb<T>> observer) {
                this.source.subscribe(new C1631720sSF(observer, this.b, this.a));
            }

            {
                this.a = scheduler;
                this.b = timeUnit;
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<C1632560sTb<T>> timestamp(final TimeUnit timeUnit, final Scheduler scheduler) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return (Observable<C1632560sTb<T>>) map(new Function<T, C1632560sTb<T>>(timeUnit, scheduler) { // from class: X.0sSf
            public final TimeUnit a;
            public final Scheduler b;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return new C1632560sTb(obj, this.b.now(this.a), this.a);
            }

            {
                this.a = timeUnit;
                this.b = scheduler;
            }
        });
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> withLatestFrom(ObservableSource<?>[] observableSourceArr, Function<? super Object[], R> function) {
        ObjectHelper.requireNonNull(observableSourceArr, "others is null");
        ObjectHelper.requireNonNull(function, "combiner is null");
        ObservableWithLatestFromMany observableWithLatestFromMany = new ObservableWithLatestFromMany(this, observableSourceArr, function);
        RxJavaPlugins.onAssembly(observableWithLatestFromMany);
        return observableWithLatestFromMany;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U, R> Observable<R> zipWith(ObservableSource<? extends U> observableSource, BiFunction<? super T, ? super U, ? extends R> biFunction) {
        ObjectHelper.requireNonNull(observableSource, "other is null");
        return zip(this, observableSource, biFunction);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> merge(ObservableSource<? extends T> observableSource, ObservableSource<? extends T> observableSource2) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        return fromArray(observableSource, observableSource2).flatMap(Functions.identity(), false, 2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> mergeDelayError(ObservableSource<? extends T> observableSource, ObservableSource<? extends T> observableSource2) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        return fromArray(observableSource, observableSource2).flatMap(Functions.identity(), true, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> concatMap(Function<? super T, ? extends ObservableSource<? extends R>> function, int i) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObjectHelper.LIZIZ(i, "prefetch");
        if (this instanceof InterfaceCallableC1629710sP0) {
            Object objCall = ((InterfaceCallableC1629710sP0) this).call();
            if (objCall == null) {
                return empty();
            }
            C1630600sQR c1630600sQR = new C1630600sQR(function, objCall);
            RxJavaPlugins.onAssembly(c1630600sQR);
            return c1630600sQR;
        }
        ObservableConcatMap observableConcatMap = new ObservableConcatMap(this, function, i, ErrorMode.IMMEDIATE);
        RxJavaPlugins.onAssembly(observableConcatMap);
        return observableConcatMap;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <K> Observable<AbstractC359310Dw6<K, T>> groupBy(Function<? super T, ? extends K> function, boolean z) {
        return (Observable<AbstractC359310Dw6<K, T>>) groupBy(function, Functions.identity(), z, bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U> Observable<T> sample(ObservableSource<U> observableSource, boolean z) {
        ObjectHelper.requireNonNull(observableSource, "sampler is null");
        ObservableSampleWithObservable observableSampleWithObservable = new ObservableSampleWithObservable(this, observableSource, z);
        RxJavaPlugins.onAssembly(observableSampleWithObservable);
        return observableSampleWithObservable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> switchMap(Function<? super T, ? extends ObservableSource<? extends R>> function, int i) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObjectHelper.LIZIZ(i, "bufferSize");
        if (this instanceof InterfaceCallableC1629710sP0) {
            Object objCall = ((InterfaceCallableC1629710sP0) this).call();
            if (objCall == null) {
                return empty();
            }
            C1630600sQR c1630600sQR = new C1630600sQR(function, objCall);
            RxJavaPlugins.onAssembly(c1630600sQR);
            return c1630600sQR;
        }
        ObservableSwitchMap observableSwitchMap = new ObservableSwitchMap(this, function, i, false);
        RxJavaPlugins.onAssembly(observableSwitchMap);
        return observableSwitchMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> switchMapDelayError(Function<? super T, ? extends ObservableSource<? extends R>> function, int i) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObjectHelper.LIZIZ(i, "bufferSize");
        if (this instanceof InterfaceCallableC1629710sP0) {
            Object objCall = ((InterfaceCallableC1629710sP0) this).call();
            if (objCall == null) {
                return empty();
            }
            C1630600sQR c1630600sQR = new C1630600sQR(function, objCall);
            RxJavaPlugins.onAssembly(c1630600sQR);
            return c1630600sQR;
        }
        ObservableSwitchMap observableSwitchMap = new ObservableSwitchMap(this, function, i, true);
        RxJavaPlugins.onAssembly(observableSwitchMap);
        return observableSwitchMap;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <K, V> Single<Map<K, V>> toMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        ObjectHelper.requireNonNull(function, "keySelector is null");
        ObjectHelper.requireNonNull(function2, "valueSelector is null");
        return (Single<Map<K, V>>) collect(HashMapSupplier.asCallable(), new C1631850sSS(function2, function));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <K, V> Single<Map<K, Collection<V>>> toMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return toMultimap(function, function2, HashMapSupplier.asCallable(), ArrayListSupplier.asFunction());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<List<T>> toSortedList(Comparator<? super T> comparator, int i) {
        ObjectHelper.requireNonNull(comparator, "comparator is null");
        return (Single<List<T>>) toList(i).map(new C1629830sPC(comparator));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U, R> Observable<R> zipWith(final Iterable<U> iterable, final BiFunction<? super T, ? super U, ? extends R> biFunction) {
        ObjectHelper.requireNonNull(iterable, "other is null");
        ObjectHelper.requireNonNull(biFunction, "zipper is null");
        Observable<R> observable = (Observable<R>) new Observable<V>(this, iterable, biFunction) { // from class: X.0sTh
            public final Observable<? extends T> a;
            public final Iterable<U> b;
            public final BiFunction<? super T, ? super U, ? extends V> c;

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super V> observer) throws Throwable {
                try {
                    Iterator<U> it = this.b.iterator();
                    ObjectHelper.requireNonNull(it, "The iterator returned by other is null");
                    Iterator<U> it2 = it;
                    try {
                        if (!it2.hasNext()) {
                            EmptyDisposable.complete(observer);
                        } else {
                            this.a.subscribe(new C1632630sTi(observer, it2, this.c));
                        }
                    } catch (Throwable th) {
                        C19882812k3.LIZ(th);
                        EmptyDisposable.error(th, observer);
                    }
                } catch (Throwable th2) {
                    C19882812k3.LIZ(th2);
                    EmptyDisposable.error(th2, observer);
                }
            }

            {
                this.a = this;
                this.b = iterable;
                this.c = biFunction;
            }
        };
        RxJavaPlugins.onAssembly(observable);
        return observable;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, R> Observable<R> combineLatestDelayError(ObservableSource<? extends T>[] observableSourceArr, Function<? super Object[], ? extends R> function) {
        return combineLatestDelayError(observableSourceArr, function, bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, S> Observable<T> generate(Callable<S> callable, BiConsumer<S, Emitter<T>> biConsumer) {
        ObjectHelper.requireNonNull(biConsumer, "generator  is null");
        return generate(callable, new C1631990sSg(biConsumer), Functions.LIZLLL);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static Observable<Integer> range(int i, int i2) {
        if (i2 >= 0) {
            if (i2 == 0) {
                return empty();
            }
            if (i2 == 1) {
                return just(Integer.valueOf(i));
            }
            if (i + (i2 - 1) <= 2147483647L) {
                ObservableRange observableRange = new ObservableRange(i, i2);
                RxJavaPlugins.onAssembly(observableRange);
                return observableRange;
            }
            throw new IllegalArgumentException("Integer overflow");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("count >= 0 required but it was ");
        sb.append(i2);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static Observable<Long> rangeLong(long j, long j2) {
        if (j2 >= 0) {
            if (j2 == 0) {
                return empty();
            }
            if (j2 == 1) {
                return just(Long.valueOf(j));
            }
            long j3 = (j2 - 1) + j;
            if (j > 0 && j3 < 0) {
                throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
            }
            ObservableRangeLong observableRangeLong = new ObservableRangeLong(j, j2);
            RxJavaPlugins.onAssembly(observableRangeLong);
            return observableRangeLong;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("count >= 0 required but it was ");
        sb.append(j2);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Single<Boolean> sequenceEqual(ObservableSource<? extends T> observableSource, ObservableSource<? extends T> observableSource2) {
        return sequenceEqual(observableSource, observableSource2, ObjectHelper.equalsPredicate(), bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> elementAt(long j, T t2) {
        if (j >= 0) {
            ObjectHelper.requireNonNull(t2, "defaultItem is null");
            return new C1628930sNk(this, j, t2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("index >= 0 required but it was ");
        sb.append(j);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U, R> Observable<R> flatMap(Function<? super T, ? extends ObservableSource<? extends U>> function, BiFunction<? super T, ? super U, ? extends R> biFunction) {
        return flatMap(function, biFunction, false, bufferSize(), bufferSize());
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final ConnectableObservable<T> replay(long j, TimeUnit timeUnit) {
        return replay(j, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> retry(long j, Predicate<? super Throwable> predicate) {
        if (j >= 0) {
            ObjectHelper.requireNonNull(predicate, "predicate is null");
            ObservableRetryPredicate observableRetryPredicate = new ObservableRetryPredicate(this, j, predicate);
            RxJavaPlugins.onAssembly(observableRetryPredicate);
            return observableRetryPredicate;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("times >= 0 required but it was ");
        sb.append(j);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @SchedulerSupport("io.reactivex:trampoline")
    @CheckReturnValue
    public final Observable<T> skipLast(long j, TimeUnit timeUnit) {
        return skipLast(j, timeUnit, Schedulers.trampoline(), false, bufferSize());
    }

    @SchedulerSupport("io.reactivex:trampoline")
    @CheckReturnValue
    public final Observable<T> takeLast(long j, TimeUnit timeUnit) {
        return takeLast(j, timeUnit, Schedulers.trampoline(), false, bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<Observable<T>> window(long j, long j2) {
        return window(j, j2, bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> concat(ObservableSource<? extends ObservableSource<? extends T>> observableSource, int i) {
        ObjectHelper.requireNonNull(observableSource, "sources is null");
        ObjectHelper.LIZIZ(i, "prefetch");
        ObservableConcatMap observableConcatMap = new ObservableConcatMap(observableSource, Functions.identity(), i, ErrorMode.IMMEDIATE);
        RxJavaPlugins.onAssembly(observableConcatMap);
        return observableConcatMap;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <K, V> Observable<AbstractC359310Dw6<K, V>> groupBy(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        return groupBy(function, function2, false, bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Disposable subscribe(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2) {
        return subscribe(consumer, consumer2, Functions.LIZJ, Functions.LIZLLL);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> merge(ObservableSource<? extends ObservableSource<? extends T>> observableSource, int i) {
        ObjectHelper.requireNonNull(observableSource, "sources is null");
        ObjectHelper.LIZIZ(i, "maxConcurrency");
        ObservableFlatMap observableFlatMap = new ObservableFlatMap(observableSource, Functions.identity(), false, i, bufferSize());
        RxJavaPlugins.onAssembly(observableFlatMap);
        return observableFlatMap;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> mergeDelayError(ObservableSource<? extends ObservableSource<? extends T>> observableSource, int i) {
        ObjectHelper.requireNonNull(observableSource, "sources is null");
        ObjectHelper.LIZIZ(i, "maxConcurrency");
        ObservableFlatMap observableFlatMap = new ObservableFlatMap(observableSource, Functions.identity(), true, i, bufferSize());
        RxJavaPlugins.onAssembly(observableFlatMap);
        return observableFlatMap;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <B> Observable<List<T>> buffer(ObservableSource<B> observableSource, int i) {
        ObjectHelper.LIZIZ(i, "initialCapacity");
        return (Observable<List<T>>) buffer(observableSource, new C0G7J(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U, V> Observable<T> delay(ObservableSource<U> observableSource, Function<? super T, ? extends ObservableSource<V>> function) {
        return delaySubscription(observableSource).delay(function);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> replay(Function<? super Observable<T>, ? extends ObservableSource<R>> function, int i) {
        ObjectHelper.requireNonNull(function, "selector is null");
        ObjectHelper.LIZIZ(i, "bufferSize");
        return ObservableReplay.LIZLLL(function, new CallableC1632030sSk(i, this));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <V> Observable<T> timeout(Function<? super T, ? extends ObservableSource<V>> function, ObservableSource<? extends T> observableSource) {
        ObjectHelper.requireNonNull(observableSource, "other is null");
        return timeout0(null, function, observableSource);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> withLatestFrom(Iterable<? extends ObservableSource<?>> iterable, Function<? super Object[], R> function) {
        ObjectHelper.requireNonNull(iterable, "others is null");
        ObjectHelper.requireNonNull(function, "combiner is null");
        ObservableWithLatestFromMany observableWithLatestFromMany = new ObservableWithLatestFromMany(this, iterable, function);
        RxJavaPlugins.onAssembly(observableWithLatestFromMany);
        return observableWithLatestFromMany;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U, V> Observable<T> timeout(ObservableSource<U> observableSource, Function<? super T, ? extends ObservableSource<V>> function) {
        ObjectHelper.requireNonNull(observableSource, "firstTimeoutIndicator is null");
        return timeout0(observableSource, function, null);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U, R> Observable<R> withLatestFrom(ObservableSource<? extends U> observableSource, BiFunction<? super T, ? super U, ? extends R> biFunction) {
        ObjectHelper.requireNonNull(observableSource, "other is null");
        ObjectHelper.requireNonNull(biFunction, "combiner is null");
        ObservableWithLatestFrom observableWithLatestFrom = new ObservableWithLatestFrom(this, observableSource, biFunction);
        RxJavaPlugins.onAssembly(observableWithLatestFrom);
        return observableWithLatestFrom;
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final ConnectableObservable<T> replay(int i, Scheduler scheduler) {
        ObjectHelper.LIZIZ(i, "bufferSize");
        ConnectableObservable<T> connectableObservableReplay = replay(i);
        return new C1630180sPl(connectableObservableReplay, connectableObservableReplay.observeOn(scheduler));
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<Observable<T>> window(long j, TimeUnit timeUnit) {
        return window(j, timeUnit, Schedulers.computation(), Long.MAX_VALUE, false);
    }

    @SchedulerSupport("none")
    public final void blockingSubscribe(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action) {
        C1632480sTT.LIZ(this, consumer, consumer2, action);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, R> Observable<R> combineLatest(Function<? super Object[], ? extends R> function, int i, ObservableSource<? extends T>... observableSourceArr) {
        return combineLatest(observableSourceArr, function, i);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, R> Observable<R> combineLatestDelayError(Function<? super Object[], ? extends R> function, int i, ObservableSource<? extends T>... observableSourceArr) {
        return combineLatestDelayError(observableSourceArr, function, i);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public static Observable<Long> interval(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return interval(j, j, timeUnit, scheduler);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, D> Observable<T> using(Callable<? extends D> callable, Function<? super D, ? extends ObservableSource<? extends T>> function, Consumer<? super D> consumer) {
        return using(callable, function, consumer, true);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Disposable subscribe(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action) {
        return subscribe(consumer, consumer2, action, Functions.LIZLLL);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> throttleLast(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return sample(j, timeUnit, scheduler);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> throttleWithTimeout(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return debounce(j, timeUnit, scheduler);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, S> Observable<T> generate(Callable<S> callable, BiConsumer<S, Emitter<T>> biConsumer, Consumer<? super S> consumer) {
        ObjectHelper.requireNonNull(biConsumer, "generator  is null");
        return generate(callable, new C1631990sSg(biConsumer), consumer);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Single<Boolean> sequenceEqual(ObservableSource<? extends T> observableSource, ObservableSource<? extends T> observableSource2, BiPredicate<? super T, ? super T> biPredicate) {
        return sequenceEqual(observableSource, observableSource2, biPredicate, bufferSize());
    }

    private <U, V> Observable<T> timeout0(ObservableSource<U> observableSource, Function<? super T, ? extends ObservableSource<V>> function, ObservableSource<? extends T> observableSource2) {
        ObjectHelper.requireNonNull(function, "itemTimeoutIndicator is null");
        ObservableTimeout observableTimeout = new ObservableTimeout(this, observableSource, function, observableSource2);
        RxJavaPlugins.onAssembly(observableTimeout);
        return observableTimeout;
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> delay(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return delay(j, timeUnit, scheduler, false);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <K, V> Observable<AbstractC359310Dw6<K, V>> groupBy(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, boolean z) {
        return groupBy(function, function2, z, bufferSize());
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final <R> Observable<R> replay(Function<? super Observable<T>, ? extends ObservableSource<R>> function, long j, TimeUnit timeUnit) {
        return replay(function, j, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<T> sample(long j, TimeUnit timeUnit, boolean z) {
        return sample(j, timeUnit, Schedulers.computation(), z);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> throttleLatest(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return throttleLatest(j, timeUnit, scheduler, false);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <K, V> Single<Map<K, Collection<V>>> toMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, Callable<Map<K, Collection<V>>> callable) {
        return toMultimap(function, function2, callable, ArrayListSupplier.asFunction());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U, R> Observable<R> zipWith(ObservableSource<? extends U> observableSource, BiFunction<? super T, ? super U, ? extends R> biFunction, boolean z) {
        return zip(this, observableSource, biFunction, z);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, R> Observable<R> combineLatest(ObservableSource<? extends T1> observableSource, ObservableSource<? extends T2> observableSource2, BiFunction<? super T1, ? super T2, ? extends R> biFunction) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        return combineLatest(Functions.LIZIZ(biFunction), bufferSize(), observableSource, observableSource2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, R> Observable<R> combineLatestDelayError(Iterable<? extends ObservableSource<? extends T>> iterable, Function<? super Object[], ? extends R> function, int i) {
        ObjectHelper.requireNonNull(iterable, "sources is null");
        ObjectHelper.requireNonNull(function, "combiner is null");
        ObjectHelper.LIZIZ(i, "bufferSize");
        ObservableCombineLatest observableCombineLatest = new ObservableCombineLatest(null, iterable, function, i << 1, true);
        RxJavaPlugins.onAssembly(observableCombineLatest);
        return observableCombineLatest;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> concatArrayEager(int i, int i2, ObservableSource<? extends T>... observableSourceArr) {
        return fromArray(observableSourceArr).concatMapEagerDelayError(Functions.identity(), i, i2, false);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> concatArrayEagerDelayError(int i, int i2, ObservableSource<? extends T>... observableSourceArr) {
        return fromArray(observableSourceArr).concatMapEagerDelayError(Functions.identity(), i, i2, true);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, S> Observable<T> generate(Callable<S> callable, BiFunction<S, Emitter<T>, S> biFunction, Consumer<? super S> consumer) {
        ObjectHelper.requireNonNull(callable, "initialState is null");
        ObjectHelper.requireNonNull(biFunction, "generator  is null");
        ObjectHelper.requireNonNull(consumer, "disposeState is null");
        ObservableGenerate observableGenerate = new ObservableGenerate(callable, biFunction, consumer);
        RxJavaPlugins.onAssembly(observableGenerate);
        return observableGenerate;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> mergeArray(int i, int i2, ObservableSource<? extends T>... observableSourceArr) {
        return fromArray(observableSourceArr).flatMap(Functions.identity(), false, i, i2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> mergeArrayDelayError(int i, int i2, ObservableSource<? extends T>... observableSourceArr) {
        return fromArray(observableSourceArr).flatMap(Functions.identity(), true, i, i2);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public static Observable<Long> timer(long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObservableTimer observableTimer = new ObservableTimer(Math.max(j, 0L), timeUnit, scheduler);
        RxJavaPlugins.onAssembly(observableTimer);
        return observableTimer;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, R> Observable<R> zip(ObservableSource<? extends T1> observableSource, ObservableSource<? extends T2> observableSource2, BiFunction<? super T1, ? super T2, ? extends R> biFunction) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        return zipArray(Functions.LIZIZ(biFunction), false, bufferSize(), observableSource, observableSource2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable concatMapCompletableDelayError(Function<? super T, ? extends CompletableSource> function, boolean z, int i) {
        ErrorMode errorMode;
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObjectHelper.LIZIZ(i, "prefetch");
        if (z) {
            errorMode = ErrorMode.END;
        } else {
            errorMode = ErrorMode.BOUNDARY;
        }
        return new ObservableConcatMapCompletable(this, function, errorMode, i);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> concatMapEager(Function<? super T, ? extends ObservableSource<? extends R>> function, int i, int i2) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObjectHelper.LIZIZ(i, "maxConcurrency");
        ObjectHelper.LIZIZ(i2, "prefetch");
        ObservableConcatMapEager observableConcatMapEager = new ObservableConcatMapEager(this, function, ErrorMode.IMMEDIATE, i, i2);
        RxJavaPlugins.onAssembly(observableConcatMapEager);
        return observableConcatMapEager;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> concatMapMaybeDelayError(Function<? super T, ? extends MaybeSource<? extends R>> function, boolean z, int i) {
        ErrorMode errorMode;
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObjectHelper.LIZIZ(i, "prefetch");
        if (z) {
            errorMode = ErrorMode.END;
        } else {
            errorMode = ErrorMode.BOUNDARY;
        }
        ObservableConcatMapMaybe observableConcatMapMaybe = new ObservableConcatMapMaybe(this, function, errorMode, i);
        RxJavaPlugins.onAssembly(observableConcatMapMaybe);
        return observableConcatMapMaybe;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> concatMapSingleDelayError(Function<? super T, ? extends SingleSource<? extends R>> function, boolean z, int i) {
        ErrorMode errorMode;
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObjectHelper.LIZIZ(i, "prefetch");
        if (z) {
            errorMode = ErrorMode.END;
        } else {
            errorMode = ErrorMode.BOUNDARY;
        }
        ObservableConcatMapSingle observableConcatMapSingle = new ObservableConcatMapSingle(this, function, errorMode, i);
        RxJavaPlugins.onAssembly(observableConcatMapSingle);
        return observableConcatMapSingle;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U, R> Observable<R> flatMap(Function<? super T, ? extends ObservableSource<? extends U>> function, BiFunction<? super T, ? super U, ? extends R> biFunction, boolean z) {
        return flatMap(function, biFunction, z, bufferSize(), bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Disposable forEachWhile(Predicate<? super T> predicate, Consumer<? super Throwable> consumer, Action action) {
        ObjectHelper.requireNonNull(predicate, "onNext is null");
        ObjectHelper.requireNonNull(consumer, "onError is null");
        ObjectHelper.requireNonNull(action, "onComplete is null");
        ForEachWhileObserver forEachWhileObserver = new ForEachWhileObserver(predicate, consumer, action);
        subscribe(forEachWhileObserver);
        return forEachWhileObserver;
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> observeOn(Scheduler scheduler, boolean z, int i) {
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObjectHelper.LIZIZ(i, "bufferSize");
        ObservableObserveOn observableObserveOn = new ObservableObserveOn(this, scheduler, z, i);
        RxJavaPlugins.onAssembly(observableObserveOn);
        return observableObserveOn;
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final ConnectableObservable<T> replay(int i, long j, TimeUnit timeUnit) {
        return replay(i, j, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> skip(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return skipUntil(timer(j, timeUnit, scheduler));
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> skipLast(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return skipLast(j, timeUnit, scheduler, false, bufferSize());
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> take(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return takeUntil(timer(j, timeUnit, scheduler));
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> takeLast(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return takeLast(j, timeUnit, scheduler, false, bufferSize());
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> throttleFirst(long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObservableThrottleFirstTimed observableThrottleFirstTimed = new ObservableThrottleFirstTimed(j, timeUnit, this, scheduler);
        RxJavaPlugins.onAssembly(observableThrottleFirstTimed);
        return observableThrottleFirstTimed;
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> timeout(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return timeout0(j, timeUnit, null, scheduler);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport("none")
    @CheckReturnValue
    public final <K, V> Single<Map<K, V>> toMap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, Callable<? extends Map<K, V>> callable) {
        ObjectHelper.requireNonNull(function, "keySelector is null");
        ObjectHelper.requireNonNull(function2, "valueSelector is null");
        ObjectHelper.requireNonNull(callable, "mapSupplier is null");
        return (Single<Map<K, V>>) collect(callable, new C1631850sSS(function2, function));
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<Observable<T>> window(long j, long j2, TimeUnit timeUnit) {
        return window(j, j2, timeUnit, Schedulers.computation(), bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, R> Observable<R> combineLatestDelayError(ObservableSource<? extends T>[] observableSourceArr, Function<? super Object[], ? extends R> function, int i) {
        ObjectHelper.LIZIZ(i, "bufferSize");
        ObjectHelper.requireNonNull(function, "combiner is null");
        if (observableSourceArr.length == 0) {
            return empty();
        }
        ObservableCombineLatest observableCombineLatest = new ObservableCombineLatest(observableSourceArr, null, function, i << 1, true);
        RxJavaPlugins.onAssembly(observableCombineLatest);
        return observableCombineLatest;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> concatDelayError(ObservableSource<? extends ObservableSource<? extends T>> observableSource, int i, boolean z) {
        ErrorMode errorMode;
        ObjectHelper.requireNonNull(observableSource, "sources is null");
        ObjectHelper.LIZIZ(i, "prefetch is null");
        Function functionIdentity = Functions.identity();
        if (z) {
            errorMode = ErrorMode.END;
        } else {
            errorMode = ErrorMode.BOUNDARY;
        }
        ObservableConcatMap observableConcatMap = new ObservableConcatMap(observableSource, functionIdentity, i, errorMode);
        RxJavaPlugins.onAssembly(observableConcatMap);
        return observableConcatMap;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> concatEager(ObservableSource<? extends ObservableSource<? extends T>> observableSource, int i, int i2) {
        return wrap(observableSource).concatMapEager(Functions.identity(), i, i2);
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public static Observable<Long> interval(long j, long j2, TimeUnit timeUnit) {
        return interval(j, j2, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Single<Boolean> sequenceEqual(ObservableSource<? extends T> observableSource, ObservableSource<? extends T> observableSource2, int i) {
        return sequenceEqual(observableSource, observableSource2, ObjectHelper.equalsPredicate(), i);
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<List<T>> buffer(long j, TimeUnit timeUnit, int i) {
        return buffer(j, timeUnit, Schedulers.computation(), i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> concatMapDelayError(Function<? super T, ? extends ObservableSource<? extends R>> function, int i, boolean z) {
        ErrorMode errorMode;
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObjectHelper.LIZIZ(i, "prefetch");
        if (this instanceof InterfaceCallableC1629710sP0) {
            Object objCall = ((InterfaceCallableC1629710sP0) this).call();
            if (objCall == null) {
                return empty();
            }
            C1630600sQR c1630600sQR = new C1630600sQR(function, objCall);
            RxJavaPlugins.onAssembly(c1630600sQR);
            return c1630600sQR;
        }
        if (z) {
            errorMode = ErrorMode.END;
        } else {
            errorMode = ErrorMode.BOUNDARY;
        }
        ObservableConcatMap observableConcatMap = new ObservableConcatMap(this, function, i, errorMode);
        RxJavaPlugins.onAssembly(observableConcatMap);
        return observableConcatMap;
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> debounce(long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObservableDebounceTimed observableDebounceTimed = new ObservableDebounceTimed(j, timeUnit, this, scheduler);
        RxJavaPlugins.onAssembly(observableDebounceTimed);
        return observableDebounceTimed;
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<T> delay(long j, TimeUnit timeUnit, boolean z) {
        return delay(j, timeUnit, Schedulers.computation(), z);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> delaySubscription(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return delaySubscription(timer(j, timeUnit, scheduler));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U, R> Observable<R> flatMap(Function<? super T, ? extends ObservableSource<? extends U>> function, BiFunction<? super T, ? super U, ? extends R> biFunction, int i) {
        return flatMap(function, biFunction, false, i, bufferSize());
    }

    @SchedulerSupport("io.reactivex:trampoline")
    @CheckReturnValue
    public final Observable<T> skipLast(long j, TimeUnit timeUnit, boolean z) {
        return skipLast(j, timeUnit, Schedulers.trampoline(), z, bufferSize());
    }

    @SchedulerSupport("io.reactivex:trampoline")
    @CheckReturnValue
    public final Observable<T> takeLast(long j, TimeUnit timeUnit, boolean z) {
        return takeLast(j, timeUnit, Schedulers.trampoline(), z, bufferSize());
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<T> throttleLatest(long j, TimeUnit timeUnit, boolean z) {
        return throttleLatest(j, timeUnit, Schedulers.computation(), z);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> concat(ObservableSource<? extends T> observableSource, ObservableSource<? extends T> observableSource2, ObservableSource<? extends T> observableSource3) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        ObjectHelper.requireNonNull(observableSource3, "source3 is null");
        return concatArray(observableSource, observableSource2, observableSource3);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> concatEager(Iterable<? extends ObservableSource<? extends T>> iterable, int i, int i2) {
        return fromIterable(iterable).concatMapEagerDelayError(Functions.identity(), i, i2, false);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> fromFuture(Future<? extends T> future, long j, TimeUnit timeUnit) {
        ObjectHelper.requireNonNull(future, "future is null");
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        C1632820sU1 c1632820sU1 = new C1632820sU1(future, j, timeUnit);
        RxJavaPlugins.onAssembly(c1632820sU1);
        return c1632820sU1;
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<T> timeout(long j, TimeUnit timeUnit, ObservableSource<? extends T> observableSource) {
        ObjectHelper.requireNonNull(observableSource, "other is null");
        return timeout0(j, timeUnit, observableSource, Schedulers.computation());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> merge(ObservableSource<? extends T> observableSource, ObservableSource<? extends T> observableSource2, ObservableSource<? extends T> observableSource3) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        ObjectHelper.requireNonNull(observableSource3, "source3 is null");
        return fromArray(observableSource, observableSource2, observableSource3).flatMap(Functions.identity(), false, 3);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> mergeDelayError(ObservableSource<? extends T> observableSource, ObservableSource<? extends T> observableSource2, ObservableSource<? extends T> observableSource3) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        ObjectHelper.requireNonNull(observableSource3, "source3 is null");
        return fromArray(observableSource, observableSource2, observableSource3).flatMap(Functions.identity(), true, 3);
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<List<T>> buffer(long j, long j2, TimeUnit timeUnit) {
        return (Observable<List<T>>) buffer(j, j2, timeUnit, Schedulers.computation(), ArrayListSupplier.asCallable());
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> sample(long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObservableSampleTimed observableSampleTimed = new ObservableSampleTimed(this, j, timeUnit, scheduler, false);
        RxJavaPlugins.onAssembly(observableSampleTimed);
        return observableSampleTimed;
    }

    @SchedulerSupport("io.reactivex:trampoline")
    @CheckReturnValue
    public final Observable<T> takeLast(long j, long j2, TimeUnit timeUnit) {
        return takeLast(j, j2, timeUnit, Schedulers.trampoline(), false, bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U, V> Observable<T> timeout(ObservableSource<U> observableSource, Function<? super T, ? extends ObservableSource<V>> function, ObservableSource<? extends T> observableSource2) {
        ObjectHelper.requireNonNull(observableSource, "firstTimeoutIndicator is null");
        ObjectHelper.requireNonNull(observableSource2, "other is null");
        return timeout0(observableSource, function, observableSource2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport("none")
    @CheckReturnValue
    public final <T1, T2, R> Observable<R> withLatestFrom(ObservableSource<T1> observableSource, ObservableSource<T2> observableSource2, Function3<? super T, ? super T1, ? super T2, R> function3) {
        ObjectHelper.requireNonNull(observableSource, "o1 is null");
        ObjectHelper.requireNonNull(observableSource2, "o2 is null");
        ObjectHelper.requireNonNull(function3, "combiner is null");
        ObjectHelper.requireNonNull(function3, "f is null");
        return withLatestFrom((ObservableSource<?>[]) new ObservableSource[]{observableSource, observableSource2}, new C1630400sQ7(function3));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> flatMap(Function<? super T, ? extends ObservableSource<? extends R>> function, Function<? super Throwable, ? extends ObservableSource<? extends R>> function2, Callable<? extends ObservableSource<? extends R>> callable) {
        ObjectHelper.requireNonNull(function, "onNextMapper is null");
        ObjectHelper.requireNonNull(function2, "onErrorMapper is null");
        ObjectHelper.requireNonNull(callable, "onCompleteSupplier is null");
        return merge(new C1629060sNx(this, function, function2, callable));
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<Observable<T>> window(long j, TimeUnit timeUnit, long j2) {
        return window(j, timeUnit, Schedulers.computation(), j2, false);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> mergeDelayError(Iterable<? extends ObservableSource<? extends T>> iterable, int i, int i2) {
        return fromIterable(iterable).flatMap(Functions.identity(), true, i, i2);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<List<T>> buffer(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return (Observable<List<T>>) buffer(j, timeUnit, scheduler, UserPublishActiveness.INVALID_VALUE, ArrayListSupplier.asCallable(), false);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> merge(Iterable<? extends ObservableSource<? extends T>> iterable, int i, int i2) {
        return fromIterable(iterable).flatMap(Functions.identity(), false, i, i2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> flatMap(Function<? super T, ? extends ObservableSource<? extends R>> function, boolean z, int i) {
        return flatMap(function, z, i, bufferSize());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U, R> Observable<R> zipWith(ObservableSource<? extends U> observableSource, BiFunction<? super T, ? super U, ? extends R> biFunction, boolean z, int i) {
        return zip(this, observableSource, biFunction, z, i);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U, R> Observable<R> flatMap(Function<? super T, ? extends ObservableSource<? extends U>> function, BiFunction<? super T, ? super U, ? extends R> biFunction, boolean z, int i) {
        return flatMap(function, biFunction, z, i, bufferSize());
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> skipLast(long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        return skipLast(j, timeUnit, scheduler, z, bufferSize());
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> takeLast(long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        return takeLast(j, timeUnit, scheduler, z, bufferSize());
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<Observable<T>> window(long j, long j2, TimeUnit timeUnit, Scheduler scheduler) {
        return window(j, j2, timeUnit, scheduler, bufferSize());
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public static Observable<Long> interval(long j, long j2, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObservableInterval observableInterval = new ObservableInterval(Math.max(0L, j), Math.max(0L, j2), timeUnit, scheduler);
        RxJavaPlugins.onAssembly(observableInterval);
        return observableInterval;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Single<Boolean> sequenceEqual(ObservableSource<? extends T> observableSource, ObservableSource<? extends T> observableSource2, BiPredicate<? super T, ? super T> biPredicate, int i) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        ObjectHelper.requireNonNull(biPredicate, "isEqual is null");
        ObjectHelper.LIZIZ(i, "bufferSize");
        return new ObservableSequenceEqualSingle(observableSource, observableSource2, biPredicate, i);
    }

    private Observable<T> timeout0(long j, TimeUnit timeUnit, ObservableSource<? extends T> observableSource, Scheduler scheduler) {
        ObjectHelper.requireNonNull(timeUnit, "timeUnit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObservableTimeoutTimed observableTimeoutTimed = new ObservableTimeoutTimed(this, j, timeUnit, scheduler, observableSource);
        RxJavaPlugins.onAssembly(observableTimeoutTimed);
        return observableTimeoutTimed;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, D> Observable<T> using(Callable<? extends D> callable, Function<? super D, ? extends ObservableSource<? extends T>> function, Consumer<? super D> consumer, boolean z) {
        ObjectHelper.requireNonNull(callable, "resourceSupplier is null");
        ObjectHelper.requireNonNull(function, "sourceSupplier is null");
        ObjectHelper.requireNonNull(consumer, "disposer is null");
        ObservableUsing observableUsing = new ObservableUsing(callable, function, consumer, z);
        RxJavaPlugins.onAssembly(observableUsing);
        return observableUsing;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, R> Observable<R> zipArray(Function<? super Object[], ? extends R> function, boolean z, int i, ObservableSource<? extends T>... observableSourceArr) {
        if (observableSourceArr.length == 0) {
            return empty();
        }
        ObjectHelper.requireNonNull(function, "zipper is null");
        ObjectHelper.LIZIZ(i, "bufferSize");
        ObservableZip observableZip = new ObservableZip(observableSourceArr, null, function, i, z);
        RxJavaPlugins.onAssembly(observableZip);
        return observableZip;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, R> Observable<R> zipIterable(Iterable<? extends ObservableSource<? extends T>> iterable, Function<? super Object[], ? extends R> function, boolean z, int i) {
        ObjectHelper.requireNonNull(function, "zipper is null");
        ObjectHelper.requireNonNull(iterable, "sources is null");
        ObjectHelper.LIZIZ(i, "bufferSize");
        ObservableZip observableZip = new ObservableZip(null, iterable, function, i, z);
        RxJavaPlugins.onAssembly(observableZip);
        return observableZip;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <K, V> Observable<AbstractC359310Dw6<K, V>> groupBy(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, boolean z, int i) {
        ObjectHelper.requireNonNull(function, "keySelector is null");
        ObjectHelper.requireNonNull(function2, "valueSelector is null");
        ObjectHelper.LIZIZ(i, "bufferSize");
        ObservableGroupBy observableGroupBy = new ObservableGroupBy(this, function, function2, i, z);
        RxJavaPlugins.onAssembly(observableGroupBy);
        return observableGroupBy;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <TRight, TLeftEnd, TRightEnd, R> Observable<R> groupJoin(ObservableSource<? extends TRight> observableSource, Function<? super T, ? extends ObservableSource<TLeftEnd>> function, Function<? super TRight, ? extends ObservableSource<TRightEnd>> function2, BiFunction<? super T, ? super Observable<TRight>, ? extends R> biFunction) {
        ObjectHelper.requireNonNull(observableSource, "other is null");
        ObjectHelper.requireNonNull(function, "leftEnd is null");
        ObjectHelper.requireNonNull(function2, "rightEnd is null");
        ObjectHelper.requireNonNull(biFunction, "resultSelector is null");
        ObservableGroupJoin observableGroupJoin = new ObservableGroupJoin(this, observableSource, function, function2, biFunction);
        RxJavaPlugins.onAssembly(observableGroupJoin);
        return observableGroupJoin;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <TRight, TLeftEnd, TRightEnd, R> Observable<R> join(ObservableSource<? extends TRight> observableSource, Function<? super T, ? extends ObservableSource<TLeftEnd>> function, Function<? super TRight, ? extends ObservableSource<TRightEnd>> function2, BiFunction<? super T, ? super TRight, ? extends R> biFunction) {
        ObjectHelper.requireNonNull(observableSource, "other is null");
        ObjectHelper.requireNonNull(function, "leftEnd is null");
        ObjectHelper.requireNonNull(function2, "rightEnd is null");
        ObjectHelper.requireNonNull(biFunction, "resultSelector is null");
        ObservableJoin observableJoin = new ObservableJoin(this, observableSource, function, function2, biFunction);
        RxJavaPlugins.onAssembly(observableJoin);
        return observableJoin;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Disposable subscribe(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action, Consumer<? super Disposable> consumer3) {
        ObjectHelper.requireNonNull(consumer, "onNext is null");
        ObjectHelper.requireNonNull(consumer2, "onError is null");
        ObjectHelper.requireNonNull(action, "onComplete is null");
        ObjectHelper.requireNonNull(consumer3, "onSubscribe is null");
        LambdaObserver lambdaObserver = new LambdaObserver(consumer, consumer2, action, consumer3);
        subscribe(lambdaObserver);
        return lambdaObserver;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport("none")
    @CheckReturnValue
    public final <K, V> Single<Map<K, Collection<V>>> toMultimap(final Function<? super T, ? extends K> function, final Function<? super T, ? extends V> function2, Callable<? extends Map<K, Collection<V>>> callable, final Function<? super K, ? extends Collection<? super V>> function3) {
        ObjectHelper.requireNonNull(function, "keySelector is null");
        ObjectHelper.requireNonNull(function2, "valueSelector is null");
        ObjectHelper.requireNonNull(callable, "mapSupplier is null");
        ObjectHelper.requireNonNull(function3, "collectionFactory is null");
        return (Single<Map<K, Collection<V>>>) collect(callable, new BiConsumer<Map<K, Collection<V>>, T>(function3, function2, function) { // from class: X.0sSH
            public final Function<? super K, ? extends Collection<? super V>> a;
            public final Function<? super T, ? extends V> b;
            public final Function<? super T, ? extends K> c;

            @Override // io.reactivex.functions.BiConsumer
            public final void accept(Object obj, Object obj2) {
                Map map = (Map) obj;
                K kApply = this.c.apply(obj2);
                Collection<? super V> collectionApply = (Collection) map.get(kApply);
                if (collectionApply == null) {
                    collectionApply = this.a.apply(kApply);
                    map.put(kApply, collectionApply);
                }
                collectionApply.add(this.b.apply(obj2));
            }

            {
                this.a = function3;
                this.b = function2;
                this.c = function;
            }
        });
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> concat(ObservableSource<? extends T> observableSource, ObservableSource<? extends T> observableSource2, ObservableSource<? extends T> observableSource3, ObservableSource<? extends T> observableSource4) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        ObjectHelper.requireNonNull(observableSource3, "source3 is null");
        ObjectHelper.requireNonNull(observableSource4, "source4 is null");
        return concatArray(observableSource, observableSource2, observableSource3, observableSource4);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public static <T> Observable<T> fromFuture(Future<? extends T> future, long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return fromFuture(future, j, timeUnit).subscribeOn(scheduler);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> concatMapEagerDelayError(Function<? super T, ? extends ObservableSource<? extends R>> function, int i, int i2, boolean z) {
        ErrorMode errorMode;
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObjectHelper.LIZIZ(i, "maxConcurrency");
        ObjectHelper.LIZIZ(i2, "prefetch");
        if (z) {
            errorMode = ErrorMode.END;
        } else {
            errorMode = ErrorMode.BOUNDARY;
        }
        ObservableConcatMapEager observableConcatMapEager = new ObservableConcatMapEager(this, function, errorMode, i, i2);
        RxJavaPlugins.onAssembly(observableConcatMapEager);
        return observableConcatMapEager;
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final <R> Observable<R> replay(Function<? super Observable<T>, ? extends ObservableSource<R>> function, int i, long j, TimeUnit timeUnit) {
        return replay(function, i, j, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> timeout(long j, TimeUnit timeUnit, Scheduler scheduler, ObservableSource<? extends T> observableSource) {
        ObjectHelper.requireNonNull(observableSource, "other is null");
        return timeout0(j, timeUnit, observableSource, scheduler);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport("none")
    @CheckReturnValue
    public final <T1, T2, T3, R> Observable<R> withLatestFrom(ObservableSource<T1> observableSource, ObservableSource<T2> observableSource2, ObservableSource<T3> observableSource3, Function4<? super T, ? super T1, ? super T2, ? super T3, R> function4) {
        ObjectHelper.requireNonNull(observableSource, "o1 is null");
        ObjectHelper.requireNonNull(observableSource2, "o2 is null");
        ObjectHelper.requireNonNull(observableSource3, "o3 is null");
        ObjectHelper.requireNonNull(function4, "combiner is null");
        ObjectHelper.requireNonNull(function4, "f is null");
        return withLatestFrom((ObservableSource<?>[]) new ObservableSource[]{observableSource, observableSource2, observableSource3}, new C1631000sR5(function4));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, T3, R> Observable<R> combineLatest(ObservableSource<? extends T1> observableSource, ObservableSource<? extends T2> observableSource2, ObservableSource<? extends T3> observableSource3, Function3<? super T1, ? super T2, ? super T3, ? extends R> function3) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        ObjectHelper.requireNonNull(observableSource3, "source3 is null");
        ObjectHelper.requireNonNull(function3, "f is null");
        return combineLatest(new C1630400sQ7(function3), bufferSize(), observableSource, observableSource2, observableSource3);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    private Observable<T> doOnEach(final Consumer<? super T> consumer, final Consumer<? super Throwable> consumer2, final Action action, final Action action2) {
        ObjectHelper.requireNonNull(consumer, "onNext is null");
        ObjectHelper.requireNonNull(consumer2, "onError is null");
        ObjectHelper.requireNonNull(action, "onComplete is null");
        ObjectHelper.requireNonNull(action2, "onAfterTerminate is null");
        AbstractObservableWithUpstream<T, T> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, T>(this, consumer, consumer2, action, action2) { // from class: X.0sO8
            public final Consumer<? super T> a;
            public final Consumer<? super Throwable> b;
            public final Action c;
            public final Action d;

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super T> observer) {
                this.source.subscribe(new C1629160sO7(observer, this.a, this.b, this.c, this.d));
            }

            {
                this.a = consumer;
                this.b = consumer2;
                this.c = action;
                this.d = action2;
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> merge(ObservableSource<? extends T> observableSource, ObservableSource<? extends T> observableSource2, ObservableSource<? extends T> observableSource3, ObservableSource<? extends T> observableSource4) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        ObjectHelper.requireNonNull(observableSource3, "source3 is null");
        ObjectHelper.requireNonNull(observableSource4, "source4 is null");
        return fromArray(observableSource, observableSource2, observableSource3, observableSource4).flatMap(Functions.identity(), false, 4);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> mergeDelayError(ObservableSource<? extends T> observableSource, ObservableSource<? extends T> observableSource2, ObservableSource<? extends T> observableSource3, ObservableSource<? extends T> observableSource4) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        ObjectHelper.requireNonNull(observableSource3, "source3 is null");
        ObjectHelper.requireNonNull(observableSource4, "source4 is null");
        return fromArray(observableSource, observableSource2, observableSource3, observableSource4).flatMap(Functions.identity(), true, 4);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<List<T>> buffer(long j, long j2, TimeUnit timeUnit, Scheduler scheduler) {
        return (Observable<List<T>>) buffer(j, j2, timeUnit, scheduler, ArrayListSupplier.asCallable());
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> sample(long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObservableSampleTimed observableSampleTimed = new ObservableSampleTimed(this, j, timeUnit, scheduler, z);
        RxJavaPlugins.onAssembly(observableSampleTimed);
        return observableSampleTimed;
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> throttleLatest(long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObservableThrottleLatest observableThrottleLatest = new ObservableThrottleLatest(this, j, timeUnit, scheduler, z);
        RxJavaPlugins.onAssembly(observableThrottleLatest);
        return observableThrottleLatest;
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> delay(final long j, final TimeUnit timeUnit, final Scheduler scheduler, final boolean z) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        AbstractObservableWithUpstream<T, T> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, T>(this, j, timeUnit, scheduler, z) { // from class: X.0sU2
            public final long a;
            public final TimeUnit b;
            public final Scheduler c;
            public final boolean d;

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super T> observer) {
                Observer<? super T> c1633020sUL = observer;
                if (!this.d) {
                    c1633020sUL = new C1633020sUL(c1633020sUL);
                }
                this.source.subscribe(new C1633270sUk(c1633020sUL, this.a, this.b, this.c.createWorker(), this.d));
            }

            {
                this.a = j;
                this.b = timeUnit;
                this.c = scheduler;
                this.d = z;
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> flatMap(Function<? super T, ? extends ObservableSource<? extends R>> function, Function<Throwable, ? extends ObservableSource<? extends R>> function2, Callable<? extends ObservableSource<? extends R>> callable, int i) {
        ObjectHelper.requireNonNull(function, "onNextMapper is null");
        ObjectHelper.requireNonNull(function2, "onErrorMapper is null");
        ObjectHelper.requireNonNull(callable, "onCompleteSupplier is null");
        return merge(new C1629060sNx(this, function, function2, callable), i);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> takeLast(long j, long j2, TimeUnit timeUnit, Scheduler scheduler) {
        return takeLast(j, j2, timeUnit, scheduler, false, bufferSize());
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<Observable<T>> window(long j, TimeUnit timeUnit, long j2, boolean z) {
        return window(j, timeUnit, Schedulers.computation(), j2, z);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<List<T>> buffer(long j, TimeUnit timeUnit, Scheduler scheduler, int i) {
        return (Observable<List<T>>) buffer(j, timeUnit, scheduler, i, ArrayListSupplier.asCallable(), false);
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public static Observable<Long> intervalRange(long j, long j2, long j3, long j4, TimeUnit timeUnit) {
        return intervalRange(j, j2, j3, j4, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, T3, T4, R> Observable<R> zip(ObservableSource<? extends T1> observableSource, ObservableSource<? extends T2> observableSource2, ObservableSource<? extends T3> observableSource3, ObservableSource<? extends T4> observableSource4, Function4<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> function4) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        ObjectHelper.requireNonNull(observableSource3, "source3 is null");
        ObjectHelper.requireNonNull(observableSource4, "source4 is null");
        ObjectHelper.requireNonNull(function4, "f is null");
        return zipArray(new C1631000sR5(function4), false, bufferSize(), observableSource, observableSource2, observableSource3, observableSource4);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<Observable<T>> window(long j, TimeUnit timeUnit, Scheduler scheduler, long j2, boolean z) {
        return window(j, timeUnit, scheduler, j2, z, bufferSize());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport("none")
    @CheckReturnValue
    public final <T1, T2, T3, T4, R> Observable<R> withLatestFrom(ObservableSource<T1> observableSource, ObservableSource<T2> observableSource2, ObservableSource<T3> observableSource3, ObservableSource<T4> observableSource4, Function5<? super T, ? super T1, ? super T2, ? super T3, ? super T4, R> function5) {
        ObjectHelper.requireNonNull(observableSource, "o1 is null");
        ObjectHelper.requireNonNull(observableSource2, "o2 is null");
        ObjectHelper.requireNonNull(observableSource3, "o3 is null");
        ObjectHelper.requireNonNull(observableSource4, "o4 is null");
        ObjectHelper.requireNonNull(function5, "combiner is null");
        ObjectHelper.requireNonNull(function5, "f is null");
        return withLatestFrom((ObservableSource<?>[]) new ObservableSource[]{observableSource, observableSource2, observableSource3, observableSource4}, new C1630960sR1(function5));
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> skipLast(long j, TimeUnit timeUnit, Scheduler scheduler, boolean z, int i) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObjectHelper.LIZIZ(i, "bufferSize");
        ObservableSkipLastTimed observableSkipLastTimed = new ObservableSkipLastTimed(this, j, timeUnit, scheduler, i << 1, z);
        RxJavaPlugins.onAssembly(observableSkipLastTimed);
        return observableSkipLastTimed;
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> takeLast(long j, TimeUnit timeUnit, Scheduler scheduler, boolean z, int i) {
        return takeLast(Long.MAX_VALUE, j, timeUnit, scheduler, z, i);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U, R> Observable<R> flatMap(final Function<? super T, ? extends ObservableSource<? extends U>> function, final BiFunction<? super T, ? super U, ? extends R> biFunction, boolean z, int i, int i2) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObjectHelper.requireNonNull(biFunction, "combiner is null");
        return flatMap(new Function<T, ObservableSource<R>>(function, biFunction) { // from class: X.0sSJ
            public final BiFunction<? super T, ? super U, ? extends R> a;
            public final Function<? super T, ? extends ObservableSource<? extends U>> b;

            @Override // io.reactivex.functions.Function
            public final Object apply(final Object obj) {
                ObservableSource<? extends U> observableSourceApply = this.b.apply(obj);
                ObjectHelper.requireNonNull(observableSourceApply, "The mapper returned a null ObservableSource");
                final BiFunction<? super T, ? super U, ? extends R> biFunction2 = this.a;
                return new C1632420sTN(observableSourceApply, new Function<U, R>(obj, biFunction2) { // from class: X.0sSl
                    public final BiFunction<? super T, ? super U, ? extends R> a;
                    public final T b;

                    @Override // io.reactivex.functions.Function
                    public final R apply(U u) {
                        return this.a.apply(this.b, u);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.a = biFunction2;
                        this.b = obj;
                    }
                });
            }

            {
                this.a = biFunction;
                this.b = function;
            }
        }, z, i, i2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> just(T t2, T t3, T t4, T t5, T t6) {
        ObjectHelper.requireNonNull(t2, "The first item is null");
        ObjectHelper.requireNonNull(t3, "The second item is null");
        ObjectHelper.requireNonNull(t4, "The third item is null");
        ObjectHelper.requireNonNull(t5, "The fourth item is null");
        ObjectHelper.requireNonNull(t6, "The fifth item is null");
        return fromArray(t2, t3, t4, t5, t6);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, R> Observable<R> combineLatest(ObservableSource<? extends T1> observableSource, ObservableSource<? extends T2> observableSource2, ObservableSource<? extends T3> observableSource3, ObservableSource<? extends T4> observableSource4, ObservableSource<? extends T5> observableSource5, Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> function5) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        ObjectHelper.requireNonNull(observableSource3, "source3 is null");
        ObjectHelper.requireNonNull(observableSource4, "source4 is null");
        ObjectHelper.requireNonNull(observableSource5, "source5 is null");
        ObjectHelper.requireNonNull(function5, "f is null");
        return combineLatest(new C1630960sR1(function5), bufferSize(), observableSource, observableSource2, observableSource3, observableSource4, observableSource5);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public static Observable<Long> intervalRange(long j, long j2, long j3, long j4, TimeUnit timeUnit, Scheduler scheduler) {
        if (j2 >= 0) {
            if (j2 == 0) {
                return empty().delay(j3, timeUnit, scheduler);
            }
            long j5 = j + (j2 - 1);
            if (j > 0 && j5 < 0) {
                throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
            }
            ObjectHelper.requireNonNull(timeUnit, "unit is null");
            ObjectHelper.requireNonNull(scheduler, "scheduler is null");
            ObservableIntervalRange observableIntervalRange = new ObservableIntervalRange(j, j5, Math.max(0L, j3), Math.max(0L, j4), timeUnit, scheduler);
            RxJavaPlugins.onAssembly(observableIntervalRange);
            return observableIntervalRange;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("count >= 0 required but it was ");
        sb.append(j2);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, R> Observable<R> zip(ObservableSource<? extends T1> observableSource, ObservableSource<? extends T2> observableSource2, ObservableSource<? extends T3> observableSource3, ObservableSource<? extends T4> observableSource4, ObservableSource<? extends T5> observableSource5, Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> function5) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        ObjectHelper.requireNonNull(observableSource3, "source3 is null");
        ObjectHelper.requireNonNull(observableSource4, "source4 is null");
        ObjectHelper.requireNonNull(observableSource5, "source5 is null");
        ObjectHelper.requireNonNull(function5, "f is null");
        return zipArray(new C1630960sR1(function5), false, bufferSize(), observableSource, observableSource2, observableSource3, observableSource4, observableSource5);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> just(T t2, T t3, T t4, T t5, T t6, T t7) {
        ObjectHelper.requireNonNull(t2, "The first item is null");
        ObjectHelper.requireNonNull(t3, "The second item is null");
        ObjectHelper.requireNonNull(t4, "The third item is null");
        ObjectHelper.requireNonNull(t5, "The fourth item is null");
        ObjectHelper.requireNonNull(t6, "The fifth item is null");
        ObjectHelper.requireNonNull(t7, "The sixth item is null");
        return fromArray(t2, t3, t4, t5, t6, t7);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<T> takeLast(long j, long j2, TimeUnit timeUnit, Scheduler scheduler, boolean z, int i) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObjectHelper.LIZIZ(i, "bufferSize");
        if (j >= 0) {
            ObservableTakeLastTimed observableTakeLastTimed = new ObservableTakeLastTimed(this, j, j2, timeUnit, scheduler, i, z);
            RxJavaPlugins.onAssembly(observableTakeLastTimed);
            return observableTakeLastTimed;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("count >= 0 required but it was ");
        sb.append(j);
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> just(T t2, T t3, T t4, T t5, T t6, T t7, T t8) {
        ObjectHelper.requireNonNull(t2, "The first item is null");
        ObjectHelper.requireNonNull(t3, "The second item is null");
        ObjectHelper.requireNonNull(t4, "The third item is null");
        ObjectHelper.requireNonNull(t5, "The fourth item is null");
        ObjectHelper.requireNonNull(t6, "The fifth item is null");
        ObjectHelper.requireNonNull(t7, "The sixth item is null");
        ObjectHelper.requireNonNull(t8, "The seventh item is null");
        return fromArray(t2, t3, t4, t5, t6, t7, t8);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, R> Observable<R> combineLatest(ObservableSource<? extends T1> observableSource, ObservableSource<? extends T2> observableSource2, ObservableSource<? extends T3> observableSource3, ObservableSource<? extends T4> observableSource4, ObservableSource<? extends T5> observableSource5, ObservableSource<? extends T6> observableSource6, InterfaceC1631210sRQ<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> interfaceC1631210sRQ) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        ObjectHelper.requireNonNull(observableSource3, "source3 is null");
        ObjectHelper.requireNonNull(observableSource4, "source4 is null");
        ObjectHelper.requireNonNull(observableSource5, "source5 is null");
        ObjectHelper.requireNonNull(observableSource6, "source6 is null");
        ObjectHelper.requireNonNull(null, "f is null");
        return combineLatest(new C1631010sR6(), bufferSize(), observableSource, observableSource2, observableSource3, observableSource4, observableSource5, observableSource6);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, R> Observable<R> zip(ObservableSource<? extends T1> observableSource, ObservableSource<? extends T2> observableSource2, ObservableSource<? extends T3> observableSource3, ObservableSource<? extends T4> observableSource4, ObservableSource<? extends T5> observableSource5, ObservableSource<? extends T6> observableSource6, InterfaceC1631210sRQ<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> interfaceC1631210sRQ) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        ObjectHelper.requireNonNull(observableSource3, "source3 is null");
        ObjectHelper.requireNonNull(observableSource4, "source4 is null");
        ObjectHelper.requireNonNull(observableSource5, "source5 is null");
        ObjectHelper.requireNonNull(observableSource6, "source6 is null");
        ObjectHelper.requireNonNull(null, "f is null");
        return zipArray(new C1631010sR6(), false, bufferSize(), observableSource, observableSource2, observableSource3, observableSource4, observableSource5, observableSource6);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, R> Observable<R> zip(ObservableSource<? extends T1> observableSource, ObservableSource<? extends T2> observableSource2, ObservableSource<? extends T3> observableSource3, ObservableSource<? extends T4> observableSource4, ObservableSource<? extends T5> observableSource5, ObservableSource<? extends T6> observableSource6, ObservableSource<? extends T7> observableSource7, Function7<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> function7) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        ObjectHelper.requireNonNull(observableSource3, "source3 is null");
        ObjectHelper.requireNonNull(observableSource4, "source4 is null");
        ObjectHelper.requireNonNull(observableSource5, "source5 is null");
        ObjectHelper.requireNonNull(observableSource6, "source6 is null");
        ObjectHelper.requireNonNull(observableSource7, "source7 is null");
        ObjectHelper.requireNonNull(function7, "f is null");
        return zipArray(new C1630930sQy(function7), false, bufferSize(), observableSource, observableSource2, observableSource3, observableSource4, observableSource5, observableSource6, observableSource7);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> just(T t2, T t3, T t4, T t5, T t6, T t7, T t8, T t9) {
        ObjectHelper.requireNonNull(t2, "The first item is null");
        ObjectHelper.requireNonNull(t3, "The second item is null");
        ObjectHelper.requireNonNull(t4, "The third item is null");
        ObjectHelper.requireNonNull(t5, "The fourth item is null");
        ObjectHelper.requireNonNull(t6, "The fifth item is null");
        ObjectHelper.requireNonNull(t7, "The sixth item is null");
        ObjectHelper.requireNonNull(t8, "The seventh item is null");
        ObjectHelper.requireNonNull(t9, "The eighth item is null");
        return fromArray(t2, t3, t4, t5, t6, t7, t8, t9);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, R> Observable<R> combineLatest(ObservableSource<? extends T1> observableSource, ObservableSource<? extends T2> observableSource2, ObservableSource<? extends T3> observableSource3, ObservableSource<? extends T4> observableSource4, ObservableSource<? extends T5> observableSource5, ObservableSource<? extends T6> observableSource6, ObservableSource<? extends T7> observableSource7, Function7<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> function7) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        ObjectHelper.requireNonNull(observableSource3, "source3 is null");
        ObjectHelper.requireNonNull(observableSource4, "source4 is null");
        ObjectHelper.requireNonNull(observableSource5, "source5 is null");
        ObjectHelper.requireNonNull(observableSource6, "source6 is null");
        ObjectHelper.requireNonNull(observableSource7, "source7 is null");
        ObjectHelper.requireNonNull(function7, "f is null");
        return combineLatest(new C1630930sQy(function7), bufferSize(), observableSource, observableSource2, observableSource3, observableSource4, observableSource5, observableSource6, observableSource7);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> just(T t2, T t3, T t4, T t5, T t6, T t7, T t8, T t9, T t10) {
        ObjectHelper.requireNonNull(t2, "The first item is null");
        ObjectHelper.requireNonNull(t3, "The second item is null");
        ObjectHelper.requireNonNull(t4, "The third item is null");
        ObjectHelper.requireNonNull(t5, "The fourth item is null");
        ObjectHelper.requireNonNull(t6, "The fifth item is null");
        ObjectHelper.requireNonNull(t7, "The sixth item is null");
        ObjectHelper.requireNonNull(t8, "The seventh item is null");
        ObjectHelper.requireNonNull(t9, "The eighth item is null");
        ObjectHelper.requireNonNull(t10, "The ninth item is null");
        return fromArray(t2, t3, t4, t5, t6, t7, t8, t9, t10);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> Observable<R> combineLatest(ObservableSource<? extends T1> observableSource, ObservableSource<? extends T2> observableSource2, ObservableSource<? extends T3> observableSource3, ObservableSource<? extends T4> observableSource4, ObservableSource<? extends T5> observableSource5, ObservableSource<? extends T6> observableSource6, ObservableSource<? extends T7> observableSource7, ObservableSource<? extends T8> observableSource8, InterfaceC1631200sRP<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> interfaceC1631200sRP) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        ObjectHelper.requireNonNull(observableSource3, "source3 is null");
        ObjectHelper.requireNonNull(observableSource4, "source4 is null");
        ObjectHelper.requireNonNull(observableSource5, "source5 is null");
        ObjectHelper.requireNonNull(observableSource6, "source6 is null");
        ObjectHelper.requireNonNull(observableSource7, "source7 is null");
        ObjectHelper.requireNonNull(observableSource8, "source8 is null");
        ObjectHelper.requireNonNull(null, "f is null");
        return combineLatest(new C1630950sR0(), bufferSize(), observableSource, observableSource2, observableSource3, observableSource4, observableSource5, observableSource6, observableSource7, observableSource8);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> Observable<R> zip(ObservableSource<? extends T1> observableSource, ObservableSource<? extends T2> observableSource2, ObservableSource<? extends T3> observableSource3, ObservableSource<? extends T4> observableSource4, ObservableSource<? extends T5> observableSource5, ObservableSource<? extends T6> observableSource6, ObservableSource<? extends T7> observableSource7, ObservableSource<? extends T8> observableSource8, InterfaceC1631200sRP<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> interfaceC1631200sRP) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        ObjectHelper.requireNonNull(observableSource3, "source3 is null");
        ObjectHelper.requireNonNull(observableSource4, "source4 is null");
        ObjectHelper.requireNonNull(observableSource5, "source5 is null");
        ObjectHelper.requireNonNull(observableSource6, "source6 is null");
        ObjectHelper.requireNonNull(observableSource7, "source7 is null");
        ObjectHelper.requireNonNull(observableSource8, "source8 is null");
        ObjectHelper.requireNonNull(null, "f is null");
        return zipArray(new C1630950sR0(), false, bufferSize(), observableSource, observableSource2, observableSource3, observableSource4, observableSource5, observableSource6, observableSource7, observableSource8);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> just(T t2, T t3, T t4, T t5, T t6, T t7, T t8, T t9, T t10, T t11) {
        ObjectHelper.requireNonNull(t2, "The first item is null");
        ObjectHelper.requireNonNull(t3, "The second item is null");
        ObjectHelper.requireNonNull(t4, "The third item is null");
        ObjectHelper.requireNonNull(t5, "The fourth item is null");
        ObjectHelper.requireNonNull(t6, "The fifth item is null");
        ObjectHelper.requireNonNull(t7, "The sixth item is null");
        ObjectHelper.requireNonNull(t8, "The seventh item is null");
        ObjectHelper.requireNonNull(t9, "The eighth item is null");
        ObjectHelper.requireNonNull(t10, "The ninth item is null");
        ObjectHelper.requireNonNull(t11, "The tenth item is null");
        return fromArray(t2, t3, t4, t5, t6, t7, t8, t9, t10, t11);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> Observable<R> combineLatest(ObservableSource<? extends T1> observableSource, ObservableSource<? extends T2> observableSource2, ObservableSource<? extends T3> observableSource3, ObservableSource<? extends T4> observableSource4, ObservableSource<? extends T5> observableSource5, ObservableSource<? extends T6> observableSource6, ObservableSource<? extends T7> observableSource7, ObservableSource<? extends T8> observableSource8, ObservableSource<? extends T9> observableSource9, InterfaceC1631190sRO<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> interfaceC1631190sRO) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        ObjectHelper.requireNonNull(observableSource3, "source3 is null");
        ObjectHelper.requireNonNull(observableSource4, "source4 is null");
        ObjectHelper.requireNonNull(observableSource5, "source5 is null");
        ObjectHelper.requireNonNull(observableSource6, "source6 is null");
        ObjectHelper.requireNonNull(observableSource7, "source7 is null");
        ObjectHelper.requireNonNull(observableSource8, "source8 is null");
        ObjectHelper.requireNonNull(observableSource9, "source9 is null");
        ObjectHelper.requireNonNull(null, "f is null");
        return combineLatest(new C1630940sQz(), bufferSize(), observableSource, observableSource2, observableSource3, observableSource4, observableSource5, observableSource6, observableSource7, observableSource8, observableSource9);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> Observable<R> zip(ObservableSource<? extends T1> observableSource, ObservableSource<? extends T2> observableSource2, ObservableSource<? extends T3> observableSource3, ObservableSource<? extends T4> observableSource4, ObservableSource<? extends T5> observableSource5, ObservableSource<? extends T6> observableSource6, ObservableSource<? extends T7> observableSource7, ObservableSource<? extends T8> observableSource8, ObservableSource<? extends T9> observableSource9, InterfaceC1631190sRO<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> interfaceC1631190sRO) {
        ObjectHelper.requireNonNull(observableSource, "source1 is null");
        ObjectHelper.requireNonNull(observableSource2, "source2 is null");
        ObjectHelper.requireNonNull(observableSource3, "source3 is null");
        ObjectHelper.requireNonNull(observableSource4, "source4 is null");
        ObjectHelper.requireNonNull(observableSource5, "source5 is null");
        ObjectHelper.requireNonNull(observableSource6, "source6 is null");
        ObjectHelper.requireNonNull(observableSource7, "source7 is null");
        ObjectHelper.requireNonNull(observableSource8, "source8 is null");
        ObjectHelper.requireNonNull(observableSource9, "source9 is null");
        ObjectHelper.requireNonNull(null, "f is null");
        return zipArray(new C1630940sQz(), false, bufferSize(), observableSource, observableSource2, observableSource3, observableSource4, observableSource5, observableSource6, observableSource7, observableSource8, observableSource9);
    }
}
