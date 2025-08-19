package io.reactivex;

import X.InterfaceC1630620sQT;
import io.reactivex.disposables.Disposable;

/* loaded from: classes52.dex */
public interface SingleEmitter<T> {
    boolean isDisposed();

    void onError(Throwable th);

    void onSuccess(T t2);

    void setCancellable(InterfaceC1630620sQT interfaceC1630620sQT);

    void setDisposable(Disposable disposable);

    boolean tryOnError(Throwable th);
}
