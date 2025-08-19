package io.reactivex.internal.subscribers;

import X.C1632400sTL;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public abstract class SinglePostCompleteSubscriber<T, R> extends AtomicLong implements InterfaceC1630820sQn<T>, Subscription {
    public static final long serialVersionUID = 7917814472626990048L;
    public final InterfaceC1631510sRu<? super R> downstream;
    public long produced;
    public Subscription upstream;
    public R value;

    public abstract /* synthetic */ void onComplete();

    public void onDrop(R r) {
    }

    public abstract /* synthetic */ void onError(Throwable th);

    public abstract /* synthetic */ void onNext(T t2);

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        this.upstream.cancel();
    }

    public SinglePostCompleteSubscriber(InterfaceC1631510sRu<? super R> interfaceC1631510sRu) {
        this.downstream = interfaceC1631510sRu;
    }

    @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
    public void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.validate(this.upstream, subscription)) {
            this.upstream = subscription;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j) {
        long j2;
        if (!SubscriptionHelper.validate(j)) {
            return;
        }
        do {
            j2 = get();
            if ((j2 & Long.MIN_VALUE) != 0) {
                if (compareAndSet(Long.MIN_VALUE, -9223372036854775807L)) {
                    this.downstream.onNext(this.value);
                    this.downstream.onComplete();
                    return;
                }
                return;
            }
        } while (!compareAndSet(j2, C1632400sTL.LIZIZ(j2, j)));
        this.upstream.request(j);
    }

    public final void complete(R r) {
        long j = this.produced;
        if (j != 0) {
            C1632400sTL.LIZLLL(this, j);
        }
        while (true) {
            long j2 = get();
            if ((j2 & Long.MIN_VALUE) != 0) {
                onDrop(r);
                return;
            }
            if ((j2 & Long.MAX_VALUE) != 0) {
                lazySet(-9223372036854775807L);
                this.downstream.onNext(r);
                this.downstream.onComplete();
                return;
            } else {
                this.value = r;
                if (compareAndSet(0L, Long.MIN_VALUE)) {
                    return;
                } else {
                    this.value = null;
                }
            }
        }
    }
}
