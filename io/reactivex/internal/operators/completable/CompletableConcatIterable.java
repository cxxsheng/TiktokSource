package io.reactivex.internal.operators.completable;

import X.C19882812k3;
import X.InterfaceC1629260sOH;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes27.dex */
public final class CompletableConcatIterable extends Completable {
    public final Iterable<? extends CompletableSource> a;

    public static final class ConcatInnerObserver extends AtomicInteger implements InterfaceC1629260sOH {
        public static final long serialVersionUID = -7965400327305809232L;
        public final InterfaceC1629260sOH downstream;
        public final SequentialDisposable sd = new SequentialDisposable();
        public final Iterator<? extends CompletableSource> sources;

        @Override // X.InterfaceC1629260sOH
        public void onComplete() throws Throwable {
            next();
        }

        public void next() throws Throwable {
            if (this.sd.isDisposed() || getAndIncrement() != 0) {
                return;
            }
            Iterator<? extends CompletableSource> it = this.sources;
            while (!this.sd.isDisposed()) {
                try {
                    if (it.hasNext()) {
                        try {
                            CompletableSource next = it.next();
                            ObjectHelper.requireNonNull(next, "The CompletableSource returned is null");
                            next.subscribe(this);
                            if (decrementAndGet() == 0) {
                                return;
                            }
                        } catch (Throwable th) {
                            C19882812k3.LIZ(th);
                            this.downstream.onError(th);
                            return;
                        }
                    } else {
                        this.downstream.onComplete();
                        return;
                    }
                } catch (Throwable th2) {
                    C19882812k3.LIZ(th2);
                    this.downstream.onError(th2);
                    return;
                }
            }
        }

        @Override // X.InterfaceC1629260sOH
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // X.InterfaceC1629260sOH
        public void onSubscribe(Disposable disposable) {
            this.sd.replace(disposable);
        }

        public ConcatInnerObserver(InterfaceC1629260sOH interfaceC1629260sOH, Iterator<? extends CompletableSource> it) {
            this.downstream = interfaceC1629260sOH;
            this.sources = it;
        }
    }

    public CompletableConcatIterable(Iterable<? extends CompletableSource> iterable) {
        this.a = iterable;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) throws Throwable {
        try {
            Iterator<? extends CompletableSource> it = this.a.iterator();
            ObjectHelper.requireNonNull(it, "The iterator returned is null");
            ConcatInnerObserver concatInnerObserver = new ConcatInnerObserver(interfaceC1629260sOH, it);
            interfaceC1629260sOH.onSubscribe(concatInnerObserver.sd);
            concatInnerObserver.next();
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            EmptyDisposable.error(th, interfaceC1629260sOH);
        }
    }
}
