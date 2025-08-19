package io.reactivex.internal.operators.maybe;

import X.C19882812k3;
import X.InterfaceC1629370sOS;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.Functions;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class MaybeCallbackObserver<T> extends AtomicReference<Disposable> implements InterfaceC1629370sOS<T>, Disposable {
    public static final long serialVersionUID = -6076952298809384986L;
    public final Action onComplete;
    public final Consumer<? super Throwable> onError;
    public final Consumer<? super T> onSuccess;

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean hasCustomOnError() {
        if (this.onError != Functions.LJFF) {
            return true;
        }
        return false;
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // X.InterfaceC1629370sOS
    public void onComplete() throws Throwable {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onComplete.run();
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            RxJavaPlugins.LIZJ(th);
        }
    }

    @Override // X.InterfaceC1629370sOS
    public void onSubscribe(Disposable disposable) {
        DisposableHelper.setOnce(this, disposable);
    }

    @Override // X.InterfaceC1629370sOS
    public void onSuccess(T t2) throws Throwable {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onSuccess.accept(t2);
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            RxJavaPlugins.LIZJ(th);
        }
    }

    @Override // X.InterfaceC1629370sOS
    public void onError(Throwable th) throws Throwable {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            C19882812k3.LIZ(th2);
            RxJavaPlugins.LIZJ(new CompositeException(th, th2));
        }
    }

    public MaybeCallbackObserver(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action) {
        this.onSuccess = consumer;
        this.onError = consumer2;
        this.onComplete = action;
    }
}
