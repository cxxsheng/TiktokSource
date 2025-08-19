package io.reactivex.internal.operators.single;

import X.C19882812k3;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class SingleFlatMap<T, R> extends Single<R> {
    public final SingleSource<? extends T> a;
    public final Function<? super T, ? extends SingleSource<? extends R>> b;

    public static final class SingleFlatMapCallback<T, R> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable {
        public static final long serialVersionUID = 3258103020495908596L;
        public final SingleObserver<? super R> downstream;
        public final Function<? super T, ? extends SingleSource<? extends R>> mapper;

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
                SingleSource<? extends R> singleSourceApply = this.mapper.apply(t2);
                ObjectHelper.requireNonNull(singleSourceApply, "The single returned by the mapper is null");
                SingleSource<? extends R> singleSource = singleSourceApply;
                if (!isDisposed()) {
                    final SingleObserver<? super R> singleObserver = this.downstream;
                    singleSource.subscribe(new SingleObserver<R>(this, singleObserver) { // from class: X.0sNv
                        public final AtomicReference<Disposable> a;
                        public final SingleObserver<? super R> b;

                        @Override // io.reactivex.SingleObserver
                        public final void onError(Throwable th) {
                            this.b.onError(th);
                        }

                        @Override // io.reactivex.SingleObserver
                        public final void onSubscribe(Disposable disposable) {
                            DisposableHelper.replace(this.a, disposable);
                        }

                        @Override // io.reactivex.SingleObserver
                        public final void onSuccess(R r) {
                            this.b.onSuccess(r);
                        }

                        {
                            this.a = this;
                            this.b = singleObserver;
                        }
                    });
                }
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                this.downstream.onError(th);
            }
        }

        public SingleFlatMapCallback(SingleObserver<? super R> singleObserver, Function<? super T, ? extends SingleSource<? extends R>> function) {
            this.downstream = singleObserver;
            this.mapper = function;
        }
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super R> singleObserver) {
        this.a.subscribe(new SingleFlatMapCallback(singleObserver, this.b));
    }

    public SingleFlatMap(SingleSource<? extends T> singleSource, Function<? super T, ? extends SingleSource<? extends R>> function) {
        this.b = function;
        this.a = singleSource;
    }
}
