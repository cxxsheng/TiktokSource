package io.reactivex.internal.observers;

import X.C19882812k3;
import X.InterfaceC1629260sOH;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class CallbackCompletableObserver extends AtomicReference<Disposable> implements InterfaceC1629260sOH, Disposable, Consumer<Throwable> {
    public static final long serialVersionUID = -4361286194466301354L;
    public final Action onComplete;
    public final Consumer<? super Throwable> onError;

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean hasCustomOnError() {
        if (this.onError != this) {
            return true;
        }
        return false;
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        if (get() == DisposableHelper.DISPOSED) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1629260sOH
    public void onComplete() throws Throwable {
        try {
            this.onComplete.run();
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            RxJavaPlugins.LIZJ(th);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // X.InterfaceC1629260sOH
    public void onSubscribe(Disposable disposable) {
        DisposableHelper.setOnce(this, disposable);
    }

    public CallbackCompletableObserver(Action action) {
        this.onError = this;
        this.onComplete = action;
    }

    @Override // io.reactivex.functions.Consumer
    public void accept(Throwable th) {
        RxJavaPlugins.LIZJ(new OnErrorNotImplementedException(th));
    }

    @Override // X.InterfaceC1629260sOH
    public void onError(Throwable th) throws Throwable {
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            C19882812k3.LIZ(th2);
            RxJavaPlugins.LIZJ(th2);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    public CallbackCompletableObserver(Consumer<? super Throwable> consumer, Action action) {
        this.onError = consumer;
        this.onComplete = action;
    }
}
