package rx.internal.operators;

import X.C1H53;
import X.C2356161H4x;
import X.C2356191H5a;
import X.InterfaceC2214731BfQ;
import X.InterfaceC2356081H4p;
import X.InterfaceC2356841H7n;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.internal.util.ExceptionsUtils;

/* loaded from: classes48.dex */
public final class OnSubscribeFlatMapCompletable<T> implements Observable.OnSubscribe<T> {
    public final Observable<T> a;
    public final InterfaceC2214731BfQ<? super T, ? extends C1H53> b;
    public final boolean c;
    public final int d;

    public static final class FlatMapCompletableSubscriber<T> extends Subscriber<T> {
        public final Subscriber<? super T> a;
        public final InterfaceC2214731BfQ<? super T, ? extends C1H53> b;
        public final boolean c;
        public final int d;
        public final AtomicInteger e = new AtomicInteger(1);
        public final AtomicReference<Throwable> g = new AtomicReference<>();
        public final C2356191H5a f = new C2356191H5a();

        @Override // rx.Subscriber, X.InterfaceC2355561H2p
        public final void onCompleted() {
            LIZ();
        }

        public final class InnerSubscriber extends AtomicReference<InterfaceC2356081H4p> implements InterfaceC2356841H7n, InterfaceC2356081H4p {
            public static final long serialVersionUID = -8588259593722659900L;

            @Override // X.InterfaceC2356081H4p
            public boolean isUnsubscribed() {
                if (get() == this) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC2356081H4p
            public void unsubscribe() {
                InterfaceC2356081H4p andSet = getAndSet(this);
                if (andSet != null && andSet != this) {
                    andSet.unsubscribe();
                }
            }

            @Override // X.InterfaceC2356841H7n
            public void onCompleted() {
                FlatMapCompletableSubscriber flatMapCompletableSubscriber = FlatMapCompletableSubscriber.this;
                flatMapCompletableSubscriber.f.LIZIZ(this);
                if (!flatMapCompletableSubscriber.LIZ() && flatMapCompletableSubscriber.d != Integer.MAX_VALUE) {
                    flatMapCompletableSubscriber.request(1L);
                }
            }

            public InnerSubscriber() {
            }

            @Override // X.InterfaceC2356841H7n
            public void onSubscribe(InterfaceC2356081H4p interfaceC2356081H4p) {
                if (!compareAndSet(null, interfaceC2356081H4p)) {
                    interfaceC2356081H4p.unsubscribe();
                    if (get() != this) {
                        C2356161H4x.LIZ(new IllegalStateException("Subscription already set!"));
                    }
                }
            }

            @Override // X.InterfaceC2356841H7n
            public void onError(Throwable th) throws Throwable {
                FlatMapCompletableSubscriber flatMapCompletableSubscriber = FlatMapCompletableSubscriber.this;
                flatMapCompletableSubscriber.f.LIZIZ(this);
                if (flatMapCompletableSubscriber.c) {
                    ExceptionsUtils.addThrowable(flatMapCompletableSubscriber.g, th);
                    if (!flatMapCompletableSubscriber.LIZ() && flatMapCompletableSubscriber.d != Integer.MAX_VALUE) {
                        flatMapCompletableSubscriber.request(1L);
                        return;
                    }
                    return;
                }
                flatMapCompletableSubscriber.f.unsubscribe();
                flatMapCompletableSubscriber.unsubscribe();
                AtomicReference<Throwable> atomicReference = flatMapCompletableSubscriber.g;
                while (!atomicReference.compareAndSet(null, th)) {
                    if (atomicReference.get() != null) {
                        C2356161H4x.LIZ(th);
                        return;
                    }
                }
                flatMapCompletableSubscriber.a.onError(ExceptionsUtils.terminate(flatMapCompletableSubscriber.g));
            }
        }

        public final boolean LIZ() {
            if (this.e.decrementAndGet() == 0) {
                Throwable thTerminate = ExceptionsUtils.terminate(this.g);
                if (thTerminate != null) {
                    this.a.onError(thTerminate);
                    return true;
                }
                this.a.onCompleted();
                return true;
            }
            return false;
        }

        @Override // rx.Subscriber, X.InterfaceC2355561H2p
        public final void onError(Throwable th) throws Throwable {
            if (this.c) {
                ExceptionsUtils.addThrowable(this.g, th);
                LIZ();
                return;
            }
            this.f.unsubscribe();
            AtomicReference<Throwable> atomicReference = this.g;
            while (!atomicReference.compareAndSet(null, th)) {
                if (atomicReference.get() != null) {
                    C2356161H4x.LIZ(th);
                    return;
                }
            }
            this.a.onError(ExceptionsUtils.terminate(this.g));
        }

        @Override // rx.Subscriber, X.InterfaceC2355561H2p
        public final void onNext(T t2) throws Throwable {
            try {
                C1H53 c1h53Call = this.b.call(t2);
                if (c1h53Call != null) {
                    InnerSubscriber innerSubscriber = new InnerSubscriber();
                    this.f.LIZ(innerSubscriber);
                    this.e.getAndIncrement();
                    c1h53Call.LIZ(innerSubscriber);
                    return;
                }
                throw new NullPointerException("The mapper returned a null Completable");
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                unsubscribe();
                onError(th);
            }
        }

        public FlatMapCompletableSubscriber(Subscriber<? super T> subscriber, InterfaceC2214731BfQ<? super T, ? extends C1H53> interfaceC2214731BfQ, boolean z, int i) {
            long j;
            this.a = subscriber;
            this.b = interfaceC2214731BfQ;
            this.c = z;
            this.d = i;
            if (i != Integer.MAX_VALUE) {
                j = i;
            } else {
                j = Long.MAX_VALUE;
            }
            request(j);
        }
    }

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        FlatMapCompletableSubscriber flatMapCompletableSubscriber = new FlatMapCompletableSubscriber(subscriber, this.b, this.c, this.d);
        subscriber.add(flatMapCompletableSubscriber);
        subscriber.add(flatMapCompletableSubscriber.f);
        this.a.unsafeSubscribe(flatMapCompletableSubscriber);
    }

    public OnSubscribeFlatMapCompletable(Observable<T> observable, InterfaceC2214731BfQ<? super T, ? extends C1H53> interfaceC2214731BfQ, boolean z, int i) {
        if (interfaceC2214731BfQ != null) {
            if (i > 0) {
                this.a = observable;
                this.b = interfaceC2214731BfQ;
                this.c = z;
                this.d = i;
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("maxConcurrency > 0 required but it was ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        throw new NullPointerException("mapper is null");
    }
}
