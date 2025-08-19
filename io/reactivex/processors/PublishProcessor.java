package io.reactivex.processors;

import X.AbstractC1632920sUB;
import X.C1632400sTL;
import X.InterfaceC1631510sRu;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class PublishProcessor<T> extends AbstractC1632920sUB<T> {
    public static final PublishSubscription[] d = new PublishSubscription[0];
    public static final PublishSubscription[] e = new PublishSubscription[0];
    public final AtomicReference<PublishSubscription<T>[]> b = new AtomicReference<>(e);
    public Throwable c;

    public static final class PublishSubscription<T> extends AtomicLong implements Subscription {
        public static final long serialVersionUID = 3562861878281475070L;
        public final InterfaceC1631510sRu<? super T> downstream;
        public final PublishProcessor<T> parent;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.LJJIZ(this);
            }
        }

        public boolean isCancelled() {
            if (get() == Long.MIN_VALUE) {
                return true;
            }
            return false;
        }

        public boolean isFull() {
            if (get() == 0) {
                return true;
            }
            return false;
        }

        public void onComplete() {
            if (get() != Long.MIN_VALUE) {
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th) {
            if (get() != Long.MIN_VALUE) {
                this.downstream.onError(th);
            } else {
                RxJavaPlugins.LIZJ(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            long j2;
            if (SubscriptionHelper.validate(j)) {
                do {
                    j2 = get();
                    if (j2 == Long.MIN_VALUE || j2 == Long.MAX_VALUE) {
                        return;
                    }
                } while (!compareAndSet(j2, C1632400sTL.LIZIZ(j2, j)));
            }
        }

        public void onNext(T t2) {
            long j;
            long j2;
            long j3 = get();
            if (j3 == Long.MIN_VALUE) {
                return;
            }
            if (j3 != 0) {
                this.downstream.onNext(t2);
                do {
                    j = get();
                    if (j != Long.MIN_VALUE && j != Long.MAX_VALUE) {
                        j2 = j - 1;
                        if (j2 < 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("More produced than requested: ");
                            sb.append(j2);
                            RxJavaPlugins.LIZJ(new IllegalStateException(StringBuilderCache.release(sb)));
                            j2 = 0;
                        }
                    } else {
                        return;
                    }
                } while (!compareAndSet(j, j2));
                return;
            }
            cancel();
            this.downstream.onError(new MissingBackpressureException("Could not emit value due to lack of requests"));
        }

        public PublishSubscription(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, PublishProcessor<T> publishProcessor) {
            this.downstream = interfaceC1631510sRu;
            this.parent = publishProcessor;
        }
    }

    @Override // X.InterfaceC1631510sRu
    public final void onComplete() {
        PublishSubscription<T>[] publishSubscriptionArr = this.b.get();
        PublishSubscription<T>[] publishSubscriptionArr2 = d;
        if (publishSubscriptionArr == publishSubscriptionArr2) {
            return;
        }
        PublishSubscription<T>[] andSet = this.b.getAndSet(publishSubscriptionArr2);
        for (PublishSubscription<T> publishSubscription : andSet) {
            publishSubscription.onComplete();
        }
    }

    @Override // X.InterfaceC1631510sRu
    public final void onNext(T t2) {
        ObjectHelper.requireNonNull(t2, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (PublishSubscription<T> publishSubscription : this.b.get()) {
            publishSubscription.onNext(t2);
        }
    }

    @Override // X.InterfaceC1631510sRu
    public final void onSubscribe(Subscription subscription) {
        if (this.b.get() == d) {
            subscription.cancel();
        } else {
            subscription.request(Long.MAX_VALUE);
        }
    }

    public final void LJJIZ(PublishSubscription<T> publishSubscription) {
        PublishSubscription<T>[] publishSubscriptionArr;
        while (true) {
            PublishSubscription<T>[] publishSubscriptionArr2 = this.b.get();
            if (publishSubscriptionArr2 != d && publishSubscriptionArr2 != (publishSubscriptionArr = e)) {
                int length = publishSubscriptionArr2.length;
                for (int i = 0; i < length; i++) {
                    if (publishSubscriptionArr2[i] == publishSubscription) {
                        if (i >= 0) {
                            if (length != 1) {
                                publishSubscriptionArr = new PublishSubscription[length - 1];
                                System.arraycopy(publishSubscriptionArr2, 0, publishSubscriptionArr, 0, i);
                                System.arraycopy(publishSubscriptionArr2, i + 1, publishSubscriptionArr, i, (length - i) - 1);
                            }
                            AtomicReference<PublishSubscription<T>[]> atomicReference = this.b;
                            while (!atomicReference.compareAndSet(publishSubscriptionArr2, publishSubscriptionArr)) {
                                if (atomicReference.get() != publishSubscriptionArr2) {
                                    break;
                                }
                            }
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
    }

    @Override // X.InterfaceC1631510sRu
    public final void onError(Throwable th) {
        ObjectHelper.requireNonNull(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        PublishSubscription<T>[] publishSubscriptionArr = this.b.get();
        PublishSubscription<T>[] publishSubscriptionArr2 = d;
        if (publishSubscriptionArr == publishSubscriptionArr2) {
            RxJavaPlugins.LIZJ(th);
            return;
        }
        this.c = th;
        PublishSubscription<T>[] andSet = this.b.getAndSet(publishSubscriptionArr2);
        for (PublishSubscription<T> publishSubscription : andSet) {
            publishSubscription.onError(th);
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        PublishSubscription<T> publishSubscription = new PublishSubscription<>(interfaceC1631510sRu, this);
        interfaceC1631510sRu.onSubscribe(publishSubscription);
        while (true) {
            PublishSubscription<T>[] publishSubscriptionArr = this.b.get();
            if (publishSubscriptionArr == d) {
                Throwable th = this.c;
                if (th != null) {
                    interfaceC1631510sRu.onError(th);
                    return;
                } else {
                    interfaceC1631510sRu.onComplete();
                    return;
                }
            }
            int length = publishSubscriptionArr.length;
            PublishSubscription<T>[] publishSubscriptionArr2 = new PublishSubscription[length + 1];
            System.arraycopy(publishSubscriptionArr, 0, publishSubscriptionArr2, 0, length);
            publishSubscriptionArr2[length] = publishSubscription;
            AtomicReference<PublishSubscription<T>[]> atomicReference = this.b;
            while (!atomicReference.compareAndSet(publishSubscriptionArr, publishSubscriptionArr2)) {
                if (atomicReference.get() != publishSubscriptionArr) {
                    break;
                }
            }
            if (!publishSubscription.isCancelled()) {
                return;
            }
            LJJIZ(publishSubscription);
            return;
        }
    }
}
