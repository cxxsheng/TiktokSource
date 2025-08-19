package rx;

import X.C2356071H4o;
import X.InterfaceC2355561H2p;
import X.InterfaceC2355971H4e;
import X.InterfaceC2356081H4p;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes48.dex */
public abstract class Subscriber<T> implements InterfaceC2355561H2p<T>, InterfaceC2356081H4p {
    public InterfaceC2355971H4e producer;
    public long requested;
    public final Subscriber<?> subscriber;
    public final C2356071H4o subscriptions;

    @Override // X.InterfaceC2355561H2p
    public abstract /* synthetic */ void onCompleted();

    @Override // X.InterfaceC2355561H2p
    public abstract /* synthetic */ void onError(Throwable th);

    @Override // X.InterfaceC2355561H2p
    public abstract /* synthetic */ void onNext(T t2);

    public void onStart() {
    }

    @Override // X.InterfaceC2356081H4p
    public final boolean isUnsubscribed() {
        return this.subscriptions.b;
    }

    @Override // X.InterfaceC2356081H4p
    public final void unsubscribe() {
        this.subscriptions.unsubscribe();
    }

    public Subscriber() {
        this(null, false);
    }

    public Subscriber(Subscriber<?> subscriber) {
        this(subscriber, true);
    }

    public final void add(InterfaceC2356081H4p interfaceC2356081H4p) {
        this.subscriptions.LIZ(interfaceC2356081H4p);
    }

    private void addToRequested(long j) {
        long j2 = this.requested;
        if (j2 == Long.MIN_VALUE) {
            this.requested = j;
            return;
        }
        long j3 = j2 + j;
        if (j3 < 0) {
            this.requested = Long.MAX_VALUE;
        } else {
            this.requested = j3;
        }
    }

    public final void request(long j) {
        if (j >= 0) {
            synchronized (this) {
                InterfaceC2355971H4e interfaceC2355971H4e = this.producer;
                if (interfaceC2355971H4e != null) {
                    interfaceC2355971H4e.request(j);
                    return;
                } else {
                    addToRequested(j);
                    return;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("number requested cannot be negative: ");
        sb.append(j);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
        long j;
        Subscriber<?> subscriber;
        boolean z;
        synchronized (this) {
            j = this.requested;
            this.producer = interfaceC2355971H4e;
            subscriber = this.subscriber;
            if (subscriber != null && j == Long.MIN_VALUE) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            subscriber.setProducer(interfaceC2355971H4e);
        } else if (j == Long.MIN_VALUE) {
            interfaceC2355971H4e.request(Long.MAX_VALUE);
        } else {
            interfaceC2355971H4e.request(j);
        }
    }

    public Subscriber(Subscriber<?> subscriber, boolean z) {
        C2356071H4o c2356071H4o;
        this.requested = Long.MIN_VALUE;
        this.subscriber = subscriber;
        if (z && subscriber != null) {
            c2356071H4o = subscriber.subscriptions;
        } else {
            c2356071H4o = new C2356071H4o();
        }
        this.subscriptions = c2356071H4o;
    }
}
