package io.reactivex.internal.operators.maybe;

import X.C19882812k3;
import X.InterfaceC1629260sOH;
import X.InterfaceC1629370sOS;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class MaybeFlatMapCompletable<T> extends Completable {
    public final MaybeSource<T> a;
    public final Function<? super T, ? extends CompletableSource> b;

    public static final class FlatMapCompletableObserver<T> extends AtomicReference<Disposable> implements InterfaceC1629370sOS<T>, InterfaceC1629260sOH, Disposable {
        public static final long serialVersionUID = -2177128922851101253L;
        public final InterfaceC1629260sOH downstream;
        public final Function<? super T, ? extends CompletableSource> mapper;

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // X.InterfaceC1629370sOS
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // X.InterfaceC1629370sOS
        public void onSubscribe(Disposable disposable) {
            DisposableHelper.replace(this, disposable);
        }

        @Override // X.InterfaceC1629370sOS
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // X.InterfaceC1629370sOS
        public void onSuccess(T t2) throws Throwable {
            try {
                CompletableSource completableSourceApply = this.mapper.apply(t2);
                ObjectHelper.requireNonNull(completableSourceApply, "The mapper returned a null CompletableSource");
                CompletableSource completableSource = completableSourceApply;
                if (!isDisposed()) {
                    completableSource.subscribe(this);
                }
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                onError(th);
            }
        }

        public FlatMapCompletableObserver(InterfaceC1629260sOH interfaceC1629260sOH, Function<? super T, ? extends CompletableSource> function) {
            this.downstream = interfaceC1629260sOH;
            this.mapper = function;
        }
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
        FlatMapCompletableObserver flatMapCompletableObserver = new FlatMapCompletableObserver(interfaceC1629260sOH, this.b);
        interfaceC1629260sOH.onSubscribe(flatMapCompletableObserver);
        this.a.LIZLLL(flatMapCompletableObserver);
    }

    public MaybeFlatMapCompletable(MaybeSource<T> maybeSource, Function<? super T, ? extends CompletableSource> function) {
        this.a = maybeSource;
        this.b = function;
    }
}
