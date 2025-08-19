package io.reactivex.internal.operators.observable;

import X.C1632760sTv;
import X.C1632770sTw;
import X.C19882812k3;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.fuseable.HasUpstreamObservableSource;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observables.ConnectableObservable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class ObservablePublish<T> extends ConnectableObservable<T> implements HasUpstreamObservableSource<T> {
    public final ObservableSource<T> a;
    public final AtomicReference<C1632760sTv<T>> b;
    public final ObservableSource<T> c;

    @Override // io.reactivex.internal.fuseable.HasUpstreamObservableSource
    public final ObservableSource<T> source() {
        return this.a;
    }

    public static final class InnerDisposable<T> extends AtomicReference<Object> implements Disposable {
        public static final long serialVersionUID = -1100270633763673112L;
        public final Observer<? super T> child;

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            Object andSet = getAndSet(this);
            if (andSet != null && andSet != this) {
                ((C1632760sTv) andSet).LIZ(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            if (get() == this) {
                return true;
            }
            return false;
        }

        public InnerDisposable(Observer<? super T> observer) {
            this.child = observer;
        }

        public void setParent(C1632760sTv<T> c1632760sTv) {
            if (!compareAndSet(null, c1632760sTv)) {
                c1632760sTv.LIZ(this);
            }
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.c.subscribe(observer);
    }

    public static <T> ConnectableObservable<T> create(ObservableSource<T> observableSource) {
        final AtomicReference atomicReference = new AtomicReference();
        return new ObservablePublish(new ObservableSource<T>(atomicReference) { // from class: X.0sTw
            public final AtomicReference<C1632760sTv<T>> a;

            {
                this.a = atomicReference;
            }

            /* JADX WARN: Code restructure failed: missing block: B:28:0x0008, code lost:
            
                continue;
             */
            @Override // io.reactivex.ObservableSource
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void subscribe(io.reactivex.Observer<? super T> r8) {
                /*
                    r7 = this;
                    io.reactivex.internal.operators.observable.ObservablePublish$InnerDisposable r5 = new io.reactivex.internal.operators.observable.ObservablePublish$InnerDisposable
                    r5.<init>(r8)
                    r8.onSubscribe(r5)
                L8:
                    java.util.concurrent.atomic.AtomicReference<X.0sTv<T>> r0 = r7.a
                    java.lang.Object r2 = r0.get()
                    X.0sTv r2 = (X.C1632760sTv) r2
                    r6 = 0
                    if (r2 == 0) goto L43
                    boolean r0 = r2.isDisposed()
                    if (r0 != 0) goto L43
                    r4 = r2
                L1a:
                    java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.observable.ObservablePublish$InnerDisposable<T>[]> r0 = r4.b
                    java.lang.Object r3 = r0.get()
                    io.reactivex.internal.operators.observable.ObservablePublish$InnerDisposable[] r3 = (io.reactivex.internal.operators.observable.ObservablePublish.InnerDisposable[]) r3
                    io.reactivex.internal.operators.observable.ObservablePublish$InnerDisposable[] r0 = X.C1632760sTv.f
                    if (r3 == r0) goto L8
                    int r1 = r3.length
                    int r0 = r1 + 1
                    io.reactivex.internal.operators.observable.ObservablePublish$InnerDisposable[] r2 = new io.reactivex.internal.operators.observable.ObservablePublish.InnerDisposable[r0]
                    java.lang.System.arraycopy(r3, r6, r2, r6, r1)
                    r2[r1] = r5
                    java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.observable.ObservablePublish$InnerDisposable<T>[]> r1 = r4.b
                L32:
                    boolean r0 = r1.compareAndSet(r3, r2)
                    if (r0 == 0) goto L3c
                    r5.setParent(r4)
                    return
                L3c:
                    java.lang.Object r0 = r1.get()
                    if (r0 == r3) goto L32
                    goto L1a
                L43:
                    X.0sTv r4 = new X.0sTv
                    java.util.concurrent.atomic.AtomicReference<X.0sTv<T>> r0 = r7.a
                    r4.<init>(r0)
                    java.util.concurrent.atomic.AtomicReference<X.0sTv<T>> r1 = r7.a
                L4c:
                    boolean r0 = r1.compareAndSet(r2, r4)
                    if (r0 != 0) goto L1a
                    java.lang.Object r0 = r1.get()
                    if (r0 == r2) goto L4c
                    goto L8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1632770sTw.subscribe(io.reactivex.Observer):void");
            }
        }, observableSource, atomicReference);
    }

    @Override // io.reactivex.observables.ConnectableObservable
    public final void connect(Consumer<? super Disposable> consumer) throws Throwable {
        C1632760sTv<T> c1632760sTv;
        boolean z;
        loop0: while (true) {
            c1632760sTv = this.b.get();
            z = false;
            if (c1632760sTv != null && !c1632760sTv.isDisposed()) {
                break;
            }
            C1632760sTv<T> c1632760sTv2 = new C1632760sTv<>(this.b);
            AtomicReference<C1632760sTv<T>> atomicReference = this.b;
            while (!atomicReference.compareAndSet(c1632760sTv, c1632760sTv2)) {
                if (atomicReference.get() != c1632760sTv) {
                    break;
                }
            }
            c1632760sTv = c1632760sTv2;
            break loop0;
        }
        if (!c1632760sTv.c.get() && c1632760sTv.c.compareAndSet(false, true)) {
            z = true;
        }
        try {
            consumer.accept(c1632760sTv);
            if (z) {
                this.a.subscribe(c1632760sTv);
            }
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            throw ExceptionHelper.wrapOrThrow(th);
        }
    }

    public ObservablePublish(C1632770sTw c1632770sTw, ObservableSource observableSource, AtomicReference atomicReference) {
        this.c = c1632770sTw;
        this.a = observableSource;
        this.b = atomicReference;
    }
}
