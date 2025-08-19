package rx.internal.operators;

import X.C1H33;
import X.C1H48;
import X.C1H4I;
import X.C1H6Z;
import X.C1H9X;
import X.C2355671H3a;
import X.C2355771H3k;
import X.C2356111H4s;
import X.InterfaceC2214731BfQ;
import X.InterfaceC2355971H4e;
import X.InterfaceC2356021H4j;
import X.InterfaceC2356081H4p;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;

/* loaded from: classes48.dex */
public final class OperatorGroupBy<T, K, V> implements InterfaceC2356021H4j<C2356111H4s<K, V>, T> {
    public final InterfaceC2214731BfQ<? super T, ? extends K> a;
    public final InterfaceC2214731BfQ<? super T, ? extends V> b;
    public final int c;
    public final InterfaceC2214731BfQ<C1H4I<K>, Map<K, Object>> d;

    public static final class State<T, K> extends AtomicInteger implements InterfaceC2355971H4e, InterfaceC2356081H4p, Observable.OnSubscribe<T> {
        public static final long serialVersionUID = -3852313036005250360L;
        public final boolean delayError;
        public volatile boolean done;
        public Throwable error;
        public final K key;
        public final C1H6Z<?, K, T> parent;
        public final Queue<Object> queue = new ConcurrentLinkedQueue();
        public final AtomicBoolean cancelled = new AtomicBoolean();
        public final AtomicReference<Subscriber<? super T>> actual = new AtomicReference<>();
        public final AtomicBoolean once = new AtomicBoolean();
        public final AtomicLong requested = new AtomicLong();

