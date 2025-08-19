package kotlin.ranges;

import java.lang.Comparable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public interface OpenEndRange<T extends Comparable<? super T>> {
    boolean contains(T t2);

    T getEndExclusive();

    T getStart();

    boolean isEmpty();

    public static final class DefaultImpls {
        public static <T extends Comparable<? super T>> boolean isEmpty(OpenEndRange<T> openEndRange) {
            if (openEndRange.getStart().compareTo(openEndRange.getEndExclusive()) >= 0) {
                return true;
            }
            return false;
        }

        public static <T extends Comparable<? super T>> boolean contains(OpenEndRange<T> openEndRange, T value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (value.compareTo(openEndRange.getStart()) >= 0 && value.compareTo(openEndRange.getEndExclusive()) < 0) {
                return true;
            }
            return false;
        }
    }
}
