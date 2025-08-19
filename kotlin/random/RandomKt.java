package kotlin.random;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;

/* loaded from: classes39.dex */
public final class RandomKt {
    public static final int takeUpperBits(int i, int i2) {
        return (i >>> (32 - i2)) & ((-i2) >> 31);
    }

    public static final Random Random(int i) {
        return new XorWowRandom(i, i >> 31);
    }

    public static final int fastLog2(int i) {
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    public static final Random Random(long j) {
        return new XorWowRandom((int) j, (int) (j >> 32));
    }

    public static final void checkRangeBounds(long j, long j2) {
        if (j2 > j) {
            return;
        }
        String strBoundsErrorMessage = boundsErrorMessage(Long.valueOf(j), Long.valueOf(j2));
        strBoundsErrorMessage.toString();
        throw new IllegalArgumentException(strBoundsErrorMessage);
    }

    public static final String boundsErrorMessage(Object from, Object until) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(until, "until");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Random range is empty: [");
        sb.append(from);
        sb.append(", ");
        sb.append(until);
        sb.append(").");
        return StringBuilderCache.release(sb);
    }

    public static final void checkRangeBounds(double d, double d2) {
        if (d2 > d) {
            return;
        }
        String strBoundsErrorMessage = boundsErrorMessage(Double.valueOf(d), Double.valueOf(d2));
        strBoundsErrorMessage.toString();
        throw new IllegalArgumentException(strBoundsErrorMessage);
    }

    public static final void checkRangeBounds(int i, int i2) {
        if (i2 > i) {
            return;
        }
        String strBoundsErrorMessage = boundsErrorMessage(Integer.valueOf(i), Integer.valueOf(i2));
        strBoundsErrorMessage.toString();
        throw new IllegalArgumentException(strBoundsErrorMessage);
    }

    public static final int nextInt(Random random, IntRange range) {
        Intrinsics.checkNotNullParameter(random, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        if (!range.isEmpty()) {
            if (range.getLast() < Integer.MAX_VALUE) {
                return random.nextInt(range.getFirst(), range.getLast() + 1);
            }
            if (range.getFirst() > Integer.MIN_VALUE) {
                return random.nextInt(range.getFirst() - 1, range.getLast()) + 1;
            }
            return random.nextInt();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot get random in empty range: ");
        sb.append(range);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static final long nextLong(Random random, LongRange range) {
        Intrinsics.checkNotNullParameter(random, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        if (!range.isEmpty()) {
            if (range.getLast() < Long.MAX_VALUE) {
                return random.nextLong(range.getFirst(), range.getLast() + 1);
            }
            if (range.getFirst() > Long.MIN_VALUE) {
                return random.nextLong(range.getFirst() - 1, range.getLast()) + 1;
            }
            return random.nextLong();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot get random in empty range: ");
        sb.append(range);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
