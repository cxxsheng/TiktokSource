package rx.internal.operators;

import X.C2355771H3k;
import X.InterfaceC2355971H4e;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;

/* loaded from: classes48.dex */
public final class OnSubscribeFromIterable<T> implements Observable.OnSubscribe<T> {
    public final Iterable<? extends T> a;

    public static final class IterableProducer<T> extends AtomicLong implements InterfaceC2355971H4e {
        public static final long serialVersionUID = -8730475647105475802L;
        public final Iterator<? extends T> it;
        public final Subscriber<? super T> o;

        public void fastPath() {
            Subscriber<? super T> subscriber = this.o;
            Iterator<? extends T> it = this.it;
            while (!subscriber.isUnsubscribed()) {
                try {
                    subscriber.onNext(it.next());
                    if (subscriber.isUnsubscribed()) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (!subscriber.isUnsubscribed()) {
                                subscriber.onCompleted();
                                return;
                            }
                            return;
                        }
                    } catch (Throwable th) {
                        Exceptions.throwOrReport(th, subscriber);
                        return;
                    }
                } catch (Throwable th2) {
                    Exceptions.throwOrReport(th2, subscriber);
                    return;
                }
            }
        }

        @Override // X.InterfaceC2355971H4e
        public void request(long j) {
            if (get() == Long.MAX_VALUE) {
                return;
            }
            if (j == Long.MAX_VALUE && compareAndSet(0L, Long.MAX_VALUE)) {
                fastPath();
            } else {
                if (j <= 0 || C2355771H3k.LIZIZ(this, j) != 0) {
                    return;
                }
                slowPath(j);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
        
            r9 = X.C2355771H3k.LJI(r8, r2);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void slowPath(long r9) {
            /*
                r8 = this;
                rx.Subscriber<? super T> r4 = r8.o
                java.util.Iterator<? extends T> r5 = r8.it
                r6 = 0
            L6:
                r2 = 0
            L8:
                int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
                if (r0 == 0) goto L2c
                boolean r0 = r4.isUnsubscribed()
                if (r0 == 0) goto L13
                return
            L13:
                java.lang.Object r0 = r5.next()     // Catch: java.lang.Throwable -> L4c
                r4.onNext(r0)
                boolean r0 = r4.isUnsubscribed()
                if (r0 == 0) goto L21
                return
            L21:
                boolean r0 = r5.hasNext()     // Catch: java.lang.Throwable -> L47
                if (r0 != 0) goto L28
                goto L3d
            L28:
                r0 = 1
                long r2 = r2 + r0
                goto L8
            L2c:
                long r9 = r8.get()
                int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
                if (r0 != 0) goto L8
                long r9 = X.C2355771H3k.LJI(r8, r2)
                int r0 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
                if (r0 != 0) goto L6
                return
            L3d:
                boolean r0 = r4.isUnsubscribed()
                if (r0 != 0) goto L46
                r4.onCompleted()
            L46:
                return
            L47:
                r0 = move-exception
                rx.exceptions.Exceptions.throwOrReport(r0, r4)
                return
            L4c:
                r0 = move-exception
                rx.exceptions.Exceptions.throwOrReport(r0, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: rx.internal.operators.OnSubscribeFromIterable.IterableProducer.slowPath(long):void");
        }

        public IterableProducer(Subscriber<? super T> subscriber, Iterator<? extends T> it) {
            this.o = subscriber;
            this.it = it;
        }
    }

    public OnSubscribeFromIterable(Iterable<? extends T> iterable) {
        if (iterable != null) {
            this.a = iterable;
            return;
        }
        throw new NullPointerException("iterable must not be null");
    }

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        try {
            Iterator<? extends T> it = this.a.iterator();
            boolean zHasNext = it.hasNext();
            if (!subscriber.isUnsubscribed()) {
                if (!zHasNext) {
                    subscriber.onCompleted();
                } else {
                    subscriber.setProducer(new IterableProducer(subscriber, it));
                }
            }
        } catch (Throwable th) {
            Exceptions.throwOrReport(th, subscriber);
        }
    }
}
