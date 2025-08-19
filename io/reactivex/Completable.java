package io.reactivex;

import X.C1629330sOO;
import X.C1629520sOh;
import X.C1630020sPV;
import X.C1631100sRF;
import X.C1631120sRH;
import X.C1631140sRJ;
import X.C1631160sRL;
import X.C1631270sRW;
import X.C1631820sSP;
import X.C1632580sTd;
import X.C1632640sTj;
import X.C19882812k3;
import X.C925940a5t;
import X.C934070aJ0;
import X.InterfaceC1358750lLy;
import X.InterfaceC1629260sOH;
import X.InterfaceC1629530sOi;
import X.InterfaceC1630900sQv;
import X.InterfaceC1631280sRX;
import X.InterfaceC1631300sRZ;
import X.InterfaceC1631340sRd;
import X.InterfaceC1632220sT3;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.SingleObserver;
import io.reactivex.annotations.BackpressureKind;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BlockingMultiObserver;
import io.reactivex.internal.observers.CallbackCompletableObserver;
import io.reactivex.internal.observers.EmptyCompletableObserver;
import io.reactivex.internal.operators.completable.CompletableAndThenCompletable;
import io.reactivex.internal.operators.completable.CompletableCache;
import io.reactivex.internal.operators.completable.CompletableConcat;
import io.reactivex.internal.operators.completable.CompletableConcatArray;
import io.reactivex.internal.operators.completable.CompletableConcatIterable;
import io.reactivex.internal.operators.completable.CompletableCreate;
import io.reactivex.internal.operators.completable.CompletableDelay;
import io.reactivex.internal.operators.completable.CompletableDoFinally;
import io.reactivex.internal.operators.completable.CompletableMerge;
import io.reactivex.internal.operators.completable.CompletableMergeArray;
import io.reactivex.internal.operators.completable.CompletableMergeIterable;
import io.reactivex.internal.operators.completable.CompletableObserveOn;
import io.reactivex.internal.operators.completable.CompletableResumeNext;
import io.reactivex.internal.operators.completable.CompletableSubscribeOn;
import io.reactivex.internal.operators.completable.CompletableTakeUntilCompletable;
import io.reactivex.internal.operators.completable.CompletableTimer;
import io.reactivex.internal.operators.completable.CompletableUsing;
import io.reactivex.internal.operators.flowable.FlowableConcatArray;
import io.reactivex.internal.operators.flowable.FlowableRepeatUntil;
import io.reactivex.internal.operators.flowable.FlowableRepeatWhen;
import io.reactivex.internal.operators.flowable.FlowableRetryBiPredicate;
import io.reactivex.internal.operators.flowable.FlowableRetryWhen;
import io.reactivex.internal.operators.maybe.MaybeDelayWithCompletable;
import io.reactivex.internal.operators.mixed.CompletableAndThenObservable;
import io.reactivex.internal.operators.mixed.CompletableAndThenPublisher;
import io.reactivex.internal.operators.single.SingleDelayWithCompletable;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.TestObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;

