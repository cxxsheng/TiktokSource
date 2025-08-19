package rx.internal.operators;

import X.C1H90;
import X.C1H91;
import X.InterfaceC2355971H4e;
import rx.Observable;
import rx.Subscriber;

/* loaded from: classes48.dex */
public final class OnSubscribeDetach<T> implements Observable.OnSubscribe<T> {
    public final Observable<T> a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TerminatedProducer implements InterfaceC2355971H4e {
        public static final /* synthetic */ TerminatedProducer[] $VALUES;
        public static final TerminatedProducer INSTANCE;

        @Override // X.InterfaceC2355971H4e
        public void request(long j) {
        }

        static {
            TerminatedProducer terminatedProducer = new TerminatedProducer();
            INSTANCE = terminatedProducer;
            $VALUES = new TerminatedProducer[]{terminatedProducer};
        }

        public static TerminatedProducer[] values() {
            return (TerminatedProducer[]) $VALUES.clone();
        }

        public static TerminatedProducer valueOf(String str) {
            return (TerminatedProducer) Enum.valueOf(TerminatedProducer.class, str);
        }
    }

    public OnSubscribeDetach(Observable<T> observable) {
        this.a = observable;
    }

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        C1H91 c1h91 = new C1H91(subscriber);
        C1H90 c1h90 = new C1H90(c1h91);
        subscriber.add(c1h90);
        subscriber.setProducer(c1h90);
        this.a.unsafeSubscribe(c1h91);
    }
}
