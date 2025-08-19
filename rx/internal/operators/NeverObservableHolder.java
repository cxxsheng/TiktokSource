package rx.internal.operators;

import rx.Observable;
import rx.Subscriber;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes48.dex */
public final class NeverObservableHolder implements Observable.OnSubscribe<Object> {
    public static final /* synthetic */ NeverObservableHolder[] $VALUES;
    public static final NeverObservableHolder INSTANCE;
    public static final Observable<Object> NEVER;

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public void call(Subscriber<? super Object> subscriber) {
    }

    public static <T> Observable<T> instance() {
        return (Observable<T>) NEVER;
    }

    public static NeverObservableHolder[] values() {
        return (NeverObservableHolder[]) $VALUES.clone();
    }

    static {
        NeverObservableHolder neverObservableHolder = new NeverObservableHolder();
        INSTANCE = neverObservableHolder;
        $VALUES = new NeverObservableHolder[]{neverObservableHolder};
        NEVER = Observable.unsafeCreate(neverObservableHolder);
    }

    public static NeverObservableHolder valueOf(String str) {
        return (NeverObservableHolder) Enum.valueOf(NeverObservableHolder.class, str);
    }
}
