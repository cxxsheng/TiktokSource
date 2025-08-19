package io.reactivex;

import X.InterfaceC1630620sQT;
import io.reactivex.disposables.Disposable;

/* loaded from: classes27.dex */
public interface FlowableEmitter<T> extends Emitter<T> {
    boolean isCancelled();

    long requested();

    FlowableEmitter<T> serialize();

    void setCancellable(InterfaceC1630620sQT interfaceC1630620sQT);

    void setDisposable(Disposable disposable);

    boolean tryOnError(Throwable th);
}
