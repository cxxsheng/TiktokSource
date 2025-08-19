package rx.internal.operators;

import X.C1H4I;
import X.C1H7D;
import X.C1H8H;
import X.C1H8M;
import X.C1H9X;
import X.C2357171H8u;
import X.InterfaceC2355971H4e;
import X.InterfaceC2356081H4p;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import rx.Observable;
import rx.Subscriber;

/* loaded from: classes48.dex */
public final class OperatorPublish<T> extends C1H7D<T> {
    public final Observable<? extends T> a;
    public final AtomicReference<C1H8H<T>> b;

    public static final class InnerProducer<T> extends AtomicLong implements InterfaceC2355971H4e, InterfaceC2356081H4p {
        public static final long serialVersionUID = -4453897557930727610L;
        public final Subscriber<? super T> child;
        public final C1H8H<T> parent;

        @Override // X.InterfaceC2356081H4p
        public boolean isUnsubscribed() {
            if (get() == Long.MIN_VALUE) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        
            if (r2 < 0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
        
            if (r4 == 1) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
        
            r5 = new rx.internal.operators.OperatorPublish.InnerProducer[r4 - 1];
            java.lang.System.arraycopy(r6, 0, r5, 0, r2);
            java.lang.System.arraycopy(r6, r2 + 1, r5, r2, (r4 - r2) - 1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
        
            r1 = r7.d;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
        
            if (r1.compareAndSet(r6, r5) != false) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
        
            if (r1.get() == r6) goto L35;
         */
        @Override // X.InterfaceC2356081H4p
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void unsubscribe() {
            /*
                r8 = this;
                long r1 = r8.get()
                r3 = -9223372036854775808
                int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r0 == 0) goto L5b
                long r1 = r8.getAndSet(r3)
                int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r0 == 0) goto L5b
                X.1H8H<T> r7 = r8.parent
            L14:
                java.util.concurrent.atomic.AtomicReference<rx.internal.operators.OperatorPublish$InnerProducer[]> r0 = r7.d
                java.lang.Object r6 = r0.get()
                rx.internal.operators.OperatorPublish$InnerProducer[] r6 = (rx.internal.operators.OperatorPublish.InnerProducer[]) r6
                rx.internal.operators.OperatorPublish$InnerProducer[] r5 = X.C1H8H.h
                if (r6 == r5) goto L56
                rx.internal.operators.OperatorPublish$InnerProducer[] r0 = X.C1H8H.i
                if (r6 == r0) goto L56
                int r4 = r6.length
                r3 = 0
                r2 = 0
            L27:
                if (r2 >= r4) goto L56
                r0 = r6[r2]
                boolean r0 = r0.equals(r8)
                if (r0 == 0) goto L53
                if (r2 < 0) goto L56
                r1 = 1
                if (r4 == r1) goto L44
                int r0 = r4 + (-1)
                rx.internal.operators.OperatorPublish$InnerProducer[] r5 = new rx.internal.operators.OperatorPublish.InnerProducer[r0]
                java.lang.System.arraycopy(r6, r3, r5, r3, r2)
                int r0 = r2 + 1
                int r4 = r4 - r2
                int r4 = r4 - r1
                java.lang.System.arraycopy(r6, r0, r5, r2, r4)
            L44:
                java.util.concurrent.atomic.AtomicReference<rx.internal.operators.OperatorPublish$InnerProducer[]> r1 = r7.d
            L46:
                boolean r0 = r1.compareAndSet(r6, r5)
                if (r0 != 0) goto L56
                java.lang.Object r0 = r1.get()
                if (r0 == r6) goto L46
                goto L14
            L53:
                int r2 = r2 + 1
                goto L27
            L56:
                X.1H8H<T> r0 = r8.parent
                r0.LIZIZ()
            L5b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: rx.internal.operators.OperatorPublish.InnerProducer.unsubscribe():void");
        }

        @Override // X.InterfaceC2355971H4e
        public void request(long j) {
            long j2;
            long j3;
            if (j < 0) {
                return;
            }
            do {
                j2 = get();
                if (j2 == Long.MIN_VALUE) {
                    return;
                }
                if (j2 >= 0 && j == 0) {
                    return;
                }
                if (j2 == -4611686018427387904L) {
                    j3 = j;
                } else {
                    j3 = j2 + j;
                    if (j3 < 0) {
                        j3 = Long.MAX_VALUE;
                    }
                }
            } while (!compareAndSet(j2, j3));
            this.parent.LIZIZ();
        }

        public long produced(long j) {
            long j2;
            long j3;
            if (j <= 0) {
                throw new IllegalArgumentException("Cant produce zero or less");
            }
            do {
                j2 = get();
                if (j2 != -4611686018427387904L) {
                    if (j2 == Long.MIN_VALUE) {
                        return Long.MIN_VALUE;
                    }
                    j3 = j2 - j;
                    if (j3 < 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("More produced (");
                        sb.append(j);
                        sb.append(") than requested (");
                        sb.append(j2);
                        sb.append(")");
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                } else {
                    throw new IllegalStateException("Produced without request");
                }
            } while (!compareAndSet(j2, j3));
            return j3;
        }

        public InnerProducer(C1H8H<T> c1h8h, Subscriber<? super T> subscriber) {
            this.parent = c1h8h;
            this.child = subscriber;
            lazySet(-4611686018427387904L);
        }
    }

    @Override // X.C1H7D
    public final void LIZ(C1H4I<? super InterfaceC2356081H4p> c1h4i) {
        C1H8H<T> c1h8h;
        boolean z;
        loop0: while (true) {
            c1h8h = this.b.get();
            z = false;
            if (c1h8h != null && !c1h8h.isUnsubscribed()) {
                break;
            }
            C1H8H<T> c1h8h2 = new C1H8H<>(this.b);
            c1h8h2.add(new C1H9X(new C2357171H8u(c1h8h2)));
            AtomicReference<C1H8H<T>> atomicReference = this.b;
            while (!atomicReference.compareAndSet(c1h8h, c1h8h2)) {
                if (atomicReference.get() != c1h8h) {
                    break;
                }
            }
            c1h8h = c1h8h2;
            break loop0;
        }
        if (!c1h8h.e.get() && c1h8h.e.compareAndSet(false, true)) {
            z = true;
        }
        c1h4i.call(c1h8h);
        if (z) {
            this.a.unsafeSubscribe(c1h8h);
        }
    }

    public OperatorPublish(C1H8M c1h8m, Observable observable, AtomicReference atomicReference) {
        super(c1h8m);
        this.a = observable;
        this.b = atomicReference;
    }
}
