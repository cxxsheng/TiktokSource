package io.reactivex.internal.operators.observable;

import X.C0UVS;
import X.C1632560sTb;
import X.C1632700sTp;
import X.C1632740sTt;
import X.C19882812k3;
import X.InterfaceC1632720sTr;
import X.InterfaceC1632750sTu;
import defpackage.DuxComposeApiImplAndroid;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.HasUpstreamObservableSource;
import io.reactivex.internal.operators.observable.ObservableReplay;
import io.reactivex.internal.operators.observable.ObserverResourceWrapper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class ObservableReplay<T> extends ConnectableObservable<T> implements HasUpstreamObservableSource<T>, C0UVS {
    public static final C1632740sTt e = new InterfaceC1632750sTu<Object>() { // from class: X.0sTt
        @Override // X.InterfaceC1632750sTu
        public final InterfaceC1632720sTr<Object> call() {
            return new ObservableReplay.UnboundedReplayBuffer(16);
        }
    };
    public final ObservableSource<T> a;
    public final AtomicReference<ReplayObserver<T>> b;
    public final InterfaceC1632750sTu<T> c;
    public final ObservableSource<T> d;

    public static abstract class BoundedReplayBuffer<T> extends AtomicReference<Node> implements InterfaceC1632720sTr<T> {
        public static final long serialVersionUID = 2346567790059478686L;
        public int size;
        public Node tail;

        public Object enterTransform(Object obj) {
            return obj;
        }

        public Object leaveTransform(Object obj) {
            return obj;
        }

        public abstract void truncate();

        public void truncateFinal() {
            trimHead();
        }

        public Node getHead() {
            return get();
        }

        public BoundedReplayBuffer() {
            Node node = new Node(null);
            this.tail = node;
            set(node);
        }

        @Override // X.InterfaceC1632720sTr
        public final void complete() {
            addLast(new Node(enterTransform(NotificationLite.complete())));
            truncateFinal();
        }

        public boolean hasCompleted() {
            Object obj = this.tail.value;
            if (obj != null && NotificationLite.isComplete(leaveTransform(obj))) {
                return true;
            }
            return false;
        }

        public boolean hasError() {
            Object obj = this.tail.value;
            if (obj != null && NotificationLite.isError(leaveTransform(obj))) {
                return true;
            }
            return false;
        }

        public final void removeFirst() {
            this.size--;
            setFirst(get().get());
        }

        public final void trimHead() {
            Node node = get();
            if (node.value != null) {
                Node node2 = new Node(null);
                node2.lazySet(node.get());
                set(node2);
            }
        }

        public final void setFirst(Node node) {
            set(node);
        }

        public final void addLast(Node node) {
            this.tail.set(node);
            this.tail = node;
            this.size++;
        }

        @Override // X.InterfaceC1632720sTr
        public final void error(Throwable th) {
            addLast(new Node(enterTransform(NotificationLite.error(th))));
            truncateFinal();
        }

        @Override // X.InterfaceC1632720sTr
        public final void next(T t2) {
            NotificationLite.next(t2);
            addLast(new Node(enterTransform(t2)));
            truncate();
        }

        public final void removeSome(int i) {
            Node node = get();
            while (i > 0) {
                node = node.get();
                i--;
                this.size--;
            }
            setFirst(node);
        }

        public final void collect(Collection<? super T> collection) {
            Node head = getHead();
            while (true) {
                head = head.get();
                if (head != null) {
                    DuxComposeApiImplAndroid duxComposeApiImplAndroid = (Object) leaveTransform(head.value);
                    if (!NotificationLite.isComplete(duxComposeApiImplAndroid) && !NotificationLite.isError(duxComposeApiImplAndroid)) {
                        NotificationLite.getValue(duxComposeApiImplAndroid);
                        collection.add(duxComposeApiImplAndroid);
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }

        @Override // X.InterfaceC1632720sTr
        public final void replay(InnerDisposable<T> innerDisposable) {
            if (innerDisposable.getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                AtomicReference head = (AtomicReference) innerDisposable.index();
                if (head == null) {
                    head = getHead();
                    innerDisposable.index = head;
                }
                while (!innerDisposable.isDisposed()) {
                    Node node = (Node) head.get();
                    if (node != null) {
                        if (NotificationLite.accept(leaveTransform(node.value), innerDisposable.child)) {
                            innerDisposable.index = null;
                            return;
                        }
                        head = node;
                    } else {
                        innerDisposable.index = head;
                        iAddAndGet = innerDisposable.addAndGet(-iAddAndGet);
                    }
                }
                innerDisposable.index = null;
                return;
            } while (iAddAndGet != 0);
        }
    }

    public static final class InnerDisposable<T> extends AtomicInteger implements Disposable {
        public static final long serialVersionUID = 2728361546769921047L;
        public volatile boolean cancelled;
        public final Observer<? super T> child;
        public Object index;
        public final ReplayObserver<T> parent;

        public <U> U index() {
            return (U) this.index;
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.parent.remove(this);
                this.index = null;
            }
        }

        public InnerDisposable(ReplayObserver<T> replayObserver, Observer<? super T> observer) {
            this.parent = replayObserver;
            this.child = observer;
        }
    }

    @Override // io.reactivex.internal.fuseable.HasUpstreamObservableSource
    public final ObservableSource<T> source() {
        return this.a;
    }

    public static final class ReplayObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable {
        public static final InnerDisposable[] EMPTY = new InnerDisposable[0];
        public static final InnerDisposable[] TERMINATED = new InnerDisposable[0];
        public static final long serialVersionUID = -533785617179540163L;
        public final InterfaceC1632720sTr<T> buffer;
        public boolean done;
        public final AtomicReference<InnerDisposable[]> observers = new AtomicReference<>(EMPTY);
        public final AtomicBoolean shouldConnect = new AtomicBoolean();

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.observers.set(TERMINATED);
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            if (this.observers.get() == TERMINATED) {
                return true;
            }
            return false;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.buffer.complete();
                replayFinal();
            }
        }

        public void replay() {
            for (InnerDisposable<T> innerDisposable : this.observers.get()) {
                this.buffer.replay(innerDisposable);
            }
        }

        public void replayFinal() {
            for (InnerDisposable<T> innerDisposable : this.observers.getAndSet(TERMINATED)) {
                this.buffer.replay(innerDisposable);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(T t2) {
            if (!this.done) {
                this.buffer.next(t2);
                replay();
            }
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.setOnce(this, disposable)) {
                replay();
            }
        }

        public ReplayObserver(InterfaceC1632720sTr<T> interfaceC1632720sTr) {
            this.buffer = interfaceC1632720sTr;
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (!this.done) {
                this.done = true;
                this.buffer.error(th);
                replayFinal();
                return;
            }
            RxJavaPlugins.LIZJ(th);
        }

        public boolean add(InnerDisposable<T> innerDisposable) {
            while (true) {
                InnerDisposable[] innerDisposableArr = this.observers.get();
                if (innerDisposableArr == TERMINATED) {
                    return false;
                }
                int length = innerDisposableArr.length;
                InnerDisposable[] innerDisposableArr2 = new InnerDisposable[length + 1];
                System.arraycopy(innerDisposableArr, 0, innerDisposableArr2, 0, length);
                innerDisposableArr2[length] = innerDisposable;
                AtomicReference<InnerDisposable[]> atomicReference = this.observers;
                while (!atomicReference.compareAndSet(innerDisposableArr, innerDisposableArr2)) {
                    if (atomicReference.get() != innerDisposableArr) {
                        break;
                    }
                }
                return true;
            }
        }

        public void remove(InnerDisposable<T> innerDisposable) {
            InnerDisposable[] innerDisposableArr;
            while (true) {
                InnerDisposable[] innerDisposableArr2 = this.observers.get();
                int length = innerDisposableArr2.length;
                if (length == 0) {
                    return;
                }
                int i = 0;
                while (!innerDisposableArr2[i].equals(innerDisposable)) {
                    i++;
                    if (i >= length) {
                        return;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        innerDisposableArr = EMPTY;
                    } else {
                        innerDisposableArr = new InnerDisposable[length - 1];
                        System.arraycopy(innerDisposableArr2, 0, innerDisposableArr, 0, i);
                        System.arraycopy(innerDisposableArr2, i + 1, innerDisposableArr, i, (length - i) - 1);
                    }
                    AtomicReference<InnerDisposable[]> atomicReference = this.observers;
                    while (!atomicReference.compareAndSet(innerDisposableArr2, innerDisposableArr)) {
                        if (atomicReference.get() != innerDisposableArr2) {
                            break;
                        }
                    }
                    return;
                }
                return;
            }
        }
    }

    public static final class SizeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        public static final long serialVersionUID = -5898283885385201806L;
        public final int limit;

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        public void truncate() {
            if (this.size > this.limit) {
                removeFirst();
            }
        }

        public SizeBoundReplayBuffer(int i) {
            this.limit = i;
        }
    }

    public static final class UnboundedReplayBuffer<T> extends ArrayList<Object> implements InterfaceC1632720sTr<T> {
        public static final long serialVersionUID = 7063189396499112664L;
        public volatile int size;

        @Override // X.InterfaceC1632720sTr
        public void complete() {
            add(NotificationLite.complete());
            this.size++;
        }

        public UnboundedReplayBuffer(int i) {
            super(i);
        }

        @Override // X.InterfaceC1632720sTr
        public void error(Throwable th) {
            add(NotificationLite.error(th));
            this.size++;
        }

        @Override // X.InterfaceC1632720sTr
        public void next(T t2) {
            NotificationLite.next(t2);
            add(t2);
            this.size++;
        }

        @Override // X.InterfaceC1632720sTr
        public void replay(InnerDisposable<T> innerDisposable) {
            int iIntValue;
            if (innerDisposable.getAndIncrement() != 0) {
                return;
            }
            Observer<? super T> observer = innerDisposable.child;
            int iAddAndGet = 1;
            while (!innerDisposable.isDisposed()) {
                int i = this.size;
                Integer num = (Integer) innerDisposable.index();
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                while (iIntValue < i) {
                    if (NotificationLite.accept(get(iIntValue), observer) || innerDisposable.isDisposed()) {
                        return;
                    } else {
                        iIntValue++;
                    }
                }
                innerDisposable.index = Integer.valueOf(iIntValue);
                iAddAndGet = innerDisposable.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    public static final class SizeAndTimeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        public static final long serialVersionUID = 3457957419649567404L;
        public final int limit;
        public final long maxAge;
        public final Scheduler scheduler;
        public final TimeUnit unit;

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        public Node getHead() {
            Node node;
            long jNow = this.scheduler.now(this.unit) - this.maxAge;
            Node node2 = get();
            Node node3 = node2.get();
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node4 == null) {
                    break;
                }
                C1632560sTb c1632560sTb = (C1632560sTb) node4.value;
                if (NotificationLite.isComplete(c1632560sTb.LIZ) || NotificationLite.isError(c1632560sTb.LIZ) || c1632560sTb.LIZIZ > jNow) {
                    break;
                }
                node3 = node4.get();
            }
            return node;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        public void truncateFinal() {
            Node node;
            int i;
            long jNow = this.scheduler.now(this.unit) - this.maxAge;
            Node node2 = get();
            Node node3 = node2.get();
            int i2 = 0;
            while (true) {
                node = node2;
                node2 = node3;
                if (node3 == null || (i = this.size) <= 1 || ((C1632560sTb) node3.value).LIZIZ > jNow) {
                    break;
                }
                i2++;
                this.size = i - 1;
                node3 = node3.get();
            }
            if (i2 != 0) {
                setFirst(node);
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        public void truncate() {
            Node node;
            long jNow = this.scheduler.now(this.unit) - this.maxAge;
            Node node2 = get();
            Node node3 = node2.get();
            int i = 0;
            while (true) {
                node = node2;
                node2 = node3;
                if (node3 != null) {
                    int i2 = this.size;
                    if (i2 > this.limit) {
                        i++;
                        this.size = i2 - 1;
                        node3 = node3.get();
                    } else {
                        if (((C1632560sTb) node3.value).LIZIZ > jNow) {
                            break;
                        }
                        i++;
                        this.size = i2 - 1;
                        node3 = node3.get();
                    }
                } else {
                    break;
                }
            }
            if (i != 0) {
                setFirst(node);
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        public Object leaveTransform(Object obj) {
            return ((C1632560sTb) obj).LIZ;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        public Object enterTransform(Object obj) {
            return new C1632560sTb(obj, this.scheduler.now(this.unit), this.unit);
        }

        public SizeAndTimeBoundReplayBuffer(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.scheduler = scheduler;
            this.limit = i;
            this.maxAge = j;
            this.unit = timeUnit;
        }
    }

    public static final class Node extends AtomicReference<Node> {
        public static final long serialVersionUID = 245354315435971818L;
        public final Object value;

        public Node(Object obj) {
            this.value = obj;
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.d.subscribe(observer);
    }

    @Override // X.C0UVS
    public final void LIZ(Disposable disposable) {
        AtomicReference<ReplayObserver<T>> atomicReference = this.b;
        while (!atomicReference.compareAndSet(disposable, null) && atomicReference.get() == disposable) {
        }
    }

    @Override // io.reactivex.observables.ConnectableObservable
    public final void connect(Consumer<? super Disposable> consumer) throws Throwable {
        ReplayObserver<T> replayObserver;
        boolean z;
        loop0: while (true) {
            replayObserver = this.b.get();
            if (replayObserver != null && !replayObserver.isDisposed()) {
                break;
            }
            ReplayObserver<T> replayObserver2 = new ReplayObserver<>(this.c.call());
            AtomicReference<ReplayObserver<T>> atomicReference = this.b;
            while (!atomicReference.compareAndSet(replayObserver, replayObserver2)) {
                if (atomicReference.get() != replayObserver) {
                    break;
                }
            }
            replayObserver = replayObserver2;
            break loop0;
        }
        if (!replayObserver.shouldConnect.get() && replayObserver.shouldConnect.compareAndSet(false, true)) {
            z = true;
        } else {
            z = false;
        }
        try {
            consumer.accept(replayObserver);
            if (z) {
                this.a.subscribe(replayObserver);
            }
        } catch (Throwable th) {
            if (z) {
                replayObserver.shouldConnect.compareAndSet(true, false);
            }
            C19882812k3.LIZ(th);
            throw ExceptionHelper.wrapOrThrow(th);
        }
    }

    public static ObservableReplay LIZJ(ObservableSource observableSource, final InterfaceC1632750sTu interfaceC1632750sTu) {
        final AtomicReference atomicReference = new AtomicReference();
        return new ObservableReplay(new ObservableSource<T>(atomicReference, interfaceC1632750sTu) { // from class: X.0sTp
            public final AtomicReference<ObservableReplay.ReplayObserver<T>> a;
            public final InterfaceC1632750sTu<T> b;

            @Override // io.reactivex.ObservableSource
            public final void subscribe(Observer<? super T> observer) {
                ObservableReplay.ReplayObserver<T> replayObserver;
                loop0: while (true) {
                    replayObserver = this.a.get();
                    if (replayObserver != null) {
                        break;
                    }
                    replayObserver = new ObservableReplay.ReplayObserver<>(this.b.call());
                    AtomicReference<ObservableReplay.ReplayObserver<T>> atomicReference2 = this.a;
                    while (!atomicReference2.compareAndSet(null, replayObserver)) {
                        if (atomicReference2.get() != null) {
                            break;
                        }
                    }
                    break loop0;
                }
                ObservableReplay.InnerDisposable<T> innerDisposable = new ObservableReplay.InnerDisposable<>(replayObserver, observer);
                observer.onSubscribe(innerDisposable);
                replayObserver.add(innerDisposable);
                if (innerDisposable.isDisposed()) {
                    replayObserver.remove(innerDisposable);
                } else {
                    replayObserver.buffer.replay(innerDisposable);
                }
            }

            {
                this.a = atomicReference;
                this.b = interfaceC1632750sTu;
            }
        }, observableSource, atomicReference, interfaceC1632750sTu);
    }

    public static Observable LIZLLL(final Function function, final Callable callable) {
        Observable<R> observable = new Observable<R>(function, callable) { // from class: X.0sPi
            public final Callable<? extends ConnectableObservable<U>> a;
            public final Function<? super Observable<U>, ? extends ObservableSource<R>> b;

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super R> observer) throws Throwable {
                try {
                    ConnectableObservable<U> connectableObservableCall = this.a.call();
                    ObjectHelper.requireNonNull(connectableObservableCall, "The connectableFactory returned a null ConnectableObservable");
                    ConnectableObservable<U> connectableObservable = connectableObservableCall;
                    ObservableSource observableSourceApply = this.b.apply(connectableObservable);
                    ObjectHelper.requireNonNull(observableSourceApply, "The selector returned a null ObservableSource");
                    ObservableSource observableSource = observableSourceApply;
                    final ObserverResourceWrapper observerResourceWrapper = new ObserverResourceWrapper(observer);
                    observableSource.subscribe(observerResourceWrapper);
                    connectableObservable.connect(new Consumer<Disposable>(observerResourceWrapper) { // from class: X.0sPj
                        public final ObserverResourceWrapper<R> a;

                        {
                            this.a = observerResourceWrapper;
                        }

                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Disposable disposable) {
                            this.a.setResource(disposable);
                        }
                    });
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    EmptyDisposable.error(th, observer);
                }
            }

            {
                this.a = callable;
                this.b = function;
            }
        };
        RxJavaPlugins.onAssembly(observable);
        return observable;
    }

    public ObservableReplay(C1632700sTp c1632700sTp, ObservableSource observableSource, AtomicReference atomicReference, InterfaceC1632750sTu interfaceC1632750sTu) {
        this.d = c1632700sTp;
        this.a = observableSource;
        this.b = atomicReference;
        this.c = interfaceC1632750sTu;
    }
}
