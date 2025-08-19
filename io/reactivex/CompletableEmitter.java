package io.reactivex;

import X.InterfaceC1630620sQT;
import io.reactivex.disposables.Disposable;

/* loaded from: classes27.dex */
public interface CompletableEmitter {
    boolean isDisposed();

    void onComplete();

    void onError(Throwable th);

    void setCancellable(InterfaceC1630620sQT interfaceC1630620sQT);

    void setDisposable(Disposable disposable);

    boolean tryOnError(Throwable th);
}
