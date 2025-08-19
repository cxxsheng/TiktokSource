package io.reactivex.internal.operators.maybe;

import X.InterfaceC1629260sOH;
import X.InterfaceC1629370sOS;
import io.reactivex.CompletableSource;
import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class MaybeDelayWithCompletable<T> extends Maybe<T> {
    public final MaybeSource<T> a;
    public final CompletableSource b;

    public static final class OtherObserver<T> extends AtomicReference<Disposable> implements InterfaceC1629260sOH, Disposable {
        public static final long serialVersionUID = 703409937383992161L;
        public final InterfaceC1629370sOS<? super T> downstream;
        public final MaybeSource<T> source;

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
            MaybeSource<T> maybeSource = this.source;
            final InterfaceC1629370sOS<? super T> interfaceC1629370sOS = this.downstream;
            maybeSource.LIZLLL(new InterfaceC1629370sOS<T>(this, interfaceC1629370sOS) { // from class: X.0sPI
                public final AtomicReference<Disposable> a;
                public final InterfaceC1629370sOS<? super T> b;

                @Override // X.InterfaceC1629370sOS
                public final void onComplete() {
                    this.b.onComplete();
                }

                @Override // X.InterfaceC1629370sOS
                public final void onError(Throwable th) {
                    this.b.onError(th);
                }

                @Override // X.InterfaceC1629370sOS
                public final void onSubscribe(Disposable disposable) {
                    DisposableHelper.replace(this.a, disposable);
                }

                @Override // X.InterfaceC1629370sOS
                public final void onSuccess(T t2) {
                    this.b.onSuccess(t2);
                }

                {
                    this.a = this;
                    this.b = interfaceC1629370sOS;
                }
            });
        }

        @Override // X.InterfaceC1629260sOH
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // X.InterfaceC1629260sOH
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.setOnce(this, disposable)) {
                this.downstream.onSubscribe(this);
            }
        }

        public OtherObserver(InterfaceC1629370sOS<? super T> interfaceC1629370sOS, MaybeSource<T> maybeSource) {
            this.downstream = interfaceC1629370sOS;
            this.source = maybeSource;
        }
    }

    @Override // io.reactivex.Maybe
    public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
        this.b.subscribe(new OtherObserver(interfaceC1629370sOS, this.a));
    }

    public MaybeDelayWithCompletable(MaybeSource<T> maybeSource, CompletableSource completableSource) {
        this.a = maybeSource;
        this.b = completableSource;
    }
}
