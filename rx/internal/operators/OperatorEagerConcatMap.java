package rx.internal.operators;

import X.C1H48;
import X.C1H8P;
import X.C1H9X;
import X.C2355771H3k;
import X.InterfaceC2214731BfQ;
import X.InterfaceC2355971H4e;
import X.InterfaceC2356021H4j;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicLong;
import rx.Observable;
import rx.Subscriber;

/* loaded from: classes48.dex */
public final class OperatorEagerConcatMap<T, R> implements InterfaceC2356021H4j<R, T> {
    public final InterfaceC2214731BfQ<? super T, ? extends Observable<? extends R>> a;
    public final int b;
    public final int c;

    public static final class EagerOuterProducer extends AtomicLong implements InterfaceC2355971H4e {
        public static final long serialVersionUID = -657299606803478389L;
        public final C1H8P<?, ?> parent;

        public EagerOuterProducer(C1H8P<?, ?> c1h8p) {
            this.parent = c1h8p;
        }

        @Override // X.InterfaceC2355971H4e
        public void request(long j) {
            if (j >= 0) {
                if (j > 0) {
                    C2355771H3k.LIZIZ(this, j);
                    this.parent.LIZIZ();
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("n >= 0 required but it was ");
            sb.append(j);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        InterfaceC2214731BfQ<? super T, ? extends Observable<? extends R>> interfaceC2214731BfQ = this.a;
        final C1H8P c1h8p = new C1H8P(this.b, this.c, (Subscriber) obj, interfaceC2214731BfQ);
        c1h8p.i = new EagerOuterProducer(c1h8p);
        c1h8p.add(new C1H9X(new C1H48() { // from class: X.1H92
            @Override // X.C1H48
            public final void call() {
                c1h8p.g = true;
                if (c1h8p.h.getAndIncrement() == 0) {
                    c1h8p.LIZ();
                }
            }
        }));
        c1h8p.c.add(c1h8p);
        c1h8p.c.setProducer(c1h8p.i);
        return c1h8p;
    }

    public OperatorEagerConcatMap(InterfaceC2214731BfQ<? super T, ? extends Observable<? extends R>> interfaceC2214731BfQ, int i, int i2) {
        this.a = interfaceC2214731BfQ;
        this.b = i;
        this.c = i2;
    }
}
