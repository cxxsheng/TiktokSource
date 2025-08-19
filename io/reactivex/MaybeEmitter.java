package io.reactivex;

import io.reactivex.disposables.Disposable;

/* loaded from: classes13.dex */
public interface MaybeEmitter<T> {
    boolean isDisposed();

    void onComplete();

    void onError(Throwable th);

    void onSuccess(T t2);

    void setDisposable(Disposable disposable);

    boolean tryOnError(Throwable th);
}
