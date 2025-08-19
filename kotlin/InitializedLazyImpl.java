package kotlin;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class InitializedLazyImpl<T> implements Lazy<T>, Serializable {
    public final T value;

    @Override // kotlin.Lazy
    public boolean isInitialized() {
        return true;
    }

    @Override // kotlin.Lazy
    public T getValue() {
        return this.value;
    }

    public String toString() {
        return String.valueOf(getValue());
    }

    public InitializedLazyImpl(T t2) {
        this.value = t2;
    }
}
