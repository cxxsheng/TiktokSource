package io.reactivex.internal.operators.flowable;

import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import io.reactivex.Flowable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class FlowableConcatArray<T> extends Flowable<T> {
    public final Publisher<? extends T>[] b;
    public final boolean c = false;

    public static final class ConcatArraySubscriber<T> extends SubscriptionArbiter implements InterfaceC1630820sQn<T> {
        public static final long serialVersionUID = -8158322871608889516L;
        public final boolean delayError;
        public final InterfaceC1631510sRu<? super T> downstream;
        public List<Throwable> errors;
        public int index;
        public long produced;
        public final Publisher<? extends T>[] sources;
        public final AtomicInteger wip;

        @Override // X.InterfaceC1631510sRu
        public void onComplete() {
            if (this.wip.getAndIncrement() == 0) {
                Publisher<? extends T>[] publisherArr = this.sources;
                int length = publisherArr.length;
                int i = this.index;
                while (i != length) {
                    Publisher<? extends T> publisher = publisherArr[i];
                    if (publisher == null) {
                        NullPointerException nullPointerException = new NullPointerException("A Publisher entry is null");
                        if (this.delayError) {
                            List arrayList = this.errors;
                            if (arrayList == null) {
                                arrayList = new ArrayList((length - i) + 1);
                                this.errors = arrayList;
                            }
                            arrayList.add(nullPointerException);
                            i++;
                        } else {
                            this.downstream.onError(nullPointerException);
                            return;
                        }
                    } else {
                        long j = this.produced;
                        if (j != 0) {
                            this.produced = 0L;
                            produced(j);
                        }
                        publisher.subscribe(this);
                        i++;
                        this.index = i;
                        if (this.wip.decrementAndGet() == 0) {
                            return;
                        }
                    }
                }
                List<Throwable> list = this.errors;
                if (list != null) {
                    if (list.size() == 1) {
                        this.downstream.onError(list.get(0));
                        return;
                    } else {
                        this.downstream.onError(new CompositeException(list));
                        return;
                    }
                }
                this.downstream.onComplete();
            }
        }

        @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
        public void onSubscribe(Subscription subscription) {
            setSubscription(subscription);
        }

        @Override // X.InterfaceC1631510sRu
        public void onNext(T t2) {
            this.produced++;
            this.downstream.onNext(t2);
        }

        @Override // X.InterfaceC1631510sRu
        public void onError(Throwable th) {
            if (this.delayError) {
                List arrayList = this.errors;
                if (arrayList == null) {
                    arrayList = new ArrayList((this.sources.length - this.index) + 1);
                    this.errors = arrayList;
                }
                arrayList.add(th);
                onComplete();
                return;
            }
            this.downstream.onError(th);
        }

        public ConcatArraySubscriber(Publisher<? extends T>[] publisherArr, boolean z, InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
            super(false);
            this.downstream = interfaceC1631510sRu;
            this.sources = publisherArr;
            this.delayError = z;
            this.wip = new AtomicInteger();
        }
    }

    public FlowableConcatArray(Publisher[] publisherArr) {
        this.b = publisherArr;
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        ConcatArraySubscriber concatArraySubscriber = new ConcatArraySubscriber(this.b, this.c, interfaceC1631510sRu);
        interfaceC1631510sRu.onSubscribe(concatArraySubscriber);
        concatArraySubscriber.onComplete();
    }
}
