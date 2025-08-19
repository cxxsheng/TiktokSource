package io.reactivex.subjects;

import X.AbstractC1633080sUR;
import X.C1632780sTx;
import io.reactivex.Observer;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class UnicastSubject<T> extends AbstractC1633080sUR<T> {
    public final C1632780sTx<T> a;
    public final AtomicReference<Observer<? super T>> b;
    public final AtomicReference<Runnable> c;
    public final boolean d;
    public volatile boolean e;
    public volatile boolean f;
    public Throwable g;
    public final AtomicBoolean h;
    public final BasicIntQueueDisposable<T> i;
    public boolean j;

    public final class UnicastQueueDisposable extends BasicIntQueueDisposable<T> {
        public static final long serialVersionUID = 7926949470189395511L;

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, X.InterfaceC1630070sPa
        public void clear() {
            UnicastSubject.this.a.clear();
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return UnicastSubject.this.e;
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, X.InterfaceC1630070sPa
        public boolean isEmpty() {
            return UnicastSubject.this.a.isEmpty();
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, X.InterfaceC1630070sPa
        public T poll() {
            return UnicastSubject.this.a.poll();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (!UnicastSubject.this.e) {
                UnicastSubject.this.e = true;
                UnicastSubject.this.LIZLLL();
                UnicastSubject.this.b.lazySet(null);
                if (UnicastSubject.this.i.getAndIncrement() == 0) {
                    UnicastSubject.this.b.lazySet(null);
                    UnicastSubject.this.a.clear();
                }
            }
        }

        public UnicastQueueDisposable() {
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, X.InterfaceC1632100sSr
        public int requestFusion(int i) {
            if ((i & 2) != 0) {
                UnicastSubject.this.j = true;
                return 2;
            }
            return 0;
        }
    }

    @Override // X.AbstractC1633080sUR
    public final Throwable getThrowable() {
        if (this.f) {
            return this.g;
        }
        return null;
    }

    @Override // X.AbstractC1633080sUR
    public final boolean hasComplete() {
        if (this.f && this.g == null) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1633080sUR
    public final boolean hasObservers() {
        if (this.b.get() != null) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1633080sUR
    public final boolean hasThrowable() {
        if (this.f && this.g != null) {
            return true;
        }
        return false;
    }

    public final void LIZLLL() {
        Runnable runnable = this.c.get();
        if (runnable != null) {
            AtomicReference<Runnable> atomicReference = this.c;
            while (!atomicReference.compareAndSet(runnable, null)) {
                if (atomicReference.get() != runnable) {
                    return;
                }
            }
            runnable.run();
        }
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (!this.f && !this.e) {
            this.f = true;
            LIZLLL();
            LJFF();
        }
    }

    public final void LJFF() {
        boolean z;
        Throwable th;
        if (this.i.getAndIncrement() != 0) {
            return;
        }
        Observer<? super T> observer = this.b.get();
        int iAddAndGet = 1;
        while (observer == null) {
            iAddAndGet = this.i.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                observer = this.b.get();
            }
        }
        if (this.j) {
            C1632780sTx<T> c1632780sTx = this.a;
            boolean z2 = !this.d;
            int iAddAndGet2 = 1;
            while (!this.e) {
                boolean z3 = this.f;
                if (z2 && z3 && (th = this.g) != null) {
                    this.b.lazySet(null);
                    c1632780sTx.clear();
                    observer.onError(th);
                    return;
                }
                observer.onNext(null);
                if (z3) {
                    this.b.lazySet(null);
                    Throwable th2 = this.g;
                    if (th2 != null) {
                        observer.onError(th2);
                        return;
                    } else {
                        observer.onComplete();
                        return;
                    }
                }
                iAddAndGet2 = this.i.addAndGet(-iAddAndGet2);
                if (iAddAndGet2 == 0) {
                    return;
                }
            }
            this.b.lazySet(null);
            c1632780sTx.clear();
            return;
        }
        C1632780sTx<T> c1632780sTx2 = this.a;
        boolean z4 = !this.d;
        boolean z5 = true;
        int iAddAndGet3 = 1;
        while (!this.e) {
            boolean z6 = this.f;
            T tPoll = this.a.poll();
            if (tPoll == null) {
                z = true;
            } else {
                z = false;
            }
            if (z6) {
                if (z4 && z5) {
                    Throwable th3 = this.g;
                    if (th3 != null) {
                        this.b.lazySet(null);
                        c1632780sTx2.clear();
                        observer.onError(th3);
                        return;
                    }
                    z5 = false;
                }
                if (z) {
                    this.b.lazySet(null);
                    Throwable th4 = this.g;
                    if (th4 != null) {
                        observer.onError(th4);
                        return;
                    } else {
                        observer.onComplete();
                        return;
                    }
                }
            } else if (z) {
                iAddAndGet3 = this.i.addAndGet(-iAddAndGet3);
                if (iAddAndGet3 == 0) {
                    return;
                }
            }
            observer.onNext(tPoll);
        }
        this.b.lazySet(null);
        c1632780sTx2.clear();
    }

    @CheckReturnValue
    public static <T> UnicastSubject<T> LIZJ(int i) {
        return new UnicastSubject<>(i);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (this.f || this.e) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        ObjectHelper.requireNonNull(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f && !this.e) {
            this.g = th;
            this.f = true;
            LIZLLL();
            LJFF();
            return;
        }
        RxJavaPlugins.LIZJ(th);
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        ObjectHelper.requireNonNull(t2, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f && !this.e) {
            this.a.offer(t2);
            LJFF();
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        if (!this.h.get() && this.h.compareAndSet(false, true)) {
            observer.onSubscribe(this.i);
            this.b.lazySet(observer);
            if (this.e) {
                this.b.lazySet(null);
                return;
            } else {
                LJFF();
                return;
            }
        }
        EmptyDisposable.error(new IllegalStateException("Only a single observer allowed."), observer);
    }

    public UnicastSubject(int i) {
        ObjectHelper.LIZIZ(i, "capacityHint");
        this.a = new C1632780sTx<>(i);
        this.c = new AtomicReference<>();
        this.d = true;
        this.b = new AtomicReference<>();
        this.h = new AtomicBoolean();
        this.i = new UnicastQueueDisposable();
    }

    public UnicastSubject(int i, Runnable runnable) {
        ObjectHelper.LIZIZ(i, "capacityHint");
        this.a = new C1632780sTx<>(i);
        ObjectHelper.requireNonNull(runnable, "onTerminate");
        this.c = new AtomicReference<>(runnable);
        this.d = true;
        this.b = new AtomicReference<>();
        this.h = new AtomicBoolean();
        this.i = new UnicastQueueDisposable();
    }
}
