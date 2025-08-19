package rx.internal.util;

import X.C1H48;
import X.C2356151H4w;
import X.C2356161H4x;
import X.C2357551HAg;
import X.InterfaceC2214731BfQ;
import X.InterfaceC2355971H4e;
import X.InterfaceC2356081H4p;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import rx.Observable;
import rx.Scheduler;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.internal.producers.SingleProducer;
import rx.internal.util.ScalarSynchronousObservable;

/* loaded from: classes48.dex */
public final class ScalarSynchronousObservable<T> extends Observable<T> {
    public static final boolean b = Boolean.valueOf(System.getProperty("rx.just.strong-mode", "false")).booleanValue();
    public final T a;

    public static final class ScalarAsyncProducer<T> extends AtomicBoolean implements InterfaceC2355971H4e, C1H48 {
        public static final long serialVersionUID = -2466317989629281651L;
        public final Subscriber<? super T> actual;
        public final InterfaceC2214731BfQ<C1H48, InterfaceC2356081H4p> onSchedule;
        public final T value;

        @Override // X.C1H48
        public void call() throws Throwable {
            Subscriber<? super T> subscriber = this.actual;
            if (subscriber.isUnsubscribed()) {
                return;
            }
            T t2 = this.value;
            try {
                subscriber.onNext(t2);
                if (subscriber.isUnsubscribed()) {
                    return;
                }
                subscriber.onCompleted();
            } catch (Throwable th) {
                Exceptions.throwOrReport(th, subscriber, t2);
            }
        }

        @Override // java.util.concurrent.atomic.AtomicBoolean
        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ScalarAsyncProducer[");
            sb.append(this.value);
            sb.append(", ");
            sb.append(get());
            sb.append("]");
            return StringBuilderCache.release(sb);
        }

        @Override // X.InterfaceC2355971H4e
        public void request(long j) {
            if (j >= 0) {
                if (j != 0 && compareAndSet(false, true)) {
                    this.actual.add(this.onSchedule.call(this));
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("n >= 0 required but it was ");
            sb.append(j);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }

        public ScalarAsyncProducer(Subscriber<? super T> subscriber, T t2, InterfaceC2214731BfQ<C1H48, InterfaceC2356081H4p> interfaceC2214731BfQ) {
            this.actual = subscriber;
            this.value = t2;
            this.onSchedule = interfaceC2214731BfQ;
        }
    }

    public final <R> Observable<R> LIZ(final InterfaceC2214731BfQ<? super T, ? extends Observable<? extends R>> interfaceC2214731BfQ) {
        return Observable.unsafeCreate(new Observable.OnSubscribe<R>() { // from class: X.1H3v
            @Override // rx.Observable.OnSubscribe, X.C1H4I
            public final void call(Object obj) {
                InterfaceC2355971H4e c2355851H3s;
                Subscriber subscriber = (Subscriber) obj;
                Observable observable = (Observable) interfaceC2214731BfQ.call(this.b.a);
                if (observable instanceof ScalarSynchronousObservable) {
                    T t2 = ((ScalarSynchronousObservable) observable).a;
                    if (ScalarSynchronousObservable.b) {
                        c2355851H3s = new SingleProducer(subscriber, t2);
                    } else {
                        c2355851H3s = new C2355851H3s(subscriber, t2);
                    }
                    subscriber.setProducer(c2355851H3s);
                    return;
                }
                observable.unsafeSubscribe(new C2355891H3w(subscriber, subscriber));
            }
        });
    }

    public ScalarSynchronousObservable(final T t2) {
        Observable.OnSubscribe<T> onSubscribe = new Observable.OnSubscribe<T>(t2) { // from class: X.1H3t
            public final T a;

            {
                this.a = t2;
            }

            @Override // rx.Observable.OnSubscribe, X.C1H4I
            public final void call(Object obj) {
                InterfaceC2355971H4e c2355851H3s;
                Subscriber subscriber = (Subscriber) obj;
                T t3 = this.a;
                if (ScalarSynchronousObservable.b) {
                    c2355851H3s = new SingleProducer(subscriber, t3);
                } else {
                    c2355851H3s = new C2355851H3s(subscriber, t3);
                }
                subscriber.setProducer(c2355851H3s);
            }
        };
        C2356151H4w c2356151H4w = C2356161H4x.LIZIZ;
        if (c2356151H4w != null) {
            c2356151H4w.call(onSubscribe);
            onSubscribe = onSubscribe;
        }
        super(onSubscribe);
        this.a = t2;
    }

    public final Observable<T> LIZIZ(final Scheduler scheduler) {
        final InterfaceC2214731BfQ<C1H48, InterfaceC2356081H4p> interfaceC2214731BfQ;
        if (scheduler instanceof C2357551HAg) {
            final C2357551HAg c2357551HAg = (C2357551HAg) scheduler;
            interfaceC2214731BfQ = new InterfaceC2214731BfQ<C1H48, InterfaceC2356081H4p>() { // from class: X.1HAh
                @Override // X.InterfaceC2214731BfQ
                public final InterfaceC2356081H4p call(C1H48 c1h48) {
                    C2357661HAr c2357661HAr;
                    C1H48 c1h482 = c1h48;
                    C2357591HAk c2357591HAk = c2357551HAg.b.get();
                    int i = c2357591HAk.LIZ;
                    if (i == 0) {
                        c2357661HAr = C2357551HAg.d;
                    } else {
                        C2357661HAr[] c2357661HArArr = c2357591HAk.LIZIZ;
                        long j = c2357591HAk.LIZJ;
                        c2357591HAk.LIZJ = 1 + j;
                        c2357661HAr = c2357661HArArr[(int) (j % i)];
                    }
                    return c2357661HAr.LJI(c1h482, -1L, TimeUnit.NANOSECONDS);
                }
            };
        } else {
            interfaceC2214731BfQ = new InterfaceC2214731BfQ<C1H48, InterfaceC2356081H4p>() { // from class: X.1H46
                @Override // X.InterfaceC2214731BfQ
                public final InterfaceC2356081H4p call(C1H48 c1h48) {
                    final C1H48 c1h482 = c1h48;
                    final C1HAL c1halCreateWorker = scheduler.createWorker();
                    c1halCreateWorker.LIZIZ(new C1H48() { // from class: X.1H47
                        @Override // X.C1H48
                        public final void call() {
                            try {
                                c1h482.call();
                            } finally {
                                c1halCreateWorker.unsubscribe();
                            }
                        }
                    });
                    return c1halCreateWorker;
                }
            };
        }
        final T t2 = this.a;
        return Observable.unsafeCreate(new Observable.OnSubscribe<T>(t2, interfaceC2214731BfQ) { // from class: X.1H3x
            public final T a;
            public final InterfaceC2214731BfQ<C1H48, InterfaceC2356081H4p> b;

            @Override // rx.Observable.OnSubscribe, X.C1H4I
            public final void call(Object obj) {
                Subscriber subscriber = (Subscriber) obj;
                subscriber.setProducer(new ScalarSynchronousObservable.ScalarAsyncProducer(subscriber, this.a, this.b));
            }

            {
                this.a = t2;
                this.b = interfaceC2214731BfQ;
            }
        });
    }
}
