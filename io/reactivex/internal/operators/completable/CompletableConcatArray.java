package io.reactivex.internal.operators.completable;

import X.InterfaceC1629260sOH;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes27.dex */
public final class CompletableConcatArray extends Completable {
    public final CompletableSource[] a;

    public static final class ConcatInnerObserver extends AtomicInteger implements InterfaceC1629260sOH {
        public static final long serialVersionUID = -7965400327305809232L;
        public final InterfaceC1629260sOH downstream;
        public int index;
        public final SequentialDisposable sd = new SequentialDisposable();
        public final CompletableSource[] sources;

        @Override // X.InterfaceC1629260sOH
        public void onComplete() {
            next();
        }

        public void next() {
            if (this.sd.isDisposed() || getAndIncrement() != 0) {
                return;
            }
            CompletableSource[] completableSourceArr = this.sources;
            while (!this.sd.isDisposed()) {
                int i = this.index;
                this.index = i + 1;
                if (i == completableSourceArr.length) {
                    this.downstream.onComplete();
                    return;
                } else {
                    completableSourceArr[i].subscribe(this);
                    if (decrementAndGet() == 0) {
                        return;
                    }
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

        public ConcatInnerObserver(InterfaceC1629260sOH interfaceC1629260sOH, CompletableSource[] completableSourceArr) {
            this.downstream = interfaceC1629260sOH;
            this.sources = completableSourceArr;
        }
    }

    public CompletableConcatArray(CompletableSource[] completableSourceArr) {
        this.a = completableSourceArr;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
        ConcatInnerObserver concatInnerObserver = new ConcatInnerObserver(interfaceC1629260sOH, this.a);
        interfaceC1629260sOH.onSubscribe(concatInnerObserver.sd);
        concatInnerObserver.next();
    }
}
