package kotlin.time;

import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* loaded from: classes47.dex */
public final class LongSaturatedMathKt {
    public static final boolean isSaturated(long j) {
        return ((j - 1) | 1) == Long.MAX_VALUE;
    }

    public static final long infinityOfSign(long j) {
        if (j < 0) {
            return Duration.Companion.m3443getNEG_INFINITEUwyO8pc$kotlin_stdlib();
        }
        return Duration.Companion.m3442getINFINITEUwyO8pc();
    }

    /* renamed from: checkInfiniteSumDefined-PjuGub4, reason: not valid java name */
    public static final long m3469checkInfiniteSumDefinedPjuGub4(long j, long j2, long j3) {
        if (Duration.m3373isInfiniteimpl(j2) && (j ^ j3) < 0) {
            throw new IllegalArgumentException("Summing infinities of different signs");
        }
        return j;
    }

    /* renamed from: saturatingAdd-NuflL3o, reason: not valid java name */
    public static final long m3470saturatingAddNuflL3o(long j, DurationUnit unit, long j2) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        long jM3387toLongimpl = Duration.m3387toLongimpl(j2, unit);
        if (((j - 1) | 1) == Long.MAX_VALUE) {
            m3469checkInfiniteSumDefinedPjuGub4(j, j2, jM3387toLongimpl);
            return j;
        }
        if ((1 | (jM3387toLongimpl - 1)) == Long.MAX_VALUE) {
            return m3471saturatingAddInHalvesNuflL3o(j, unit, j2);
        }
        long j3 = j + jM3387toLongimpl;
        if (((j ^ j3) & (jM3387toLongimpl ^ j3)) < 0) {
            if (j >= 0) {
                return Long.MAX_VALUE;
            }
            return Long.MIN_VALUE;
        }
        return j3;
    }

    /* renamed from: saturatingAddInHalves-NuflL3o, reason: not valid java name */
    public static final long m3471saturatingAddInHalvesNuflL3o(long j, DurationUnit durationUnit, long j2) {
        long jM3344divUwyO8pc = Duration.m3344divUwyO8pc(j2, 2);
        long jM3387toLongimpl = Duration.m3387toLongimpl(jM3344divUwyO8pc, durationUnit);
        if ((1 | (jM3387toLongimpl - 1)) == Long.MAX_VALUE) {
            return jM3387toLongimpl;
        }
        return m3470saturatingAddNuflL3o(m3470saturatingAddNuflL3o(j, durationUnit, jM3344divUwyO8pc), durationUnit, Duration.m3376minusLRDsOJo(j2, jM3344divUwyO8pc));
    }

    public static final long saturatingDiff(long j, long j2, DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if ((1 | (j2 - 1)) == Long.MAX_VALUE) {
            return Duration.m3394unaryMinusUwyO8pc(infinityOfSign(j2));
        }
        return saturatingFiniteDiff(j, j2, unit);
    }

    public static final long saturatingOriginsDiff(long j, long j2, DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (((j2 - 1) | 1) == Long.MAX_VALUE) {
            if (j == j2) {
                return Duration.Companion.m3444getZEROUwyO8pc();
            }
            return Duration.m3394unaryMinusUwyO8pc(infinityOfSign(j2));
        }
        if ((1 | (j - 1)) == Long.MAX_VALUE) {
            return infinityOfSign(j);
        }
        return saturatingFiniteDiff(j, j2, unit);
    }

    public static final long saturatingFiniteDiff(long j, long j2, DurationUnit durationUnit) {
        long j3 = j - j2;
        if (((j3 ^ j) & (~(j3 ^ j2))) < 0) {
            DurationUnit durationUnit2 = DurationUnit.MILLISECONDS;
            if (durationUnit.compareTo(durationUnit2) < 0) {
                long jConvertDurationUnit = DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(1L, durationUnit2, durationUnit);
                long j4 = (j / jConvertDurationUnit) - (j2 / jConvertDurationUnit);
                Duration.Companion companion = Duration.Companion;
                return Duration.m3377plusLRDsOJo(DurationKt.toDuration(j4, durationUnit2), DurationKt.toDuration((j % jConvertDurationUnit) - (j2 % jConvertDurationUnit), durationUnit));
            }
            return Duration.m3394unaryMinusUwyO8pc(infinityOfSign(j3));
        }
        return DurationKt.toDuration(j3, durationUnit);
    }
}
