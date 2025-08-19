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
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.UnicastSubject;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class ObservableGroupJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractObservableWithUpstream<TLeft, R> {
    public final ObservableSource<? extends TRight> a;
    public final Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> b;
    public final Function<? super TRight, ? extends ObservableSource<TRightEnd>> c;
    public final BiFunction<? super TLeft, ? super Observable<TRight>, ? extends R> d;

    public static final class GroupJoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Disposable, InterfaceC1633780sVZ {
        public static final long serialVersionUID = -6071216598687999801L;
        public volatile boolean cancelled;
        public final Observer<? super R> downstream;
        public final Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> leftEnd;
        public int leftIndex;
        public final BiFunction<? super TLeft, ? super Observable<TRight>, ? extends R> resultSelector;
        public final Function<? super TRight, ? extends ObservableSource<TRightEnd>> rightEnd;
        public int rightIndex;
        public static final Integer LEFT_VALUE = 1;
        public static final Integer RIGHT_VALUE = 2;
        public static final Integer LEFT_CLOSE = 3;
        public static final Integer RIGHT_CLOSE = 4;
        public final CompositeDisposable disposables = new CompositeDisposable();
        public final C1632780sTx<Object> queue = new C1632780sTx<>(Observable.bufferSize());
        public final Map<Integer, UnicastSubject<TRight>> lefts = new LinkedHashMap();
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
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            cancelAll();
            if (getAndIncrement() == 0) {
                this.queue.clear();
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
                        Iterator<UnicastSubject<TRight>> it = this.lefts.values().iterator();
                        while (it.hasNext()) {
                            it.next().onComplete();
                        }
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
                    UnicastSubject unicastSubject = new UnicastSubject(Observable.bufferSize());
                    int i = this.leftIndex;
                    this.leftIndex = i + 1;
                    this.lefts.put(Integer.valueOf(i), unicastSubject);
                    try {
                        ObservableSource observableSourceApply = this.leftEnd.apply(objPoll2);
                        ObjectHelper.requireNonNull(observableSourceApply, "The leftEnd returned a null ObservableSource");
                        ObservableSource observableSource = observableSourceApply;
                        LeftRightEndObserver leftRightEndObserver = new LeftRightEndObserver(this, true, i);
                        this.disposables.add(leftRightEndObserver);
                        observableSource.subscribe(leftRightEndObserver);
                        if (this.error.get() != null) {
                            c1632780sTx.clear();
                            cancelAll();
                            errorAll(observer);
                            return;
                        }
                        try {
                            R rApply = this.resultSelector.apply(objPoll2, unicastSubject);
                            ObjectHelper.requireNonNull(rApply, "The resultSelector returned a null value");
                            observer.onNext(rApply);
                            Iterator<TRight> it2 = this.rights.values().iterator();
                            while (it2.hasNext()) {
                                unicastSubject.onNext(it2.next());
                            }
                        } catch (Throwable th) {
                            fail(th, observer, c1632780sTx);
                            return;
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
                        LeftRightEndObserver leftRightEndObserver2 = new LeftRightEndObserver(this, false, i2);
                        this.disposables.add(leftRightEndObserver2);
                        observableSource2.subscribe(leftRightEndObserver2);
                        if (this.error.get() != null) {
                            c1632780sTx.clear();
                            cancelAll();
                            errorAll(observer);
                            return;
                        } else {
                            Iterator<UnicastSubject<TRight>> it3 = this.lefts.values().iterator();
                            while (it3.hasNext()) {
                                it3.next().onNext(objPoll2);
                            }
                        }
                    } catch (Throwable th3) {
                        fail(th3, observer, c1632780sTx);
                        return;
                    }
                } else if (objPoll == LEFT_CLOSE) {
                    LeftRightEndObserver leftRightEndObserver3 = (LeftRightEndObserver) objPoll2;
                    UnicastSubject<TRight> unicastSubjectRemove = this.lefts.remove(Integer.valueOf(leftRightEndObserver3.index));
                    this.disposables.remove(leftRightEndObserver3);
                    if (unicastSubjectRemove != null) {
                        unicastSubjectRemove.onComplete();
                    }
                } else if (objPoll == RIGHT_CLOSE) {
                    LeftRightEndObserver leftRightEndObserver4 = (LeftRightEndObserver) objPoll2;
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
        public void innerComplete(LeftRightObserver leftRightObserver) throws Throwable {
            this.disposables.delete(leftRightObserver);
            this.active.decrementAndGet();
            drain();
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

        public void errorAll(Observer<?> observer) {
            Throwable thLIZIZ = ExceptionHelper.LIZIZ(this.error);
            Iterator<UnicastSubject<TRight>> it = this.lefts.values().iterator();
            while (it.hasNext()) {
                it.next().onError(thLIZIZ);
            }
            this.lefts.clear();
            this.rights.clear();
            observer.onError(thLIZIZ);
        }

        @Override // X.InterfaceC1633780sVZ
        public void innerClose(boolean z, LeftRightEndObserver leftRightEndObserver) throws Throwable {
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

        public GroupJoinDisposable(Observer<? super R> observer, Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> function, Function<? super TRight, ? extends ObservableSource<TRightEnd>> function2, BiFunction<? super TLeft, ? super Observable<TRight>, ? extends R> biFunction) {
            this.downstream = observer;
            this.leftEnd = function;
            this.rightEnd = function2;
            this.resultSelector = biFunction;
        }
    }

    public static final class LeftRightEndObserver extends AtomicReference<Disposable> implements Observer<Object>, Disposable {
        public static final long serialVersionUID = 1883890389173668373L;
        public final int index;
        public final boolean isLeft;
        public final InterfaceC1633780sVZ parent;

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.parent.innerClose(this.isLeft, this);
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            DisposableHelper.setOnce(this, disposable);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.parent.innerCloseError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (DisposableHelper.dispose(this)) {
                this.parent.innerClose(this.isLeft, this);
            }
        }

        public LeftRightEndObserver(InterfaceC1633780sVZ interfaceC1633780sVZ, boolean z, int i) {
            this.parent = interfaceC1633780sVZ;
            this.isLeft = z;
            this.index = i;
        }
    }

    public static final class LeftRightObserver extends AtomicReference<Disposable> implements Observer<Object>, Disposable {
        public static final long serialVersionUID = 1883890389173668373L;
        public final boolean isLeft;
        public final InterfaceC1633780sVZ parent;

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.parent.innerComplete(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            DisposableHelper.setOnce(this, disposable);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.parent.innerError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.parent.innerValue(this.isLeft, obj);
        }

        public LeftRightObserver(InterfaceC1633780sVZ interfaceC1633780sVZ, boolean z) {
            this.parent = interfaceC1633780sVZ;
            this.isLeft = z;
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        GroupJoinDisposable groupJoinDisposable = new GroupJoinDisposable(observer, this.b, this.c, this.d);
        observer.onSubscribe(groupJoinDisposable);
        LeftRightObserver leftRightObserver = new LeftRightObserver(groupJoinDisposable, true);
        groupJoinDisposable.disposables.add(leftRightObserver);
        LeftRightObserver leftRightObserver2 = new LeftRightObserver(groupJoinDisposable, false);
        groupJoinDisposable.disposables.add(leftRightObserver2);
        this.source.subscribe(leftRightObserver);
        this.a.subscribe(leftRightObserver2);
    }

    public ObservableGroupJoin(ObservableSource<TLeft> observableSource, ObservableSource<? extends TRight> observableSource2, Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> function, Function<? super TRight, ? extends ObservableSource<TRightEnd>> function2, BiFunction<? super TLeft, ? super Observable<TRight>, ? extends R> biFunction) {
        super(observableSource);
        this.a = observableSource2;
        this.b = function;
        this.c = function2;
        this.d = biFunction;
    }
}
