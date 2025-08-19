package com.ss.android.ugc.aweme.profile.model.functional;

import X.C1347940l4X;
import java.util.Objects;

/* loaded from: classes33.dex */
public final class Optional<T> {
    public static final Optional<?> EMPTY = new Optional<>();
    public final T value;

    public Optional() {
    }

    public final boolean LIZ() {
        if (this.value != null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        T t2 = this.value;
        if (t2 != null) {
            return t2.hashCode();
        }
        return 0;
    }

    public final String toString() {
        T t2 = this.value;
        if (t2 != null) {
            return String.format("Optional[%s]", t2);
        }
        return "Optional.empty";
    }

    public Optional(T t2) {
        Objects.requireNonNull(t2);
        this.value = t2;
    }

    public static <T> Optional<T> LIZJ(T t2) {
        if (t2 == null) {
            return (Optional<T>) EMPTY;
        }
        return new Optional<>(t2);
    }

    public final Object LIZLLL(C1347940l4X c1347940l4X) {
        T t2 = this.value;
        if (t2 == null) {
            c1347940l4X.getClass();
            return null;
        }
        return t2;
    }

    public final <U> Optional<U> LIZIZ(Function<? super T, ? extends U> function) {
        if (!LIZ()) {
            return (Optional<U>) EMPTY;
        }
        return LIZJ(function.apply(this.value));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Optional)) {
            return false;
        }
        T t2 = this.value;
        T t3 = ((Optional) obj).value;
        if (t2 == t3 || (t2 != null && t2.equals(t3))) {
            return true;
        }
        return false;
    }
}
