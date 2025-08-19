package io.reactivex.internal.operators.completable;

import X.InterfaceC1629260sOH;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes27.dex */
public final class CompletableMergeArray extends Completable {
    public final CompletableSource[] a;

    public static final class InnerCompletableObserver extends AtomicInteger implements InterfaceC1629260sOH {
        public static final long serialVersionUID = -8360547806504310570L;
        public final InterfaceC1629260sOH downstream;
        public final AtomicBoolean once;
        public final CompositeDisposable set;

        @Override // X.InterfaceC1629260sOH
        public void onComplete() {
            if (decrementAndGet() == 0 && this.once.compareAndSet(false, true)) {
                this.downstream.onComplete();
            }
        }

        @Override // X.InterfaceC1629260sOH
        public void onSubscribe(Disposable disposable) {
            this.set.add(disposable);
        }

        @Override // X.InterfaceC1629260sOH
        public void onError(Throwable th) {
            this.set.dispose();
            if (this.once.compareAndSet(false, true)) {
                this.downstream.onError(th);
            } else {
                RxJavaPlugins.LIZJ(th);
            }
        }

        public InnerCompletableObserver(InterfaceC1629260sOH interfaceC1629260sOH, AtomicBoolean atomicBoolean, CompositeDisposable compositeDisposable, int i) {
            this.downstream = interfaceC1629260sOH;
            this.once = atomicBoolean;
            this.set = compositeDisposable;
            lazySet(i);
        }
    }

    public CompletableMergeArray(CompletableSource[] completableSourceArr) {
        this.a = completableSourceArr;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        InnerCompletableObserver innerCompletableObserver = new InnerCompletableObserver(interfaceC1629260sOH, new AtomicBoolean(), compositeDisposable, this.a.length + 1);
        interfaceC1629260sOH.onSubscribe(compositeDisposable);
        for (CompletableSource completableSource : this.a) {
            if (compositeDisposable.isDisposed()) {
                return;
            }
            if (completableSource == null) {
                compositeDisposable.dispose();
                innerCompletableObserver.onError(new NullPointerException("A completable source is null"));
                return;
            }
            completableSource.subscribe(innerCompletableObserver);
        }
        innerCompletableObserver.onComplete();
    }
}
