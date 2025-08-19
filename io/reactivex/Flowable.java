package io.reactivex;

import X.AbstractC1632210sT2;
import X.C1629830sPC;
import X.C1630830sQo;
import X.C1631070sRC;
import X.C1631380sRh;
import X.C1631730sSG;
import X.C1631860sST;
import X.C1632020sSj;
import X.C1632180sSz;
import X.C1632200sT1;
import X.C1632430sTO;
import X.C1632840sU3;
import X.C1632860sU5;
import X.C19882812k3;
import X.C925940a5t;
import X.C934070aJ0;
import X.CallableC1630120sPf;
import X.CallableC1632960sUF;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import X.InterfaceC1632150sSw;
import X.InterfaceC544290LGe;
import X.InterfaceCallableC1629710sP0;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.SingleObserver;
import io.reactivex.annotations.BackpressureKind;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.flowable.FlowableConcatMapEager;
import io.reactivex.internal.operators.flowable.FlowableCreate;
import io.reactivex.internal.operators.flowable.FlowableDebounceTimed;
import io.reactivex.internal.operators.flowable.FlowableFlatMap;
import io.reactivex.internal.operators.flowable.FlowableFlattenIterable;
import io.reactivex.internal.operators.flowable.FlowableFromArray;
import io.reactivex.internal.operators.flowable.FlowableFromIterable;
import io.reactivex.internal.operators.flowable.FlowableGroupBy;
import io.reactivex.internal.operators.flowable.FlowableInternalHelper$RequestMax;
import io.reactivex.internal.operators.flowable.FlowableInterval;
import io.reactivex.internal.operators.flowable.FlowableIntervalRange;
import io.reactivex.internal.operators.flowable.FlowableObserveOn;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureLatest;
import io.reactivex.internal.operators.flowable.FlowableOnErrorReturn;
import io.reactivex.internal.operators.flowable.FlowableRepeat;
import io.reactivex.internal.operators.flowable.FlowableRetryPredicate;
import io.reactivex.internal.operators.flowable.FlowableSampleTimed;
import io.reactivex.internal.operators.flowable.FlowableSubscribeOn;
import io.reactivex.internal.operators.flowable.FlowableTake;
import io.reactivex.internal.operators.flowable.FlowableTimer;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscribers.StrictSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.ScalarSubscription;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.Comparator;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public abstract class Flowable<T> implements Publisher<T> {
    public static final int a = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    public abstract void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu);

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @CheckReturnValue
    public final FlowableOnBackpressureLatest LJJI() {
        return new FlowableOnBackpressureLatest(this);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    public final Disposable LJJIIZI() {
        return LJJIJIIJIL(Functions.LIZLLL, Functions.LJFF, Functions.LIZJ, FlowableInternalHelper$RequestMax.INSTANCE);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @CheckReturnValue
    public final C1632430sTO LJIIJ(Action action) {
        C925940a5t c925940a5t = Functions.LIZLLL;
        return LJIIJJI(c925940a5t, c925940a5t, action);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final <R> Flowable<R> LJIILL(Function<? super T, ? extends Publisher<? extends R>> function) {
        int i = a;
        return LJIILLIIL(function, i, i);
    }

    @SchedulerSupport("custom")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final Flowable<T> observeOn(Scheduler scheduler) {
        return LJJ(scheduler, a);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static CallableC1632960sUF LJIJ(Callable callable) {
        ObjectHelper.requireNonNull(callable, "supplier is null");
        return new CallableC1632960sUF(callable);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static C1631860sST LJIL(Object obj) {
        ObjectHelper.requireNonNull(obj, "item is null");
        return new C1631860sST(obj);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> fromIterable(Iterable<? extends T> iterable) {
        ObjectHelper.requireNonNull(iterable, "source is null");
        return new FlowableFromIterable(iterable);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @CheckReturnValue
    public final Object LIZ(C1631380sRh c1631380sRh) {
        ObjectHelper.requireNonNull(c1631380sRh, "converter is null");
        return c1631380sRh.LIZIZ(this);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @CheckReturnValue
    public final C1632430sTO LJIIL(Consumer consumer) {
        return LJIIJJI(consumer, Functions.LIZLLL, Functions.LIZJ);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @CheckReturnValue
    public final C1632860sU5 LJIILJJIL(final Predicate predicate) {
        ObjectHelper.requireNonNull(predicate, "predicate is null");
        return new AbstractC1632210sT2<T, T>(this, predicate) { // from class: X.0sU5
            public final Predicate<? super T> c;

            @Override // io.reactivex.Flowable
            public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
                if (interfaceC1631510sRu instanceof InterfaceC1632290sTA) {
                    Flowable<T> flowable = this.b;
                    final InterfaceC1632290sTA interfaceC1632290sTA = (InterfaceC1632290sTA) interfaceC1631510sRu;
                    final Predicate<? super T> predicate2 = this.c;
                    flowable.LJJIJIL(new AbstractC1633360sUt<T, T>(interfaceC1632290sTA, predicate2) { // from class: X.0sV1
                        public final Predicate<? super T> f;

                        @Override // X.InterfaceC1630070sPa
                        public final T poll() {
                            InterfaceC1630650sQW<T> interfaceC1630650sQW = this.c;
                            Predicate<? super T> predicate3 = this.f;
                            while (true) {
                                T tPoll = interfaceC1630650sQW.poll();
                                if (tPoll == null) {
                                    return null;
                                }
                                if (predicate3.test(tPoll)) {
                                    return tPoll;
                                }
                                if (this.e == 2) {
                                    interfaceC1630650sQW.request(1L);
                                }
                            }
                        }

                        @Override // X.InterfaceC1632100sSr
                        public final int requestFusion(int i) {
                            return LIZIZ(i);
                        }

                        @Override // X.InterfaceC1631510sRu
                        public final void onNext(T t2) {
                            if (!LIZJ(t2)) {
                                this.b.request(1L);
                            }
                        }

                        @Override // X.InterfaceC1632290sTA
                        public final boolean LIZJ(T t2) throws Throwable {
                            if (this.d) {
                                return false;
                            }
                            if (this.e != 0) {
                                return this.a.LIZJ(null);
                            }
                            try {
                                if (!this.f.test(t2) || !this.a.LIZJ(t2)) {
                                    return false;
                                }
                                return true;
                            } catch (Throwable th) {
                                LIZ(th);
                                return true;
                            }
                        }

                        {
                            this.f = predicate2;
                        }
                    });
                    return;
                }
                this.b.LJJIJIL(new C1633420sUz(interfaceC1631510sRu, this.c));
            }

            {
                super(this);
                this.c = predicate;
            }
        };
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final FlowableOnErrorReturn LJJIFFI(Function function) {
        ObjectHelper.requireNonNull(function, "valueSupplier is null");
        return new FlowableOnErrorReturn(this, function);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @CheckReturnValue
    public final Disposable LJJIJ(Consumer<? super T> consumer) {
        return LJJIJIIJIL(consumer, Functions.LJFF, Functions.LIZJ, FlowableInternalHelper$RequestMax.INSTANCE);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @CheckReturnValue
    public final <R> Flowable<R> map(final Function<? super T, ? extends R> function) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        return new AbstractC1632210sT2<T, U>(this, function) { // from class: X.0sTP
            public final Function<? super T, ? extends U> c;

            @Override // io.reactivex.Flowable
            public final void LJJIJL(final InterfaceC1631510sRu<? super U> interfaceC1631510sRu) {
                if (interfaceC1631510sRu instanceof InterfaceC1632290sTA) {
                    Flowable<T> flowable = this.b;
                    final InterfaceC1632290sTA interfaceC1632290sTA = (InterfaceC1632290sTA) interfaceC1631510sRu;
                    final Function<? super T, ? extends U> function2 = this.c;
                    flowable.LJJIJIL(new AbstractC1633360sUt<T, U>(interfaceC1632290sTA, function2) { // from class: X.0sUv
                        public final Function<? super T, ? extends U> f;

                        @Override // X.InterfaceC1630070sPa
                        public final U poll() {
                            T tPoll = this.c.poll();
                            if (tPoll != null) {
                                U uApply = this.f.apply(tPoll);
                                ObjectHelper.requireNonNull(uApply, "The mapper function returned a null value.");
                                return uApply;
                            }
                            return null;
                        }

                        @Override // X.InterfaceC1632100sSr
                        public final int requestFusion(int i) {
                            return LIZIZ(i);
                        }

                        @Override // X.InterfaceC1632290sTA
                        public final boolean LIZJ(T t2) throws Throwable {
                            if (this.d) {
                                return false;
                            }
                            try {
                                U uApply = this.f.apply(t2);
                                ObjectHelper.requireNonNull(uApply, "The mapper function returned a null value.");
                                return this.a.LIZJ(uApply);
                            } catch (Throwable th) {
                                LIZ(th);
                                return true;
                            }
                        }

                        @Override // X.InterfaceC1631510sRu
                        public final void onNext(T t2) throws Throwable {
                            if (this.d) {
                                return;
                            }
                            if (this.e != 0) {
                                this.a.onNext(null);
                                return;
                            }
                            try {
                                U uApply = this.f.apply(t2);
                                ObjectHelper.requireNonNull(uApply, "The mapper function returned a null value.");
                                this.a.onNext(uApply);
                            } catch (Throwable th) {
                                LIZ(th);
                            }
                        }

                        {
                            this.f = function2;
                        }
                    });
                    return;
                }
                Flowable<T> flowable2 = this.b;
                final Function<? super T, ? extends U> function3 = this.c;
                flowable2.LJJIJIL(new AbstractC1633390sUw<T, U>(interfaceC1631510sRu, function3) { // from class: X.0sV0
                    public final Function<? super T, ? extends U> f;

                    @Override // X.InterfaceC1630070sPa
                    public final U poll() {
                        T tPoll = this.c.poll();
                        if (tPoll != null) {
                            U uApply = this.f.apply(tPoll);
                            ObjectHelper.requireNonNull(uApply, "The mapper function returned a null value.");
                            return uApply;
                        }
                        return null;
                    }

                    @Override // X.InterfaceC1632100sSr
                    public final int requestFusion(int i) {
                        return LIZIZ(i);
                    }

                    @Override // X.InterfaceC1631510sRu
                    public final void onNext(T t2) throws Throwable {
                        if (this.d) {
                            return;
                        }
                        if (this.e != 0) {
                            this.a.onNext(null);
                            return;
                        }
                        try {
                            U uApply = this.f.apply(t2);
                            ObjectHelper.requireNonNull(uApply, "The mapper function returned a null value.");
                            this.a.onNext(uApply);
                        } catch (Throwable th) {
                            LIZ(th);
                        }
                    }

                    {
                        this.f = function3;
                    }
                });
            }

            {
                super(this);
                this.c = function;
            }
        };
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @CheckReturnValue
    public static C1631730sSG LJIILIIL(Throwable th) {
        ObjectHelper.requireNonNull(th, "throwable is null");
        final CallableC1630120sPf callableC1630120sPf = new CallableC1630120sPf(th);
        ObjectHelper.requireNonNull(callableC1630120sPf, "errorSupplier is null");
        return new Flowable<T>(callableC1630120sPf) { // from class: X.0sSG
            public final Callable<? extends Throwable> b;

            {
                this.b = callableC1630120sPf;
            }

            @Override // io.reactivex.Flowable
            public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) throws Throwable {
                try {
                    Throwable thCall = this.b.call();
                    ObjectHelper.requireNonNull(thCall, "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
                    th = thCall;
                } catch (Throwable th2) {
                    th = th2;
                    C19882812k3.LIZ(th);
                }
                EmptySubscription.error(th, interfaceC1631510sRu);
            }
        };
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> LJIIZILJ(T... tArr) {
        ObjectHelper.requireNonNull(tArr, "items is null");
        if (tArr.length == 0) {
            return C1632020sSj.b;
        }
        if (tArr.length == 1) {
            return LJIL(tArr[0]);
        }
        return new FlowableFromArray(tArr);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @CheckReturnValue
    public final <R> Flowable<R> LIZLLL(InterfaceC1632150sSw<? super T, ? extends R> interfaceC1632150sSw) {
        ObjectHelper.requireNonNull(interfaceC1632150sSw, "composer is null");
        Flowable<R> flowableLIZIZ = interfaceC1632150sSw.LIZIZ(this);
        if (!(flowableLIZIZ instanceof Flowable)) {
            ObjectHelper.requireNonNull(flowableLIZIZ, "publisher is null");
            return new C1631070sRC(flowableLIZIZ);
        }
        return flowableLIZIZ;
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final FlowableConcatMapEager LJFF(Function function) {
        int i = a;
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObjectHelper.LIZIZ(i, "maxConcurrency");
        ObjectHelper.LIZIZ(i, "prefetch");
        return new FlowableConcatMapEager(this, function, i, i, ErrorMode.IMMEDIATE);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final FlowableGroupBy LJIJI(Function function) {
        Function functionIdentity = Functions.identity();
        int i = a;
        ObjectHelper.requireNonNull(function, "keySelector is null");
        ObjectHelper.requireNonNull(functionIdentity, "valueSelector is null");
        ObjectHelper.LIZIZ(i, "bufferSize");
        return new FlowableGroupBy(this, function, functionIdentity, i);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @CheckReturnValue
    public final Flowable<T> doOnSubscribe(Consumer<? super Subscription> consumer) {
        C934070aJ0 c934070aJ0 = Functions.LIZJ;
        C1632180sSz c1632180sSz = Functions.LJI;
        ObjectHelper.requireNonNull(consumer, "onSubscribe is null");
        ObjectHelper.requireNonNull(c1632180sSz, "onRequest is null");
        ObjectHelper.requireNonNull(c934070aJ0, "onCancel is null");
        return new C1632200sT1(this, consumer, c934070aJ0);
    }

    @Override // org.reactivestreams.Publisher
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.SPECIAL)
    public final void subscribe(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        if (interfaceC1631510sRu instanceof InterfaceC1630820sQn) {
            LJJIJIL((InterfaceC1630820sQn) interfaceC1631510sRu);
        } else {
            ObjectHelper.requireNonNull(interfaceC1631510sRu, "s is null");
            LJJIJIL(new StrictSubscriber(interfaceC1631510sRu));
        }
    }

    @SchedulerSupport("custom")
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @CheckReturnValue
    public final Flowable<T> subscribeOn(Scheduler scheduler) {
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return new FlowableSubscribeOn(this, scheduler, !(this instanceof FlowableCreate));
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final Flowable<T> LJJIII(long j) {
        if (j >= 0) {
            if (j == 0) {
                return C1632020sSj.b;
            }
            return new FlowableRepeat(this, j);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("times >= 0 required but it was ");
        sb.append(j);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final FlowableFlattenIterable LJJIIZ(Comparator comparator) {
        ObjectHelper.requireNonNull(comparator, "sortFunction");
        Flowable map = new C1630830sQo(this).toFlowable().map(new C1629830sPC(comparator));
        Function functionIdentity = Functions.identity();
        map.getClass();
        int i = a;
        ObjectHelper.requireNonNull(functionIdentity, "mapper is null");
        ObjectHelper.LIZIZ(i, "bufferSize");
        return new FlowableFlattenIterable(map, functionIdentity, i);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.SPECIAL)
    public final void LJJIJIL(InterfaceC1630820sQn<? super T> interfaceC1630820sQn) {
        ObjectHelper.requireNonNull(interfaceC1630820sQn, "s is null");
        try {
            ObjectHelper.requireNonNull(interfaceC1630820sQn, "The RxJavaPlugins.onSubscribe hook returned a null FlowableSubscriber. Please check the handler provided to RxJavaPlugins.setOnFlowableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            LJJIJL(interfaceC1630820sQn);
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
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @CheckReturnValue
    public final FlowableTake LJJIJLIJ(long j) {
        if (j >= 0) {
            return new FlowableTake(this, j);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("count >= 0 required but it was ");
        sb.append(j);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @CheckReturnValue
    public static FlowableCreate LJI(InterfaceC544290LGe interfaceC544290LGe, BackpressureStrategy backpressureStrategy) {
        ObjectHelper.requireNonNull(interfaceC544290LGe, "source is null");
        ObjectHelper.requireNonNull(backpressureStrategy, "mode is null");
        return new FlowableCreate(interfaceC544290LGe, backpressureStrategy);
    }

    @SchedulerSupport("io.reactivex:computation")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final C1632840sU3 LJIIIIZZ(long j, TimeUnit timeUnit) {
        return LJIIIZ(j, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("custom")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final FlowableObserveOn LJJ(Scheduler scheduler, int i) {
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObjectHelper.LIZIZ(i, "bufferSize");
        return new FlowableObserveOn(this, scheduler, i);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @CheckReturnValue
    public final <R> Single<R> LJJII(final R r, final BiFunction<R, ? super T, R> biFunction) {
        ObjectHelper.requireNonNull(r, "seed is null");
        ObjectHelper.requireNonNull(biFunction, "reducer is null");
        return new Single<R>(this, r, biFunction) { // from class: X.0sSC
            public final Publisher<T> a;
            public final R b;
            public final BiFunction<R, ? super T, R> c;

            @Override // io.reactivex.Single
            public final void subscribeActual(SingleObserver<? super R> singleObserver) {
                this.a.subscribe(new C1631640sS7(singleObserver, this.c, this.b));
            }

            {
                this.a = this;
                this.b = r;
                this.c = biFunction;
            }
        };
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @CheckReturnValue
    public final Disposable subscribe(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2) {
        return LJJIJIIJIL(consumer, consumer2, Functions.LIZJ, FlowableInternalHelper$RequestMax.INSTANCE);
    }

    @SchedulerSupport("io.reactivex:computation")
    @BackpressureSupport(BackpressureKind.ERROR)
    @CheckReturnValue
    public static FlowableInterval LJIJJ(long j, TimeUnit timeUnit) {
        Scheduler schedulerComputation = Schedulers.computation();
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(schedulerComputation, "scheduler is null");
        return new FlowableInterval(Math.max(0L, j), Math.max(0L, j), timeUnit, schedulerComputation);
    }

    @SchedulerSupport("io.reactivex:computation")
    @BackpressureSupport(BackpressureKind.ERROR)
    @CheckReturnValue
    public static FlowableTimer LJJIL(long j, TimeUnit timeUnit) {
        Scheduler schedulerComputation = Schedulers.computation();
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(schedulerComputation, "scheduler is null");
        return new FlowableTimer(Math.max(0L, j), timeUnit, schedulerComputation);
    }

    @SchedulerSupport("io.reactivex:computation")
    @BackpressureSupport(BackpressureKind.ERROR)
    @CheckReturnValue
    public final FlowableDebounceTimed LJII(long j, TimeUnit timeUnit) {
        Scheduler schedulerComputation = Schedulers.computation();
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(schedulerComputation, "scheduler is null");
        return new FlowableDebounceTimed(this, j, timeUnit, schedulerComputation);
    }

    @SchedulerSupport("io.reactivex:computation")
    @BackpressureSupport(BackpressureKind.ERROR)
    @CheckReturnValue
    public final FlowableSampleTimed LJJIIJZLJL(long j, TimeUnit timeUnit) {
        Scheduler schedulerComputation = Schedulers.computation();
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(schedulerComputation, "scheduler is null");
        return new FlowableSampleTimed(this, j, timeUnit, schedulerComputation);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final FlowableRetryPredicate LJJIIJ(long j, Predicate predicate) {
        if (j >= 0) {
            ObjectHelper.requireNonNull(predicate, "predicate is null");
            return new FlowableRetryPredicate(this, j, predicate);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("times >= 0 required but it was ");
        sb.append(j);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @CheckReturnValue
    public final Disposable LJJIJIIJI(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action) {
        return LJJIJIIJIL(consumer, consumer2, action, FlowableInternalHelper$RequestMax.INSTANCE);
    }

    @SchedulerSupport("custom")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final C1632840sU3 LJIIIZ(long j, final TimeUnit timeUnit, final Scheduler scheduler) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        final long jMax = Math.max(0L, j);
        return new AbstractC1632210sT2<T, T>(this, jMax, timeUnit, scheduler) { // from class: X.0sU3
            public final long c;
            public final TimeUnit d;
            public final Scheduler e;
            public final boolean f;

            @Override // io.reactivex.Flowable
            public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
                InterfaceC1631510sRu<? super T> c1633030sUM = interfaceC1631510sRu;
                if (!this.f) {
                    c1633030sUM = new C1633030sUM(c1633030sUM);
                }
                this.b.LJJIJIL(new C1633110sUU(c1633030sUM, this.c, this.d, this.e.createWorker(), this.f));
            }

            {
                super(this);
                this.c = jMax;
                this.d = timeUnit;
                this.e = scheduler;
                this.f = false;
            }
        };
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.PASS_THROUGH)
    @CheckReturnValue
    public final C1632430sTO LJIIJJI(final Consumer consumer, final Consumer consumer2, final Action action) {
        C934070aJ0 c934070aJ0 = Functions.LIZJ;
        ObjectHelper.requireNonNull(consumer, "onNext is null");
        ObjectHelper.requireNonNull(consumer2, "onError is null");
        ObjectHelper.requireNonNull(action, "onComplete is null");
        ObjectHelper.requireNonNull(c934070aJ0, "onAfterTerminate is null");
        return new AbstractC1632210sT2<T, T>(this, consumer, consumer2, action) { // from class: X.0sTO
            public final Consumer<? super T> c;
            public final Consumer<? super Throwable> d;
            public final Action e;
            public final Action f;

            @Override // io.reactivex.Flowable
            public final void LJJIJL(final InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
                if (interfaceC1631510sRu instanceof InterfaceC1632290sTA) {
                    Flowable<T> flowable = this.b;
                    final InterfaceC1632290sTA interfaceC1632290sTA = (InterfaceC1632290sTA) interfaceC1631510sRu;
                    final Consumer<? super T> consumer3 = this.c;
                    final Consumer<? super Throwable> consumer4 = this.d;
                    final Action action2 = this.e;
                    final Action action3 = this.f;
                    flowable.LJJIJIL(new AbstractC1633360sUt<T, T>(interfaceC1632290sTA, consumer3, consumer4, action2, action3) { // from class: X.0sUs
                        public final Consumer<? super T> f;
                        public final Consumer<? super Throwable> g;
                        public final Action h;
                        public final Action i;

                        @Override // X.AbstractC1633360sUt, X.InterfaceC1631510sRu
                        public final void onComplete() throws Throwable {
                            if (this.d) {
                                return;
                            }
                            try {
                                this.h.run();
                                this.d = true;
                                this.a.onComplete();
                                try {
                                    this.i.run();
                                } catch (Throwable th) {
                                    C19882812k3.LIZ(th);
                                    RxJavaPlugins.LIZJ(th);
                                }
                            } catch (Throwable th2) {
                                LIZ(th2);
                            }
                        }

                        @Override // X.InterfaceC1630070sPa
                        public final T poll() throws Throwable {
                            try {
                                T tPoll = this.c.poll();
                                if (tPoll != null) {
                                    try {
                                        this.f.accept(tPoll);
                                    } catch (Throwable th) {
                                        try {
                                            C19882812k3.LIZ(th);
                                            try {
                                                this.g.accept(th);
                                                Throwable th2 = ExceptionHelper.LIZ;
                                                if (th instanceof Exception) {
                                                    throw th;
                                                }
                                                throw th;
                                            } catch (Throwable th3) {
                                                throw new CompositeException(th, th3);
                                            }
                                        } finally {
                                            this.i.run();
                                        }
                                    }
                                } else if (this.e == 1) {
                                    this.h.run();
                                    return tPoll;
                                }
                                return tPoll;
                            } catch (Throwable th4) {
                                C19882812k3.LIZ(th4);
                                try {
                                    this.g.accept(th4);
                                    Throwable th5 = ExceptionHelper.LIZ;
                                    if (th4 instanceof Exception) {
                                        throw th4;
                                    }
                                    throw th4;
                                } catch (Throwable th6) {
                                    throw new CompositeException(th4, th6);
                                }
                            }
                        }

                        @Override // X.InterfaceC1632100sSr
                        public final int requestFusion(int i) {
                            return LIZIZ(i);
                        }

                        @Override // X.InterfaceC1632290sTA
                        public final boolean LIZJ(T t2) throws Throwable {
                            if (this.d) {
                                return false;
                            }
                            try {
                                this.f.accept(t2);
                                return this.a.LIZJ(t2);
                            } catch (Throwable th) {
                                LIZ(th);
                                return false;
                            }
                        }

                        @Override // X.InterfaceC1631510sRu
                        public final void onNext(T t2) throws Throwable {
                            if (this.d) {
                                return;
                            }
                            if (this.e != 0) {
                                this.a.onNext(null);
                                return;
                            }
                            try {
                                this.f.accept(t2);
                                this.a.onNext(t2);
                            } catch (Throwable th) {
                                LIZ(th);
                            }
                        }

                        @Override // X.AbstractC1633360sUt, X.InterfaceC1631510sRu
                        public final void onError(Throwable th) throws Throwable {
                            if (this.d) {
                                RxJavaPlugins.LIZJ(th);
                                return;
                            }
                            this.d = true;
                            try {
                                this.g.accept(th);
                                this.a.onError(th);
                            } catch (Throwable th2) {
                                C19882812k3.LIZ(th2);
                                this.a.onError(new CompositeException(th, th2));
                            }
                            try {
                                this.i.run();
                            } catch (Throwable th3) {
                                C19882812k3.LIZ(th3);
                                RxJavaPlugins.LIZJ(th3);
                            }
                        }

                        {
                            this.f = consumer3;
                            this.g = consumer4;
                            this.h = action2;
                            this.i = action3;
                        }
                    });
                    return;
                }
                Flowable<T> flowable2 = this.b;
                final Consumer<? super T> consumer5 = this.c;
                final Consumer<? super Throwable> consumer6 = this.d;
                final Action action4 = this.e;
                final Action action5 = this.f;
                flowable2.LJJIJIL(new AbstractC1633390sUw<T, T>(interfaceC1631510sRu, consumer5, consumer6, action4, action5) { // from class: X.0sUx
                    public final Consumer<? super T> f;
                    public final Consumer<? super Throwable> g;
                    public final Action h;
                    public final Action i;

                    @Override // X.AbstractC1633390sUw, X.InterfaceC1631510sRu
                    public final void onComplete() throws Throwable {
                        if (this.d) {
                            return;
                        }
                        try {
                            this.h.run();
                            this.d = true;
                            this.a.onComplete();
                            try {
                                this.i.run();
                            } catch (Throwable th) {
                                C19882812k3.LIZ(th);
                                RxJavaPlugins.LIZJ(th);
                            }
                        } catch (Throwable th2) {
                            LIZ(th2);
                        }
                    }

                    @Override // X.InterfaceC1630070sPa
                    public final T poll() throws Throwable {
                        try {
                            T tPoll = this.c.poll();
                            if (tPoll != null) {
                                try {
                                    this.f.accept(tPoll);
                                } catch (Throwable th) {
                                    try {
                                        C19882812k3.LIZ(th);
                                        try {
                                            this.g.accept(th);
                                            Throwable th2 = ExceptionHelper.LIZ;
                                            if (th instanceof Exception) {
                                                throw th;
                                            }
                                            throw th;
                                        } catch (Throwable th3) {
                                            throw new CompositeException(th, th3);
                                        }
                                    } finally {
                                        this.i.run();
                                    }
                                }
                            } else if (this.e == 1) {
                                this.h.run();
                                return tPoll;
                            }
                            return tPoll;
                        } catch (Throwable th4) {
                            C19882812k3.LIZ(th4);
                            try {
                                this.g.accept(th4);
                                Throwable th5 = ExceptionHelper.LIZ;
                                if (th4 instanceof Exception) {
                                    throw th4;
                                }
                                throw th4;
                            } catch (Throwable th6) {
                                throw new CompositeException(th4, th6);
                            }
                        }
                    }

                    @Override // X.InterfaceC1632100sSr
                    public final int requestFusion(int i) {
                        return LIZIZ(i);
                    }

                    @Override // X.InterfaceC1631510sRu
                    public final void onNext(T t2) throws Throwable {
                        if (this.d) {
                            return;
                        }
                        if (this.e != 0) {
                            this.a.onNext(null);
                            return;
                        }
                        try {
                            this.f.accept(t2);
                            this.a.onNext(t2);
                        } catch (Throwable th) {
                            LIZ(th);
                        }
                    }

                    @Override // X.AbstractC1633390sUw, X.InterfaceC1631510sRu
                    public final void onError(Throwable th) throws Throwable {
                        if (this.d) {
                            RxJavaPlugins.LIZJ(th);
                            return;
                        }
                        this.d = true;
                        try {
                            this.g.accept(th);
                            this.a.onError(th);
                        } catch (Throwable th2) {
                            C19882812k3.LIZ(th2);
                            this.a.onError(new CompositeException(th, th2));
                        }
                        try {
                            this.i.run();
                        } catch (Throwable th3) {
                            C19882812k3.LIZ(th3);
                            RxJavaPlugins.LIZJ(th3);
                        }
                    }

                    {
                        this.f = consumer5;
                        this.g = consumer6;
                        this.h = action4;
                        this.i = action5;
                    }
                });
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                C934070aJ0 c934070aJ02 = Functions.LIZJ;
                this.c = consumer;
                this.d = consumer2;
                this.e = action;
                this.f = c934070aJ02;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final Flowable LJIILLIIL(final Function function, int i, int i2) {
        ObjectHelper.requireNonNull(function, "mapper is null");
        ObjectHelper.LIZIZ(i, "maxConcurrency");
        ObjectHelper.LIZIZ(i2, "bufferSize");
        if (this instanceof InterfaceCallableC1629710sP0) {
            final Object objCall = ((InterfaceCallableC1629710sP0) this).call();
            if (objCall == null) {
                return C1632020sSj.b;
            }
            return new Flowable<R>(function, objCall) { // from class: X.0sSU
                public final T b;
                public final Function<? super T, ? extends Publisher<? extends R>> c;

                @Override // io.reactivex.Flowable
                public final void LJJIJL(InterfaceC1631510sRu<? super R> interfaceC1631510sRu) throws Throwable {
                    try {
                        Publisher<? extends R> publisherApply = this.c.apply(this.b);
                        ObjectHelper.requireNonNull(publisherApply, "The mapper returned a null Publisher");
                        Publisher<? extends R> publisher = publisherApply;
                        if (publisher instanceof Callable) {
                            try {
                                Object objCall2 = ((Callable) publisher).call();
                                if (objCall2 == null) {
                                    EmptySubscription.complete(interfaceC1631510sRu);
                                    return;
                                } else {
                                    interfaceC1631510sRu.onSubscribe(new ScalarSubscription(interfaceC1631510sRu, objCall2));
                                    return;
                                }
                            } catch (Throwable th) {
                                C19882812k3.LIZ(th);
                                EmptySubscription.error(th, interfaceC1631510sRu);
                                return;
                            }
                        }
                        publisher.subscribe(interfaceC1631510sRu);
                    } catch (Throwable th2) {
                        EmptySubscription.error(th2, interfaceC1631510sRu);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.b = objCall;
                    this.c = function;
                }
            };
        }
        return new FlowableFlatMap(this, function, i, i2);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.SPECIAL)
    @CheckReturnValue
    public final Disposable LJJIJIIJIL(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action, Consumer<? super Subscription> consumer3) {
        ObjectHelper.requireNonNull(consumer, "onNext is null");
        ObjectHelper.requireNonNull(consumer2, "onError is null");
        ObjectHelper.requireNonNull(action, "onComplete is null");
        ObjectHelper.requireNonNull(consumer3, "onSubscribe is null");
        LambdaSubscriber lambdaSubscriber = new LambdaSubscriber(consumer, consumer2, action, consumer3);
        LJJIJIL(lambdaSubscriber);
        return lambdaSubscriber;
    }

    @SchedulerSupport("io.reactivex:computation")
    @BackpressureSupport(BackpressureKind.ERROR)
    @CheckReturnValue
    public static Flowable LJIJJLI(long j, long j2, long j3, TimeUnit timeUnit) {
        Scheduler schedulerComputation = Schedulers.computation();
        if (j2 >= 0) {
            if (j2 == 0) {
                return C1632020sSj.b.LJIIIZ(0L, timeUnit, schedulerComputation);
            }
            long j4 = j + (j2 - 1);
            if (j > 0 && j4 < 0) {
                throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
            }
            ObjectHelper.requireNonNull(timeUnit, "unit is null");
            ObjectHelper.requireNonNull(schedulerComputation, "scheduler is null");
            return new FlowableIntervalRange(j, j4, Math.max(0L, 0L), Math.max(0L, j3), timeUnit, schedulerComputation);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("count >= 0 required but it was ");
        sb.append(j2);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
