package rx.internal.operators;

import X.C1634330sWS;
import X.C1HB3;
import X.C2355771H3k;
import X.C2356751H7e;
import X.C2357711HAw;
import X.InterfaceC2355561H2p;
import X.InterfaceC2355971H4e;
import X.InterfaceC2356081H4p;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.MissingBackpressureException;
import rx.internal.operators.OnSubscribePublishMulticast;

/* loaded from: classes48.dex */
public final class OnSubscribePublishMulticast<T> extends AtomicInteger implements Observable.OnSubscribe<T>, InterfaceC2355561H2p<T>, InterfaceC2356081H4p {
    public static final PublishProducer<?>[] EMPTY = new PublishProducer[0];
    public static final PublishProducer<?>[] TERMINATED = new PublishProducer[0];
    public static final long serialVersionUID = -3741892510772238743L;
    public final boolean delayError;
    public volatile boolean done;
    public Throwable error;
    public final C2356751H7e<T> parent;
    public final int prefetch;
    public volatile InterfaceC2355971H4e producer;
    public final Queue<T> queue;
    public volatile PublishProducer<T>[] subscribers;

    public Subscriber<T> subscriber() {
        return this.parent;
    }

    public static final class PublishProducer<T> extends AtomicLong implements InterfaceC2355971H4e, InterfaceC2356081H4p {
        public static final long serialVersionUID = 960704844171597367L;
        public final Subscriber<? super T> actual;
        public final AtomicBoolean once = new AtomicBoolean();
        public final OnSubscribePublishMulticast<T> parent;

        @Override // X.InterfaceC2356081H4p
        public boolean isUnsubscribed() {
            return this.once.get();
        }

        @Override // X.InterfaceC2356081H4p
        public void unsubscribe() {
            if (this.once.compareAndSet(false, true)) {
                this.parent.remove(this);
            }
        }

