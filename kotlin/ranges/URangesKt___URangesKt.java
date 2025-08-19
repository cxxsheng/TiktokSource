package kotlin.ranges;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import java.util.NoSuchElementException;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.URandomKt;
import kotlin.ranges.UIntProgression;
import kotlin.ranges.ULongProgression;

/* loaded from: classes49.dex */
public class URangesKt___URangesKt {
    public static final int random(UIntRange uIntRange) {
        Intrinsics.checkNotNullParameter(uIntRange, "<this>");
        return random(uIntRange, Random.Default);
    }

    public static final ULong randomOrNull(ULongRange uLongRange) {
        Intrinsics.checkNotNullParameter(uLongRange, "<this>");
        return randomOrNull(uLongRange, Random.Default);
    }

    public static final ULong firstOrNull(ULongProgression uLongProgression) {
        Intrinsics.checkNotNullParameter(uLongProgression, "<this>");
        if (uLongProgression.isEmpty()) {
            return null;
        }
        return ULong.m2034boximpl(uLongProgression.m3248getFirstsVKNKU());
    }

    public static final ULong lastOrNull(ULongProgression uLongProgression) {
        Intrinsics.checkNotNullParameter(uLongProgression, "<this>");
        if (uLongProgression.isEmpty()) {
            return null;
        }
        return ULong.m2034boximpl(uLongProgression.m3249getLastsVKNKU());
    }

    public static final long random(ULongRange uLongRange) {
        Intrinsics.checkNotNullParameter(uLongRange, "<this>");
        return random(uLongRange, Random.Default);
    }

    public static final UInt randomOrNull(UIntRange uIntRange) {
        Intrinsics.checkNotNullParameter(uIntRange, "<this>");
        return randomOrNull(uIntRange, Random.Default);
    }

    public static final ULongProgression reversed(ULongProgression uLongProgression) {
        Intrinsics.checkNotNullParameter(uLongProgression, "<this>");
        return ULongProgression.Companion.m3250fromClosedRange7ftBX0g(uLongProgression.m3249getLastsVKNKU(), uLongProgression.m3248getFirstsVKNKU(), -uLongProgression.getStep());
    }

