package io.reactivex.subjects;

import X.AbstractC1633080sUR;
import X.InterfaceC1634220sWH;
import io.reactivex.Observer;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class ReplaySubject<T> extends AbstractC1633080sUR<T> {
    public static final ReplayDisposable[] d = new ReplayDisposable[0];
    public static final ReplayDisposable[] e = new ReplayDisposable[0];
    public static final Object[] f = new Object[0];
    public final InterfaceC1634220sWH<T> a;
    public final AtomicReference<ReplayDisposable<T>[]> b = new AtomicReference<>(d);
    public boolean c;

    public static final class ReplayDisposable<T> extends AtomicInteger implements Disposable {
        public static final long serialVersionUID = 466549804534799122L;
        public volatile boolean cancelled;
        public final Observer<? super T> downstream;
        public Object index;
        public final ReplaySubject<T> state;

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.state.LIZLLL(this);
            }
        }

        public ReplayDisposable(Observer<? super T> observer, ReplaySubject<T> replaySubject) {
            this.downstream = observer;
            this.state = replaySubject;
        }
    }

    @CheckReturnValue
    public static <T> ReplaySubject<T> create() {
        return new ReplaySubject<>(new UnboundedReplayBuffer(16));
    }

    @Override // X.AbstractC1633080sUR
    public final boolean hasComplete() {
        return NotificationLite.isComplete(this.a.get());
    }

    @Override // X.AbstractC1633080sUR
    public final boolean hasObservers() {
        if (this.b.get().length != 0) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1633080sUR
    public final boolean hasThrowable() {
        return NotificationLite.isError(this.a.get());
    }

    public static final class SizeBoundReplayBuffer<T> extends AtomicReference<Object> implements InterfaceC1634220sWH<T> {
        public static final long serialVersionUID = 1107649250281456395L;
        public volatile boolean done;
        public volatile Node<Object> head;
        public final int maxSize;
        public int size;
        public Node<Object> tail;

        public void trim() {
            int i = this.size;
            if (i > this.maxSize) {
                this.size = i - 1;
                this.head = this.head.get();
            }
        }

        @Override // X.InterfaceC1634220sWH
        public void trimHead() {
            Node<Object> node = this.head;
            if (node.value != null) {
                Node<Object> node2 = new Node<>(null);
                node2.lazySet(node.get());
                this.head = node2;
            }
        }

        @Override // X.InterfaceC1634220sWH
        public T getValue() {
            Node<Object> node = this.head;
            Node<Object> node2 = null;
            while (true) {
                Node<T> node3 = node.get();
                if (node3 == null) {
                    break;
                }
                node2 = node;
                node = node3;
            }
            T t2 = (T) node.value;
            if (t2 == null) {
                return null;
            }
            if (!NotificationLite.isComplete(t2) && !NotificationLite.isError(t2)) {
                return t2;
            }
            return (T) node2.value;
        }

        @Override // X.InterfaceC1634220sWH
        public int size() {
            Node<Object> node = this.head;
            int i = 0;
            do {
                Node<T> node2 = node.get();
                if (node2 == null) {
                    Object obj = node.value;
                    if (NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) {
                        return i - 1;
                    }
                    return i;
                }
                i++;
                node = node2;
            } while (i != Integer.MAX_VALUE);
            return i;
        }

        public SizeBoundReplayBuffer(int i) {
            ObjectHelper.LIZIZ(i, "maxSize");
            this.maxSize = i;
            Node<Object> node = new Node<>(null);
            this.tail = node;
            this.head = node;
        }

        @Override // X.InterfaceC1634220sWH
        public void add(T t2) {
            Node<Object> node = new Node<>(t2);
            Node<Object> node2 = this.tail;
            this.tail = node;
            this.size++;
            node2.set(node);
            trim();
        }

        @Override // X.InterfaceC1634220sWH
        public void addFinal(Object obj) {
            Node<Object> node = new Node<>(obj);
            Node<Object> node2 = this.tail;
            this.tail = node;
            this.size++;
            node2.lazySet(node);
            trimHead();
            this.done = true;
        }

        public T[] getValues(T[] tArr) {
            Node<T> node = this.head;
            int size = size();
            int i = 0;
            if (size == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
            } else {
                if (tArr.length < size) {
                    tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
                }
                do {
                    node = node.get();
                    tArr[i] = node.value;
                    i++;
                } while (i != size);
                if (tArr.length > size) {
                    tArr[size] = null;
                    return tArr;
                }
            }
            return tArr;
        }

        @Override // X.InterfaceC1634220sWH
        public void replay(ReplayDisposable<T> replayDisposable) {
            if (replayDisposable.getAndIncrement() != 0) {
                return;
            }
            Observer<? super T> observer = replayDisposable.downstream;
            AtomicReference atomicReference = (AtomicReference) replayDisposable.index;
            if (atomicReference == null) {
                atomicReference = this.head;
            }
            int iAddAndGet = 1;
            while (!replayDisposable.cancelled) {
                Node node = (Node) atomicReference.get();
                if (node == null) {
                    if (atomicReference.get() == null) {
                        replayDisposable.index = atomicReference;
                        iAddAndGet = replayDisposable.addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        continue;
                    }
                } else {
                    T t2 = node.value;
                    if (this.done && node.get() == null) {
                        if (NotificationLite.isComplete(t2)) {
                            observer.onComplete();
                        } else {
                            observer.onError(NotificationLite.getError(t2));
                        }
                        replayDisposable.index = null;
                        replayDisposable.cancelled = true;
                        return;
                    }
                    observer.onNext(t2);
                    atomicReference = node;
                }
            }
            replayDisposable.index = null;
        }
    }

    public static final class UnboundedReplayBuffer<T> extends AtomicReference<Object> implements InterfaceC1634220sWH<T> {
        public static final long serialVersionUID = -733876083048047795L;
        public final List<Object> buffer;
        public volatile boolean done;
        public volatile int size;

        @Override // X.InterfaceC1634220sWH
        public void trimHead() {
        }

        @Override // X.InterfaceC1634220sWH
        public int size() {
            int i = this.size;
            if (i != 0) {
                int i2 = i - 1;
                Object obj = this.buffer.get(i2);
                if (!NotificationLite.isComplete(obj) && !NotificationLite.isError(obj)) {
                    return i;
                }
                return i2;
            }
            return 0;
        }

        @Override // X.InterfaceC1634220sWH
        public T getValue() {
            int i = this.size;
            if (i == 0) {
                return null;
            }
            List<Object> list = this.buffer;
            T t2 = (T) list.get(i - 1);
            if (!NotificationLite.isComplete(t2) && !NotificationLite.isError(t2)) {
                return t2;
            }
            if (i == 1) {
                return null;
            }
            return (T) list.get(i - 2);
        }

        public UnboundedReplayBuffer(int i) {
            ObjectHelper.LIZIZ(i, "capacityHint");
            this.buffer = new ArrayList(i);
        }

        @Override // X.InterfaceC1634220sWH
        public void add(T t2) {
            this.buffer.add(t2);
            this.size++;
        }

        @Override // X.InterfaceC1634220sWH
        public void addFinal(Object obj) {
            this.buffer.add(obj);
            trimHead();
            this.size++;
            this.done = true;
        }

        public T[] getValues(T[] tArr) {
            int i = this.size;
            int i2 = 0;
            if (i == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            List<Object> list = this.buffer;
            Object obj = list.get(i - 1);
            if ((NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) && i - 1 == 0) {
                if (tArr.length != 0) {
                    tArr[0] = null;
                }
                return tArr;
            }
            int length = tArr.length;
            Object[] objArr = tArr;
            if (length < i) {
                Object[] objArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i));
                objArr2[0] = list.get(0);
                i2 = 0 + 1;
                objArr = objArr2;
            }
            while (i2 < i) {
                objArr[i2] = list.get(i2);
                i2++;
            }
            if (objArr.length > i) {
                objArr[i] = null;
            }
            return (T[]) objArr;
        }

        @Override // X.InterfaceC1634220sWH
        public void replay(ReplayDisposable<T> replayDisposable) {
            int iIntValue;
            int i;
            if (replayDisposable.getAndIncrement() != 0) {
                return;
            }
            List<Object> list = this.buffer;
            Observer<? super T> observer = replayDisposable.downstream;
            Integer num = (Integer) replayDisposable.index;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
                replayDisposable.index = 0;
            }
            int iAddAndGet = 1;
            while (!replayDisposable.cancelled) {
                int i2 = this.size;
                while (i2 != iIntValue) {
                    if (replayDisposable.cancelled) {
                        replayDisposable.index = null;
                        return;
                    }
                    Object obj = list.get(iIntValue);
                    if (this.done && (i = iIntValue + 1) == i2 && i == (i2 = this.size)) {
                        if (NotificationLite.isComplete(obj)) {
                            observer.onComplete();
                        } else {
                            observer.onError(NotificationLite.getError(obj));
                        }
                        replayDisposable.index = null;
                        replayDisposable.cancelled = true;
                        return;
                    }
                    observer.onNext(obj);
                    iIntValue++;
                }
                if (iIntValue == this.size) {
                    replayDisposable.index = Integer.valueOf(iIntValue);
                    iAddAndGet = replayDisposable.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            replayDisposable.index = null;
        }
    }

    @Override // X.AbstractC1633080sUR
    public final Throwable getThrowable() {
        Object obj = this.a.get();
        if (NotificationLite.isError(obj)) {
            return NotificationLite.getError(obj);
        }
        return null;
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (this.c) {
            return;
        }
        this.c = true;
        Object objComplete = NotificationLite.complete();
        InterfaceC1634220sWH<T> interfaceC1634220sWH = this.a;
        interfaceC1634220sWH.addFinal(objComplete);
        boolean zCompareAndSet = this.a.compareAndSet(null, objComplete);
        ReplayDisposable<T>[] andSet = e;
        if (zCompareAndSet) {
            andSet = this.b.getAndSet(andSet);
        }
        for (ReplayDisposable<T> replayDisposable : andSet) {
            interfaceC1634220sWH.replay(replayDisposable);
        }
    }

    public static final class Node<T> extends AtomicReference<Node<T>> {
        public static final long serialVersionUID = 6404226426336033100L;
        public final T value;

        public Node(T t2) {
            this.value = t2;
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (this.c) {
            disposable.dispose();
        }
    }

    public ReplaySubject(InterfaceC1634220sWH<T> interfaceC1634220sWH) {
        this.a = interfaceC1634220sWH;
    }

    @CheckReturnValue
    public static <T> ReplaySubject<T> LIZJ(int i) {
        return new ReplaySubject<>(new SizeBoundReplayBuffer(i));
    }

    public final void LIZLLL(ReplayDisposable<T> replayDisposable) {
        ReplayDisposable<T>[] replayDisposableArr;
        while (true) {
            ReplayDisposable<T>[] replayDisposableArr2 = this.b.get();
            if (replayDisposableArr2 != e && replayDisposableArr2 != (replayDisposableArr = d)) {
                int length = replayDisposableArr2.length;
                for (int i = 0; i < length; i++) {
                    if (replayDisposableArr2[i] == replayDisposable) {
                        if (i >= 0) {
                            if (length != 1) {
                                replayDisposableArr = new ReplayDisposable[length - 1];
                                System.arraycopy(replayDisposableArr2, 0, replayDisposableArr, 0, i);
                                System.arraycopy(replayDisposableArr2, i + 1, replayDisposableArr, i, (length - i) - 1);
                            }
                            AtomicReference<ReplayDisposable<T>[]> atomicReference = this.b;
                            while (!atomicReference.compareAndSet(replayDisposableArr2, replayDisposableArr)) {
                                if (atomicReference.get() != replayDisposableArr2) {
                                    break;
                                }
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        ObjectHelper.requireNonNull(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.c) {
            RxJavaPlugins.LIZJ(th);
            return;
        }
        this.c = true;
        Object objError = NotificationLite.error(th);
        InterfaceC1634220sWH<T> interfaceC1634220sWH = this.a;
        interfaceC1634220sWH.addFinal(objError);
        boolean zCompareAndSet = this.a.compareAndSet(null, objError);
        ReplayDisposable<T>[] andSet = e;
        if (zCompareAndSet) {
            andSet = this.b.getAndSet(andSet);
        }
        for (ReplayDisposable<T> replayDisposable : andSet) {
            interfaceC1634220sWH.replay(replayDisposable);
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        ObjectHelper.requireNonNull(t2, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.c) {
            return;
        }
        InterfaceC1634220sWH<T> interfaceC1634220sWH = this.a;
        interfaceC1634220sWH.add(t2);
        for (ReplayDisposable<T> replayDisposable : this.b.get()) {
            interfaceC1634220sWH.replay(replayDisposable);
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        ReplayDisposable<T> replayDisposable = new ReplayDisposable<>(observer, this);
        observer.onSubscribe(replayDisposable);
        if (!replayDisposable.cancelled) {
            while (true) {
                ReplayDisposable<T>[] replayDisposableArr = this.b.get();
                if (replayDisposableArr == e) {
                    break;
                }
                int length = replayDisposableArr.length;
                ReplayDisposable<T>[] replayDisposableArr2 = new ReplayDisposable[length + 1];
                System.arraycopy(replayDisposableArr, 0, replayDisposableArr2, 0, length);
                replayDisposableArr2[length] = replayDisposable;
                AtomicReference<ReplayDisposable<T>[]> atomicReference = this.b;
                while (!atomicReference.compareAndSet(replayDisposableArr, replayDisposableArr2)) {
                    if (atomicReference.get() != replayDisposableArr) {
                        break;
                    }
                }
                if (replayDisposable.cancelled) {
                    LIZLLL(replayDisposable);
                    return;
                }
            }
            this.a.replay(replayDisposable);
        }
    }
}
