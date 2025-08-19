package io.reactivex.internal.disposables;

import X.InterfaceC1629260sOH;
import X.InterfaceC1629370sOS;
import X.InterfaceC1630060sPZ;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;

/* loaded from: classes27.dex */
public enum EmptyDisposable implements InterfaceC1630060sPZ<Object> {
    INSTANCE,
    NEVER;

    @Override // X.InterfaceC1630070sPa
    public void clear() {
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override // X.InterfaceC1630070sPa
    public boolean isEmpty() {
        return true;
    }

    @Override // X.InterfaceC1630070sPa
    public Object poll() {
        return null;
    }

    @Override // X.InterfaceC1632100sSr
    public int requestFusion(int i) {
        return i & 2;
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        if (this == INSTANCE) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1630070sPa
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public static void complete(InterfaceC1629260sOH interfaceC1629260sOH) {
        interfaceC1629260sOH.onSubscribe(INSTANCE);
        interfaceC1629260sOH.onComplete();
    }

    public static void complete(InterfaceC1629370sOS<?> interfaceC1629370sOS) {
        interfaceC1629370sOS.onSubscribe(INSTANCE);
        interfaceC1629370sOS.onComplete();
    }

    public static void complete(Observer<?> observer) {
        observer.onSubscribe(INSTANCE);
        observer.onComplete();
    }

    public static void error(Throwable th, InterfaceC1629260sOH interfaceC1629260sOH) {
        interfaceC1629260sOH.onSubscribe(INSTANCE);
        interfaceC1629260sOH.onError(th);
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public static void error(Throwable th, SingleObserver<?> singleObserver) {
        singleObserver.onSubscribe(INSTANCE);
        singleObserver.onError(th);
    }

    public static void error(Throwable th, InterfaceC1629370sOS<?> interfaceC1629370sOS) {
        interfaceC1629370sOS.onSubscribe(INSTANCE);
        interfaceC1629370sOS.onError(th);
    }

    public static void error(Throwable th, Observer<?> observer) {
        observer.onSubscribe(INSTANCE);
        observer.onError(th);
    }
}
