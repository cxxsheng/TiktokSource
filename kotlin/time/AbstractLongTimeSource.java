package kotlin.time;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.time.ComparableTimeMark;
import kotlin.time.TimeSource;

/* loaded from: classes47.dex */
public abstract class AbstractLongTimeSource implements TimeSource.WithComparableMarks {
    public final DurationUnit unit;
    public final Lazy zero$delegate;

    public abstract long read();

    public final DurationUnit getUnit() {
        return this.unit;
    }

    public static final class LongTimeMark implements ComparableTimeMark {
        public final long offset;
        public final long startedAt;
        public final AbstractLongTimeSource timeSource;

        public /* synthetic */ LongTimeMark(long j, AbstractLongTimeSource abstractLongTimeSource, long j2, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, abstractLongTimeSource, j2);
        }

        @Override // kotlin.time.TimeMark
        public boolean hasNotPassedNow() {
            return ComparableTimeMark.DefaultImpls.hasNotPassedNow(this);
        }

        @Override // kotlin.time.TimeMark
        public boolean hasPassedNow() {
            return ComparableTimeMark.DefaultImpls.hasPassedNow(this);
        }

        @Override // kotlin.time.TimeMark
        /* renamed from: elapsedNow-UwyO8pc */
        public long mo3331elapsedNowUwyO8pc() {
            return Duration.m3376minusLRDsOJo(LongSaturatedMathKt.saturatingOriginsDiff(this.timeSource.adjustedRead(), this.startedAt, this.timeSource.getUnit()), this.offset);
        }

        @Override // kotlin.time.ComparableTimeMark
        public int hashCode() {
            int iM3369hashCodeimpl = Duration.m3369hashCodeimpl(this.offset) * 37;
            long j = this.startedAt;
            return iM3369hashCodeimpl + ((int) (j ^ (j >>> 32)));
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LongTimeMark(");
            sb.append(this.startedAt);
            sb.append(DurationUnitKt__DurationUnitKt.shortName(this.timeSource.getUnit()));
            sb.append(" + ");
            sb.append((Object) Duration.m3390toStringimpl(this.offset));
            sb.append(", ");
            sb.append(this.timeSource);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        @Override // java.lang.Comparable
        public int compareTo(ComparableTimeMark comparableTimeMark) {
            return ComparableTimeMark.DefaultImpls.compareTo(this, comparableTimeMark);
        }

        @Override // kotlin.time.TimeMark
        /* renamed from: minus-LRDsOJo */
        public ComparableTimeMark mo3332minusLRDsOJo(long j) {
            return ComparableTimeMark.DefaultImpls.m3336minusLRDsOJo(this, j);
        }

        @Override // kotlin.time.ComparableTimeMark
        public boolean equals(Object obj) {
            if ((obj instanceof LongTimeMark) && Intrinsics.areEqual(this.timeSource, ((LongTimeMark) obj).timeSource) && Duration.m3346equalsimpl0(mo3333minusUwyO8pc((ComparableTimeMark) obj), Duration.Companion.m3444getZEROUwyO8pc())) {
                return true;
            }
            return false;
        }

        @Override // kotlin.time.ComparableTimeMark
        /* renamed from: minus-UwyO8pc */
        public long mo3333minusUwyO8pc(ComparableTimeMark other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (other instanceof LongTimeMark) {
                LongTimeMark longTimeMark = (LongTimeMark) other;
                if (Intrinsics.areEqual(this.timeSource, longTimeMark.timeSource)) {
                    return Duration.m3377plusLRDsOJo(LongSaturatedMathKt.saturatingOriginsDiff(this.startedAt, longTimeMark.startedAt, this.timeSource.getUnit()), Duration.m3376minusLRDsOJo(this.offset, longTimeMark.offset));
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Subtracting or comparing time marks from different time sources is not possible: ");
            sb.append(this);
            sb.append(" and ");
            sb.append(other);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }

        @Override // kotlin.time.TimeMark
        /* renamed from: plus-LRDsOJo */
        public ComparableTimeMark mo3334plusLRDsOJo(long j) {
            DurationUnit unit = this.timeSource.getUnit();
            if (Duration.m3373isInfiniteimpl(j)) {
                return new LongTimeMark(LongSaturatedMathKt.m3470saturatingAddNuflL3o(this.startedAt, unit, j), this.timeSource, Duration.Companion.m3444getZEROUwyO8pc(), null);
            }
            long jM3393truncateToUwyO8pc$kotlin_stdlib = Duration.m3393truncateToUwyO8pc$kotlin_stdlib(j, unit);
            long jM3377plusLRDsOJo = Duration.m3377plusLRDsOJo(Duration.m3376minusLRDsOJo(j, jM3393truncateToUwyO8pc$kotlin_stdlib), this.offset);
            long jM3470saturatingAddNuflL3o = LongSaturatedMathKt.m3470saturatingAddNuflL3o(this.startedAt, unit, jM3393truncateToUwyO8pc$kotlin_stdlib);
            long jM3393truncateToUwyO8pc$kotlin_stdlib2 = Duration.m3393truncateToUwyO8pc$kotlin_stdlib(jM3377plusLRDsOJo, unit);
            long jM3470saturatingAddNuflL3o2 = LongSaturatedMathKt.m3470saturatingAddNuflL3o(jM3470saturatingAddNuflL3o, unit, jM3393truncateToUwyO8pc$kotlin_stdlib2);
            long jM3376minusLRDsOJo = Duration.m3376minusLRDsOJo(jM3377plusLRDsOJo, jM3393truncateToUwyO8pc$kotlin_stdlib2);
            long jM3361getInWholeNanosecondsimpl = Duration.m3361getInWholeNanosecondsimpl(jM3376minusLRDsOJo);
            if (jM3470saturatingAddNuflL3o2 != 0 && jM3361getInWholeNanosecondsimpl != 0 && (jM3470saturatingAddNuflL3o2 ^ jM3361getInWholeNanosecondsimpl) < 0) {
                long duration = DurationKt.toDuration(MathKt__MathJVMKt.getSign(jM3361getInWholeNanosecondsimpl), unit);
                jM3470saturatingAddNuflL3o2 = LongSaturatedMathKt.m3470saturatingAddNuflL3o(jM3470saturatingAddNuflL3o2, unit, duration);
                jM3376minusLRDsOJo = Duration.m3376minusLRDsOJo(jM3376minusLRDsOJo, duration);
            }
            if ((1 | (jM3470saturatingAddNuflL3o2 - 1)) == Long.MAX_VALUE) {
                jM3376minusLRDsOJo = Duration.Companion.m3444getZEROUwyO8pc();
            }
            return new LongTimeMark(jM3470saturatingAddNuflL3o2, this.timeSource, jM3376minusLRDsOJo, null);
        }

        public LongTimeMark(long j, AbstractLongTimeSource timeSource, long j2) {
            Intrinsics.checkNotNullParameter(timeSource, "timeSource");
            this.startedAt = j;
            this.timeSource = timeSource;
            this.offset = j2;
        }
    }

    private final long getZero() {
        return ((Number) this.zero$delegate.getValue()).longValue();
    }

    public final long adjustedRead() {
        return read() - getZero();
    }

    @Override // kotlin.time.TimeSource
    public ComparableTimeMark markNow() {
        return new LongTimeMark(adjustedRead(), this, Duration.Companion.m3444getZEROUwyO8pc(), null);
    }

    public AbstractLongTimeSource(DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.unit = unit;
        this.zero$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 502));
    }
}
