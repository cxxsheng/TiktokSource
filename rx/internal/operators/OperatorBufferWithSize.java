package rx.internal.operators;

import X.C2355651H2y;
import X.C2355771H3k;
import X.InterfaceC2355971H4e;
import X.InterfaceC2356021H4j;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import rx.Subscriber;
import rx.exceptions.MissingBackpressureException;
import rx.internal.util.UtilityFunctions;

/* loaded from: classes48.dex */
public final class OperatorBufferWithSize<T> implements InterfaceC2356021H4j<List<T>, T> {
    public final int a;
    public final int b;

    public static final class BufferSkip<T> extends Subscriber<T> {
        public final Subscriber<? super List<T>> a;
        public final int b;
        public final int c;
        public long d;
        public List<T> e;

        @Override // rx.Subscriber, X.InterfaceC2355561H2p
        public final void onCompleted() {
            List<T> list = this.e;
            if (list != null) {
                this.e = null;
                this.a.onNext(list);
            }
            this.a.onCompleted();
        }

        public final class BufferSkipProducer extends AtomicBoolean implements InterfaceC2355971H4e {
            public static final long serialVersionUID = 3428177408082367154L;

            public BufferSkipProducer() {
            }

            @Override // X.InterfaceC2355971H4e
            public void request(long j) {
                if (j >= 0) {
                    if (j != 0) {
                        BufferSkip bufferSkip = BufferSkip.this;
                        if (!get() && compareAndSet(false, true)) {
                            bufferSkip.request(C2355771H3k.LIZ(C2355771H3k.LIZJ(j, bufferSkip.b), C2355771H3k.LIZJ(bufferSkip.c - bufferSkip.b, j - 1)));
                            return;
                        } else {
                            bufferSkip.request(C2355771H3k.LIZJ(j, bufferSkip.c));
                            return;
                        }
                    }
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("n >= 0 required but it was ");
                sb.append(j);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }

        @Override // rx.Subscriber, X.InterfaceC2355561H2p
        public final void onError(Throwable th) {
            this.e = null;
            this.a.onError(th);
        }

        @Override // rx.Subscriber, X.InterfaceC2355561H2p
        public final void onNext(T t2) {
            long j = this.d;
            List arrayList = this.e;
            if (j == 0) {
                arrayList = new ArrayList(this.b);
                this.e = arrayList;
            }
            long j2 = j + 1;
            if (j2 == this.c) {
                this.d = 0L;
            } else {
                this.d = j2;
            }
            if (arrayList != null) {
                arrayList.add(t2);
                if (arrayList.size() == this.b) {
                    this.e = null;
                    this.a.onNext(arrayList);
                }
            }
        }

        public BufferSkip(Subscriber<? super List<T>> subscriber, int i, int i2) {
            this.a = subscriber;
            this.b = i;
            this.c = i2;
            request(0L);
        }
    }

    public static final class BufferOverlap<T> extends Subscriber<T> {
        public final Subscriber<? super List<T>> a;
        public final int b;
        public final int c;
        public long d;
        public final ArrayDeque<List<T>> e = new ArrayDeque<>();
        public final AtomicLong f = new AtomicLong();
        public long g;

        @Override // rx.Subscriber, X.InterfaceC2355561H2p
        public final void onCompleted() {
            long j = this.g;
            if (j != 0) {
                if (j > this.f.get()) {
                    Subscriber<? super List<T>> subscriber = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("More produced than requested? ");
                    sb.append(j);
                    subscriber.onError(new MissingBackpressureException(StringBuilderCache.release(sb)));
                    return;
                }
                this.f.addAndGet(-j);
            }
            C2355771H3k.LIZLLL(this.f, this.e, this.a, UtilityFunctions.LIZ());
        }

        public final class BufferOverlapProducer extends AtomicBoolean implements InterfaceC2355971H4e {
            public static final long serialVersionUID = -4015894850868853147L;

            public BufferOverlapProducer() {
            }

            @Override // X.InterfaceC2355971H4e
            public void request(long j) {
                BufferOverlap bufferOverlap = BufferOverlap.this;
                if (C2355771H3k.LJFF(bufferOverlap.f, j, bufferOverlap.e, bufferOverlap.a, UtilityFunctions.LIZ()) && j != 0) {
                    if (!get() && compareAndSet(false, true)) {
                        bufferOverlap.request(C2355771H3k.LIZ(C2355771H3k.LIZJ(bufferOverlap.c, j - 1), bufferOverlap.b));
                    } else {
                        bufferOverlap.request(C2355771H3k.LIZJ(bufferOverlap.c, j));
                    }
                }
            }
        }

        @Override // rx.Subscriber, X.InterfaceC2355561H2p
        public final void onError(Throwable th) {
            this.e.clear();
            this.a.onError(th);
        }

        @Override // rx.Subscriber, X.InterfaceC2355561H2p
        public final void onNext(T t2) {
            long j = this.d;
            if (j == 0) {
                this.e.offer(new ArrayList(this.b));
            }
            long j2 = j + 1;
            if (j2 == this.c) {
                this.d = 0L;
            } else {
                this.d = j2;
            }
            Iterator<List<T>> it = this.e.iterator();
            while (it.hasNext()) {
                it.next().add(t2);
            }
            List<T> listPeek = this.e.peek();
            if (listPeek != null && listPeek.size() == this.b) {
                this.e.poll();
                this.g++;
                this.a.onNext(listPeek);
            }
        }

        public BufferOverlap(Subscriber<? super List<T>> subscriber, int i, int i2) {
            this.a = subscriber;
            this.b = i;
            this.c = i2;
            request(0L);
        }
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        int i = this.b;
        int i2 = this.a;
        if (i == i2) {
            final C2355651H2y c2355651H2y = new C2355651H2y(subscriber, i2);
            subscriber.add(c2355651H2y);
            subscriber.setProducer(new InterfaceC2355971H4e() { // from class: X.1H3O
                @Override // X.InterfaceC2355971H4e
                public final void request(long j) {
                    if (j >= 0) {
                        if (j != 0) {
                            c2355651H2y.request(C2355771H3k.LIZJ(j, c2355651H2y.b));
                            return;
                        }
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("n >= required but it was ");
                    sb.append(j);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            });
            return c2355651H2y;
        }
        if (i > i2) {
            BufferSkip bufferSkip = new BufferSkip(subscriber, i2, i);
            subscriber.add(bufferSkip);
            subscriber.setProducer(new BufferSkip.BufferSkipProducer());
            return bufferSkip;
        }
        BufferOverlap bufferOverlap = new BufferOverlap(subscriber, i2, i);
        subscriber.add(bufferOverlap);
        subscriber.setProducer(new BufferOverlap.BufferOverlapProducer());
        return bufferOverlap;
    }

    public OperatorBufferWithSize(int i, int i2) {
        if (i > 0) {
            if (i2 > 0) {
                this.a = i;
                this.b = i2;
                return;
            }
            throw new IllegalArgumentException("skip must be greater than 0");
        }
        throw new IllegalArgumentException("count must be greater than 0");
    }
}
