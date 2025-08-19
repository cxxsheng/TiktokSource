package io.reactivex;

import X.C1628790sNW;
import X.C1628920sNj;
import X.C1628960sNn;
import X.C1629640sOt;
import X.C1629970sPQ;
import X.C1630010sPU;
import X.C1630350sQ2;
import X.C1630400sQ7;
import X.C1630530sQK;
import X.C1630860sQr;
import X.C1630930sQy;
import X.C1630940sQz;
import X.C1630950sR0;
import X.C1630960sR1;
import X.C1631000sR5;
import X.C1631010sR6;
import X.C1631030sR8;
import X.C1631070sRC;
import X.C1631100sRF;
import X.C1631120sRH;
import X.C1631130sRI;
import X.C1631350sRe;
import X.C1631820sSP;
import X.C1631900sSX;
import X.C1632350sTG;
import X.C1632950sUE;
import X.C19882812k3;
import X.CallableC1630120sPf;
import X.FutureC1631610sS4;
import X.InterfaceC1358750lLy;
import X.InterfaceC1629530sOi;
import X.InterfaceC1630900sQv;
import X.InterfaceC1631190sRO;
import X.InterfaceC1631200sRP;
import X.InterfaceC1631210sRQ;
import X.InterfaceC1631310sRa;
import X.InterfaceC1632220sT3;
import X.InterfaceC293430BVi;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.annotations.BackpressureKind;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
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
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BiConsumerSingleObserver;
import io.reactivex.internal.observers.BlockingMultiObserver;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.operators.flowable.FlowableConcatMap;
import io.reactivex.internal.operators.flowable.FlowableRepeatUntil;
import io.reactivex.internal.operators.flowable.FlowableRepeatWhen;
import io.reactivex.internal.operators.flowable.FlowableRetryBiPredicate;
import io.reactivex.internal.operators.flowable.FlowableRetryWhen;
import io.reactivex.internal.operators.mixed.SingleFlatMapObservable;
import io.reactivex.internal.operators.observable.ObservableConcatMap;
import io.reactivex.internal.operators.single.SingleCache;
import io.reactivex.internal.operators.single.SingleCreate;
import io.reactivex.internal.operators.single.SingleDelayWithCompletable;
import io.reactivex.internal.operators.single.SingleDelayWithObservable;
import io.reactivex.internal.operators.single.SingleDelayWithPublisher;
import io.reactivex.internal.operators.single.SingleDelayWithSingle;
import io.reactivex.internal.operators.single.SingleDoFinally;
import io.reactivex.internal.operators.single.SingleDoOnDispose;
import io.reactivex.internal.operators.single.SingleFlatMap;
import io.reactivex.internal.operators.single.SingleFlatMapCompletable;
import io.reactivex.internal.operators.single.SingleFlatMapIterableFlowable;
import io.reactivex.internal.operators.single.SingleFlatMapIterableObservable;
import io.reactivex.internal.operators.single.SingleFlatMapMaybe;
import io.reactivex.internal.operators.single.SingleFlatMapPublisher;
import io.reactivex.internal.operators.single.SingleInternalHelper;
import io.reactivex.internal.operators.single.SingleObserveOn;
import io.reactivex.internal.operators.single.SingleResumeNext;
import io.reactivex.internal.operators.single.SingleSubscribeOn;
import io.reactivex.internal.operators.single.SingleTakeUntil;
import io.reactivex.internal.operators.single.SingleTimeout;
import io.reactivex.internal.operators.single.SingleTimer;
import io.reactivex.internal.operators.single.SingleToFlowable;
import io.reactivex.internal.operators.single.SingleToObservable;
import io.reactivex.internal.operators.single.SingleUnsubscribeOn;
import io.reactivex.internal.operators.single.SingleUsing;
import io.reactivex.internal.operators.single.SingleZipArray;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.TestObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;