        @Override // X.InterfaceC2355971H4e
        public void request(long j) {
            if (j >= 0) {
                if (j != 0) {
                    C2355771H3k.LIZIZ(this, j);
                    this.parent.drain();
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("n >= 0 required but it was ");
            sb.append(j);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }

        public PublishProducer(Subscriber<? super T> subscriber, OnSubscribePublishMulticast<T> onSubscribePublishMulticast) {
            this.actual = subscriber;
            this.parent = onSubscribePublishMulticast;
        }
    }

    @Override // X.InterfaceC2356081H4p
    public boolean isUnsubscribed() {
        return isUnsubscribed();
    }

    @Override // X.InterfaceC2355561H2p
    public void onCompleted() {
        this.done = true;
        drain();
    }

    @Override // X.InterfaceC2356081H4p
    public void unsubscribe() {
        unsubscribe();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PublishProducer<T>[] terminate() {
        PublishProducer<T>[] publishProducerArr;
        PublishProducer<T>[] publishProducerArr2 = this.subscribers;
        PublishProducer<T>[] publishProducerArr3 = (PublishProducer<T>[]) TERMINATED;
        if (publishProducerArr2 != publishProducerArr3) {
            synchronized (this) {
                publishProducerArr = this.subscribers;
                if (publishProducerArr != publishProducerArr3) {
                    this.subscribers = publishProducerArr3;
                }
            }
            return publishProducerArr;
        }
        return publishProducerArr2;
    }

    public void drain() {
        boolean z;
        if (getAndIncrement() != 0) {
            return;
        }
        Queue<T> queue = this.queue;
        int iAddAndGet = 0;
        do {
            PublishProducer<T>[] publishProducerArr = this.subscribers;
            int length = publishProducerArr.length;
            long jMin = Long.MAX_VALUE;
            for (PublishProducer<T> publishProducer : publishProducerArr) {
                jMin = Math.min(jMin, publishProducer.get());
            }
            if (length != 0) {
                long j = 0;
                while (true) {
                    if (j != jMin) {
                        boolean z2 = this.done;
                        T tPoll = queue.poll();
                        if (tPoll == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (checkTerminated(z2, z)) {
                            return;
                        }
                        if (z) {
                            break;
                        }
                        for (PublishProducer<T> publishProducer2 : publishProducerArr) {
                            publishProducer2.actual.onNext(tPoll);
                        }
                        j++;
                    } else if (checkTerminated(this.done, queue.isEmpty())) {
                        return;
                    }
                }
                if (j != 0) {
                    InterfaceC2355971H4e interfaceC2355971H4e = this.producer;
                    if (interfaceC2355971H4e != null) {
                        interfaceC2355971H4e.request(j);
                    }
                    for (PublishProducer<T> publishProducer3 : publishProducerArr) {
                        C2355771H3k.LJI(publishProducer3, j);
                    }
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // X.InterfaceC2355561H2p
    public void onError(Throwable th) {
        this.error = th;
        this.done = true;
        drain();
    }

    public void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
        this.producer = interfaceC2355971H4e;
        interfaceC2355971H4e.request(this.prefetch);
    }

    @Override // X.InterfaceC2355561H2p
    public void onNext(T t2) {
        if (!this.queue.offer(t2)) {
            unsubscribe();
            this.error = new MissingBackpressureException("Queue full?!");
            this.done = true;
        }
        drain();
    }

    public boolean add(PublishProducer<T> publishProducer) {
        PublishProducer<T>[] publishProducerArr = this.subscribers;
        PublishProducer<?>[] publishProducerArr2 = TERMINATED;
        if (publishProducerArr == publishProducerArr2) {
            return false;
        }
        synchronized (this) {
            PublishProducer<T>[] publishProducerArr3 = this.subscribers;
            if (publishProducerArr3 == publishProducerArr2) {
                return false;
            }
            int length = publishProducerArr3.length;
            PublishProducer<T>[] publishProducerArr4 = new PublishProducer[length + 1];
            System.arraycopy(publishProducerArr3, 0, publishProducerArr4, 0, length);
            publishProducerArr4[length] = publishProducer;
            this.subscribers = publishProducerArr4;
            return true;
        }
    }

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public void call(Subscriber<? super T> subscriber) {
        PublishProducer<T> publishProducer = new PublishProducer<>(subscriber, this);
        subscriber.add(publishProducer);
        subscriber.setProducer(publishProducer);
        if (add(publishProducer)) {
            if (publishProducer.isUnsubscribed()) {
                remove(publishProducer);
                return;
            } else {
                drain();
                return;
            }
        }
        Throwable th = this.error;
        if (th != null) {
            subscriber.onError(th);
        } else {
            subscriber.onCompleted();
        }
    }

    public void remove(PublishProducer<T> publishProducer) {
        PublishProducer<?>[] publishProducerArr;
        PublishProducer<T>[] publishProducerArr2;
        PublishProducer<T>[] publishProducerArr3 = this.subscribers;
        PublishProducer<?>[] publishProducerArr4 = TERMINATED;
        if (publishProducerArr3 != publishProducerArr4 && publishProducerArr3 != (publishProducerArr = EMPTY)) {
            synchronized (this) {
                PublishProducer<T>[] publishProducerArr5 = this.subscribers;
                if (publishProducerArr5 != publishProducerArr4 && publishProducerArr5 != publishProducerArr) {
                    int length = publishProducerArr5.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        if (publishProducerArr5[i] != publishProducer) {
                            i++;
                        } else if (i >= 0) {
                            if (length != 1) {
                                publishProducerArr2 = new PublishProducer[length - 1];
                                System.arraycopy(publishProducerArr5, 0, publishProducerArr2, 0, i);
                                System.arraycopy(publishProducerArr5, i + 1, publishProducerArr2, i, (length - i) - 1);
                            } else {
                                publishProducerArr2 = (PublishProducer<T>[]) EMPTY;
                            }
                            this.subscribers = publishProducerArr2;
                            return;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnSubscribePublishMulticast(int i, boolean z) {
        if (i > 0) {
            this.prefetch = i;
            this.delayError = z;
            if (C2357711HAw.LIZIZ()) {
                this.queue = new C1HB3(i);
            } else {
                this.queue = new C1634330sWS(i);
            }
            this.subscribers = (PublishProducer<T>[]) EMPTY;
            this.parent = new Subscriber<T>(this) { // from class: X.1H7e
                public final OnSubscribePublishMulticast<T> a;

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onCompleted() {
                    this.a.onCompleted();
                }

                {
                    this.a = this;
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onError(Throwable th) {
                    this.a.onError(th);
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onNext(T t2) {
                    this.a.onNext(t2);
                }

                @Override // rx.Subscriber
                public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
                    this.a.setProducer(interfaceC2355971H4e);
                }
            };
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prefetch > 0 required but it was ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public boolean checkTerminated(boolean z, boolean z2) {
        int i = 0;
        if (z) {
            if (this.delayError) {
                if (z2) {
                    PublishProducer<T>[] publishProducerArrTerminate = terminate();
                    Throwable th = this.error;
                    if (th != null) {
                        int length = publishProducerArrTerminate.length;
                        while (i < length) {
                            publishProducerArrTerminate[i].actual.onError(th);
                            i++;
                        }
                    } else {
                        int length2 = publishProducerArrTerminate.length;
                        while (i < length2) {
                            publishProducerArrTerminate[i].actual.onCompleted();
                            i++;
                        }
                    }
                    return true;
                }
            } else {
                Throwable th2 = this.error;
                if (th2 != null) {
                    this.queue.clear();
                    PublishProducer<T>[] publishProducerArrTerminate2 = terminate();
                    int length3 = publishProducerArrTerminate2.length;
                    while (i < length3) {
                        publishProducerArrTerminate2[i].actual.onError(th2);
                        i++;
                    }
                    return true;
                }
                if (z2) {
                    PublishProducer<T>[] publishProducerArrTerminate3 = terminate();
                    int length4 = publishProducerArrTerminate3.length;
                    while (i < length4) {
                        publishProducerArrTerminate3[i].actual.onCompleted();
                        i++;
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