        @Override // X.InterfaceC2356081H4p
        public boolean isUnsubscribed() {
            return this.cancelled.get();
        }

        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // X.InterfaceC2356081H4p
        public void unsubscribe() {
            if (this.cancelled.compareAndSet(false, true) && getAndIncrement() == 0) {
                C1H6Z<?, K, T> c1h6z = this.parent;
                Object obj = this.key;
                c1h6z.getClass();
                if (obj == null) {
                    obj = C1H6Z.q;
                }
                if (c1h6z.f.remove(obj) != null && c1h6z.f4962m.decrementAndGet() == 0) {
                    c1h6z.unsubscribe();
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
        
            r11 = r13.requested.get();
            r2 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x002f, code lost:
        
            if (r2 == r11) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
        
            r0 = r13.done;
            r4 = r7.poll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
        
            if (r4 != null) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
        
            r1 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003e, code lost:
        
            if (checkTerminated(r0, r1, r8, r6) == false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
        
            if (r1 != false) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0045, code lost:
        
            if (r4 != rx.internal.operators.NotificationLite.LIZIZ) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
        
            r4 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
        
            r8.onNext(r4);
            r2 = r2 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x004f, code lost:
        
            r1 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0053, code lost:
        
            if (r2 == 0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x005c, code lost:
        
            if (r11 == Long.MAX_VALUE) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005e, code lost:
        
            X.C2355771H3k.LJI(r13.requested, r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0063, code lost:
        
            r13.parent.j.request(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
        
            r5 = addAndGet(-r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x006f, code lost:
        
            if (r5 != 0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0071, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0072, code lost:
        
            if (r8 != null) goto L7;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
        
            if (r8 != null) goto L7;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
        
            if (checkTerminated(r13.done, r7.isEmpty(), r8, r6) == false) goto L10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
        
            return;
         */
        /* JADX WARN: Path cross not found for [B:7:0x0016, B:31:0x006a], limit reached: 43 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0072 -> B:7:0x0016). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void drain() {
            /*
                r13 = this;
                int r0 = r13.getAndIncrement()
                if (r0 == 0) goto L7
                return
            L7:
                java.util.Queue<java.lang.Object> r7 = r13.queue
                boolean r6 = r13.delayError
                java.util.concurrent.atomic.AtomicReference<rx.Subscriber<? super T>> r0 = r13.actual
                java.lang.Object r8 = r0.get()
                rx.Subscriber r8 = (rx.Subscriber) r8
                r5 = 1
            L14:
                if (r8 == 0) goto L6a
            L16:
                boolean r1 = r13.done
                boolean r0 = r7.isEmpty()
                boolean r0 = r13.checkTerminated(r1, r0, r8, r6)
                if (r0 == 0) goto L23
                return
            L23:
                java.util.concurrent.atomic.AtomicLong r0 = r13.requested
                long r11 = r0.get()
                r9 = 0
                r2 = 0
            L2d:
                int r0 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
                if (r0 == 0) goto L51
                boolean r0 = r13.done
                java.lang.Object r4 = r7.poll()
                if (r4 != 0) goto L4f
                r1 = 1
            L3a:
                boolean r0 = r13.checkTerminated(r0, r1, r8, r6)
                if (r0 == 0) goto L41
                return
            L41:
                if (r1 != 0) goto L51
                java.lang.Object r0 = rx.internal.operators.NotificationLite.LIZIZ
                if (r4 != r0) goto L48
                r4 = 0
            L48:
                r8.onNext(r4)
                r0 = 1
                long r2 = r2 + r0
                goto L2d
            L4f:
                r1 = 0
                goto L3a
            L51:
                int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
                if (r0 == 0) goto L6a
                r9 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r0 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
                if (r0 == 0) goto L63
                java.util.concurrent.atomic.AtomicLong r0 = r13.requested
                X.C2355771H3k.LJI(r0, r2)
            L63:
                X.1H6Z<?, K, T> r0 = r13.parent
                X.1H6o r0 = r0.j
                r0.request(r2)
            L6a:
                int r0 = -r5
                int r5 = r13.addAndGet(r0)
                if (r5 != 0) goto L72
                return
            L72:
                if (r8 != 0) goto L16
                java.util.concurrent.atomic.AtomicReference<rx.Subscriber<? super T>> r0 = r13.actual
                java.lang.Object r8 = r0.get()
                rx.Subscriber r8 = (rx.Subscriber) r8
                goto L14
            */
            throw new UnsupportedOperationException("Method not decompiled: rx.internal.operators.OperatorGroupBy.State.drain():void");
        }

        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            drain();
        }

        public void onNext(T t2) {
            if (t2 == null) {
                this.error = new NullPointerException();
                this.done = true;
            } else {
                this.queue.offer(t2);
            }
            drain();
        }

        @Override // rx.Observable.OnSubscribe, X.C1H4I
        public void call(Subscriber<? super T> subscriber) {
            if (this.once.compareAndSet(false, true)) {
                subscriber.add(this);
                subscriber.setProducer(this);
                this.actual.lazySet(subscriber);
                drain();
                return;
            }
            subscriber.onError(new IllegalStateException("Only one Subscriber allowed!"));
        }

        @Override // X.InterfaceC2355971H4e
        public void request(long j) {
            if (j >= 0) {
                if (j != 0) {
                    C2355771H3k.LIZIZ(this.requested, j);
                    drain();
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("n >= required but it was ");
            sb.append(j);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }

        public State(int i, C1H6Z<?, K, T> c1h6z, K k, boolean z) {
            this.parent = c1h6z;
            this.key = k;
            this.delayError = z;
        }

        public boolean checkTerminated(boolean z, boolean z2, Subscriber<? super T> subscriber, boolean z3) {
            if (this.cancelled.get()) {
                this.queue.clear();
                C1H6Z<?, K, T> c1h6z = this.parent;
                Object obj = this.key;
                c1h6z.getClass();
                if (obj == null) {
                    obj = C1H6Z.q;
                }
                if (c1h6z.f.remove(obj) != null && c1h6z.f4962m.decrementAndGet() == 0) {
                    c1h6z.unsubscribe();
                }
                return true;
            }
            if (z) {
                if (z3) {
                    if (z2) {
                        Throwable th = this.error;
                        if (th != null) {
                            subscriber.onError(th);
                            return true;
                        }
                        subscriber.onCompleted();
                        return true;
                    }
                    return false;
                }
                Throwable th2 = this.error;
                if (th2 != null) {
                    this.queue.clear();
                    subscriber.onError(th2);
                    return true;
                }
                if (z2) {
                    subscriber.onCompleted();
                    return true;
                }
                return false;
            }
            return false;
        }
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        try {
            final C1H6Z c1h6z = new C1H6Z(subscriber, this.a, this.b, this.c, this.d);
            subscriber.add(new C1H9X(new C1H48() { // from class: X.1H6p
                @Override // X.C1H48
                public final void call() {
                    C1H6Z c1h6z2 = c1h6z;
                    if (c1h6z2.k.compareAndSet(false, true) && c1h6z2.f4962m.decrementAndGet() == 0) {
                        c1h6z2.unsubscribe();
                    }
                }
            }));
            subscriber.setProducer(c1h6z.h);
            return c1h6z;
        } catch (Throwable th) {
            Exceptions.throwOrReport(th, subscriber);
            C1H33 c1h33 = new C1H33(C2355671H3a.LIZ);
            c1h33.unsubscribe();
            return c1h33;
        }
    }

    public OperatorGroupBy(InterfaceC2214731BfQ interfaceC2214731BfQ, InterfaceC2214731BfQ interfaceC2214731BfQ2, int i, InterfaceC2214731BfQ interfaceC2214731BfQ3) {
        this.a = interfaceC2214731BfQ;
        this.b = interfaceC2214731BfQ2;
        this.c = i;
        this.d = interfaceC2214731BfQ3;
    }
}
