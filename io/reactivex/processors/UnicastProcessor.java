package io.reactivex.processors;

import X.AbstractC1632920sUB;
import X.C1632400sTL;
import X.C1632780sTx;
import X.InterfaceC1631510sRu;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class UnicastProcessor<T> extends AbstractC1632920sUB<T> {
    public final C1632780sTx<T> b;
    public final AtomicReference<Runnable> c;
    public final boolean d;
    public volatile boolean e;
    public Throwable f;
    public final AtomicReference<InterfaceC1631510sRu<? super T>> g;
    public volatile boolean h;
    public final AtomicBoolean i;
    public final BasicIntQueueSubscription<T> j;
    public final AtomicLong k;
    public boolean l;

    public final class UnicastQueueSubscription extends BasicIntQueueSubscription<T> {
        public static final long serialVersionUID = -4896760517184205454L;

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
        public void clear() {
            UnicastProcessor.this.b.clear();
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
        public boolean isEmpty() {
            return UnicastProcessor.this.b.isEmpty();
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1630070sPa
        public T poll() {
            return UnicastProcessor.this.b.poll();
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, org.reactivestreams.Subscription
        public void cancel() {
            if (UnicastProcessor.this.h) {
                return;
            }
            UnicastProcessor.this.h = true;
            Runnable andSet = UnicastProcessor.this.c.getAndSet(null);
            if (andSet != null) {
                andSet.run();
            }
            UnicastProcessor unicastProcessor = UnicastProcessor.this;
            if (!unicastProcessor.l && unicastProcessor.j.getAndIncrement() == 0) {
                UnicastProcessor.this.b.clear();
                UnicastProcessor.this.g.lazySet(null);
            }
        }

        public UnicastQueueSubscription() {
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, X.InterfaceC1632100sSr
        public int requestFusion(int i) {
            if ((i & 2) != 0) {
                UnicastProcessor.this.l = true;
                return 2;
            }
            return 0;
        }

        @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, org.reactivestreams.Subscription
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C1632400sTL.LIZ(UnicastProcessor.this.k, j);
                UnicastProcessor.this.LJJJ();
            }
        }
    }

    @Override // X.InterfaceC1631510sRu
    public final void onComplete() {
        if (!this.e && !this.h) {
            this.e = true;
            Runnable andSet = this.c.getAndSet(null);
            if (andSet != null) {
                andSet.run();
            }
            LJJJ();
        }
    }

    public final void LJJJ() {
        boolean z;
        if (this.j.getAndIncrement() != 0) {
            return;
        }
        InterfaceC1631510sRu<? super T> interfaceC1631510sRu = this.g.get();
        int iAddAndGet = 1;
        int iAddAndGet2 = 1;
        while (interfaceC1631510sRu == null) {
            iAddAndGet2 = this.j.addAndGet(-iAddAndGet2);
            if (iAddAndGet2 == 0) {
                return;
            } else {
                interfaceC1631510sRu = this.g.get();
            }
        }
        if (this.l) {
            C1632780sTx<T> c1632780sTx = this.b;
            boolean z2 = !this.d;
            while (!this.h) {
                boolean z3 = this.e;
                if (z2 && z3 && this.f != null) {
                    c1632780sTx.clear();
                    this.g.lazySet(null);
                    interfaceC1631510sRu.onError(this.f);
                    return;
                }
                interfaceC1631510sRu.onNext(null);
                if (z3) {
                    this.g.lazySet(null);
                    Throwable th = this.f;
                    if (th != null) {
                        interfaceC1631510sRu.onError(th);
                        return;
                    } else {
                        interfaceC1631510sRu.onComplete();
                        return;
                    }
                }
                iAddAndGet = this.j.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            c1632780sTx.clear();
            this.g.lazySet(null);
            return;
        }
        C1632780sTx<T> c1632780sTx2 = this.b;
        boolean z4 = !this.d;
        int iAddAndGet3 = 1;
        do {
            long j = this.k.get();
            long j2 = 0;
            while (true) {
                if (j != j2) {
                    boolean z5 = this.e;
                    T tPoll = c1632780sTx2.poll();
                    if (tPoll == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (LJJIZ(z4, z5, z, interfaceC1631510sRu, c1632780sTx2)) {
                        return;
                    }
                    if (z) {
                        break;
                    }
                    interfaceC1631510sRu.onNext(tPoll);
                    j2++;
                } else if (LJJIZ(z4, this.e, c1632780sTx2.isEmpty(), interfaceC1631510sRu, c1632780sTx2)) {
                    return;
                }
            }
            if (j2 != 0 && j != Long.MAX_VALUE) {
                this.k.addAndGet(-j2);
            }
            iAddAndGet3 = this.j.addAndGet(-iAddAndGet3);
        } while (iAddAndGet3 != 0);
    }

    @Override // X.InterfaceC1631510sRu
    public final void onNext(T t2) {
        ObjectHelper.requireNonNull(t2, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.e && !this.h) {
            this.b.offer(t2);
            LJJJ();
        }
    }

    @Override // X.InterfaceC1631510sRu
    public final void onSubscribe(Subscription subscription) {
        if (!this.e && !this.h) {
            subscription.request(Long.MAX_VALUE);
        } else {
            subscription.cancel();
        }
    }

    public UnicastProcessor(int i) {
        ObjectHelper.LIZIZ(i, "capacityHint");
        this.b = new C1632780sTx<>(i);
        this.c = new AtomicReference<>(null);
        this.d = true;
        this.g = new AtomicReference<>();
        this.i = new AtomicBoolean();
        this.j = new UnicastQueueSubscription();
        this.k = new AtomicLong();
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        if (!this.i.get() && this.i.compareAndSet(false, true)) {
            interfaceC1631510sRu.onSubscribe(this.j);
            this.g.set(interfaceC1631510sRu);
            if (this.h) {
                this.g.lazySet(null);
                return;
            } else {
                LJJJ();
                return;
            }
        }
        EmptySubscription.error(new IllegalStateException("This processor allows only a single Subscriber"), interfaceC1631510sRu);
    }

    @Override // X.InterfaceC1631510sRu
    public final void onError(Throwable th) {
        ObjectHelper.requireNonNull(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.e && !this.h) {
            this.f = th;
            this.e = true;
            Runnable andSet = this.c.getAndSet(null);
            if (andSet != null) {
                andSet.run();
            }
            LJJJ();
            return;
        }
        RxJavaPlugins.LIZJ(th);
    }

    public final boolean LJJIZ(boolean z, boolean z2, boolean z3, InterfaceC1631510sRu<? super T> interfaceC1631510sRu, C1632780sTx<T> c1632780sTx) {
        if (this.h) {
            c1632780sTx.clear();
            this.g.lazySet(null);
            return true;
        }
        if (z2) {
            if (z && this.f != null) {
                c1632780sTx.clear();
                this.g.lazySet(null);
                interfaceC1631510sRu.onError(this.f);
                return true;
            }
            if (z3) {
                Throwable th = this.f;
                this.g.lazySet(null);
                if (th != null) {
                    interfaceC1631510sRu.onError(th);
                    return true;
                }
                interfaceC1631510sRu.onComplete();
                return true;
            }
            return false;
        }
        return false;
    }
}
