package io.reactivex.internal.operators.maybe;

import X.AbstractC1629590sOo;
import X.C19882812k3;
import X.InterfaceC1629370sOS;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class MaybeFlatten<T, R> extends AbstractC1629590sOo<T, R> {
    public final Function<? super T, ? extends MaybeSource<? extends R>> b;

    public static final class FlatMapMaybeObserver<T, R> extends AtomicReference<Disposable> implements InterfaceC1629370sOS<T>, Disposable {
        public static final long serialVersionUID = 4375739915521278546L;
        public final InterfaceC1629370sOS<? super R> downstream;
        public final Function<? super T, ? extends MaybeSource<? extends R>> mapper;
        public Disposable upstream;

        @Override // X.InterfaceC1629370sOS
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
            this.upstream.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // X.InterfaceC1629370sOS
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // X.InterfaceC1629370sOS
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // X.InterfaceC1629370sOS
        public void onSuccess(T t2) throws Throwable {
            try {
                MaybeSource<? extends R> maybeSourceApply = this.mapper.apply(t2);
                ObjectHelper.requireNonNull(maybeSourceApply, "The mapper returned a null MaybeSource");
                MaybeSource<? extends R> maybeSource = maybeSourceApply;
                if (!isDisposed()) {
                    maybeSource.LIZLLL(new InterfaceC1629370sOS<R>() { // from class: X.0sPG
                        @Override // X.InterfaceC1629370sOS
                        public final void onComplete() {
                            this.a.downstream.onComplete();
                        }

                        @Override // X.InterfaceC1629370sOS
                        public final void onError(Throwable th) {
                            this.a.downstream.onError(th);
                        }

                        @Override // X.InterfaceC1629370sOS
                        public final void onSubscribe(Disposable disposable) {
                            DisposableHelper.setOnce(this.a, disposable);
                        }

                        @Override // X.InterfaceC1629370sOS
                        public final void onSuccess(R r) {
                            this.a.downstream.onSuccess(r);
                        }
                    });
                }
            } catch (Exception e) {
                C19882812k3.LIZ(e);
                this.downstream.onError(e);
            }
        }

        public FlatMapMaybeObserver(InterfaceC1629370sOS<? super R> interfaceC1629370sOS, Function<? super T, ? extends MaybeSource<? extends R>> function) {
            this.downstream = interfaceC1629370sOS;
            this.mapper = function;
        }
    }

    @Override // io.reactivex.Maybe
    public final void LJIILJJIL(InterfaceC1629370sOS<? super R> interfaceC1629370sOS) {
        this.a.LIZLLL(new FlatMapMaybeObserver(interfaceC1629370sOS, this.b));
    }

    public MaybeFlatten(MaybeSource<T> maybeSource, Function<? super T, ? extends MaybeSource<? extends R>> function) {
        super(maybeSource);
        this.b = function;
    }
}
