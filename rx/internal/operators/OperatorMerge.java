package rx.internal.operators;

import X.C1H6B;
import X.C2355771H3k;
import X.C2356921H7v;
import X.C2356931H7w;
import X.InterfaceC2355971H4e;
import X.InterfaceC2356021H4j;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicLong;
import rx.Observable;
import rx.Subscriber;

/* loaded from: classes48.dex */
public final class OperatorMerge<T> implements InterfaceC2356021H4j<T, Observable<? extends T>> {
    public final boolean a;
    public final int b;

    public static final class MergeProducer<T> extends AtomicLong implements InterfaceC2355971H4e {
        public static final long serialVersionUID = -1214379189873595503L;
        public final C1H6B<T> subscriber;

        public MergeProducer(C1H6B<T> c1h6b) {
            this.subscriber = c1h6b;
        }

        public long produced(int i) {
            return addAndGet(-i);
        }

        @Override // X.InterfaceC2355971H4e
        public void request(long j) {
            if (j > 0) {
                if (get() == Long.MAX_VALUE) {
                    return;
                }
                C2355771H3k.LIZIZ(this, j);
                this.subscriber.LIZIZ();
                return;
            }
            if (j < 0) {
                throw new IllegalArgumentException("n >= 0 required");
            }
        }
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        C1H6B c1h6b = new C1H6B(subscriber, this.a, this.b);
        MergeProducer<T> mergeProducer = new MergeProducer<>(c1h6b);
        c1h6b.d = mergeProducer;
        subscriber.add(c1h6b);
        subscriber.setProducer(mergeProducer);
        return c1h6b;
    }

    public OperatorMerge(boolean z, int i) {
        this.a = z;
        this.b = i;
    }

    public static OperatorMerge LIZ(int i, boolean z) {
        if (i > 0) {
            if (i == Integer.MAX_VALUE) {
                if (z) {
                    return C2356921H7v.LIZ;
                }
                return C2356931H7w.LIZ;
            }
            return new OperatorMerge(z, i);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("maxConcurrent > 0 required but it was ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
