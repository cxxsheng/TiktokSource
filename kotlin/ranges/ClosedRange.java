package kotlin.ranges;

import java.lang.Comparable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public interface ClosedRange<T extends Comparable<? super T>> {
    boolean contains(T t2);

    T getEndInclusive();

    T getStart();

    boolean isEmpty();

    public static final class DefaultImpls {
        public static <T extends Comparable<? super T>> boolean isEmpty(ClosedRange<T> closedRange) {
            if (closedRange.getStart().compareTo(closedRange.getEndInclusive()) > 0) {
                return true;
            }
            return false;
        }

        public static <T extends Comparable<? super T>> boolean contains(ClosedRange<T> closedRange, T value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (value.compareTo(closedRange.getStart()) >= 0 && value.compareTo(closedRange.getEndInclusive()) <= 0) {
                return true;
            }
            return false;
        }
    }
}
