package rx.internal.subscriptions;

import X.InterfaceC2356081H4p;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes47.dex */
public final class Unsubscribed implements InterfaceC2356081H4p {
    public static final /* synthetic */ Unsubscribed[] $VALUES;
    public static final Unsubscribed INSTANCE;

    @Override // X.InterfaceC2356081H4p
    public boolean isUnsubscribed() {
        return true;
    }

    @Override // X.InterfaceC2356081H4p
    public void unsubscribe() {
    }

    static {
        Unsubscribed unsubscribed = new Unsubscribed();
        INSTANCE = unsubscribed;
        $VALUES = new Unsubscribed[]{unsubscribed};
    }

    public static Unsubscribed[] values() {
        return (Unsubscribed[]) $VALUES.clone();
    }

    public static Unsubscribed valueOf(String str) {
        return (Unsubscribed) Enum.valueOf(Unsubscribed.class, str);
    }
}
