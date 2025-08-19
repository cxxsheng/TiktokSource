package rx.internal.operators;

import X.InterfaceC2355971H4e;
import X.InterfaceC2356021H4j;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicBoolean;
import rx.Subscriber;
import rx.internal.operators.OperatorElementAt;

/* loaded from: classes48.dex */
public final class OperatorElementAt<T> implements InterfaceC2356021H4j<T, T> {
    public final int a;
    public final boolean b;
    public final T c;

    public static class InnerProducer extends AtomicBoolean implements InterfaceC2355971H4e {
        public static final long serialVersionUID = 1;
        public final InterfaceC2355971H4e actual;

        public InnerProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
            this.actual = interfaceC2355971H4e;
        }

        @Override // X.InterfaceC2355971H4e
        public void request(long j) {
            if (j >= 0) {
                if (j > 0 && compareAndSet(false, true)) {
                    this.actual.request(Long.MAX_VALUE);
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("n >= 0 required");
        }
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        Subscriber<Object> subscriber2 = new Subscriber<Object>() { // from class: X.1H95
            public int a;

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                int i = this.a;
                OperatorElementAt operatorElementAt = this.c;
                if (i <= operatorElementAt.a) {
                    if (operatorElementAt.b) {
                        subscriber.onNext(operatorElementAt.c);
                        subscriber.onCompleted();
                        return;
                    }
                    Subscriber subscriber3 = subscriber;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.c.a);
                    sb.append(" is out of bounds");
                    subscriber3.onError(new IndexOutOfBoundsException(StringBuilderCache.release(sb)));
                }
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                subscriber.onError(th);
            }

            @Override // rx.Subscriber
            public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
                subscriber.setProducer(new OperatorElementAt.InnerProducer(interfaceC2355971H4e));
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj2) {
                int i = this.a;
                this.a = i + 1;
                if (i == this.c.a) {
                    subscriber.onNext(obj2);
                    subscriber.onCompleted();
                    unsubscribe();
                }
            }
        };
        subscriber.add(subscriber2);
        return subscriber2;
    }

    public OperatorElementAt(int i, T t2, boolean z) {
        if (i >= 0) {
            this.a = i;
            this.c = t2;
            this.b = z;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append(" is out of bounds");
            throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
        }
    }
}