/* loaded from: classes27.dex */
public abstract class Completable implements CompletableSource {
    public abstract void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH);

    @SchedulerSupport("none")
    @CheckReturnValue
    public static Completable complete() {
        return new Completable() { // from class: X.0sP3
            @Override // io.reactivex.Completable
            public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
                EmptyDisposable.complete(interfaceC1629260sOH);
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static Completable never() {
        return new Completable() { // from class: X.0sOL
            @Override // io.reactivex.Completable
            public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
                interfaceC1629260sOH.onSubscribe(EmptyDisposable.NEVER);
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable cache() {
        return new CompletableCache(this);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable hide() {
        return new Completable(this) { // from class: X.0sRU
            public final CompletableSource a;

            {
                this.a = this;
            }

            @Override // io.reactivex.Completable
            public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
                this.a.subscribe(new C1631260sRV(interfaceC1629260sOH));
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <T> Single<C1631820sSP<T>> materialize() {
        return new Single<C1631820sSP<T>>(this) { // from class: X.0sRA
            public final Completable a;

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
    public final Completable onErrorComplete() {
        return onErrorComplete(Functions.LJII);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable onTerminateDetach() {
        return new Completable(this) { // from class: X.0sRS
            public final CompletableSource a;

            {
                this.a = this;
            }

            @Override // io.reactivex.Completable
            public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
                this.a.subscribe(new C1631240sRT(interfaceC1629260sOH));
            }
        };
    }

    @SchedulerSupport("none")
    public final void blockingAwait() throws Throwable {
        BlockingMultiObserver blockingMultiObserver = new BlockingMultiObserver();
        subscribe(blockingMultiObserver);
        blockingMultiObserver.blockingGet();
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Throwable blockingGet() throws Throwable {
        BlockingMultiObserver blockingMultiObserver = new BlockingMultiObserver();
        subscribe(blockingMultiObserver);
        return blockingMultiObserver.blockingGetError();
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final TestObserver<Void> test() throws Throwable {
        TestObserver<Void> testObserver = new TestObserver<>();
        subscribe(testObserver);
        return testObserver;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable repeat() {
        return fromPublisher(toFlowable().LJJIII(Long.MAX_VALUE));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final <T> Flowable<T> toFlowable() {
        if (this instanceof InterfaceC1630900sQv) {
            return ((InterfaceC1630900sQv) this).LIZ();
        }
        return new C1631120sRH(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport("none")
    @CheckReturnValue
    public final <T> Maybe<T> toMaybe() {
        if (this instanceof InterfaceC1629530sOi) {
            return ((InterfaceC1629530sOi) this).LIZ();
        }
        return new Maybe<T>(this) { // from class: X.0sOf
            public final CompletableSource a;

            {
                this.a = this;
            }

            @Override // io.reactivex.Maybe
            public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
                this.a.subscribe(new C1629490sOe(interfaceC1629370sOS));
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SchedulerSupport("none")
    @CheckReturnValue
    public final <T> Observable<T> toObservable() {
        if (this instanceof InterfaceC1358750lLy) {
            return ((InterfaceC1358750lLy) this).LIZJ();
        }
        Observable<T> observable = new Observable<T>(this) { // from class: X.0sP2
            public final CompletableSource a;

            {
                this.a = this;
            }

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super T> observer) {
                this.a.subscribe(new C1629720sP1(observer));
            }
        };
        RxJavaPlugins.onAssembly(observable);
        return observable;
    }

    @SchedulerSupport("none")
    public final Disposable subscribe() {
        EmptyCompletableObserver emptyCompletableObserver = new EmptyCompletableObserver();
        subscribe(emptyCompletableObserver);
        return emptyCompletableObserver;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable retry() {
        Flowable flowable = toFlowable();
        flowable.getClass();
        return fromPublisher(flowable.LJJIIJ(Long.MAX_VALUE, Functions.LJII));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <E extends InterfaceC1629260sOH> E subscribeWith(E e) throws Throwable {
        subscribe(e);
        return e;
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static Completable concat(Publisher<? extends CompletableSource> publisher) {
        return concat(publisher, 2);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static Completable amb(Iterable<? extends CompletableSource> iterable) {
        ObjectHelper.requireNonNull(iterable, "sources is null");
        return new C1629330sOO(null, iterable);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static Completable concat(Iterable<? extends CompletableSource> iterable) {
        ObjectHelper.requireNonNull(iterable, "sources is null");
        return new CompletableConcatIterable(iterable);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static Completable create(CompletableOnSubscribe completableOnSubscribe) {
        ObjectHelper.requireNonNull(completableOnSubscribe, "source is null");
        return new CompletableCreate(completableOnSubscribe);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static Completable defer(final Callable<? extends CompletableSource> callable) {
        ObjectHelper.requireNonNull(callable, "completableSupplier");
        return new Completable(callable) { // from class: X.0sOM
            public final Callable<? extends CompletableSource> a;

            {
                this.a = callable;
            }

            @Override // io.reactivex.Completable
            public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) throws Throwable {
                try {
                    CompletableSource completableSourceCall = this.a.call();
                    ObjectHelper.requireNonNull(completableSourceCall, "The completableSupplier returned a null CompletableSource");
                    completableSourceCall.subscribe(interfaceC1629260sOH);
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    EmptyDisposable.error(th, interfaceC1629260sOH);
                }
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static Completable error(final Throwable th) {
        ObjectHelper.requireNonNull(th, "error is null");
        return new Completable(th) { // from class: X.0sQH
            public final Throwable a;

            {
                this.a = th;
            }

            @Override // io.reactivex.Completable
            public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
                EmptyDisposable.error(this.a, interfaceC1629260sOH);
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static Completable fromAction(final Action action) {
        ObjectHelper.requireNonNull(action, "run is null");
        return new Completable(action) { // from class: X.0sOJ
            public final Action a;

            {
                this.a = action;
            }

            @Override // io.reactivex.Completable
            public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) throws Throwable {
                Disposable disposableEmpty = Disposables.empty();
                interfaceC1629260sOH.onSubscribe(disposableEmpty);
                try {
                    this.a.run();
                    if (!disposableEmpty.isDisposed()) {
                        interfaceC1629260sOH.onComplete();
                    }
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    if (!disposableEmpty.isDisposed()) {
                        interfaceC1629260sOH.onError(th);
                    }
                }
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static Completable fromCallable(final Callable<?> callable) {
        ObjectHelper.requireNonNull(callable, "callable is null");
        return new Completable(callable) { // from class: X.0sOI
            public final Callable<?> a;

            {
                this.a = callable;
            }

            @Override // io.reactivex.Completable
            public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) throws Throwable {
                Disposable disposableEmpty = Disposables.empty();
                interfaceC1629260sOH.onSubscribe(disposableEmpty);
                try {
                    this.a.call();
                    if (!disposableEmpty.isDisposed()) {
                        interfaceC1629260sOH.onComplete();
                    }
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    if (!disposableEmpty.isDisposed()) {
                        interfaceC1629260sOH.onError(th);
                    } else {
                        RxJavaPlugins.LIZJ(th);
                    }
                }
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static Completable fromFuture(final Future<?> future) {
        ObjectHelper.requireNonNull(future, "future is null");
        return fromAction(new Action(future) { // from class: X.0sRR
            public final Future<?> a;

            @Override // io.reactivex.functions.Action
            public final void run() throws ExecutionException, InterruptedException {
                this.a.get();
            }

            {
                this.a = future;
            }
        });
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Completable fromMaybe(MaybeSource<T> maybeSource) {
        ObjectHelper.requireNonNull(maybeSource, "maybe is null");
        return new C1629520sOh(maybeSource);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Completable fromObservable(final ObservableSource<T> observableSource) {
        ObjectHelper.requireNonNull(observableSource, "observable is null");
        return new Completable(observableSource) { // from class: X.0sRD
            public final ObservableSource<T> a;

            {
                this.a = observableSource;
            }

            @Override // io.reactivex.Completable
            public final void subscribeActual(final InterfaceC1629260sOH interfaceC1629260sOH) {
                this.a.subscribe(new Observer<T>(interfaceC1629260sOH) { // from class: X.0sRE
                    public final InterfaceC1629260sOH a;

                    @Override // io.reactivex.Observer
                    public final void onNext(T t2) {
                    }

                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                        this.a.onComplete();
                    }

                    {
                        this.a = interfaceC1629260sOH;
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable th) {
                        this.a.onError(th);
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable disposable) {
                        this.a.onSubscribe(disposable);
                    }
                });
            }
        };
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @CheckReturnValue
    public static <T> Completable fromPublisher(final Publisher<T> publisher) {
        ObjectHelper.requireNonNull(publisher, "publisher is null");
        return new Completable(publisher) { // from class: X.0sQi
            public final Publisher<T> a;

            {
                this.a = publisher;
            }

            @Override // io.reactivex.Completable
            public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
                this.a.subscribe(new C1630760sQh(interfaceC1629260sOH));
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static Completable fromRunnable(final Runnable runnable) {
        ObjectHelper.requireNonNull(runnable, "run is null");
        return new Completable(runnable) { // from class: X.0sOK
            public final Runnable a;

            {
                this.a = runnable;
            }

            @Override // io.reactivex.Completable
            public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) throws Throwable {
                Disposable disposableEmpty = Disposables.empty();
                interfaceC1629260sOH.onSubscribe(disposableEmpty);
                try {
                    this.a.run();
                    if (!disposableEmpty.isDisposed()) {
                        interfaceC1629260sOH.onComplete();
                    }
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    if (!disposableEmpty.isDisposed()) {
                        interfaceC1629260sOH.onError(th);
                    }
                }
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <T> Completable fromSingle(SingleSource<T> singleSource) {
        ObjectHelper.requireNonNull(singleSource, "single is null");
        return new C1631100sRF(singleSource);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static Completable merge(Iterable<? extends CompletableSource> iterable) {
        ObjectHelper.requireNonNull(iterable, "sources is null");
        return new CompletableMergeIterable(iterable);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static Completable mergeArrayDelayError(final CompletableSource... completableSourceArr) {
        ObjectHelper.requireNonNull(completableSourceArr, "sources is null");
        return new Completable(completableSourceArr) { // from class: X.0sQP
            public final CompletableSource[] a;

            {
                this.a = completableSourceArr;
            }

            @Override // io.reactivex.Completable
            public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
                CompositeDisposable compositeDisposable = new CompositeDisposable();
                AtomicInteger atomicInteger = new AtomicInteger(this.a.length + 1);
                AtomicThrowable atomicThrowable = new AtomicThrowable();
                interfaceC1629260sOH.onSubscribe(compositeDisposable);
                for (CompletableSource completableSource : this.a) {
                    if (compositeDisposable.isDisposed()) {
                        return;
                    }
                    if (completableSource == null) {
                        atomicThrowable.addThrowable(new NullPointerException("A completable source is null"));
                        atomicInteger.decrementAndGet();
                    } else {
                        completableSource.subscribe(new C1630570sQO(interfaceC1629260sOH, compositeDisposable, atomicThrowable, atomicInteger));
                    }
                }
                if (atomicInteger.decrementAndGet() == 0) {
                    Throwable thTerminate = atomicThrowable.terminate();
                    if (thTerminate == null) {
                        interfaceC1629260sOH.onComplete();
                    } else {
                        interfaceC1629260sOH.onError(thTerminate);
                    }
                }
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static Completable mergeDelayError(final Iterable<? extends CompletableSource> iterable) {
        ObjectHelper.requireNonNull(iterable, "sources is null");
        return new Completable(iterable) { // from class: X.0sQN
            public final Iterable<? extends CompletableSource> a;

            {
                this.a = iterable;
            }

            @Override // io.reactivex.Completable
            public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) throws Throwable {
                CompositeDisposable compositeDisposable = new CompositeDisposable();
                interfaceC1629260sOH.onSubscribe(compositeDisposable);
                try {
                    Iterator<? extends CompletableSource> it = this.a.iterator();
                    ObjectHelper.requireNonNull(it, "The source iterator returned is null");
                    Iterator<? extends CompletableSource> it2 = it;
                    AtomicInteger atomicInteger = new AtomicInteger(1);
                    AtomicThrowable atomicThrowable = new AtomicThrowable();
                    while (!compositeDisposable.isDisposed()) {
                        try {
                            if (it2.hasNext()) {
                                if (compositeDisposable.isDisposed()) {
                                    return;
                                }
                                try {
                                    CompletableSource next = it2.next();
                                    ObjectHelper.requireNonNull(next, "The iterator returned a null CompletableSource");
                                    CompletableSource completableSource = next;
                                    if (compositeDisposable.isDisposed()) {
                                        return;
                                    }
                                    atomicInteger.getAndIncrement();
                                    completableSource.subscribe(new C1630570sQO(interfaceC1629260sOH, compositeDisposable, atomicThrowable, atomicInteger));
                                } catch (Throwable th) {
                                    C19882812k3.LIZ(th);
                                    atomicThrowable.addThrowable(th);
                                }
                            }
                        } catch (Throwable th2) {
                            C19882812k3.LIZ(th2);
                            atomicThrowable.addThrowable(th2);
                        }
                        if (atomicInteger.decrementAndGet() == 0) {
                            Throwable thTerminate = atomicThrowable.terminate();
                            if (thTerminate == null) {
                                interfaceC1629260sOH.onComplete();
                                return;
                            } else {
                                interfaceC1629260sOH.onError(thTerminate);
                                return;
                            }
                        }
                        return;
                    }
                } catch (Throwable th3) {
                    C19882812k3.LIZ(th3);
                    interfaceC1629260sOH.onError(th3);
                }
            }
        };
    }

    public static NullPointerException toNpe(Throwable th) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th);
        return nullPointerException;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <T> Observable<T> andThen(ObservableSource<T> observableSource) {
        ObjectHelper.requireNonNull(observableSource, "next is null");
        CompletableAndThenObservable completableAndThenObservable = new CompletableAndThenObservable(this, observableSource);
        RxJavaPlugins.onAssembly(completableAndThenObservable);
        return completableAndThenObservable;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <R> R as(InterfaceC1631280sRX<? extends R> interfaceC1631280sRX) {
        ObjectHelper.requireNonNull(interfaceC1631280sRX, "converter is null");
        return (R) interfaceC1631280sRX.LIZ(this);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable compose(InterfaceC1631300sRZ interfaceC1631300sRZ) {
        ObjectHelper.requireNonNull(interfaceC1631300sRZ, "transformer is null");
        return wrap(interfaceC1631300sRZ.LIZ(this));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable concatWith(CompletableSource completableSource) {
        ObjectHelper.requireNonNull(completableSource, "other is null");
        return new CompletableAndThenCompletable(this, completableSource);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable doAfterTerminate(Action action) {
        C925940a5t c925940a5t = Functions.LIZLLL;
        C934070aJ0 c934070aJ0 = Functions.LIZJ;
        return doOnLifecycle(c925940a5t, c925940a5t, c934070aJ0, c934070aJ0, action, c934070aJ0);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable doFinally(Action action) {
        ObjectHelper.requireNonNull(action, "onFinally is null");
        return new CompletableDoFinally(this, action);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable doOnComplete(Action action) {
        C925940a5t c925940a5t = Functions.LIZLLL;
        C934070aJ0 c934070aJ0 = Functions.LIZJ;
        return doOnLifecycle(c925940a5t, c925940a5t, action, c934070aJ0, c934070aJ0, c934070aJ0);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable doOnDispose(Action action) {
        C925940a5t c925940a5t = Functions.LIZLLL;
        C934070aJ0 c934070aJ0 = Functions.LIZJ;
        return doOnLifecycle(c925940a5t, c925940a5t, c934070aJ0, c934070aJ0, c934070aJ0, action);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable doOnError(Consumer<? super Throwable> consumer) {
        C925940a5t c925940a5t = Functions.LIZLLL;
        C934070aJ0 c934070aJ0 = Functions.LIZJ;
        return doOnLifecycle(c925940a5t, consumer, c934070aJ0, c934070aJ0, c934070aJ0, c934070aJ0);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable doOnEvent(Consumer<? super Throwable> consumer) {
        ObjectHelper.requireNonNull(consumer, "onEvent is null");
        return new C1631140sRJ(this, consumer);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable doOnSubscribe(Consumer<? super Disposable> consumer) {
        C925940a5t c925940a5t = Functions.LIZLLL;
        C934070aJ0 c934070aJ0 = Functions.LIZJ;
        return doOnLifecycle(consumer, c925940a5t, c934070aJ0, c934070aJ0, c934070aJ0, c934070aJ0);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable doOnTerminate(Action action) {
        C925940a5t c925940a5t = Functions.LIZLLL;
        C934070aJ0 c934070aJ0 = Functions.LIZJ;
        return doOnLifecycle(c925940a5t, c925940a5t, c934070aJ0, action, c934070aJ0, c934070aJ0);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable lift(InterfaceC1631340sRd interfaceC1631340sRd) {
        ObjectHelper.requireNonNull(interfaceC1631340sRd, "onLift is null");
        return new Completable(this) { // from class: X.0sPD
            public final CompletableSource a;

            {
                this.a = this;
            }

            @Override // io.reactivex.Completable
            public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) throws Throwable {
                try {
                    throw null;
                } catch (NullPointerException e) {
                    throw e;
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    RxJavaPlugins.LIZJ(th);
                }
            }
        };
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Completable observeOn(Scheduler scheduler) {
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return new CompletableObserveOn(this, scheduler);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable onErrorComplete(Predicate<? super Throwable> predicate) {
        ObjectHelper.requireNonNull(predicate, "predicate is null");
        return new C1631160sRL(this, predicate);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable onErrorResumeNext(Function<? super Throwable, ? extends CompletableSource> function) {
        ObjectHelper.requireNonNull(function, "errorMapper is null");
        return new CompletableResumeNext(this, function);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable repeat(long j) {
        return fromPublisher(toFlowable().LJJIII(j));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <T> Observable<T> startWith(Observable<T> observable) {
        ObjectHelper.requireNonNull(observable, "other is null");
        return observable.concatWith(toObservable());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Disposable subscribe(Action action) throws Throwable {
        ObjectHelper.requireNonNull(action, "onComplete is null");
        CallbackCompletableObserver callbackCompletableObserver = new CallbackCompletableObserver(action);
        subscribe(callbackCompletableObserver);
        return callbackCompletableObserver;
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Completable subscribeOn(Scheduler scheduler) {
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return new CompletableSubscribeOn(this, scheduler);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable takeUntil(CompletableSource completableSource) {
        ObjectHelper.requireNonNull(completableSource, "other is null");
        return new CompletableTakeUntilCompletable(this, completableSource);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <T> Single<T> toSingle(Callable<? extends T> callable) {
        ObjectHelper.requireNonNull(callable, "completionValueSupplier is null");
        return new C1630020sPV(this, callable, null);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <T> Single<T> toSingleDefault(T t2) {
        ObjectHelper.requireNonNull(t2, "completionValue is null");
        return new C1630020sPV(this, null, t2);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Completable unsubscribeOn(final Scheduler scheduler) {
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return new Completable(this, scheduler) { // from class: X.0sP7
            public final CompletableSource a;
            public final Scheduler b;

            @Override // io.reactivex.Completable
            public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
                this.a.subscribe(new RunnableC1629770sP6(interfaceC1629260sOH, this.b));
            }

            {
                this.a = this;
                this.b = scheduler;
            }
        };
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static Completable ambArray(CompletableSource... completableSourceArr) {
        ObjectHelper.requireNonNull(completableSourceArr, "sources is null");
        if (completableSourceArr.length == 0) {
            return complete();
        }
        if (completableSourceArr.length == 1) {
            return wrap(completableSourceArr[0]);
        }
        return new C1629330sOO(completableSourceArr, null);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static Completable concatArray(CompletableSource... completableSourceArr) {
        ObjectHelper.requireNonNull(completableSourceArr, "sources is null");
        if (completableSourceArr.length == 0) {
            return complete();
        }
        if (completableSourceArr.length == 1) {
            return wrap(completableSourceArr[0]);
        }
        return new CompletableConcatArray(completableSourceArr);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static Completable error(final Callable<? extends Throwable> callable) {
        ObjectHelper.requireNonNull(callable, "errorSupplier is null");
        return new Completable(callable) { // from class: X.0sON
            public final Callable<? extends Throwable> a;

            {
                this.a = callable;
            }

            @Override // io.reactivex.Completable
            public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) throws Throwable {
                try {
                    Throwable thCall = this.a.call();
                    ObjectHelper.requireNonNull(thCall, "The error returned is null");
                    th = thCall;
                } catch (Throwable th) {
                    th = th;
                    C19882812k3.LIZ(th);
                }
                EmptyDisposable.error(th, interfaceC1629260sOH);
            }
        };
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @CheckReturnValue
    public static Completable merge(Publisher<? extends CompletableSource> publisher) {
        return merge0(publisher, UserPublishActiveness.INVALID_VALUE, false);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static Completable mergeArray(CompletableSource... completableSourceArr) {
        ObjectHelper.requireNonNull(completableSourceArr, "sources is null");
        if (completableSourceArr.length == 0) {
            return complete();
        }
        if (completableSourceArr.length == 1) {
            return wrap(completableSourceArr[0]);
        }
        return new CompletableMergeArray(completableSourceArr);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @CheckReturnValue
    public static Completable mergeDelayError(Publisher<? extends CompletableSource> publisher) {
        return merge0(publisher, UserPublishActiveness.INVALID_VALUE, true);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static Completable unsafeCreate(CompletableSource completableSource) {
        ObjectHelper.requireNonNull(completableSource, "source is null");
        if (!(completableSource instanceof Completable)) {
            return new C1631270sRW(completableSource);
        }
        throw new IllegalArgumentException("Use of unsafeCreate(Completable)!");
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static Completable wrap(CompletableSource completableSource) {
        ObjectHelper.requireNonNull(completableSource, "source is null");
        if (completableSource instanceof Completable) {
            return (Completable) completableSource;
        }
        return new C1631270sRW(completableSource);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable ambWith(CompletableSource completableSource) {
        ObjectHelper.requireNonNull(completableSource, "other is null");
        return ambArray(this, completableSource);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final <T> Flowable<T> andThen(Publisher<T> publisher) {
        ObjectHelper.requireNonNull(publisher, "next is null");
        return new CompletableAndThenPublisher(this, publisher);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable mergeWith(CompletableSource completableSource) {
        ObjectHelper.requireNonNull(completableSource, "other is null");
        return mergeArray(this, completableSource);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable repeatUntil(InterfaceC1632220sT3 interfaceC1632220sT3) {
        Flowable flowable = toFlowable();
        flowable.getClass();
        ObjectHelper.requireNonNull(interfaceC1632220sT3, "stop is null");
        return fromPublisher(new FlowableRepeatUntil(flowable, interfaceC1632220sT3));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable repeatWhen(Function<? super Flowable<Object>, ? extends Publisher<?>> function) {
        Flowable flowable = toFlowable();
        flowable.getClass();
        ObjectHelper.requireNonNull(function, "handler is null");
        return fromPublisher(new FlowableRepeatWhen(flowable, function));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable retry(long j) {
        Flowable flowable = toFlowable();
        flowable.getClass();
        return fromPublisher(flowable.LJJIIJ(j, Functions.LJII));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable retryWhen(Function<? super Flowable<Throwable>, ? extends Publisher<?>> function) {
        Flowable flowable = toFlowable();
        flowable.getClass();
        ObjectHelper.requireNonNull(function, "handler is null");
        return fromPublisher(new FlowableRetryWhen(flowable, function));
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final <T> Flowable<T> startWith(Publisher<T> publisher) {
        ObjectHelper.requireNonNull(publisher, "other is null");
        Flowable<T> flowable = toFlowable();
        flowable.getClass();
        ObjectHelper.requireNonNull(publisher, "other is null");
        return new FlowableConcatArray(new Publisher[]{publisher, flowable});
    }

    @Override // io.reactivex.CompletableSource
    @SchedulerSupport("none")
    public final void subscribe(InterfaceC1629260sOH interfaceC1629260sOH) throws Throwable {
        ObjectHelper.requireNonNull(interfaceC1629260sOH, "s is null");
        try {
            ObjectHelper.requireNonNull(interfaceC1629260sOH, "The RxJavaPlugins.onSubscribe hook returned a null CompletableObserver. Please check the handler provided to RxJavaPlugins.setOnCompletableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            subscribeActual(interfaceC1629260sOH);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            RxJavaPlugins.LIZJ(th);
            throw toNpe(th);
        }
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final TestObserver<Void> test(boolean z) throws Throwable {
        TestObserver<Void> testObserver = new TestObserver<>();
        if (z) {
            testObserver.dispose();
        }
        subscribe(testObserver);
        return testObserver;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <U> U to(Function<? super Completable, U> function) throws Throwable {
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
    public final <T> Single<T> andThen(SingleSource<T> singleSource) {
        ObjectHelper.requireNonNull(singleSource, "next is null");
        return new SingleDelayWithCompletable(singleSource, this);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable retry(BiPredicate<? super Integer, ? super Throwable> biPredicate) {
        Flowable flowable = toFlowable();
        flowable.getClass();
        ObjectHelper.requireNonNull(biPredicate, "predicate is null");
        return fromPublisher(new FlowableRetryBiPredicate(flowable, biPredicate));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable startWith(CompletableSource completableSource) {
        ObjectHelper.requireNonNull(completableSource, "other is null");
        return concatArray(completableSource, this);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable andThen(CompletableSource completableSource) {
        ObjectHelper.requireNonNull(completableSource, "next is null");
        return new CompletableAndThenCompletable(this, completableSource);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable retry(Predicate<? super Throwable> predicate) {
        return fromPublisher(toFlowable().LJJIIJ(Long.MAX_VALUE, predicate));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <T> Maybe<T> andThen(MaybeSource<T> maybeSource) {
        ObjectHelper.requireNonNull(maybeSource, "next is null");
        return new MaybeDelayWithCompletable(maybeSource, this);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static Completable merge(Publisher<? extends CompletableSource> publisher, int i) {
        return merge0(publisher, i, false);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static Completable mergeDelayError(Publisher<? extends CompletableSource> publisher, int i) {
        return merge0(publisher, i, true);
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public static Completable timer(long j, TimeUnit timeUnit) {
        return timer(j, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Completable delaySubscription(long j, TimeUnit timeUnit) {
        return delaySubscription(j, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Completable retry(long j, Predicate<? super Throwable> predicate) {
        return fromPublisher(toFlowable().LJJIIJ(j, predicate));
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static Completable concat(Publisher<? extends CompletableSource> publisher, int i) {
        ObjectHelper.requireNonNull(publisher, "sources is null");
        ObjectHelper.LIZIZ(i, "prefetch");
        return new CompletableConcat(publisher, i);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final boolean blockingAwait(long j, TimeUnit timeUnit) throws Throwable {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        BlockingMultiObserver blockingMultiObserver = new BlockingMultiObserver();
        subscribe(blockingMultiObserver);
        return blockingMultiObserver.blockingAwait(j, timeUnit);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Throwable blockingGet(long j, TimeUnit timeUnit) throws Throwable {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        BlockingMultiObserver blockingMultiObserver = new BlockingMultiObserver();
        subscribe(blockingMultiObserver);
        return blockingMultiObserver.blockingGetError(j, timeUnit);
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Completable delay(long j, TimeUnit timeUnit) {
        return delay(j, timeUnit, Schedulers.computation(), false);
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Completable timeout(long j, TimeUnit timeUnit) {
        return timeout0(j, timeUnit, Schedulers.computation(), null);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Disposable subscribe(Action action, Consumer<? super Throwable> consumer) throws Throwable {
        ObjectHelper.requireNonNull(consumer, "onError is null");
        ObjectHelper.requireNonNull(action, "onComplete is null");
        CallbackCompletableObserver callbackCompletableObserver = new CallbackCompletableObserver(consumer, action);
        subscribe(callbackCompletableObserver);
        return callbackCompletableObserver;
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <R> Completable using(Callable<R> callable, Function<? super R, ? extends CompletableSource> function, Consumer<? super R> consumer) {
        return using(callable, function, consumer, true);
    }

    @SchedulerSupport("none")
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static Completable merge0(Publisher<? extends CompletableSource> publisher, int i, boolean z) {
        ObjectHelper.requireNonNull(publisher, "sources is null");
        ObjectHelper.LIZIZ(i, "maxConcurrency");
        return new CompletableMerge(publisher, i, z);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Completable delay(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return delay(j, timeUnit, scheduler, false);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Completable timeout(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return timeout0(j, timeUnit, scheduler, null);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public static Completable timer(long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return new CompletableTimer(j, timeUnit, scheduler);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Completable delaySubscription(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return timer(j, timeUnit, scheduler).andThen(this);
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Completable timeout(long j, TimeUnit timeUnit, CompletableSource completableSource) {
        ObjectHelper.requireNonNull(completableSource, "other is null");
        return timeout0(j, timeUnit, Schedulers.computation(), completableSource);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    private Completable timeout0(long j, TimeUnit timeUnit, Scheduler scheduler, CompletableSource completableSource) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return new C1632580sTd(this, j, timeUnit, scheduler, completableSource);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public static <R> Completable using(Callable<R> callable, Function<? super R, ? extends CompletableSource> function, Consumer<? super R> consumer, boolean z) {
        ObjectHelper.requireNonNull(callable, "resourceSupplier is null");
        ObjectHelper.requireNonNull(function, "completableFunction is null");
        ObjectHelper.requireNonNull(consumer, "disposer is null");
        return new CompletableUsing(callable, function, consumer, z);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Completable delay(long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return new CompletableDelay(this, j, timeUnit, scheduler, z);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Completable timeout(long j, TimeUnit timeUnit, Scheduler scheduler, CompletableSource completableSource) {
        ObjectHelper.requireNonNull(completableSource, "other is null");
        return timeout0(j, timeUnit, scheduler, completableSource);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    private Completable doOnLifecycle(Consumer<? super Disposable> consumer, Consumer<? super Throwable> consumer2, Action action, Action action2, Action action3, Action action4) {
        ObjectHelper.requireNonNull(consumer, "onSubscribe is null");
        ObjectHelper.requireNonNull(consumer2, "onError is null");
        ObjectHelper.requireNonNull(action, "onComplete is null");
        ObjectHelper.requireNonNull(action2, "onTerminate is null");
        ObjectHelper.requireNonNull(action3, "onAfterTerminate is null");
        ObjectHelper.requireNonNull(action4, "onDispose is null");
        return new C1632640sTj(this, consumer, consumer2, action, action2, action3, action4);
    }
}
