package io.reactivex.internal.subscribers;

import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public class StrictSubscriber<T> extends AtomicInteger implements InterfaceC1630820sQn<T>, Subscription {
    public static final long serialVersionUID = -4945028590049415624L;
    public volatile boolean done;
    public final InterfaceC1631510sRu<? super T> downstream;
    public final AtomicThrowable error = new AtomicThrowable();
    public final AtomicLong requested = new AtomicLong();
    public final AtomicReference<Subscription> upstream = new AtomicReference<>();
    public final AtomicBoolean once = new AtomicBoolean();

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        if (!this.done) {
            SubscriptionHelper.cancel(this.upstream);
        }
    }

    @Override // X.InterfaceC1631510sRu
    public void onComplete() {
        this.done = true;
        InterfaceC1631510sRu<? super T> interfaceC1631510sRu = this.downstream;
        AtomicThrowable atomicThrowable = this.error;
        if (getAndIncrement() == 0) {
            Throwable thTerminate = atomicThrowable.terminate();
            if (thTerminate != null) {
                interfaceC1631510sRu.onError(thTerminate);
            } else {
                interfaceC1631510sRu.onComplete();
            }
        }
    }

    @Override // X.InterfaceC1631510sRu
    public void onError(Throwable th) {
        this.done = true;
        InterfaceC1631510sRu<? super T> interfaceC1631510sRu = this.downstream;
        AtomicThrowable atomicThrowable = this.error;
        if (atomicThrowable.addThrowable(th)) {
            if (getAndIncrement() == 0) {
                interfaceC1631510sRu.onError(atomicThrowable.terminate());
                return;
            }
            return;
        }
        RxJavaPlugins.LIZJ(th);
    }

    public StrictSubscriber(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        this.downstream = interfaceC1631510sRu;
    }

    @Override // X.InterfaceC1631510sRu
    public void onNext(T t2) {
        InterfaceC1631510sRu<? super T> interfaceC1631510sRu = this.downstream;
        AtomicThrowable atomicThrowable = this.error;
        if (get() == 0 && compareAndSet(0, 1)) {
            interfaceC1631510sRu.onNext(t2);
            if (decrementAndGet() != 0) {
                Throwable thTerminate = atomicThrowable.terminate();
                if (thTerminate != null) {
                    interfaceC1631510sRu.onError(thTerminate);
                } else {
                    interfaceC1631510sRu.onComplete();
                }
            }
        }
    }

    @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
    public void onSubscribe(Subscription subscription) {
        if (this.once.compareAndSet(false, true)) {
            this.downstream.onSubscribe(this);
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, subscription);
        } else {
            subscription.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
        }
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j) {
        if (j <= 0) {
            cancel();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("§3.9 violated: positive request amount required but it was ");
            sb.append(j);
            onError(new IllegalArgumentException(StringBuilderCache.release(sb)));
            return;
        }
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, j);
    }
}
