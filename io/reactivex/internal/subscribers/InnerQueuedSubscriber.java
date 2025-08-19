package io.reactivex.internal.subscribers;

import X.C1632780sTx;
import X.InterfaceC1630070sPa;
import X.InterfaceC1630650sQW;
import X.InterfaceC1630820sQn;
import X.InterfaceC1632100sSr;
import X.InterfaceC1632320sTD;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class InnerQueuedSubscriber<T> extends AtomicReference<Subscription> implements InterfaceC1630820sQn<T>, Subscription {
    public static final long serialVersionUID = 22876611072430776L;
    public volatile boolean done;
    public int fusionMode;
    public final int limit;
    public final InterfaceC1632320sTD<T> parent;
    public final int prefetch;
    public long produced;
    public volatile InterfaceC1630070sPa<T> queue;

    public void setDone() {
        this.done = true;
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    public boolean isDone() {
        return this.done;
    }

    public InterfaceC1630070sPa<T> queue() {
        return this.queue;
    }

    @Override // X.InterfaceC1631510sRu
    public void onComplete() {
        this.parent.innerComplete(this);
    }

    public void requestOne() {
        if (this.fusionMode != 1) {
            long j = this.produced + 1;
            if (j == this.limit) {
                this.produced = 0L;
                get().request(j);
            } else {
                this.produced = j;
            }
        }
    }

    @Override // X.InterfaceC1631510sRu
    public void onError(Throwable th) {
        this.parent.innerError(this, th);
    }

    @Override // X.InterfaceC1631510sRu
    public void onNext(T t2) {
        if (this.fusionMode == 0) {
            this.parent.innerNext(this, t2);
        } else {
            this.parent.drain();
        }
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j) {
        if (this.fusionMode != 1) {
            long j2 = this.produced + j;
            if (j2 >= this.limit) {
                this.produced = 0L;
                get().request(j2);
            } else {
                this.produced = j2;
            }
        }
    }

    @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
    public void onSubscribe(Subscription subscription) {
        InterfaceC1630070sPa<T> spscArrayQueue;
        if (SubscriptionHelper.setOnce(this, subscription)) {
            long j = Long.MAX_VALUE;
            if (subscription instanceof InterfaceC1630650sQW) {
                InterfaceC1632100sSr interfaceC1632100sSr = (InterfaceC1632100sSr) subscription;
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
                    int i = this.prefetch;
                    if (i >= 0) {
                        j = i;
                    }
                    subscription.request(j);
                    return;
                }
            }
            int i2 = this.prefetch;
            if (i2 < 0) {
                spscArrayQueue = new C1632780sTx<>(-i2);
            } else {
                spscArrayQueue = new SpscArrayQueue<>(i2);
            }
            this.queue = spscArrayQueue;
            int i3 = this.prefetch;
            if (i3 >= 0) {
                j = i3;
            }
            subscription.request(j);
        }
    }

    public InnerQueuedSubscriber(InterfaceC1632320sTD<T> interfaceC1632320sTD, int i) {
        this.parent = interfaceC1632320sTD;
        this.prefetch = i;
        this.limit = i - (i >> 2);
    }
}
