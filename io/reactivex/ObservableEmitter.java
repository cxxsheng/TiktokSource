package io.reactivex;

import X.InterfaceC1630620sQT;
import io.reactivex.disposables.Disposable;

/* loaded from: classes27.dex */
public interface ObservableEmitter<T> extends Emitter<T> {
    boolean isDisposed();

    ObservableEmitter<T> serialize();

    void setCancellable(InterfaceC1630620sQT interfaceC1630620sQT);

    void setDisposable(Disposable disposable);

    boolean tryOnError(Throwable th);
}