    public static final int first(UIntProgression uIntProgression) {
        Intrinsics.checkNotNullParameter(uIntProgression, "<this>");
        if (!uIntProgression.isEmpty()) {
            return uIntProgression.m3239getFirstpVg5ArA();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Progression ");
        sb.append(uIntProgression);
        sb.append(" is empty.");
        throw new NoSuchElementException(StringBuilderCache.release(sb));
    }

    public static final UInt firstOrNull(UIntProgression uIntProgression) {
        Intrinsics.checkNotNullParameter(uIntProgression, "<this>");
        if (uIntProgression.isEmpty()) {
            return null;
        }
        return UInt.m1955boximpl(uIntProgression.m3239getFirstpVg5ArA());
    }

    public static final int last(UIntProgression uIntProgression) {
        Intrinsics.checkNotNullParameter(uIntProgression, "<this>");
        if (!uIntProgression.isEmpty()) {
            return uIntProgression.m3240getLastpVg5ArA();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Progression ");
        sb.append(uIntProgression);
        sb.append(" is empty.");
        throw new NoSuchElementException(StringBuilderCache.release(sb));
    }

    public static final UInt lastOrNull(UIntProgression uIntProgression) {
        Intrinsics.checkNotNullParameter(uIntProgression, "<this>");
        if (uIntProgression.isEmpty()) {
            return null;
        }
        return UInt.m1955boximpl(uIntProgression.m3240getLastpVg5ArA());
    }

    public static final UIntProgression reversed(UIntProgression uIntProgression) {
        Intrinsics.checkNotNullParameter(uIntProgression, "<this>");
        return UIntProgression.Companion.m3241fromClosedRangeNkh28Cs(uIntProgression.m3240getLastpVg5ArA(), uIntProgression.m3239getFirstpVg5ArA(), -uIntProgression.getStep());
    }

    public static final long first(ULongProgression uLongProgression) {
        Intrinsics.checkNotNullParameter(uLongProgression, "<this>");
        if (!uLongProgression.isEmpty()) {
            return uLongProgression.m3248getFirstsVKNKU();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Progression ");
        sb.append(uLongProgression);
        sb.append(" is empty.");
        throw new NoSuchElementException(StringBuilderCache.release(sb));
    }

    public static final long last(ULongProgression uLongProgression) {
        Intrinsics.checkNotNullParameter(uLongProgression, "<this>");
        if (!uLongProgression.isEmpty()) {
            return uLongProgression.m3249getLastsVKNKU();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Progression ");
        sb.append(uLongProgression);
        sb.append(" is empty.");
        throw new NoSuchElementException(StringBuilderCache.release(sb));
    }

    /* renamed from: downTo-J1ME1BU, reason: not valid java name */
    public static final UIntProgression m3280downToJ1ME1BU(int i, int i2) {
        return UIntProgression.Companion.m3241fromClosedRangeNkh28Cs(i, i2, -1);
    }

    /* renamed from: coerceAtLeast-5PvTz6A, reason: not valid java name */
    public static final short m3257coerceAtLeast5PvTz6A(short s, short s2) {
        if (Intrinsics.compare(s & 65535, 65535 & s2) < 0) {
            return s2;
        }
        return s;
    }

    /* renamed from: coerceAtLeast-J1ME1BU, reason: not valid java name */
    public static final int m3258coerceAtLeastJ1ME1BU(int i, int i2) {
        if (Integer.compare(i ^ Integer.MIN_VALUE, Integer.MIN_VALUE ^ i2) < 0) {
            return i2;
        }
        return i;
    }

    /* renamed from: coerceAtLeast-Kr8caGY, reason: not valid java name */
    public static final byte m3259coerceAtLeastKr8caGY(byte b, byte b2) {
        if (Intrinsics.compare(b & 255, b2 & 255) < 0) {
            return b2;
        }
        return b;
    }

    /* renamed from: coerceAtLeast-eb3DHEI, reason: not valid java name */
    public static final long m3260coerceAtLeasteb3DHEI(long j, long j2) {
        if (Long.compare(j ^ Long.MIN_VALUE, Long.MIN_VALUE ^ j2) < 0) {
            return j2;
        }
        return j;
    }

    /* renamed from: coerceAtMost-5PvTz6A, reason: not valid java name */
    public static final short m3261coerceAtMost5PvTz6A(short s, short s2) {
        if (Intrinsics.compare(s & 65535, 65535 & s2) > 0) {
            return s2;
        }
        return s;
    }

    /* renamed from: coerceAtMost-J1ME1BU, reason: not valid java name */
    public static final int m3262coerceAtMostJ1ME1BU(int i, int i2) {
        if (Integer.compare(i ^ Integer.MIN_VALUE, Integer.MIN_VALUE ^ i2) > 0) {
            return i2;
        }
        return i;
    }

    /* renamed from: coerceAtMost-Kr8caGY, reason: not valid java name */
    public static final byte m3263coerceAtMostKr8caGY(byte b, byte b2) {
        if (Intrinsics.compare(b & 255, b2 & 255) > 0) {
            return b2;
        }
        return b;
    }

    /* renamed from: coerceAtMost-eb3DHEI, reason: not valid java name */
    public static final long m3264coerceAtMosteb3DHEI(long j, long j2) {
        if (Long.compare(j ^ Long.MIN_VALUE, Long.MIN_VALUE ^ j2) > 0) {
            return j2;
        }
        return j;
    }

    /* renamed from: contains-68kG9v0, reason: not valid java name */
    public static final boolean m3271contains68kG9v0(UIntRange contains, byte b) {
        Intrinsics.checkNotNullParameter(contains, "$this$contains");
        int i = b & 255;
        UInt.m1961constructorimpl(i);
        return contains.m3244containsWZ4Q5Ns(i);
    }

    /* renamed from: downTo-eb3DHEI, reason: not valid java name */
    public static final ULongProgression m3282downToeb3DHEI(long j, long j2) {
        return ULongProgression.Companion.m3250fromClosedRange7ftBX0g(j, j2, -1L);
    }

    /* renamed from: contains-GYNo2lE, reason: not valid java name */
    public static final boolean m3272containsGYNo2lE(ULongRange contains, ULong uLong) {
        Intrinsics.checkNotNullParameter(contains, "$this$contains");
        if (uLong != null && contains.m3253containsVKZWuLQ(uLong.m2092unboximpl())) {
            return true;
        }
        return false;
    }

    /* renamed from: contains-Gab390E, reason: not valid java name */
    public static final boolean m3273containsGab390E(ULongRange contains, int i) {
        Intrinsics.checkNotNullParameter(contains, "$this$contains");
        long j = i & 4294967295L;
        ULong.m2040constructorimpl(j);
        return contains.m3253containsVKZWuLQ(j);
    }

    /* renamed from: contains-ULb-yJY, reason: not valid java name */
    public static final boolean m3274containsULbyJY(ULongRange contains, byte b) {
        Intrinsics.checkNotNullParameter(contains, "$this$contains");
        long j = b & 255;
        ULong.m2040constructorimpl(j);
        return contains.m3253containsVKZWuLQ(j);
    }

    /* renamed from: contains-ZsK3CEQ, reason: not valid java name */
    public static final boolean m3275containsZsK3CEQ(UIntRange contains, short s) {
        Intrinsics.checkNotNullParameter(contains, "$this$contains");
        int i = s & 65535;
        UInt.m1961constructorimpl(i);
        return contains.m3244containsWZ4Q5Ns(i);
    }

    /* renamed from: contains-biwQdVI, reason: not valid java name */
    public static final boolean m3276containsbiwQdVI(UIntRange contains, UInt uInt) {
        Intrinsics.checkNotNullParameter(contains, "$this$contains");
        if (uInt != null && contains.m3244containsWZ4Q5Ns(uInt.m2013unboximpl())) {
            return true;
        }
        return false;
    }

    /* renamed from: contains-fz5IDCE, reason: not valid java name */
    public static final boolean m3277containsfz5IDCE(UIntRange contains, long j) {
        Intrinsics.checkNotNullParameter(contains, "$this$contains");
        long j2 = j >>> 32;
        ULong.m2040constructorimpl(j2);
        if (j2 == 0) {
            int i = (int) j;
            UInt.m1961constructorimpl(i);
            if (contains.m3244containsWZ4Q5Ns(i)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: contains-uhHAxoY, reason: not valid java name */
    public static final boolean m3278containsuhHAxoY(ULongRange contains, short s) {
        Intrinsics.checkNotNullParameter(contains, "$this$contains");
        long j = s & EnvExperiment.INTERVAL_MASK;
        ULong.m2040constructorimpl(j);
        return contains.m3253containsVKZWuLQ(j);
    }

    /* renamed from: downTo-5PvTz6A, reason: not valid java name */
    public static final UIntProgression m3279downTo5PvTz6A(short s, short s2) {
        UIntProgression.Companion companion = UIntProgression.Companion;
        int i = s & 65535;
        UInt.m1961constructorimpl(i);
        int i2 = s2 & 65535;
        UInt.m1961constructorimpl(i2);
        return companion.m3241fromClosedRangeNkh28Cs(i, i2, -1);
    }

    /* renamed from: downTo-Kr8caGY, reason: not valid java name */
    public static final UIntProgression m3281downToKr8caGY(byte b, byte b2) {
        UIntProgression.Companion companion = UIntProgression.Companion;
        int i = b & 255;
        UInt.m1961constructorimpl(i);
        int i2 = b2 & 255;
        UInt.m1961constructorimpl(i2);
        return companion.m3241fromClosedRangeNkh28Cs(i, i2, -1);
    }

    /* renamed from: until-J1ME1BU, reason: not valid java name */
    public static UIntRange m3284untilJ1ME1BU(int i, int i2) {
        if (Integer.compare(i2 ^ Integer.MIN_VALUE, Integer.MIN_VALUE) <= 0) {
            return UIntRange.Companion.getEMPTY();
        }
        int i3 = i2 - 1;
        UInt.m1961constructorimpl(i3);
        return new UIntRange(i, i3, null);
    }

    public static final long random(ULongRange uLongRange, Random random) {
        Intrinsics.checkNotNullParameter(uLongRange, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        try {
            return URandomKt.nextULong(random, uLongRange);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    public static final ULong randomOrNull(ULongRange uLongRange, Random random) {
        Intrinsics.checkNotNullParameter(uLongRange, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        if (uLongRange.isEmpty()) {
            return null;
        }
        return ULong.m2034boximpl(URandomKt.nextULong(random, uLongRange));
    }

    public static final ULongProgression step(ULongProgression uLongProgression, long j) {
        boolean z;
        long j2 = j;
        Intrinsics.checkNotNullParameter(uLongProgression, "<this>");
        if (j2 > 0) {
            z = true;
        } else {
            z = false;
        }
        RangesKt__RangesKt.checkStepIsPositive(z, Long.valueOf(j2));
        ULongProgression.Companion companion = ULongProgression.Companion;
        long jM3248getFirstsVKNKU = uLongProgression.m3248getFirstsVKNKU();
        long jM3249getLastsVKNKU = uLongProgression.m3249getLastsVKNKU();
        if (uLongProgression.getStep() <= 0) {
            j2 = -j2;
        }
        return companion.m3250fromClosedRange7ftBX0g(jM3248getFirstsVKNKU, jM3249getLastsVKNKU, j2);
    }

    /* renamed from: until-5PvTz6A, reason: not valid java name */
    public static final UIntRange m3283until5PvTz6A(short s, short s2) {
        int i = s2 & 65535;
        if (Intrinsics.compare(i, 0) <= 0) {
            return UIntRange.Companion.getEMPTY();
        }
        int i2 = s & 65535;
        UInt.m1961constructorimpl(i2);
        UInt.m1961constructorimpl(i);
        int i3 = i - 1;
        UInt.m1961constructorimpl(i3);
        return new UIntRange(i2, i3, null);
    }

    /* renamed from: until-Kr8caGY, reason: not valid java name */
    public static final UIntRange m3285untilKr8caGY(byte b, byte b2) {
        int i = b2 & 255;
        if (Intrinsics.compare(i, 0) <= 0) {
            return UIntRange.Companion.getEMPTY();
        }
        int i2 = b & 255;
        UInt.m1961constructorimpl(i2);
        UInt.m1961constructorimpl(i);
        int i3 = i - 1;
        UInt.m1961constructorimpl(i3);
        return new UIntRange(i2, i3, null);
    }

    /* renamed from: until-eb3DHEI, reason: not valid java name */
    public static ULongRange m3286untileb3DHEI(long j, long j2) {
        if (Long.compare(j2 ^ Long.MIN_VALUE, Long.MIN_VALUE) <= 0) {
            return ULongRange.Companion.getEMPTY();
        }
        long j3 = 1 & 4294967295L;
        ULong.m2040constructorimpl(j3);
        long j4 = j2 - j3;
        ULong.m2040constructorimpl(j4);
        return new ULongRange(j, j4, null);
    }

    /* renamed from: coerceIn-JPwROB0, reason: not valid java name */
    public static final long m3265coerceInJPwROB0(long j, ClosedRange<ULong> range) {
        Intrinsics.checkNotNullParameter(range, "range");
        if (range instanceof ClosedFloatingPointRange) {
            return ((ULong) RangesKt___RangesKt.coerceIn(ULong.m2034boximpl(j), (ClosedFloatingPointRange<ULong>) ((ClosedFloatingPointRange<Comparable>) range))).m2092unboximpl();
        }
        if (!range.isEmpty()) {
            long j2 = j ^ Long.MIN_VALUE;
            if (Long.compare(j2, ((ULong) range.getStart()).m2092unboximpl() ^ Long.MIN_VALUE) < 0) {
                return ((ULong) range.getStart()).m2092unboximpl();
            }
            if (Long.compare(j2, ((ULong) range.getEndInclusive()).m2092unboximpl() ^ Long.MIN_VALUE) <= 0) {
                return j;
            }
            return ((ULong) range.getEndInclusive()).m2092unboximpl();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot coerce value to an empty range: ");
        sb.append(range);
        sb.append('.');
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    /* renamed from: coerceIn-wuiCnnA, reason: not valid java name */
    public static final int m3270coerceInwuiCnnA(int i, ClosedRange<UInt> range) {
        Intrinsics.checkNotNullParameter(range, "range");
        if (range instanceof ClosedFloatingPointRange) {
            return ((UInt) RangesKt___RangesKt.coerceIn(UInt.m1955boximpl(i), (ClosedFloatingPointRange<UInt>) ((ClosedFloatingPointRange<Comparable>) range))).m2013unboximpl();
        }
        if (!range.isEmpty()) {
            int i2 = i ^ Integer.MIN_VALUE;
            if (Integer.compare(i2, ((UInt) range.getStart()).m2013unboximpl() ^ Integer.MIN_VALUE) < 0) {
                return ((UInt) range.getStart()).m2013unboximpl();
            }
            if (Integer.compare(i2, ((UInt) range.getEndInclusive()).m2013unboximpl() ^ Integer.MIN_VALUE) <= 0) {
                return i;
            }
            return ((UInt) range.getEndInclusive()).m2013unboximpl();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot coerce value to an empty range: ");
        sb.append(range);
        sb.append('.');
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static final int random(UIntRange uIntRange, Random random) {
        Intrinsics.checkNotNullParameter(uIntRange, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        try {
            return URandomKt.nextUInt(random, uIntRange);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    public static final UInt randomOrNull(UIntRange uIntRange, Random random) {
        Intrinsics.checkNotNullParameter(uIntRange, "<this>");
        Intrinsics.checkNotNullParameter(random, "random");
        if (uIntRange.isEmpty()) {
            return null;
        }
        return UInt.m1955boximpl(URandomKt.nextUInt(random, uIntRange));
    }

    public static final UIntProgression step(UIntProgression uIntProgression, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(uIntProgression, "<this>");
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        RangesKt__RangesKt.checkStepIsPositive(z, Integer.valueOf(i));
        UIntProgression.Companion companion = UIntProgression.Companion;
        int iM3239getFirstpVg5ArA = uIntProgression.m3239getFirstpVg5ArA();
        int iM3240getLastpVg5ArA = uIntProgression.m3240getLastpVg5ArA();
        if (uIntProgression.getStep() <= 0) {
            i = -i;
        }
        return companion.m3241fromClosedRangeNkh28Cs(iM3239getFirstpVg5ArA, iM3240getLastpVg5ArA, i);
    }

    /* renamed from: coerceIn-VKSA0NQ, reason: not valid java name */
    public static final short m3266coerceInVKSA0NQ(short s, short s2, short s3) {
        int i = s2 & 65535;
        int i2 = s3 & 65535;
        if (Intrinsics.compare(i, i2) <= 0) {
            int i3 = 65535 & s;
            if (Intrinsics.compare(i3, i) < 0) {
                return s2;
            }
            if (Intrinsics.compare(i3, i2) > 0) {
                return s3;
            }
            return s;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot coerce value to an empty range: maximum ");
        sb.append((Object) UShort.m2191toStringimpl(s3));
        sb.append(" is less than minimum ");
        sb.append((Object) UShort.m2191toStringimpl(s2));
        sb.append('.');
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    /* renamed from: coerceIn-WZ9TVnA, reason: not valid java name */
    public static final int m3267coerceInWZ9TVnA(int i, int i2, int i3) {
        int i4 = i2 ^ Integer.MIN_VALUE;
        int i5 = i3 ^ Integer.MIN_VALUE;
        if (Integer.compare(i4, i5) <= 0) {
            int i6 = Integer.MIN_VALUE ^ i;
            if (Integer.compare(i6, i4) < 0) {
                return i2;
            }
            if (Integer.compare(i6, i5) > 0) {
                return i3;
            }
            return i;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot coerce value to an empty range: maximum ");
        sb.append((Object) UInt.m2007toStringimpl(i3));
        sb.append(" is less than minimum ");
        sb.append((Object) UInt.m2007toStringimpl(i2));
        sb.append('.');
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    /* renamed from: coerceIn-b33U2AM, reason: not valid java name */
    public static final byte m3268coerceInb33U2AM(byte b, byte b2, byte b3) {
        int i = b2 & 255;
        int i2 = b3 & 255;
        if (Intrinsics.compare(i, i2) <= 0) {
            int i3 = b & 255;
            if (Intrinsics.compare(i3, i) < 0) {
                return b2;
            }
            if (Intrinsics.compare(i3, i2) > 0) {
                return b3;
            }
            return b;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot coerce value to an empty range: maximum ");
        sb.append((Object) UByte.m1928toStringimpl(b3));
        sb.append(" is less than minimum ");
        sb.append((Object) UByte.m1928toStringimpl(b2));
        sb.append('.');
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    /* renamed from: coerceIn-sambcqE, reason: not valid java name */
    public static final long m3269coerceInsambcqE(long j, long j2, long j3) {
        long j4 = j2 ^ Long.MIN_VALUE;
        long j5 = j3 ^ Long.MIN_VALUE;
        if (Long.compare(j4, j5) <= 0) {
            long j6 = Long.MIN_VALUE ^ j;
            if (Long.compare(j6, j4) < 0) {
                return j2;
            }
            if (Long.compare(j6, j5) > 0) {
                return j3;
            }
            return j;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot coerce value to an empty range: maximum ");
        sb.append((Object) ULong.m2086toStringimpl(j3));
        sb.append(" is less than minimum ");
        sb.append((Object) ULong.m2086toStringimpl(j2));
        sb.append('.');
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
