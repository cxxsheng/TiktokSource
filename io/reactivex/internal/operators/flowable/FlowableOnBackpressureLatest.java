package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.C1632400sTL;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import io.reactivex.Flowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableOnBackpressureLatest<T> extends AbstractC1632210sT2<T, T> {

    public static final class BackpressureLatestSubscriber<T> extends AtomicInteger implements InterfaceC1630820sQn<T>, Subscription {
        public static final long serialVersionUID = 163080509307634843L;
        public volatile boolean cancelled;
        public volatile boolean done;
        public final InterfaceC1631510sRu<? super T> downstream;
        public Throwable error;
        public Subscription upstream;
        public final AtomicLong requested = new AtomicLong();
        public final AtomicReference<T> current = new AtomicReference<>();

        @Override // X.InterfaceC1631510sRu
        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.cancel();
                if (getAndIncrement() == 0) {
                    this.current.lazySet(null);
                }
            }
        }

        public void drain() {
            boolean z;
            boolean z2;
            if (getAndIncrement() != 0) {
                return;
            }
            InterfaceC1631510sRu<? super T> interfaceC1631510sRu = this.downstream;
            AtomicLong atomicLong = this.requested;
            AtomicReference<T> atomicReference = this.current;
            int iAddAndGet = 1;
            do {
                long j = 0;
                while (true) {
                    z = false;
                    if (j == atomicLong.get()) {
                        break;
                    }
                    boolean z3 = this.done;
                    T andSet = atomicReference.getAndSet(null);
                    if (andSet == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (checkTerminated(z3, z2, interfaceC1631510sRu, atomicReference)) {
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    interfaceC1631510sRu.onNext(andSet);
                    j++;
                }
                if (j == atomicLong.get()) {
                    boolean z4 = this.done;
                    if (atomicReference.get() == null) {
                        z = true;
                    }
                    if (checkTerminated(z4, z, interfaceC1631510sRu, atomicReference)) {
                        return;
                    }
                }
                if (j != 0) {
                    C1632400sTL.LIZLLL(atomicLong, j);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // X.InterfaceC1631510sRu
        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            drain();
        }

        @Override // X.InterfaceC1631510sRu
        public void onNext(T t2) {
            this.current.lazySet(t2);
            drain();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C1632400sTL.LIZ(this.requested, j);
                drain();
            }
        }

        public BackpressureLatestSubscriber(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
            this.downstream = interfaceC1631510sRu;
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.validate(this.upstream, subscription)) {
                this.upstream = subscription;
                this.downstream.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        public boolean checkTerminated(boolean z, boolean z2, InterfaceC1631510sRu<?> interfaceC1631510sRu, AtomicReference<T> atomicReference) {
            if (this.cancelled) {
                atomicReference.lazySet(null);
                return true;
            }
            if (z) {
                Throwable th = this.error;
                if (th != null) {
                    atomicReference.lazySet(null);
                    interfaceC1631510sRu.onError(th);
                    return true;
                }
                if (z2) {
                    interfaceC1631510sRu.onComplete();
                    return true;
                }
                return false;
            }
            return false;
        }
    }

    public FlowableOnBackpressureLatest(Flowable<T> flowable) {
        super(flowable);
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        this.b.LJJIJIL(new BackpressureLatestSubscriber(interfaceC1631510sRu));
    }
}
