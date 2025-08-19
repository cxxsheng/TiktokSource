package rx.internal.operators;

import X.C2355771H3k;
import X.InterfaceC2355971H4e;
import java.util.concurrent.atomic.AtomicLong;
import rx.Observable;
import rx.Subscriber;

/* loaded from: classes48.dex */
public final class OnSubscribeRange implements Observable.OnSubscribe<Integer> {
    public final int a;
    public final int b;

    public static final class RangeProducer extends AtomicLong implements InterfaceC2355971H4e {
        public static final long serialVersionUID = 4114392207069098388L;
        public final Subscriber<? super Integer> childSubscriber;
        public long currentIndex;
        public final int endOfRange;

        public void fastPath() {
            long j = this.endOfRange + 1;
            Subscriber<? super Integer> subscriber = this.childSubscriber;
            for (long j2 = this.currentIndex; j2 != j; j2++) {
                if (subscriber.isUnsubscribed()) {
                    return;
                }
                subscriber.onNext(Integer.valueOf((int) j2));
            }
            if (!subscriber.isUnsubscribed()) {
                subscriber.onCompleted();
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

        /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
        
            r13.currentIndex = r2;
            r14 = addAndGet(-r6);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void slowPath(long r14) {
            /*
                r13 = this;
                int r0 = r13.endOfRange
                long r4 = (long) r0
                r11 = 1
                long r4 = r4 + r11
                long r2 = r13.currentIndex
                rx.Subscriber<? super java.lang.Integer> r8 = r13.childSubscriber
                r9 = 0
            Lc:
                r6 = 0
            Le:
                int r0 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
                if (r0 == 0) goto L28
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 == 0) goto L28
                boolean r0 = r8.isUnsubscribed()
                if (r0 == 0) goto L1d
                return
            L1d:
                int r0 = (int) r2
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                r8.onNext(r0)
                long r2 = r2 + r11
                long r6 = r6 + r11
                goto Le
            L28:
                boolean r0 = r8.isUnsubscribed()
                if (r0 == 0) goto L2f
                return
            L2f:
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 != 0) goto L37
                r8.onCompleted()
                return
            L37:
                long r14 = r13.get()
                int r0 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
                if (r0 != 0) goto Le
                r13.currentIndex = r2
                long r0 = -r6
                long r14 = r13.addAndGet(r0)
                int r0 = (r14 > r9 ? 1 : (r14 == r9 ? 0 : -1))
                if (r0 != 0) goto Lc
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: rx.internal.operators.OnSubscribeRange.RangeProducer.slowPath(long):void");
        }

        public RangeProducer(Subscriber<? super Integer> subscriber, int i, int i2) {
            this.childSubscriber = subscriber;
            this.currentIndex = i;
            this.endOfRange = i2;
        }
    }

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        subscriber.setProducer(new RangeProducer(subscriber, this.a, this.b));
    }

    public OnSubscribeRange(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
