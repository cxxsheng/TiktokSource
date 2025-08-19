package io.reactivex.internal.operators.single;

import X.C19882812k3;
import X.InterfaceC1629370sOS;
import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class SingleFlatMapMaybe<T, R> extends Maybe<R> {
    public final SingleSource<? extends T> a;
    public final Function<? super T, ? extends MaybeSource<? extends R>> b;

    public static final class FlatMapSingleObserver<T, R> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable {
        public static final long serialVersionUID = -5843758257109742742L;
        public final InterfaceC1629370sOS<? super R> downstream;
        public final Function<? super T, ? extends MaybeSource<? extends R>> mapper;

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.setOnce(this, disposable)) {
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(T t2) throws Throwable {
            try {
                MaybeSource<? extends R> maybeSourceApply = this.mapper.apply(t2);
                ObjectHelper.requireNonNull(maybeSourceApply, "The mapper returned a null MaybeSource");
                MaybeSource<? extends R> maybeSource = maybeSourceApply;
                if (!isDisposed()) {
                    final InterfaceC1629370sOS<? super R> interfaceC1629370sOS = this.downstream;
                    maybeSource.LIZLLL(new InterfaceC1629370sOS<R>(this, interfaceC1629370sOS) { // from class: X.0sPH
                        public final AtomicReference<Disposable> a;
                        public final InterfaceC1629370sOS<? super R> b;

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
                        public final void onSuccess(R r) {
                            this.b.onSuccess(r);
                        }

                        {
                            this.a = this;
                            this.b = interfaceC1629370sOS;
                        }
                    });
                }
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                onError(th);
            }
        }

        public FlatMapSingleObserver(InterfaceC1629370sOS<? super R> interfaceC1629370sOS, Function<? super T, ? extends MaybeSource<? extends R>> function) {
            this.downstream = interfaceC1629370sOS;
            this.mapper = function;
        }
    }

    @Override // io.reactivex.Maybe
    public final void LJIILJJIL(InterfaceC1629370sOS<? super R> interfaceC1629370sOS) {
        this.a.subscribe(new FlatMapSingleObserver(interfaceC1629370sOS, this.b));
    }

    public SingleFlatMapMaybe(SingleSource<? extends T> singleSource, Function<? super T, ? extends MaybeSource<? extends R>> function) {
        this.b = function;
        this.a = singleSource;
    }
}
