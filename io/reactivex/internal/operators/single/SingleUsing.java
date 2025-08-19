package io.reactivex.internal.operators.single;

import X.C19882812k3;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class SingleUsing<T, U> extends Single<T> {
    public final Callable<U> a;
    public final Function<? super U, ? extends SingleSource<? extends T>> b;
    public final Consumer<? super U> c;
    public final boolean d;

    public static final class UsingSingleObserver<T, U> extends AtomicReference<Object> implements SingleObserver<T>, Disposable {
        public static final long serialVersionUID = -5331524057054083935L;
        public final Consumer<? super U> disposer;
        public final SingleObserver<? super T> downstream;
        public final boolean eager;
        public Disposable upstream;

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() throws Throwable {
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
            disposeAfter();
        }

        public void disposeAfter() throws Throwable {
            Object andSet = getAndSet(this);
            if (andSet != this) {
                try {
                    this.disposer.accept(andSet);
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    RxJavaPlugins.LIZJ(th);
                }
            }
        }

        @Override // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) throws Throwable {
            this.upstream = DisposableHelper.DISPOSED;
            if (this.eager) {
                Object andSet = getAndSet(this);
                if (andSet != this) {
                    try {
                        this.disposer.accept(andSet);
                    } catch (Throwable th2) {
                        C19882812k3.LIZ(th2);
                        th = new CompositeException(th, th2);
                    }
                } else {
                    return;
                }
            }
            this.downstream.onError(th);
            if (!this.eager) {
                disposeAfter();
            }
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(T t2) throws Throwable {
            this.upstream = DisposableHelper.DISPOSED;
            if (this.eager) {
                Object andSet = getAndSet(this);
                if (andSet != this) {
                    try {
                        this.disposer.accept(andSet);
                    } catch (Throwable th) {
                        C19882812k3.LIZ(th);
                        this.downstream.onError(th);
                        return;
                    }
                } else {
                    return;
                }
            }
            this.downstream.onSuccess(t2);
            if (!this.eager) {
                disposeAfter();
            }
        }

        public UsingSingleObserver(SingleObserver<? super T> singleObserver, U u, boolean z, Consumer<? super U> consumer) {
            super(u);
            this.downstream = singleObserver;
            this.eager = z;
            this.disposer = consumer;
        }
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) throws Throwable {
        try {
            U uCall = this.a.call();
            try {
                SingleSource<? extends T> singleSourceApply = this.b.apply(uCall);
                ObjectHelper.requireNonNull(singleSourceApply, "The singleFunction returned a null SingleSource");
                singleSourceApply.subscribe(new UsingSingleObserver(singleObserver, uCall, this.d, this.c));
            } catch (Throwable th) {
                th = th;
                C19882812k3.LIZ(th);
                if (this.d) {
                    try {
                        this.c.accept(uCall);
                    } catch (Throwable th2) {
                        C19882812k3.LIZ(th2);
                        th = new CompositeException(th, th2);
                    }
                }
                EmptyDisposable.error(th, singleObserver);
                if (!this.d) {
                    try {
                        this.c.accept(uCall);
                    } catch (Throwable th3) {
                        C19882812k3.LIZ(th3);
                        RxJavaPlugins.LIZJ(th3);
                    }
                }
            }
        } catch (Throwable th4) {
            C19882812k3.LIZ(th4);
            EmptyDisposable.error(th4, singleObserver);
        }
    }

    public SingleUsing(Callable<U> callable, Function<? super U, ? extends SingleSource<? extends T>> function, Consumer<? super U> consumer, boolean z) {
        this.a = callable;
        this.b = function;
        this.c = consumer;
        this.d = z;
    }
}
