package io.reactivex.internal.operators.completable;

import X.InterfaceC1629260sOH;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class CompletableAndThenCompletable extends Completable {
    public final CompletableSource a;
    public final CompletableSource b;

    public static final class SourceObserver extends AtomicReference<Disposable> implements InterfaceC1629260sOH, Disposable {
        public static final long serialVersionUID = -4101678820158072998L;
        public final InterfaceC1629260sOH actualObserver;
        public final CompletableSource next;

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // X.InterfaceC1629260sOH
        public void onComplete() {
            CompletableSource completableSource = this.next;
            final InterfaceC1629260sOH interfaceC1629260sOH = this.actualObserver;
            completableSource.subscribe(new InterfaceC1629260sOH(this, interfaceC1629260sOH) { // from class: X.0sTa
                public final AtomicReference<Disposable> a;
                public final InterfaceC1629260sOH b;

                @Override // X.InterfaceC1629260sOH
                public final void onComplete() {
                    this.b.onComplete();
                }

                @Override // X.InterfaceC1629260sOH
                public final void onError(Throwable th) {
                    this.b.onError(th);
                }

                @Override // X.InterfaceC1629260sOH
                public final void onSubscribe(Disposable disposable) {
                    DisposableHelper.replace(this.a, disposable);
                }

                {
                    this.a = this;
                    this.b = interfaceC1629260sOH;
                }
            });
        }

        @Override // X.InterfaceC1629260sOH
        public void onError(Throwable th) {
            this.actualObserver.onError(th);
        }

        @Override // X.InterfaceC1629260sOH
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.setOnce(this, disposable)) {
                this.actualObserver.onSubscribe(this);
            }
        }

        public SourceObserver(InterfaceC1629260sOH interfaceC1629260sOH, CompletableSource completableSource) {
            this.actualObserver = interfaceC1629260sOH;
            this.next = completableSource;
        }
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
        this.a.subscribe(new SourceObserver(interfaceC1629260sOH, this.b));
    }

    public CompletableAndThenCompletable(CompletableSource completableSource, CompletableSource completableSource2) {
        this.a = completableSource;
        this.b = completableSource2;
    }
}
