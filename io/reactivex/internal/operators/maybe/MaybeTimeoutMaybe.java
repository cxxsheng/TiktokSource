package io.reactivex.internal.operators.maybe;

import X.AbstractC1629590sOo;
import X.InterfaceC1629370sOS;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class MaybeTimeoutMaybe<T, U> extends AbstractC1629590sOo<T, T> {
    public final MaybeSource<U> b;
    public final MaybeSource<? extends T> c;

    public static final class TimeoutFallbackMaybeObserver<T> extends AtomicReference<Disposable> implements InterfaceC1629370sOS<T> {
        public static final long serialVersionUID = 8663801314800248617L;
        public final InterfaceC1629370sOS<? super T> downstream;

        @Override // X.InterfaceC1629370sOS
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // X.InterfaceC1629370sOS
        public void onSubscribe(Disposable disposable) {
            DisposableHelper.setOnce(this, disposable);
        }

        public TimeoutFallbackMaybeObserver(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
            this.downstream = interfaceC1629370sOS;
        }

        @Override // X.InterfaceC1629370sOS
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // X.InterfaceC1629370sOS
        public void onSuccess(T t2) {
            this.downstream.onSuccess(t2);
        }
    }

    public static final class TimeoutOtherMaybeObserver<T, U> extends AtomicReference<Disposable> implements InterfaceC1629370sOS<Object> {
        public static final long serialVersionUID = 8663801314800248617L;
        public final TimeoutMainMaybeObserver<T, U> parent;

        @Override // X.InterfaceC1629370sOS
        public void onComplete() {
            this.parent.otherComplete();
        }

        @Override // X.InterfaceC1629370sOS
        public void onSubscribe(Disposable disposable) {
            DisposableHelper.setOnce(this, disposable);
        }

        public TimeoutOtherMaybeObserver(TimeoutMainMaybeObserver<T, U> timeoutMainMaybeObserver) {
            this.parent = timeoutMainMaybeObserver;
        }

        @Override // X.InterfaceC1629370sOS
        public void onError(Throwable th) {
            this.parent.otherError(th);
        }

        @Override // X.InterfaceC1629370sOS
        public void onSuccess(Object obj) {
            this.parent.otherComplete();
        }
    }

    public static final class TimeoutMainMaybeObserver<T, U> extends AtomicReference<Disposable> implements InterfaceC1629370sOS<T>, Disposable {
        public static final long serialVersionUID = -5955289211445418871L;
        public final InterfaceC1629370sOS<? super T> downstream;
        public final MaybeSource<? extends T> fallback;
        public final TimeoutOtherMaybeObserver<T, U> other = new TimeoutOtherMaybeObserver<>(this);
        public final TimeoutFallbackMaybeObserver<T> otherObserver;

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
            DisposableHelper.dispose(this.other);
            TimeoutFallbackMaybeObserver<T> timeoutFallbackMaybeObserver = this.otherObserver;
            if (timeoutFallbackMaybeObserver != null) {
                DisposableHelper.dispose(timeoutFallbackMaybeObserver);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // X.InterfaceC1629370sOS
        public void onComplete() {
            DisposableHelper.dispose(this.other);
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (getAndSet(disposableHelper) != disposableHelper) {
                this.downstream.onComplete();
            }
        }

        public void otherComplete() {
            if (DisposableHelper.dispose(this)) {
                MaybeSource<? extends T> maybeSource = this.fallback;
                if (maybeSource == null) {
                    this.downstream.onError(new TimeoutException());
                } else {
                    maybeSource.LIZLLL(this.otherObserver);
                }
            }
        }

        @Override // X.InterfaceC1629370sOS
        public void onSubscribe(Disposable disposable) {
            DisposableHelper.setOnce(this, disposable);
        }

        public void otherError(Throwable th) {
            if (DisposableHelper.dispose(this)) {
                this.downstream.onError(th);
            } else {
                RxJavaPlugins.LIZJ(th);
            }
        }

        @Override // X.InterfaceC1629370sOS
        public void onError(Throwable th) {
            DisposableHelper.dispose(this.other);
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (getAndSet(disposableHelper) != disposableHelper) {
                this.downstream.onError(th);
            } else {
                RxJavaPlugins.LIZJ(th);
            }
        }

        @Override // X.InterfaceC1629370sOS
        public void onSuccess(T t2) {
            DisposableHelper.dispose(this.other);
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (getAndSet(disposableHelper) != disposableHelper) {
                this.downstream.onSuccess(t2);
            }
        }

        public TimeoutMainMaybeObserver(InterfaceC1629370sOS<? super T> interfaceC1629370sOS, MaybeSource<? extends T> maybeSource) {
            TimeoutFallbackMaybeObserver<T> timeoutFallbackMaybeObserver;
            this.downstream = interfaceC1629370sOS;
            this.fallback = maybeSource;
            if (maybeSource != null) {
                timeoutFallbackMaybeObserver = new TimeoutFallbackMaybeObserver<>(interfaceC1629370sOS);
            } else {
                timeoutFallbackMaybeObserver = null;
            }
            this.otherObserver = timeoutFallbackMaybeObserver;
        }
    }

    @Override // io.reactivex.Maybe
    public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
        TimeoutMainMaybeObserver timeoutMainMaybeObserver = new TimeoutMainMaybeObserver(interfaceC1629370sOS, this.c);
        interfaceC1629370sOS.onSubscribe(timeoutMainMaybeObserver);
        this.b.LIZLLL(timeoutMainMaybeObserver.other);
        this.a.LIZLLL(timeoutMainMaybeObserver);
    }

    public MaybeTimeoutMaybe(MaybeSource maybeSource, MaybeTimer maybeTimer) {
        super(maybeSource);
        this.b = maybeTimer;
        this.c = null;
    }
}
