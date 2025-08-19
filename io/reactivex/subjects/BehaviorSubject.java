package io.reactivex.subjects;

import X.AbstractC1633080sUR;
import X.C1633070sUQ;
import io.reactivex.Observer;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.lang.reflect.Array;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes27.dex */
public final class BehaviorSubject<T> extends AbstractC1633080sUR<T> {
    public long index;
    public final ReadWriteLock lock;
    public final Lock readLock;
    public final AtomicReference<C1633070sUQ<T>[]> subscribers;
    public final AtomicReference<Throwable> terminalEvent;
    public final AtomicReference<Object> value;
    public final Lock writeLock;
    public static final Object[] EMPTY_ARRAY = new Object[0];
    public static final C1633070sUQ[] EMPTY = new C1633070sUQ[0];
    public static final C1633070sUQ[] TERMINATED = new C1633070sUQ[0];

    @CheckReturnValue
    public static <T> BehaviorSubject<T> create() {
        return new BehaviorSubject<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object[] getValues() {
        Object[] objArr = EMPTY_ARRAY;
        Object[] values = getValues(objArr);
        if (values == objArr) {
            return new Object[0];
        }
        return values;
    }

    @Override // X.AbstractC1633080sUR
    public boolean hasComplete() {
        return NotificationLite.isComplete(this.value.get());
    }

    @Override // X.AbstractC1633080sUR
    public boolean hasObservers() {
        if (this.subscribers.get().length != 0) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1633080sUR
    public boolean hasThrowable() {
        return NotificationLite.isError(this.value.get());
    }

    public int subscriberCount() {
        return this.subscribers.get().length;
    }

    @Override // X.AbstractC1633080sUR
    public Throwable getThrowable() {
        Object obj = this.value.get();
        if (NotificationLite.isError(obj)) {
            return NotificationLite.getError(obj);
        }
        return null;
    }

    public T getValue() {
        T t2 = (T) this.value.get();
        if (!NotificationLite.isComplete(t2) && !NotificationLite.isError(t2)) {
            NotificationLite.getValue(t2);
            return t2;
        }
        return null;
    }

    public boolean hasValue() {
        Object obj = this.value.get();
        if (obj != null && !NotificationLite.isComplete(obj) && !NotificationLite.isError(obj)) {
            return true;
        }
        return false;
    }

    public BehaviorSubject() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.lock = reentrantReadWriteLock;
        this.readLock = reentrantReadWriteLock.readLock();
        this.writeLock = reentrantReadWriteLock.writeLock();
        this.subscribers = new AtomicReference<>(EMPTY);
        this.value = new AtomicReference<>();
        this.terminalEvent = new AtomicReference<>();
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        AtomicReference<Throwable> atomicReference = this.terminalEvent;
        Throwable th = ExceptionHelper.LIZ;
        do {
            if (atomicReference.compareAndSet(null, th)) {
                Object objComplete = NotificationLite.complete();
                for (C1633070sUQ<T> c1633070sUQ : terminate(objComplete)) {
                    c1633070sUQ.LIZIZ(this.index, objComplete);
                }
                return;
            }
        } while (atomicReference.get() == null);
    }

    @CheckReturnValue
    public static <T> BehaviorSubject<T> createDefault(T t2) {
        return new BehaviorSubject<>(t2);
    }

    public BehaviorSubject(T t2) {
        this();
        AtomicReference<Object> atomicReference = this.value;
        ObjectHelper.requireNonNull(t2, "defaultValue is null");
        atomicReference.lazySet(t2);
    }

    @Override // io.reactivex.Observer
    public void onSubscribe(Disposable disposable) {
        if (this.terminalEvent.get() != null) {
            disposable.dispose();
        }
    }

    public C1633070sUQ<T>[] terminate(Object obj) {
        AtomicReference<C1633070sUQ<T>[]> atomicReference = this.subscribers;
        C1633070sUQ<T>[] c1633070sUQArr = TERMINATED;
        C1633070sUQ<T>[] andSet = atomicReference.getAndSet(c1633070sUQArr);
        if (andSet != c1633070sUQArr) {
            setCurrent(obj);
        }
        return andSet;
    }

    public void setCurrent(Object obj) {
        this.writeLock.lock();
        this.index++;
        this.value.lazySet(obj);
        this.writeLock.unlock();
    }

    public boolean add(C1633070sUQ<T> c1633070sUQ) {
        while (true) {
            C1633070sUQ<T>[] c1633070sUQArr = this.subscribers.get();
            if (c1633070sUQArr == TERMINATED) {
                return false;
            }
            int length = c1633070sUQArr.length;
            C1633070sUQ<T>[] c1633070sUQArr2 = new C1633070sUQ[length + 1];
            System.arraycopy(c1633070sUQArr, 0, c1633070sUQArr2, 0, length);
            c1633070sUQArr2[length] = c1633070sUQ;
            AtomicReference<C1633070sUQ<T>[]> atomicReference = this.subscribers;
            while (!atomicReference.compareAndSet(c1633070sUQArr, c1633070sUQArr2)) {
                if (atomicReference.get() != c1633070sUQArr) {
                    break;
                }
            }
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T[] getValues(T[] tArr) {
        Object obj = this.value.get();
        if (obj != null && !NotificationLite.isComplete(obj) && !NotificationLite.isError(obj)) {
            NotificationLite.getValue(obj);
            if (tArr.length != 0) {
                tArr[0] = obj;
                if (tArr.length != 1) {
                    tArr[1] = 0;
                }
                return tArr;
            }
            T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1));
            tArr2[0] = obj;
            return tArr2;
        }
        if (tArr.length != 0) {
            tArr[0] = 0;
        }
        return tArr;
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        ObjectHelper.requireNonNull(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AtomicReference<Throwable> atomicReference = this.terminalEvent;
        do {
            if (atomicReference.compareAndSet(null, th)) {
                Object objError = NotificationLite.error(th);
                for (C1633070sUQ<T> c1633070sUQ : terminate(objError)) {
                    c1633070sUQ.LIZIZ(this.index, objError);
                }
                return;
            }
        } while (atomicReference.get() == null);
        RxJavaPlugins.LIZJ(th);
    }

    @Override // io.reactivex.Observer
    public void onNext(T t2) {
        ObjectHelper.requireNonNull(t2, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.terminalEvent.get() != null) {
            return;
        }
        NotificationLite.next(t2);
        setCurrent(t2);
        for (C1633070sUQ<T> c1633070sUQ : this.subscribers.get()) {
            c1633070sUQ.LIZIZ(this.index, t2);
        }
    }

    public void remove(C1633070sUQ<T> c1633070sUQ) {
        C1633070sUQ<T>[] c1633070sUQArr;
        while (true) {
            C1633070sUQ<T>[] c1633070sUQArr2 = this.subscribers.get();
            int length = c1633070sUQArr2.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (c1633070sUQArr2[i] != c1633070sUQ) {
                i++;
                if (i >= length) {
                    return;
                }
            }
            if (i >= 0) {
                if (length == 1) {
                    c1633070sUQArr = EMPTY;
                } else {
                    c1633070sUQArr = new C1633070sUQ[length - 1];
                    System.arraycopy(c1633070sUQArr2, 0, c1633070sUQArr, 0, i);
                    System.arraycopy(c1633070sUQArr2, i + 1, c1633070sUQArr, i, (length - i) - 1);
                }
                AtomicReference<C1633070sUQ<T>[]> atomicReference = this.subscribers;
                while (!atomicReference.compareAndSet(c1633070sUQArr2, c1633070sUQArr)) {
                    if (atomicReference.get() != c1633070sUQArr2) {
                        break;
                    }
                }
                return;
            }
            return;
        }
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(Observer<? super T> observer) {
        boolean z;
        C1633070sUQ<T> c1633070sUQ = new C1633070sUQ<>(observer, this);
        observer.onSubscribe(c1633070sUQ);
        if (add(c1633070sUQ)) {
            if (c1633070sUQ.g) {
                remove(c1633070sUQ);
                return;
            }
            if (c1633070sUQ.g) {
                return;
            }
            synchronized (c1633070sUQ) {
                if (!c1633070sUQ.g) {
                    if (!c1633070sUQ.c) {
                        Lock lock = this.readLock;
                        lock.lock();
                        c1633070sUQ.h = this.index;
                        Object obj = this.value.get();
                        lock.unlock();
                        if (obj != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c1633070sUQ.d = z;
                        c1633070sUQ.c = true;
                        if (obj == null || c1633070sUQ.test(obj)) {
                            return;
                        }
                        c1633070sUQ.LIZ();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        Throwable th = this.terminalEvent.get();
        if (th == ExceptionHelper.LIZ) {
            observer.onComplete();
        } else {
            observer.onError(th);
        }
    }
}
