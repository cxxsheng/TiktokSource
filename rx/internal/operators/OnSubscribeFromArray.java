package rx.internal.operators;

import X.C2355771H3k;
import X.InterfaceC2355971H4e;
import com.bytedance.memoryx.StringBuilderCache;
import defpackage.ECShopBackgroundModuleV2;
import java.util.concurrent.atomic.AtomicLong;
import rx.Observable;
import rx.Subscriber;

/* loaded from: classes48.dex */
public final class OnSubscribeFromArray<T> implements Observable.OnSubscribe<T> {
    public final T[] a;

    public static final class FromArrayProducer<T> extends AtomicLong implements InterfaceC2355971H4e {
        public static final long serialVersionUID = 3534218984725836979L;
        public final T[] array;
        public final Subscriber<? super T> child;
        public int index;

        public void fastPath() {
            Subscriber<? super T> subscriber = this.child;
            for (ECShopBackgroundModuleV2 eCShopBackgroundModuleV2 : this.array) {
                if (subscriber.isUnsubscribed()) {
                    return;
                }
                subscriber.onNext(eCShopBackgroundModuleV2);
            }
            if (subscriber.isUnsubscribed()) {
                return;
            }
            subscriber.onCompleted();
        }

        @Override // X.InterfaceC2355971H4e
        public void request(long j) {
            if (j >= 0) {
                if (j == Long.MAX_VALUE) {
                    if (C2355771H3k.LIZIZ(this, j) == 0) {
                        fastPath();
                        return;
                    }
                    return;
                } else {
                    if (j == 0 || C2355771H3k.LIZIZ(this, j) != 0) {
                        return;
                    }
                    slowPath(j);
                    return;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("n >= 0 required but it was ");
            sb.append(j);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
        
            r10.index = r4;
            r11 = addAndGet(r2);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void slowPath(long r11) {
            /*
                r10 = this;
                rx.Subscriber<? super T> r6 = r10.child
                T[] r7 = r10.array
                int r5 = r7.length
                int r4 = r10.index
                r8 = 0
            L9:
                r2 = 0
            Lb:
                int r0 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
                if (r0 == 0) goto L30
                if (r4 == r5) goto L30
                boolean r0 = r6.isUnsubscribed()
                if (r0 == 0) goto L18
                return
            L18:
                r0 = r7[r4]
                r6.onNext(r0)
                int r4 = r4 + 1
                if (r4 != r5) goto L2b
                boolean r0 = r6.isUnsubscribed()
                if (r0 != 0) goto L2a
                r6.onCompleted()
            L2a:
                return
            L2b:
                r0 = 1
                long r11 = r11 - r0
                long r2 = r2 - r0
                goto Lb
            L30:
                long r11 = r10.get()
                long r11 = r11 + r2
                int r0 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
                if (r0 != 0) goto Lb
                r10.index = r4
                long r11 = r10.addAndGet(r2)
                int r0 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
                if (r0 != 0) goto L9
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: rx.internal.operators.OnSubscribeFromArray.FromArrayProducer.slowPath(long):void");
        }

        public FromArrayProducer(Subscriber<? super T> subscriber, T[] tArr) {
            this.child = subscriber;
            this.array = tArr;
        }
    }

    public OnSubscribeFromArray(T[] tArr) {
        this.a = tArr;
    }

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        subscriber.setProducer(new FromArrayProducer(subscriber, this.a));
    }
}