/* loaded from: classes27.dex */
public abstract class Single<T> implements SingleSource<T> {
    public abstract void subscribeActual(SingleObserver<? super T> singleObserver);

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Single<T> never() {
        return new Single<Object>() { // from class: X.0sNh
            @Override // io.reactivex.Single
            public final void subscribeActual(SingleObserver<? super Object> singleObserver) {
                singleObserver.onSubscribe(EmptyDisposable.NEVER);
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, T3, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, SingleSource<? extends T3> singleSource3, Function3<? super T1, ? super T2, ? super T3, ? extends R> function3) {
        ObjectHelper.requireNonNull(singleSource, "source1 is null");
        ObjectHelper.requireNonNull(singleSource2, "source2 is null");
        ObjectHelper.requireNonNull(singleSource3, "source3 is null");
        ObjectHelper.requireNonNull(function3, "f is null");
        return zipArray(new C1630400sQ7(function3), singleSource, singleSource2, singleSource3);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> cache() {
        return new SingleCache(this);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> hide() {
        return new Single<T>(this) { // from class: X.0sNr
            public final SingleSource<? extends T> a;

            {
                this.a = this;
            }

            @Override // io.reactivex.Single
            public final void subscribeActual(SingleObserver<? super T> singleObserver) {
                this.a.subscribe(new C1628990sNq(singleObserver));
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable ignoreElement() {
        return new C1631100sRF(this);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<C1631820sSP<T>> materialize() {
        return new Single<C1631820sSP<T>>(this) { // from class: X.0sRB
            public final Single<T> a;

            {
                this.a = this;
            }

            @Override // io.reactivex.Single
            public final void subscribeActual(SingleObserver<? super C1631820sSP<T>> singleObserver) throws Throwable {
                this.a.subscribe(new C1631330sRc(singleObserver));
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> onTerminateDetach() {
        return new Single<T>(this) { // from class: X.0sNp
            public final SingleSource<T> a;

            {
                this.a = this;
            }

            @Override // io.reactivex.Single
            public final void subscribeActual(SingleObserver<? super T> singleObserver) {
                this.a.subscribe(new C1628970sNo(singleObserver));
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable toCompletable() {
        return new C1631100sRF(this);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final T blockingGet() throws Throwable {
        BlockingMultiObserver blockingMultiObserver = new BlockingMultiObserver();
        subscribe(blockingMultiObserver);
        return (T) blockingMultiObserver.blockingGet();
    }

    @SchedulerSupport("none")
    public final Disposable subscribe() {
        return subscribe(Functions.LIZLLL, Functions.LJFF);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final TestObserver<T> test() throws Throwable {
        TestObserver<T> testObserver = new TestObserver<>();
        subscribe(testObserver);
        return testObserver;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Future<T> toFuture() throws Throwable {
        FutureC1631610sS4 futureC1631610sS4 = new FutureC1631610sS4();
        subscribeWith(futureC1631610sS4);
        return futureC1631610sS4;
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final Flowable<T> repeat() {
        return toFlowable().LJJIII(Long.MAX_VALUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final Flowable<T> toFlowable() {
        if (this instanceof InterfaceC1630900sQv) {
            return ((InterfaceC1630900sQv) this).LIZ();
        }
        return new SingleToFlowable(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport("none")
    @CheckReturnValue
    public final Maybe<T> toMaybe() {
        if (this instanceof InterfaceC1629530sOi) {
            return ((InterfaceC1629530sOi) this).LIZ();
        }
        return new Maybe<T>(this) { // from class: X.0sOd
            public final SingleSource<T> a;

            {
                this.a = this;
            }

            @Override // io.reactivex.Maybe
            public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
                this.a.subscribe(new C1629470sOc(interfaceC1629370sOS));
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> toObservable() {
        if (this instanceof InterfaceC1358750lLy) {
            return ((InterfaceC1358750lLy) this).LIZJ();
        }
        SingleToObservable singleToObservable = new SingleToObservable(this);
        RxJavaPlugins.onAssembly(singleToObservable);
        return singleToObservable;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> retry() {
        Flowable<T> flowable = toFlowable();
        flowable.getClass();
        return toSingle(flowable.LJJIIJ(Long.MAX_VALUE, Functions.LJII));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <E extends SingleObserver<? super T>> E subscribeWith(E e) throws Throwable {
        subscribe(e);
        return e;
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> concat(Publisher<? extends SingleSource<? extends T>> publisher) {
        return concat(publisher, 2);
    }

    public static <T> Single<T> toSingle(Flowable<T> flowable) {
        return new C1630860sQr(flowable);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final Flowable<T> concatWith(SingleSource<? extends T> singleSource) {
        return concat(this, singleSource);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final Flowable<T> mergeWith(SingleSource<? extends T> singleSource) {
        return merge(this, singleSource);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Disposable subscribe(Consumer<? super T> consumer) {
        return subscribe(consumer, Functions.LJFF);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Single<T> amb(Iterable<? extends SingleSource<? extends T>> iterable) {
        ObjectHelper.requireNonNull(iterable, "sources is null");
        return new C1628960sNn(null, iterable);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> concat(Iterable<? extends SingleSource<? extends T>> iterable) {
        return concat(Flowable.fromIterable(iterable));
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> concatArray(SingleSource<? extends T>... singleSourceArr) {
        return new FlowableConcatMap(Flowable.LJIIZILJ(singleSourceArr), SingleInternalHelper.LIZIZ(), ErrorMode.BOUNDARY);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> concatArrayEager(SingleSource<? extends T>... singleSourceArr) {
        return Flowable.LJIIZILJ(singleSourceArr).LJFF(SingleInternalHelper.LIZIZ());
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> concatEager(Iterable<? extends SingleSource<? extends T>> iterable) {
        return Flowable.fromIterable(iterable).LJFF(SingleInternalHelper.LIZIZ());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Single<T> create(SingleOnSubscribe<T> singleOnSubscribe) {
        ObjectHelper.requireNonNull(singleOnSubscribe, "source is null");
        return new SingleCreate(singleOnSubscribe);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Single<T> defer(final Callable<? extends SingleSource<? extends T>> callable) {
        ObjectHelper.requireNonNull(callable, "singleSupplier is null");
        return new Single<T>(callable) { // from class: X.0sNV
            public final Callable<? extends SingleSource<? extends T>> a;

            {
                this.a = callable;
            }

            @Override // io.reactivex.Single
            public final void subscribeActual(SingleObserver<? super T> singleObserver) throws Throwable {
                try {
                    SingleSource<? extends T> singleSourceCall = this.a.call();
                    ObjectHelper.requireNonNull(singleSourceCall, "The singleSupplier returned a null SingleSource");
                    singleSourceCall.subscribe(singleObserver);
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    EmptyDisposable.error(th, singleObserver);
                }
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Single<T> error(final Callable<? extends Throwable> callable) {
        ObjectHelper.requireNonNull(callable, "errorSupplier is null");
        return new Single<T>(callable) { // from class: X.0sNU
            public final Callable<? extends Throwable> a;

            {
                this.a = callable;
            }

            @Override // io.reactivex.Single
            public final void subscribeActual(SingleObserver<? super T> singleObserver) throws Throwable {
                try {
                    Throwable thCall = this.a.call();
                    ObjectHelper.requireNonNull(thCall, "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
                    th = thCall;
                } catch (Throwable th) {
                    th = th;
                    C19882812k3.LIZ(th);
                }
                EmptyDisposable.error(th, singleObserver);
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Single<T> fromCallable(final Callable<? extends T> callable) {
        ObjectHelper.requireNonNull(callable, "callable is null");
        return new Single<T>(callable) { // from class: X.0sNi
            public final Callable<? extends T> a;

            {
                this.a = callable;
            }

            @Override // io.reactivex.Single
            public final void subscribeActual(SingleObserver<? super T> singleObserver) throws Throwable {
                Disposable disposableEmpty = Disposables.empty();
                singleObserver.onSubscribe(disposableEmpty);
                if (disposableEmpty.isDisposed()) {
                    return;
                }
                try {
                    T tCall = this.a.call();
                    ObjectHelper.requireNonNull(tCall, "The callable returned a null value");
                    if (!disposableEmpty.isDisposed()) {
                        singleObserver.onSuccess(tCall);
                    }
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    if (!disposableEmpty.isDisposed()) {
                        singleObserver.onError(th);
                    } else {
                        RxJavaPlugins.LIZJ(th);
                    }
                }
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Single<T> fromObservable(ObservableSource<? extends T> observableSource) {
        ObjectHelper.requireNonNull(observableSource, "observableSource is null");
        return new C1629640sOt(observableSource, null);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @CheckReturnValue
    public static <T> Single<T> fromPublisher(final Publisher<? extends T> publisher) {
        ObjectHelper.requireNonNull(publisher, "publisher is null");
        return new Single<T>(publisher) { // from class: X.0sQm
            public final Publisher<? extends T> a;

            {
                this.a = publisher;
            }

            @Override // io.reactivex.Single
            public final void subscribeActual(SingleObserver<? super T> singleObserver) {
                this.a.subscribe(new C1630800sQl(singleObserver));
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Single<T> just(T t2) {
        ObjectHelper.requireNonNull(t2, "value is null");
        return new C1628920sNj(t2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Single<T> merge(SingleSource<? extends SingleSource<? extends T>> singleSource) {
        ObjectHelper.requireNonNull(singleSource, "source is null");
        return new SingleFlatMap(singleSource, Functions.identity());
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(Iterable<? extends SingleSource<? extends T>> iterable) {
        return mergeDelayError(Flowable.fromIterable(iterable));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> R as(InterfaceC293430BVi<T, ? extends R> interfaceC293430BVi) {
        ObjectHelper.requireNonNull(interfaceC293430BVi, "converter is null");
        return interfaceC293430BVi.apply(this);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U> Single<U> cast(Class<? extends U> cls) {
        ObjectHelper.requireNonNull(cls, "clazz is null");
        return (Single<U>) map(new C1631130sRI(cls));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Single<R> compose(SingleTransformer<? super T, ? extends R> singleTransformer) {
        ObjectHelper.requireNonNull(singleTransformer, "transformer is null");
        return wrap(singleTransformer.apply(this));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Maybe<R> dematerialize(final Function<? super T, C1631820sSP<R>> function) {
        ObjectHelper.requireNonNull(function, "selector is null");
        return new Maybe<R>(this, function) { // from class: X.0sR2
            public final Single<T> a;
            public final Function<? super T, C1631820sSP<R>> b;

            @Override // io.reactivex.Maybe
            public final void LJIILJJIL(InterfaceC1629370sOS<? super R> interfaceC1629370sOS) throws Throwable {
                this.a.subscribe(new C1630980sR3(interfaceC1629370sOS, this.b));
            }

            {
                this.a = this;
                this.b = function;
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> doAfterSuccess(final Consumer<? super T> consumer) {
        ObjectHelper.requireNonNull(consumer, "doAfterSuccess is null");
        return new Single<T>(this, consumer) { // from class: X.0sO2
            public final SingleSource<T> a;
            public final Consumer<? super T> b;

            @Override // io.reactivex.Single
            public final void subscribeActual(SingleObserver<? super T> singleObserver) {
                this.a.subscribe(new C1629100sO1(singleObserver, this.b));
            }

            {
                this.a = this;
                this.b = consumer;
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> doAfterTerminate(final Action action) {
        ObjectHelper.requireNonNull(action, "onAfterTerminate is null");
        return new Single<T>(this, action) { // from class: X.0sOA
            public final SingleSource<T> a;
            public final Action b;

            @Override // io.reactivex.Single
            public final void subscribeActual(SingleObserver<? super T> singleObserver) {
                this.a.subscribe(new C1629180sO9(singleObserver, this.b));
            }

            {
                this.a = this;
                this.b = action;
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> doFinally(Action action) {
        ObjectHelper.requireNonNull(action, "onFinally is null");
        return new SingleDoFinally(this, action);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> doOnDispose(Action action) {
        ObjectHelper.requireNonNull(action, "onDispose is null");
        return new SingleDoOnDispose(this, action);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> doOnError(Consumer<? super Throwable> consumer) {
        ObjectHelper.requireNonNull(consumer, "onError is null");
        return new C1629970sPQ(this, consumer);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> doOnEvent(BiConsumer<? super T, ? super Throwable> biConsumer) {
        ObjectHelper.requireNonNull(biConsumer, "onEvent is null");
        return new C1630350sQ2(this, biConsumer);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> doOnSubscribe(final Consumer<? super Disposable> consumer) {
        ObjectHelper.requireNonNull(consumer, "onSubscribe is null");
        return new Single<T>(this, consumer) { // from class: X.0sO4
            public final SingleSource<T> a;
            public final Consumer<? super Disposable> b;

            @Override // io.reactivex.Single
            public final void subscribeActual(SingleObserver<? super T> singleObserver) {
                this.a.subscribe(new SingleObserver<T>(singleObserver, this.b) { // from class: X.0sO3
                    public final SingleObserver<? super T> a;
                    public final Consumer<? super Disposable> b;
                    public boolean c;

                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable th) {
                        if (this.c) {
                            RxJavaPlugins.LIZJ(th);
                        } else {
                            this.a.onError(th);
                        }
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSuccess(T t2) {
                        if (this.c) {
                            return;
                        }
                        this.a.onSuccess(t2);
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable disposable) throws Throwable {
                        try {
                            this.b.accept(disposable);
                            this.a.onSubscribe(disposable);
                        } catch (Throwable th) {
                            C19882812k3.LIZ(th);
                            this.c = true;
                            disposable.dispose();
                            EmptyDisposable.error(th, this.a);
                        }
                    }

                    {
                        this.a = singleObserver;
                        this.b = consumer;
                    }
                });
            }

            {
                this.a = this;
                this.b = consumer;
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> doOnSuccess(Consumer<? super T> consumer) {
        ObjectHelper.requireNonNull(consumer, "onSuccess is null");
        return new C1631030sR8(this, consumer);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Maybe<T> filter(final Predicate<? super T> predicate) {
        ObjectHelper.requireNonNull(predicate, "predicate is null");
        return new Maybe<T>(this, predicate) { // from class: X.0sOV
            public final SingleSource<T> a;
            public final Predicate<? super T> b;

            @Override // io.reactivex.Maybe
            public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
                this.a.subscribe(new C1629390sOU(interfaceC1629370sOS, this.b));
            }

            {
                this.a = this;
                this.b = predicate;
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Single<R> flatMap(Function<? super T, ? extends SingleSource<? extends R>> function) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        return new SingleFlatMap(this, function);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable flatMapCompletable(Function<? super T, ? extends CompletableSource> function) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        return new SingleFlatMapCompletable(this, function);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Maybe<R> flatMapMaybe(Function<? super T, ? extends MaybeSource<? extends R>> function) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        return new SingleFlatMapMaybe(this, function);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Observable<R> flatMapObservable(Function<? super T, ? extends ObservableSource<? extends R>> function) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        SingleFlatMapObservable singleFlatMapObservable = new SingleFlatMapObservable(this, function);
        RxJavaPlugins.onAssembly(singleFlatMapObservable);
        return singleFlatMapObservable;
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final <R> Flowable<R> flatMapPublisher(Function<? super T, ? extends Publisher<? extends R>> function) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        return new SingleFlatMapPublisher(this, function);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final <U> Flowable<U> flattenAsFlowable(Function<? super T, ? extends Iterable<? extends U>> function) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        return new SingleFlatMapIterableFlowable(this, function);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U> Observable<U> flattenAsObservable(Function<? super T, ? extends Iterable<? extends U>> function) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        SingleFlatMapIterableObservable singleFlatMapIterableObservable = new SingleFlatMapIterableObservable(this, function);
        RxJavaPlugins.onAssembly(singleFlatMapIterableObservable);
        return singleFlatMapIterableObservable;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Single<R> lift(InterfaceC1631310sRa<? extends R, ? super T> interfaceC1631310sRa) {
        ObjectHelper.requireNonNull(interfaceC1631310sRa, "onLift is null");
        return new Single<R>(this) { // from class: X.0sNX
            public final SingleSource<T> a;

            {
                this.a = this;
            }

            @Override // io.reactivex.Single
            public final void subscribeActual(SingleObserver<? super R> singleObserver) throws Throwable {
                try {
                    throw null;
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    EmptyDisposable.error(th, singleObserver);
                }
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> Single<R> map(final Function<? super T, ? extends R> function) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        return new Single<R>(this, function) { // from class: X.0sQJ
            public final SingleSource<? extends T> a;
            public final Function<? super T, ? extends R> b;

            @Override // io.reactivex.Single
            public final void subscribeActual(SingleObserver<? super R> singleObserver) {
                this.a.subscribe(new C1630510sQI(singleObserver, this.b));
            }

            {
                this.a = this;
                this.b = function;
            }
        };
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Single<T> observeOn(Scheduler scheduler) {
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return new SingleObserveOn(this, scheduler);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> onErrorResumeNext(Single<? extends T> single) {
        ObjectHelper.requireNonNull(single, "resumeSingleInCaseOfError is null");
        return onErrorResumeNext(new CallableC1630120sPf(single));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> onErrorReturn(Function<Throwable, ? extends T> function) {
        ObjectHelper.requireNonNull(function, "resumeFunction is null");
        return new C1630010sPU(this, function, null);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> onErrorReturnItem(T t2) {
        ObjectHelper.requireNonNull(t2, "value is null");
        return new C1630010sPU(this, null, t2);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final Flowable<T> repeat(long j) {
        return toFlowable().LJJIII(j);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Single<T> subscribeOn(Scheduler scheduler) {
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return new SingleSubscribeOn(this, scheduler);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> takeUntil(CompletableSource completableSource) {
        ObjectHelper.requireNonNull(completableSource, "other is null");
        return takeUntil(new C1631120sRH(completableSource));
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Single<T> unsubscribeOn(Scheduler scheduler) {
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return new SingleUnsubscribeOn(this, scheduler);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Single<T> ambArray(SingleSource<? extends T>... singleSourceArr) {
        if (singleSourceArr.length == 0) {
            return error(SingleInternalHelper.LIZ());
        }
        if (singleSourceArr.length == 1) {
            return wrap(singleSourceArr[0]);
        }
        return new C1628960sNn(singleSourceArr, null);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Observable<T> concat(ObservableSource<? extends SingleSource<? extends T>> observableSource) {
        ObjectHelper.requireNonNull(observableSource, "sources is null");
        ObservableConcatMap observableConcatMap = new ObservableConcatMap(observableSource, SingleInternalHelper.LIZJ(), 2, ErrorMode.IMMEDIATE);
        RxJavaPlugins.onAssembly(observableConcatMap);
        return observableConcatMap;
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> concatEager(Publisher<? extends SingleSource<? extends T>> publisher) {
        Flowable c1631070sRC;
        int i = Flowable.a;
        if (publisher instanceof Flowable) {
            c1631070sRC = (Flowable) publisher;
        } else {
            ObjectHelper.requireNonNull(publisher, "publisher is null");
            c1631070sRC = new C1631070sRC(publisher);
        }
        return c1631070sRC.LJFF(SingleInternalHelper.LIZIZ());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Single<T> error(Throwable th) {
        ObjectHelper.requireNonNull(th, "error is null");
        return error(new CallableC1630120sPf(th));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Single<T> unsafeCreate(SingleSource<T> singleSource) {
        ObjectHelper.requireNonNull(singleSource, "onSubscribe is null");
        if (!(singleSource instanceof Single)) {
            return new C1628790sNW(singleSource);
        }
        throw new IllegalArgumentException("unsafeCreate(Single) should be upgraded");
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Single<T> wrap(SingleSource<T> singleSource) {
        ObjectHelper.requireNonNull(singleSource, "source is null");
        if (singleSource instanceof Single) {
            return (Single) singleSource;
        }
        return new C1628790sNW(singleSource);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> ambWith(SingleSource<? extends T> singleSource) {
        ObjectHelper.requireNonNull(singleSource, "other is null");
        return ambArray(this, singleSource);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<Boolean> contains(Object obj) {
        return contains(obj, ObjectHelper.equalsPredicate());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> delaySubscription(CompletableSource completableSource) {
        ObjectHelper.requireNonNull(completableSource, "other is null");
        return new SingleDelayWithCompletable(this, completableSource);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> onErrorResumeNext(Function<? super Throwable, ? extends SingleSource<? extends T>> function) {
        ObjectHelper.requireNonNull(function, "resumeFunctionInCaseOfError is null");
        return new SingleResumeNext(this, function);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final Flowable<T> repeatUntil(InterfaceC1632220sT3 interfaceC1632220sT3) {
        Flowable<T> flowable = toFlowable();
        flowable.getClass();
        ObjectHelper.requireNonNull(interfaceC1632220sT3, "stop is null");
        return new FlowableRepeatUntil(flowable, interfaceC1632220sT3);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final Flowable<T> repeatWhen(Function<? super Flowable<Object>, ? extends Publisher<?>> function) {
        Flowable<T> flowable = toFlowable();
        flowable.getClass();
        ObjectHelper.requireNonNull(function, "handler is null");
        return new FlowableRepeatWhen(flowable, function);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> retry(long j) {
        Flowable<T> flowable = toFlowable();
        flowable.getClass();
        return toSingle(flowable.LJJIIJ(j, Functions.LJII));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> retryWhen(Function<? super Flowable<Throwable>, ? extends Publisher<?>> function) {
        Flowable<T> flowable = toFlowable();
        flowable.getClass();
        ObjectHelper.requireNonNull(function, "handler is null");
        return toSingle(new FlowableRetryWhen(flowable, function));
    }

    @Override // io.reactivex.SingleSource
    @SchedulerSupport("none")
    public final void subscribe(SingleObserver<? super T> singleObserver) throws Throwable {
        ObjectHelper.requireNonNull(singleObserver, "subscriber is null");
        ObjectHelper.requireNonNull(singleObserver, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            subscribeActual(singleObserver);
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
    public final <E> Single<T> takeUntil(SingleSource<? extends E> singleSource) {
        ObjectHelper.requireNonNull(singleSource, "other is null");
        return takeUntil(new SingleToFlowable(singleSource));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final TestObserver<T> test(boolean z) throws Throwable {
        TestObserver<T> testObserver = new TestObserver<>();
        if (z) {
            testObserver.dispose();
        }
        subscribe(testObserver);
        return testObserver;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> R to(Function<? super Single<T>, R> function) throws Throwable {
        try {
            ObjectHelper.requireNonNull(function, "convert is null");
            return function.apply(this);
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            throw ExceptionHelper.wrapOrThrow(th);
        }
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U> Single<T> delaySubscription(ObservableSource<U> observableSource) {
        ObjectHelper.requireNonNull(observableSource, "other is null");
        return new SingleDelayWithObservable(this, observableSource);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> retry(BiPredicate<? super Integer, ? super Throwable> biPredicate) {
        Flowable<T> flowable = toFlowable();
        flowable.getClass();
        ObjectHelper.requireNonNull(biPredicate, "predicate is null");
        return toSingle(new FlowableRetryBiPredicate(flowable, biPredicate));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Disposable subscribe(BiConsumer<? super T, ? super Throwable> biConsumer) throws Throwable {
        ObjectHelper.requireNonNull(biConsumer, "onCallback is null");
        BiConsumerSingleObserver biConsumerSingleObserver = new BiConsumerSingleObserver(biConsumer);
        subscribe(biConsumerSingleObserver);
        return biConsumerSingleObserver;
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final <E> Single<T> takeUntil(Publisher<E> publisher) {
        ObjectHelper.requireNonNull(publisher, "other is null");
        return new SingleTakeUntil(this, publisher);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U> Single<T> delaySubscription(SingleSource<U> singleSource) {
        ObjectHelper.requireNonNull(singleSource, "other is null");
        return new SingleDelayWithSingle(this, singleSource);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> retry(Predicate<? super Throwable> predicate) {
        return toSingle(toFlowable().LJJIIJ(Long.MAX_VALUE, predicate));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Single<T> fromFuture(Future<? extends T> future) {
        int i = Flowable.a;
        ObjectHelper.requireNonNull(future, "future is null");
        return toSingle(new C1632950sUE(future, 0L, null));
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> merge(Publisher<? extends SingleSource<? extends T>> publisher) {
        ObjectHelper.requireNonNull(publisher, "sources is null");
        return new C1631900sSX(publisher, SingleInternalHelper.LIZIZ(), false, Flowable.a);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(Publisher<? extends SingleSource<? extends T>> publisher) {
        ObjectHelper.requireNonNull(publisher, "sources is null");
        return new C1631900sSX(publisher, SingleInternalHelper.LIZIZ(), true, Flowable.a);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final <U> Single<T> delaySubscription(Publisher<U> publisher) {
        ObjectHelper.requireNonNull(publisher, "other is null");
        return new SingleDelayWithPublisher(this, publisher);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> merge(Iterable<? extends SingleSource<? extends T>> iterable) {
        return merge(Flowable.fromIterable(iterable));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U, R> Single<R> zipWith(SingleSource<U> singleSource, BiFunction<? super T, ? super U, ? extends R> biFunction) {
        return zip(this, singleSource, biFunction);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Single<Boolean> equals(final SingleSource<? extends T> singleSource, final SingleSource<? extends T> singleSource2) {
        ObjectHelper.requireNonNull(singleSource, "first is null");
        ObjectHelper.requireNonNull(singleSource2, "second is null");
        return new Single<Boolean>(singleSource, singleSource2) { // from class: X.0sNu
            public final SingleSource<? extends T> a;
            public final SingleSource<? extends T> b;

            @Override // io.reactivex.Single
            public final void subscribeActual(SingleObserver<? super Boolean> singleObserver) {
                AtomicInteger atomicInteger = new AtomicInteger();
                Object[] objArr = {null, null};
                CompositeDisposable compositeDisposable = new CompositeDisposable();
                singleObserver.onSubscribe(compositeDisposable);
                this.a.subscribe(new SingleObserver<T>(0, compositeDisposable, objArr, singleObserver, atomicInteger) { // from class: X.0sNt
                    public final int a;
                    public final CompositeDisposable b;
                    public final Object[] c;
                    public final SingleObserver<? super Boolean> d;
                    public final AtomicInteger e;

                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable disposable) {
                        this.b.add(disposable);
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable th) {
                        int i;
                        do {
                            i = this.e.get();
                            if (i >= 2) {
                                RxJavaPlugins.LIZJ(th);
                                return;
                            }
                        } while (!this.e.compareAndSet(i, 2));
                        this.b.dispose();
                        this.d.onError(th);
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSuccess(T t2) {
                        this.c[this.a] = t2;
                        if (this.e.incrementAndGet() == 2) {
                            SingleObserver<? super Boolean> singleObserver2 = this.d;
                            Object[] objArr2 = this.c;
                            singleObserver2.onSuccess(Boolean.valueOf(ObjectHelper.LIZ(objArr2[0], objArr2[1])));
                        }
                    }

                    {
                        this.a = i;
                        this.b = compositeDisposable;
                        this.c = objArr;
                        this.d = singleObserver;
                        this.e = atomicInteger;
                    }
                });
                this.b.subscribe(new SingleObserver<T>(1, compositeDisposable, objArr, singleObserver, atomicInteger) { // from class: X.0sNt
                    public final int a;
                    public final CompositeDisposable b;
                    public final Object[] c;
                    public final SingleObserver<? super Boolean> d;
                    public final AtomicInteger e;

                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable disposable) {
                        this.b.add(disposable);
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable th) {
                        int i;
                        do {
                            i = this.e.get();
                            if (i >= 2) {
                                RxJavaPlugins.LIZJ(th);
                                return;
                            }
                        } while (!this.e.compareAndSet(i, 2));
                        this.b.dispose();
                        this.d.onError(th);
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSuccess(T t2) {
                        this.c[this.a] = t2;
                        if (this.e.incrementAndGet() == 2) {
                            SingleObserver<? super Boolean> singleObserver2 = this.d;
                            Object[] objArr2 = this.c;
                            singleObserver2.onSuccess(Boolean.valueOf(ObjectHelper.LIZ(objArr2[0], objArr2[1])));
                        }
                    }

                    {
                        this.a = i;
                        this.b = compositeDisposable;
                        this.c = objArr;
                        this.d = singleObserver;
                        this.e = atomicInteger;
                    }
                });
            }

            {
                this.a = singleSource;
                this.b = singleSource2;
            }
        };
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public static Single<Long> timer(long j, TimeUnit timeUnit) {
        return timer(j, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, R> Single<R> zip(Iterable<? extends SingleSource<? extends T>> iterable, Function<? super Object[], ? extends R> function) {
        ObjectHelper.requireNonNull(function, "zipper is null");
        ObjectHelper.requireNonNull(iterable, "sources is null");
        return new C1630530sQK(iterable, function);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<Boolean> contains(Object obj, BiPredicate<Object, Object> biPredicate) {
        ObjectHelper.requireNonNull(obj, "value is null");
        ObjectHelper.requireNonNull(biPredicate, "comparer is null");
        return new C1631350sRe(this, obj, biPredicate);
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Single<T> delaySubscription(long j, TimeUnit timeUnit) {
        return delaySubscription(j, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Single<T> retry(long j, Predicate<? super Throwable> predicate) {
        return toSingle(toFlowable().LJJIIJ(j, predicate));
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> merge(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2) {
        ObjectHelper.requireNonNull(singleSource, "source1 is null");
        ObjectHelper.requireNonNull(singleSource2, "source2 is null");
        return merge(Flowable.LJIIZILJ(singleSource, singleSource2));
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2) {
        ObjectHelper.requireNonNull(singleSource, "source1 is null");
        ObjectHelper.requireNonNull(singleSource2, "source2 is null");
        return mergeDelayError(Flowable.LJIIZILJ(singleSource, singleSource2));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, R> Single<R> zipArray(Function<? super Object[], ? extends R> function, SingleSource<? extends T>... singleSourceArr) {
        ObjectHelper.requireNonNull(function, "zipper is null");
        ObjectHelper.requireNonNull(singleSourceArr, "sources is null");
        if (singleSourceArr.length == 0) {
            return error(new NoSuchElementException());
        }
        return new SingleZipArray(function, singleSourceArr);
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Single<T> delay(long j, TimeUnit timeUnit) {
        return delay(j, timeUnit, Schedulers.computation(), false);
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Single<T> timeout(long j, TimeUnit timeUnit) {
        return timeout0(j, timeUnit, Schedulers.computation(), null);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> concat(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2) {
        ObjectHelper.requireNonNull(singleSource, "source1 is null");
        ObjectHelper.requireNonNull(singleSource2, "source2 is null");
        return concat(Flowable.LJIIZILJ(singleSource, singleSource2));
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public static <T> Single<T> fromFuture(Future<? extends T> future, Scheduler scheduler) {
        int i = Flowable.a;
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObjectHelper.requireNonNull(future, "future is null");
        return toSingle(new C1632950sUE(future, 0L, null).subscribeOn(scheduler));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Disposable subscribe(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2) {
        ObjectHelper.requireNonNull(consumer, "onSuccess is null");
        ObjectHelper.requireNonNull(consumer2, "onError is null");
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(consumer, consumer2);
        subscribe(consumerSingleObserver);
        return consumerSingleObserver;
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> concat(final Publisher<? extends SingleSource<? extends T>> publisher, final int i) {
        ObjectHelper.requireNonNull(publisher, "sources is null");
        ObjectHelper.LIZIZ(i, "prefetch");
        final Function functionLIZIZ = SingleInternalHelper.LIZIZ();
        final ErrorMode errorMode = ErrorMode.IMMEDIATE;
        return (Flowable<T>) new Flowable<R>(publisher, functionLIZIZ, i, errorMode) { // from class: X.0sSW
            public final Publisher<T> b;
            public final Function<? super T, ? extends Publisher<? extends R>> c;
            public final int d;
            public final ErrorMode e;

            @Override // io.reactivex.Flowable
            public final void LJJIJL(InterfaceC1631510sRu<? super R> interfaceC1631510sRu) {
                if (C1631880sSV.LIZ(this.b, interfaceC1631510sRu, this.c)) {
                    return;
                }
                this.b.subscribe(FlowableConcatMap.LJJIZ(interfaceC1631510sRu, this.c, this.d, this.e));
            }

            {
                this.b = publisher;
                this.c = functionLIZIZ;
                this.d = i;
                this.e = errorMode;
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, U> Single<T> using(Callable<U> callable, Function<? super U, ? extends SingleSource<? extends T>> function, Consumer<? super U> consumer) {
        return using(callable, function, consumer, true);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Single<T> delay(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return delay(j, timeUnit, scheduler, false);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Single<T> timeout(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return timeout0(j, timeUnit, scheduler, null);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Single<T> fromFuture(Future<? extends T> future, long j, TimeUnit timeUnit) {
        int i = Flowable.a;
        ObjectHelper.requireNonNull(future, "future is null");
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        return toSingle(new C1632950sUE(future, j, timeUnit));
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public static Single<Long> timer(long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return new SingleTimer(j, timeUnit, scheduler);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, BiFunction<? super T1, ? super T2, ? extends R> biFunction) {
        ObjectHelper.requireNonNull(singleSource, "source1 is null");
        ObjectHelper.requireNonNull(singleSource2, "source2 is null");
        return zipArray(Functions.LIZIZ(biFunction), singleSource, singleSource2);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> merge(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2, SingleSource<? extends T> singleSource3) {
        ObjectHelper.requireNonNull(singleSource, "source1 is null");
        ObjectHelper.requireNonNull(singleSource2, "source2 is null");
        ObjectHelper.requireNonNull(singleSource3, "source3 is null");
        return merge(Flowable.LJIIZILJ(singleSource, singleSource2, singleSource3));
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2, SingleSource<? extends T> singleSource3) {
        ObjectHelper.requireNonNull(singleSource, "source1 is null");
        ObjectHelper.requireNonNull(singleSource2, "source2 is null");
        ObjectHelper.requireNonNull(singleSource3, "source3 is null");
        return mergeDelayError(Flowable.LJIIZILJ(singleSource, singleSource2, singleSource3));
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Single<T> delay(long j, TimeUnit timeUnit, boolean z) {
        return delay(j, timeUnit, Schedulers.computation(), z);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> concat(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2, SingleSource<? extends T> singleSource3) {
        ObjectHelper.requireNonNull(singleSource, "source1 is null");
        ObjectHelper.requireNonNull(singleSource2, "source2 is null");
        ObjectHelper.requireNonNull(singleSource3, "source3 is null");
        return concat(Flowable.LJIIZILJ(singleSource, singleSource2, singleSource3));
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Single<T> timeout(long j, TimeUnit timeUnit, SingleSource<? extends T> singleSource) {
        ObjectHelper.requireNonNull(singleSource, "other is null");
        return timeout0(j, timeUnit, Schedulers.computation(), singleSource);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Single<T> delaySubscription(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return delaySubscription(Observable.timer(j, timeUnit, scheduler));
    }

    private Single<T> timeout0(long j, TimeUnit timeUnit, Scheduler scheduler, SingleSource<? extends T> singleSource) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return new SingleTimeout(this, j, timeUnit, scheduler, singleSource);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T, U> Single<T> using(Callable<U> callable, Function<? super U, ? extends SingleSource<? extends T>> function, Consumer<? super U> consumer, boolean z) {
        ObjectHelper.requireNonNull(callable, "resourceSupplier is null");
        ObjectHelper.requireNonNull(function, "singleFunction is null");
        ObjectHelper.requireNonNull(consumer, "disposer is null");
        return new SingleUsing(callable, function, consumer, z);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public static <T> Single<T> fromFuture(Future<? extends T> future, long j, TimeUnit timeUnit, Scheduler scheduler) {
        int i = Flowable.a;
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObjectHelper.requireNonNull(future, "future is null");
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        return toSingle(new C1632950sUE(future, j, timeUnit).subscribeOn(scheduler));
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Single<T> timeout(long j, TimeUnit timeUnit, Scheduler scheduler, SingleSource<? extends T> singleSource) {
        ObjectHelper.requireNonNull(singleSource, "other is null");
        return timeout0(j, timeUnit, scheduler, singleSource);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> merge(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2, SingleSource<? extends T> singleSource3, SingleSource<? extends T> singleSource4) {
        ObjectHelper.requireNonNull(singleSource, "source1 is null");
        ObjectHelper.requireNonNull(singleSource2, "source2 is null");
        ObjectHelper.requireNonNull(singleSource3, "source3 is null");
        ObjectHelper.requireNonNull(singleSource4, "source4 is null");
        return merge(Flowable.LJIIZILJ(singleSource, singleSource2, singleSource3, singleSource4));
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2, SingleSource<? extends T> singleSource3, SingleSource<? extends T> singleSource4) {
        ObjectHelper.requireNonNull(singleSource, "source1 is null");
        ObjectHelper.requireNonNull(singleSource2, "source2 is null");
        ObjectHelper.requireNonNull(singleSource3, "source3 is null");
        ObjectHelper.requireNonNull(singleSource4, "source4 is null");
        return mergeDelayError(Flowable.LJIIZILJ(singleSource, singleSource2, singleSource3, singleSource4));
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Single<T> delay(long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return new C1632350sTG(this, j, timeUnit, scheduler, z);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> concat(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2, SingleSource<? extends T> singleSource3, SingleSource<? extends T> singleSource4) {
        ObjectHelper.requireNonNull(singleSource, "source1 is null");
        ObjectHelper.requireNonNull(singleSource2, "source2 is null");
        ObjectHelper.requireNonNull(singleSource3, "source3 is null");
        ObjectHelper.requireNonNull(singleSource4, "source4 is null");
        return concat(Flowable.LJIIZILJ(singleSource, singleSource2, singleSource3, singleSource4));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, T3, T4, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, SingleSource<? extends T3> singleSource3, SingleSource<? extends T4> singleSource4, Function4<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> function4) {
        ObjectHelper.requireNonNull(singleSource, "source1 is null");
        ObjectHelper.requireNonNull(singleSource2, "source2 is null");
        ObjectHelper.requireNonNull(singleSource3, "source3 is null");
        ObjectHelper.requireNonNull(singleSource4, "source4 is null");
        ObjectHelper.requireNonNull(function4, "f is null");
        return zipArray(new C1631000sR5(function4), singleSource, singleSource2, singleSource3, singleSource4);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, SingleSource<? extends T3> singleSource3, SingleSource<? extends T4> singleSource4, SingleSource<? extends T5> singleSource5, Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> function5) {
        ObjectHelper.requireNonNull(singleSource, "source1 is null");
        ObjectHelper.requireNonNull(singleSource2, "source2 is null");
        ObjectHelper.requireNonNull(singleSource3, "source3 is null");
        ObjectHelper.requireNonNull(singleSource4, "source4 is null");
        ObjectHelper.requireNonNull(singleSource5, "source5 is null");
        ObjectHelper.requireNonNull(function5, "f is null");
        return zipArray(new C1630960sR1(function5), singleSource, singleSource2, singleSource3, singleSource4, singleSource5);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, SingleSource<? extends T3> singleSource3, SingleSource<? extends T4> singleSource4, SingleSource<? extends T5> singleSource5, SingleSource<? extends T6> singleSource6, InterfaceC1631210sRQ<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> interfaceC1631210sRQ) {
        ObjectHelper.requireNonNull(singleSource, "source1 is null");
        ObjectHelper.requireNonNull(singleSource2, "source2 is null");
        ObjectHelper.requireNonNull(singleSource3, "source3 is null");
        ObjectHelper.requireNonNull(singleSource4, "source4 is null");
        ObjectHelper.requireNonNull(singleSource5, "source5 is null");
        ObjectHelper.requireNonNull(singleSource6, "source6 is null");
        ObjectHelper.requireNonNull(null, "f is null");
        return zipArray(new C1631010sR6(), singleSource, singleSource2, singleSource3, singleSource4, singleSource5, singleSource6);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, SingleSource<? extends T3> singleSource3, SingleSource<? extends T4> singleSource4, SingleSource<? extends T5> singleSource5, SingleSource<? extends T6> singleSource6, SingleSource<? extends T7> singleSource7, Function7<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> function7) {
        ObjectHelper.requireNonNull(singleSource, "source1 is null");
        ObjectHelper.requireNonNull(singleSource2, "source2 is null");
        ObjectHelper.requireNonNull(singleSource3, "source3 is null");
        ObjectHelper.requireNonNull(singleSource4, "source4 is null");
        ObjectHelper.requireNonNull(singleSource5, "source5 is null");
        ObjectHelper.requireNonNull(singleSource6, "source6 is null");
        ObjectHelper.requireNonNull(singleSource7, "source7 is null");
        ObjectHelper.requireNonNull(function7, "f is null");
        return zipArray(new C1630930sQy(function7), singleSource, singleSource2, singleSource3, singleSource4, singleSource5, singleSource6, singleSource7);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, SingleSource<? extends T3> singleSource3, SingleSource<? extends T4> singleSource4, SingleSource<? extends T5> singleSource5, SingleSource<? extends T6> singleSource6, SingleSource<? extends T7> singleSource7, SingleSource<? extends T8> singleSource8, InterfaceC1631200sRP<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> interfaceC1631200sRP) {
        ObjectHelper.requireNonNull(singleSource, "source1 is null");
        ObjectHelper.requireNonNull(singleSource2, "source2 is null");
        ObjectHelper.requireNonNull(singleSource3, "source3 is null");
        ObjectHelper.requireNonNull(singleSource4, "source4 is null");
        ObjectHelper.requireNonNull(singleSource5, "source5 is null");
        ObjectHelper.requireNonNull(singleSource6, "source6 is null");
        ObjectHelper.requireNonNull(singleSource7, "source7 is null");
        ObjectHelper.requireNonNull(singleSource8, "source8 is null");
        ObjectHelper.requireNonNull(null, "f is null");
        return zipArray(new C1630950sR0(), singleSource, singleSource2, singleSource3, singleSource4, singleSource5, singleSource6, singleSource7, singleSource8);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, SingleSource<? extends T3> singleSource3, SingleSource<? extends T4> singleSource4, SingleSource<? extends T5> singleSource5, SingleSource<? extends T6> singleSource6, SingleSource<? extends T7> singleSource7, SingleSource<? extends T8> singleSource8, SingleSource<? extends T9> singleSource9, InterfaceC1631190sRO<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> interfaceC1631190sRO) {
        ObjectHelper.requireNonNull(singleSource, "source1 is null");
        ObjectHelper.requireNonNull(singleSource2, "source2 is null");
        ObjectHelper.requireNonNull(singleSource3, "source3 is null");
        ObjectHelper.requireNonNull(singleSource4, "source4 is null");
        ObjectHelper.requireNonNull(singleSource5, "source5 is null");
        ObjectHelper.requireNonNull(singleSource6, "source6 is null");
        ObjectHelper.requireNonNull(singleSource7, "source7 is null");
        ObjectHelper.requireNonNull(singleSource8, "source8 is null");
        ObjectHelper.requireNonNull(singleSource9, "source9 is null");
        ObjectHelper.requireNonNull(null, "f is null");
        return zipArray(new C1630940sQz(), singleSource, singleSource2, singleSource3, singleSource4, singleSource5, singleSource6, singleSource7, singleSource8, singleSource9);
    }
}
