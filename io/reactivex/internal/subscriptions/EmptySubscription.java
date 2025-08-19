package io.reactivex.internal.subscriptions;

import X.InterfaceC1630650sQW;
import X.InterfaceC1631510sRu;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class EmptySubscription implements InterfaceC1630650sQW<Object> {
    public static final /* synthetic */ EmptySubscription[] $VALUES;
    public static final EmptySubscription INSTANCE;

    @Override // org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override // X.InterfaceC1630070sPa
    public void clear() {
    }

    @Override // X.InterfaceC1630070sPa
    public boolean isEmpty() {
        return true;
    }

    @Override // X.InterfaceC1630070sPa
    public Object poll() {
        return null;
    }

    @Override // X.InterfaceC1632100sSr
    public int requestFusion(int i) {
        return i & 2;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "EmptySubscription";
    }

    static {
        EmptySubscription emptySubscription = new EmptySubscription();
        INSTANCE = emptySubscription;
        $VALUES = new EmptySubscription[]{emptySubscription};
    }

    public static EmptySubscription[] values() {
        return (EmptySubscription[]) $VALUES.clone();
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j) {
        SubscriptionHelper.validate(j);
    }

    @Override // X.InterfaceC1630070sPa
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public static void complete(InterfaceC1631510sRu<?> interfaceC1631510sRu) {
        interfaceC1631510sRu.onSubscribe(INSTANCE);
        interfaceC1631510sRu.onComplete();
    }

    public static EmptySubscription valueOf(String str) {
        return (EmptySubscription) Enum.valueOf(EmptySubscription.class, str);
    }

    public static void error(Throwable th, InterfaceC1631510sRu<?> interfaceC1631510sRu) {
        interfaceC1631510sRu.onSubscribe(INSTANCE);
        interfaceC1631510sRu.onError(th);
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
