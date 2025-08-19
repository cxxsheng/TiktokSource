package io.reactivex.internal.observers;

import X.C1632780sTx;
import X.InterfaceC1630060sPZ;
import X.InterfaceC1630070sPa;
import X.InterfaceC1632100sSr;
import X.InterfaceC1632310sTC;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class InnerQueuedObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable {
    public static final long serialVersionUID = -5417183359794346637L;
    public volatile boolean done;
    public int fusionMode;
    public final InterfaceC1632310sTC<T> parent;
    public final int prefetch;
    public InterfaceC1630070sPa<T> queue;

    public void setDone() {
        this.done = true;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public int fusionMode() {
        return this.fusionMode;
    }

    public boolean isDone() {
        return this.done;
    }

    public InterfaceC1630070sPa<T> queue() {
        return this.queue;
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        this.parent.innerComplete(this);
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        this.parent.innerError(this, th);
    }

    @Override // io.reactivex.Observer
    public void onNext(T t2) {
        if (this.fusionMode == 0) {
            this.parent.innerNext(this, t2);
        } else {
            this.parent.drain();
        }
    }

    @Override // io.reactivex.Observer
    public void onSubscribe(Disposable disposable) {
        InterfaceC1630070sPa<T> spscArrayQueue;
        if (DisposableHelper.setOnce(this, disposable)) {
            if (disposable instanceof InterfaceC1630060sPZ) {
                InterfaceC1632100sSr interfaceC1632100sSr = (InterfaceC1632100sSr) disposable;
                int iRequestFusion = interfaceC1632100sSr.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.fusionMode = iRequestFusion;
                    this.queue = interfaceC1632100sSr;
                    this.done = true;
                    this.parent.innerComplete(this);
                    return;
                }
                if (iRequestFusion == 2) {
                    this.fusionMode = iRequestFusion;
                    this.queue = interfaceC1632100sSr;
                    return;
                }
            }
            int i = -this.prefetch;
            if (i < 0) {
                spscArrayQueue = new C1632780sTx<>(-i);
            } else {
                spscArrayQueue = new SpscArrayQueue<>(i);
            }
            this.queue = spscArrayQueue;
        }
    }

    public InnerQueuedObserver(InterfaceC1632310sTC<T> interfaceC1632310sTC, int i) {
        this.parent = interfaceC1632310sTC;
        this.prefetch = i;
    }
}
