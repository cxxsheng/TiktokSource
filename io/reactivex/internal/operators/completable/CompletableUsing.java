package io.reactivex.internal.operators.completable;

import X.C19882812k3;
import X.InterfaceC1629260sOH;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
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
public final class CompletableUsing<R> extends Completable {
    public final Callable<R> a;
    public final Function<? super R, ? extends CompletableSource> b;
    public final Consumer<? super R> c;
    public final boolean d;

    public static final class UsingObserver<R> extends AtomicReference<Object> implements InterfaceC1629260sOH, Disposable {
        public static final long serialVersionUID = -674404550052917487L;
        public final Consumer<? super R> disposer;
        public final InterfaceC1629260sOH downstream;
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
            disposeResourceAfter();
        }

        public void disposeResourceAfter() throws Throwable {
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

        @Override // X.InterfaceC1629260sOH
        public void onComplete() throws Throwable {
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
            this.downstream.onComplete();
            if (!this.eager) {
                disposeResourceAfter();
            }
        }

        @Override // X.InterfaceC1629260sOH
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // X.InterfaceC1629260sOH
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
                disposeResourceAfter();
            }
        }

        public UsingObserver(InterfaceC1629260sOH interfaceC1629260sOH, R r, Consumer<? super R> consumer, boolean z) {
            super(r);
            this.downstream = interfaceC1629260sOH;
            this.disposer = consumer;
            this.eager = z;
        }
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) throws Throwable {
        try {
            R rCall = this.a.call();
            try {
                CompletableSource completableSourceApply = this.b.apply(rCall);
                ObjectHelper.requireNonNull(completableSourceApply, "The completableFunction returned a null CompletableSource");
                completableSourceApply.subscribe(new UsingObserver(interfaceC1629260sOH, rCall, this.c, this.d));
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                if (this.d) {
                    try {
                        this.c.accept(rCall);
                    } catch (Throwable th2) {
                        C19882812k3.LIZ(th2);
                        EmptyDisposable.error(new CompositeException(th, th2), interfaceC1629260sOH);
                        return;
                    }
                }
                EmptyDisposable.error(th, interfaceC1629260sOH);
                if (!this.d) {
                    try {
                        this.c.accept(rCall);
                    } catch (Throwable th3) {
                        C19882812k3.LIZ(th3);
                        RxJavaPlugins.LIZJ(th3);
                    }
                }
            }
        } catch (Throwable th4) {
            C19882812k3.LIZ(th4);
            EmptyDisposable.error(th4, interfaceC1629260sOH);
        }
    }

    public CompletableUsing(Callable<R> callable, Function<? super R, ? extends CompletableSource> function, Consumer<? super R> consumer, boolean z) {
        this.a = callable;
        this.b = function;
        this.c = consumer;
        this.d = z;
    }
}
