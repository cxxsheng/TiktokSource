package io.reactivex.internal.operators.observable;

import X.C1632780sTx;
import X.C19882812k3;
import X.InterfaceC1633780sVZ;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.observable.ObservableGroupJoin;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class ObservableJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractObservableWithUpstream<TLeft, R> {
    public final ObservableSource<? extends TRight> a;
    public final Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> b;
    public final Function<? super TRight, ? extends ObservableSource<TRightEnd>> c;
    public final BiFunction<? super TLeft, ? super TRight, ? extends R> d;

    public static final class JoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Disposable, InterfaceC1633780sVZ {
        public static final long serialVersionUID = -6071216598687999801L;
        public volatile boolean cancelled;
        public final Observer<? super R> downstream;
        public final Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> leftEnd;
        public int leftIndex;
        public final BiFunction<? super TLeft, ? super TRight, ? extends R> resultSelector;
        public final Function<? super TRight, ? extends ObservableSource<TRightEnd>> rightEnd;
        public int rightIndex;
        public static final Integer LEFT_VALUE = 1;
        public static final Integer RIGHT_VALUE = 2;
        public static final Integer LEFT_CLOSE = 3;
        public static final Integer RIGHT_CLOSE = 4;
        public final CompositeDisposable disposables = new CompositeDisposable();
        public final C1632780sTx<Object> queue = new C1632780sTx<>(Observable.bufferSize());
        public final Map<Integer, TLeft> lefts = new LinkedHashMap();
        public final Map<Integer, TRight> rights = new LinkedHashMap();
        public final AtomicReference<Throwable> error = new AtomicReference<>();
        public final AtomicInteger active = new AtomicInteger(2);

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.cancelled;
        }

        public void cancelAll() {
            this.disposables.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                cancelAll();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        public void drain() throws Throwable {
            boolean z;
            boolean z2;
            if (getAndIncrement() != 0) {
                return;
            }
            C1632780sTx<?> c1632780sTx = this.queue;
            Observer<? super R> observer = this.downstream;
            int iAddAndGet = 1;
            while (!this.cancelled) {
                if (this.error.get() != null) {
                    c1632780sTx.clear();
                    cancelAll();
                    errorAll(observer);
                    return;
                }
                if (this.active.get() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                Object objPoll = c1632780sTx.poll();
                if (objPoll == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z) {
                    if (z2) {
                        this.lefts.clear();
                        this.rights.clear();
                        this.disposables.dispose();
                        observer.onComplete();
                        return;
                    }
                } else if (z2) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
                Object objPoll2 = c1632780sTx.poll();
                if (objPoll == LEFT_VALUE) {
                    int i = this.leftIndex;
                    this.leftIndex = i + 1;
                    this.lefts.put(Integer.valueOf(i), objPoll2);
                    try {
                        ObservableSource observableSourceApply = this.leftEnd.apply(objPoll2);
                        ObjectHelper.requireNonNull(observableSourceApply, "The leftEnd returned a null ObservableSource");
                        ObservableSource observableSource = observableSourceApply;
                        ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver = new ObservableGroupJoin.LeftRightEndObserver(this, true, i);
                        this.disposables.add(leftRightEndObserver);
                        observableSource.subscribe(leftRightEndObserver);
                        if (this.error.get() != null) {
                            c1632780sTx.clear();
                            cancelAll();
                            errorAll(observer);
                            return;
                        }
                        Iterator<TRight> it = this.rights.values().iterator();
                        while (it.hasNext()) {
                            try {
                                R rApply = this.resultSelector.apply(objPoll2, it.next());
                                ObjectHelper.requireNonNull(rApply, "The resultSelector returned a null value");
                                observer.onNext(rApply);
                            } catch (Throwable th) {
                                fail(th, observer, c1632780sTx);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        fail(th2, observer, c1632780sTx);
                        return;
                    }
                } else if (objPoll == RIGHT_VALUE) {
                    int i2 = this.rightIndex;
                    this.rightIndex = i2 + 1;
                    this.rights.put(Integer.valueOf(i2), objPoll2);
                    try {
                        ObservableSource observableSourceApply2 = this.rightEnd.apply(objPoll2);
                        ObjectHelper.requireNonNull(observableSourceApply2, "The rightEnd returned a null ObservableSource");
                        ObservableSource observableSource2 = observableSourceApply2;
                        ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver2 = new ObservableGroupJoin.LeftRightEndObserver(this, false, i2);
                        this.disposables.add(leftRightEndObserver2);
                        observableSource2.subscribe(leftRightEndObserver2);
                        if (this.error.get() != null) {
                            c1632780sTx.clear();
                            cancelAll();
                            errorAll(observer);
                            return;
                        }
                        Iterator<TLeft> it2 = this.lefts.values().iterator();
                        while (it2.hasNext()) {
                            try {
                                R rApply2 = this.resultSelector.apply(it2.next(), objPoll2);
                                ObjectHelper.requireNonNull(rApply2, "The resultSelector returned a null value");
                                observer.onNext(rApply2);
                            } catch (Throwable th3) {
                                fail(th3, observer, c1632780sTx);
                                return;
                            }
                        }
                    } catch (Throwable th4) {
                        fail(th4, observer, c1632780sTx);
                        return;
                    }
                } else if (objPoll == LEFT_CLOSE) {
                    ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver3 = (ObservableGroupJoin.LeftRightEndObserver) objPoll2;
                    this.lefts.remove(Integer.valueOf(leftRightEndObserver3.index));
                    this.disposables.remove(leftRightEndObserver3);
                } else {
                    ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver4 = (ObservableGroupJoin.LeftRightEndObserver) objPoll2;
                    this.rights.remove(Integer.valueOf(leftRightEndObserver4.index));
                    this.disposables.remove(leftRightEndObserver4);
                }
            }
            c1632780sTx.clear();
        }

        @Override // X.InterfaceC1633780sVZ
        public void innerCloseError(Throwable th) throws Throwable {
            if (ExceptionHelper.LIZ(this.error, th)) {
                drain();
            } else {
                RxJavaPlugins.LIZJ(th);
            }
        }

        @Override // X.InterfaceC1633780sVZ
        public void innerComplete(ObservableGroupJoin.LeftRightObserver leftRightObserver) throws Throwable {
            this.disposables.delete(leftRightObserver);
            this.active.decrementAndGet();
            drain();
        }

        public void errorAll(Observer<?> observer) {
            Throwable thLIZIZ = ExceptionHelper.LIZIZ(this.error);
            this.lefts.clear();
            this.rights.clear();
            observer.onError(thLIZIZ);
        }

        @Override // X.InterfaceC1633780sVZ
        public void innerError(Throwable th) throws Throwable {
            if (ExceptionHelper.LIZ(this.error, th)) {
                this.active.decrementAndGet();
                drain();
            } else {
                RxJavaPlugins.LIZJ(th);
            }
        }

        @Override // X.InterfaceC1633780sVZ
        public void innerClose(boolean z, ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver) throws Throwable {
            Integer num;
            synchronized (this) {
                C1632780sTx<Object> c1632780sTx = this.queue;
                if (z) {
                    num = LEFT_CLOSE;
                } else {
                    num = RIGHT_CLOSE;
                }
                c1632780sTx.LIZ(num, leftRightEndObserver);
            }
            drain();
        }

        @Override // X.InterfaceC1633780sVZ
        public void innerValue(boolean z, Object obj) throws Throwable {
            Integer num;
            synchronized (this) {
                C1632780sTx<Object> c1632780sTx = this.queue;
                if (z) {
                    num = LEFT_VALUE;
                } else {
                    num = RIGHT_VALUE;
                }
                c1632780sTx.LIZ(num, obj);
            }
            drain();
        }

        public void fail(Throwable th, Observer<?> observer, C1632780sTx<?> c1632780sTx) throws Throwable {
            C19882812k3.LIZ(th);
            ExceptionHelper.LIZ(this.error, th);
            c1632780sTx.clear();
            cancelAll();
            errorAll(observer);
        }

        public JoinDisposable(Observer<? super R> observer, Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> function, Function<? super TRight, ? extends ObservableSource<TRightEnd>> function2, BiFunction<? super TLeft, ? super TRight, ? extends R> biFunction) {
            this.downstream = observer;
            this.leftEnd = function;
            this.rightEnd = function2;
            this.resultSelector = biFunction;
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        JoinDisposable joinDisposable = new JoinDisposable(observer, this.b, this.c, this.d);
        observer.onSubscribe(joinDisposable);
        ObservableGroupJoin.LeftRightObserver leftRightObserver = new ObservableGroupJoin.LeftRightObserver(joinDisposable, true);
        joinDisposable.disposables.add(leftRightObserver);
        ObservableGroupJoin.LeftRightObserver leftRightObserver2 = new ObservableGroupJoin.LeftRightObserver(joinDisposable, false);
        joinDisposable.disposables.add(leftRightObserver2);
        this.source.subscribe(leftRightObserver);
        this.a.subscribe(leftRightObserver2);
    }

    public ObservableJoin(ObservableSource<TLeft> observableSource, ObservableSource<? extends TRight> observableSource2, Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> function, Function<? super TRight, ? extends ObservableSource<TRightEnd>> function2, BiFunction<? super TLeft, ? super TRight, ? extends R> biFunction) {
        super(observableSource);
        this.a = observableSource2;
        this.b = function;
        this.c = function2;
        this.d = biFunction;
    }
}
