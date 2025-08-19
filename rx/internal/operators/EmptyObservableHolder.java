package rx.internal.operators;

import rx.Observable;
import rx.Subscriber;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes48.dex */
public final class EmptyObservableHolder implements Observable.OnSubscribe<Object> {
    public static final /* synthetic */ EmptyObservableHolder[] $VALUES;
    public static final Observable<Object> EMPTY;
    public static final EmptyObservableHolder INSTANCE;

    public static <T> Observable<T> instance() {
        return (Observable<T>) EMPTY;
    }

    public static EmptyObservableHolder[] values() {
        return (EmptyObservableHolder[]) $VALUES.clone();
    }

    static {
        EmptyObservableHolder emptyObservableHolder = new EmptyObservableHolder();
        INSTANCE = emptyObservableHolder;
        $VALUES = new EmptyObservableHolder[]{emptyObservableHolder};
        EMPTY = Observable.unsafeCreate(emptyObservableHolder);
    }

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public void call(Subscriber<? super Object> subscriber) {
        subscriber.onCompleted();
    }

    public static EmptyObservableHolder valueOf(String str) {
        return (EmptyObservableHolder) Enum.valueOf(EmptyObservableHolder.class, str);
    }
}
