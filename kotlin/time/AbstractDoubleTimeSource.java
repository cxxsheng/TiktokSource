package kotlin.time;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.ComparableTimeMark;
import kotlin.time.TimeSource;

@Deprecated(message = "Using AbstractDoubleTimeSource is no longer recommended, use AbstractLongTimeSource instead.")
/* loaded from: classes47.dex */
public abstract class AbstractDoubleTimeSource implements TimeSource.WithComparableMarks {
    public final DurationUnit unit;

    public abstract double read();

    public final DurationUnit getUnit() {
        return this.unit;
    }

    public static final class DoubleTimeMark implements ComparableTimeMark {
        public final long offset;
        public final double startedAt;
        public final AbstractDoubleTimeSource timeSource;

        public /* synthetic */ DoubleTimeMark(double d, AbstractDoubleTimeSource abstractDoubleTimeSource, long j, DefaultConstructorMarker defaultConstructorMarker) {
            this(d, abstractDoubleTimeSource, j);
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
        /* renamed from: elapsedNow-UwyO8pc, reason: not valid java name */
        public long mo3331elapsedNowUwyO8pc() {
            return Duration.m3376minusLRDsOJo(DurationKt.toDuration(this.timeSource.read() - this.startedAt, this.timeSource.getUnit()), this.offset);
        }

        @Override // kotlin.time.ComparableTimeMark
        public int hashCode() {
            return Duration.m3369hashCodeimpl(Duration.m3377plusLRDsOJo(DurationKt.toDuration(this.startedAt, this.timeSource.getUnit()), this.offset));
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DoubleTimeMark(");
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
        /* renamed from: minus-LRDsOJo, reason: not valid java name */
        public ComparableTimeMark mo3332minusLRDsOJo(long j) {
            return ComparableTimeMark.DefaultImpls.m3336minusLRDsOJo(this, j);
        }

        @Override // kotlin.time.TimeMark
        /* renamed from: plus-LRDsOJo, reason: not valid java name */
        public ComparableTimeMark mo3334plusLRDsOJo(long j) {
            return new DoubleTimeMark(this.startedAt, this.timeSource, Duration.m3377plusLRDsOJo(this.offset, j), null);
        }

        @Override // kotlin.time.ComparableTimeMark
        public boolean equals(Object obj) {
            if ((obj instanceof DoubleTimeMark) && Intrinsics.areEqual(this.timeSource, ((DoubleTimeMark) obj).timeSource) && Duration.m3346equalsimpl0(mo3333minusUwyO8pc((ComparableTimeMark) obj), Duration.Companion.m3444getZEROUwyO8pc())) {
                return true;
            }
            return false;
        }

        @Override // kotlin.time.ComparableTimeMark
        /* renamed from: minus-UwyO8pc, reason: not valid java name */
        public long mo3333minusUwyO8pc(ComparableTimeMark other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (other instanceof DoubleTimeMark) {
                DoubleTimeMark doubleTimeMark = (DoubleTimeMark) other;
                if (Intrinsics.areEqual(this.timeSource, doubleTimeMark.timeSource)) {
                    if (Duration.m3346equalsimpl0(this.offset, doubleTimeMark.offset) && Duration.m3373isInfiniteimpl(this.offset)) {
                        return Duration.Companion.m3444getZEROUwyO8pc();
                    }
                    long jM3376minusLRDsOJo = Duration.m3376minusLRDsOJo(this.offset, doubleTimeMark.offset);
                    long duration = DurationKt.toDuration(this.startedAt - doubleTimeMark.startedAt, this.timeSource.getUnit());
                    if (Duration.m3346equalsimpl0(duration, Duration.m3394unaryMinusUwyO8pc(jM3376minusLRDsOJo))) {
                        return Duration.Companion.m3444getZEROUwyO8pc();
                    }
                    return Duration.m3377plusLRDsOJo(duration, jM3376minusLRDsOJo);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Subtracting or comparing time marks from different time sources is not possible: ");
            sb.append(this);
            sb.append(" and ");
            sb.append(other);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }

        public DoubleTimeMark(double d, AbstractDoubleTimeSource timeSource, long j) {
            Intrinsics.checkNotNullParameter(timeSource, "timeSource");
            this.startedAt = d;
            this.timeSource = timeSource;
            this.offset = j;
        }
    }

    @Override // kotlin.time.TimeSource
    public ComparableTimeMark markNow() {
        return new DoubleTimeMark(read(), this, Duration.Companion.m3444getZEROUwyO8pc(), null);
    }

    public AbstractDoubleTimeSource(DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.unit = unit;
    }
}
