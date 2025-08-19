package kotlin.time;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class Duration implements Comparable<Duration> {
    public static final Companion Companion = new Companion(null);
    public static final long INFINITE;
    public static final long NEG_INFINITE;
    public static final long ZERO;
    public final long rawValue;

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Duration m3339boximpl(long j) {
        return new Duration(j);
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m3345equalsimpl(long j, Object obj) {
        return (obj instanceof Duration) && j == ((Duration) obj).m3396unboximpl();
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3346equalsimpl0(long j, long j2) {
        return j == j2;
    }

    public static /* synthetic */ void getHoursComponent$annotations() {
    }

    @Deprecated(message = "Use inWholeDays property instead or convert toDouble(DAYS) if a double value is required.", replaceWith = @ReplaceWith(expression = "toDouble(DurationUnit.DAYS)", imports = {}))
    public static /* synthetic */ void getInDays$annotations() {
    }

    @Deprecated(message = "Use inWholeHours property instead or convert toDouble(HOURS) if a double value is required.", replaceWith = @ReplaceWith(expression = "toDouble(DurationUnit.HOURS)", imports = {}))
    public static /* synthetic */ void getInHours$annotations() {
    }

    @Deprecated(message = "Use inWholeMicroseconds property instead or convert toDouble(MICROSECONDS) if a double value is required.", replaceWith = @ReplaceWith(expression = "toDouble(DurationUnit.MICROSECONDS)", imports = {}))
    public static /* synthetic */ void getInMicroseconds$annotations() {
    }

    @Deprecated(message = "Use inWholeMilliseconds property instead or convert toDouble(MILLISECONDS) if a double value is required.", replaceWith = @ReplaceWith(expression = "toDouble(DurationUnit.MILLISECONDS)", imports = {}))
    public static /* synthetic */ void getInMilliseconds$annotations() {
    }

    @Deprecated(message = "Use inWholeMinutes property instead or convert toDouble(MINUTES) if a double value is required.", replaceWith = @ReplaceWith(expression = "toDouble(DurationUnit.MINUTES)", imports = {}))
    public static /* synthetic */ void getInMinutes$annotations() {
    }

    @Deprecated(message = "Use inWholeNanoseconds property instead or convert toDouble(NANOSECONDS) if a double value is required.", replaceWith = @ReplaceWith(expression = "toDouble(DurationUnit.NANOSECONDS)", imports = {}))
    public static /* synthetic */ void getInNanoseconds$annotations() {
    }

    @Deprecated(message = "Use inWholeSeconds property instead or convert toDouble(SECONDS) if a double value is required.", replaceWith = @ReplaceWith(expression = "toDouble(DurationUnit.SECONDS)", imports = {}))
    public static /* synthetic */ void getInSeconds$annotations() {
    }

    public static /* synthetic */ void getMinutesComponent$annotations() {
    }

    public static /* synthetic */ void getNanosecondsComponent$annotations() {
    }

    public static /* synthetic */ void getSecondsComponent$annotations() {
    }

    /* renamed from: getUnitDiscriminator-impl, reason: not valid java name */
    public static final int m3367getUnitDiscriminatorimpl(long j) {
        return ((int) j) & 1;
    }

    /* renamed from: getValue-impl, reason: not valid java name */
    public static final long m3368getValueimpl(long j) {
        return j >> 1;
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m3369hashCodeimpl(long j) {
        return (int) (j ^ (j >>> 32));
    }

    /* renamed from: isInMillis-impl, reason: not valid java name */
    public static final boolean m3371isInMillisimpl(long j) {
        return (((int) j) & 1) == 1;
    }

    /* renamed from: isInNanos-impl, reason: not valid java name */
    public static final boolean m3372isInNanosimpl(long j) {
        return (((int) j) & 1) == 0;
    }

    /* renamed from: isNegative-impl, reason: not valid java name */
    public static final boolean m3374isNegativeimpl(long j) {
        return j < 0;
    }

    /* renamed from: isPositive-impl, reason: not valid java name */
    public static final boolean m3375isPositiveimpl(long j) {
        return j > 0;
    }

    public boolean equals(Object obj) {
        return m3345equalsimpl(this.rawValue, obj);
    }

    public int hashCode() {
        return m3369hashCodeimpl(this.rawValue);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m3396unboximpl() {
        return this.rawValue;
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: getDays-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m3400getDaysUwyO8pc$annotations(double d) {
        }

        /* renamed from: getDays-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m3401getDaysUwyO8pc$annotations(int i) {
        }

        /* renamed from: getDays-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m3402getDaysUwyO8pc$annotations(long j) {
        }

        /* renamed from: getHours-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m3406getHoursUwyO8pc$annotations(double d) {
        }

        /* renamed from: getHours-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m3407getHoursUwyO8pc$annotations(int i) {
        }

        /* renamed from: getHours-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m3408getHoursUwyO8pc$annotations(long j) {
        }

        /* renamed from: getMicroseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m3412getMicrosecondsUwyO8pc$annotations(double d) {
        }

        /* renamed from: getMicroseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m3413getMicrosecondsUwyO8pc$annotations(int i) {
        }

        /* renamed from: getMicroseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m3414getMicrosecondsUwyO8pc$annotations(long j) {
        }

        /* renamed from: getMilliseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m3418getMillisecondsUwyO8pc$annotations(double d) {
        }

        /* renamed from: getMilliseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m3419getMillisecondsUwyO8pc$annotations(int i) {
        }

        /* renamed from: getMilliseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m3420getMillisecondsUwyO8pc$annotations(long j) {
        }

        /* renamed from: getMinutes-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m3424getMinutesUwyO8pc$annotations(double d) {
        }

        /* renamed from: getMinutes-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m3425getMinutesUwyO8pc$annotations(int i) {
        }

        /* renamed from: getMinutes-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m3426getMinutesUwyO8pc$annotations(long j) {
        }

        /* renamed from: getNanoseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m3430getNanosecondsUwyO8pc$annotations(double d) {
        }

        /* renamed from: getNanoseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m3431getNanosecondsUwyO8pc$annotations(int i) {
        }

        /* renamed from: getNanoseconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m3432getNanosecondsUwyO8pc$annotations(long j) {
        }

        /* renamed from: getSeconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m3436getSecondsUwyO8pc$annotations(double d) {
        }

        /* renamed from: getSeconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m3437getSecondsUwyO8pc$annotations(int i) {
        }

        /* renamed from: getSeconds-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m3438getSecondsUwyO8pc$annotations(long j) {
        }

        /* renamed from: getINFINITE-UwyO8pc, reason: not valid java name */
        public final long m3442getINFINITEUwyO8pc() {
            return Duration.INFINITE;
        }

        /* renamed from: getNEG_INFINITE-UwyO8pc$kotlin_stdlib, reason: not valid java name */
        public final long m3443getNEG_INFINITEUwyO8pc$kotlin_stdlib() {
            return Duration.NEG_INFINITE;
        }

        /* renamed from: getZERO-UwyO8pc, reason: not valid java name */
        public final long m3444getZEROUwyO8pc() {
            return Duration.ZERO;
        }

        public Companion() {
        }

        /* renamed from: getDays-UwyO8pc, reason: not valid java name */
        private final long m3399getDaysUwyO8pc(long j) {
            return DurationKt.toDuration(j, DurationUnit.DAYS);
        }

        /* renamed from: getHours-UwyO8pc, reason: not valid java name */
        private final long m3405getHoursUwyO8pc(long j) {
            return DurationKt.toDuration(j, DurationUnit.HOURS);
        }

        /* renamed from: getMicroseconds-UwyO8pc, reason: not valid java name */
        private final long m3411getMicrosecondsUwyO8pc(long j) {
            return DurationKt.toDuration(j, DurationUnit.MICROSECONDS);
        }

        /* renamed from: getMilliseconds-UwyO8pc, reason: not valid java name */
        private final long m3415getMillisecondsUwyO8pc(double d) {
            return DurationKt.toDuration(d, DurationUnit.MILLISECONDS);
        }

        /* renamed from: getMinutes-UwyO8pc, reason: not valid java name */
        private final long m3421getMinutesUwyO8pc(double d) {
            return DurationKt.toDuration(d, DurationUnit.MINUTES);
        }

        /* renamed from: getNanoseconds-UwyO8pc, reason: not valid java name */
        private final long m3427getNanosecondsUwyO8pc(double d) {
            return DurationKt.toDuration(d, DurationUnit.NANOSECONDS);
        }

        /* renamed from: getSeconds-UwyO8pc, reason: not valid java name */
        private final long m3435getSecondsUwyO8pc(long j) {
            return DurationKt.toDuration(j, DurationUnit.SECONDS);
        }

        @Deprecated(message = "Use 'Long.days' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.days", imports = {"kotlin.time.Duration.Companion.days"}))
        /* renamed from: days-UwyO8pc, reason: not valid java name */
        public final /* synthetic */ long m3441daysUwyO8pc(long j) {
            return DurationKt.toDuration(j, DurationUnit.DAYS);
        }

        @Deprecated(message = "Use 'Long.hours' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
        /* renamed from: hours-UwyO8pc, reason: not valid java name */
        public final /* synthetic */ long m3447hoursUwyO8pc(long j) {
            return DurationKt.toDuration(j, DurationUnit.HOURS);
        }

        @Deprecated(message = "Use 'Long.microseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
        /* renamed from: microseconds-UwyO8pc, reason: not valid java name */
        public final /* synthetic */ long m3450microsecondsUwyO8pc(long j) {
            return DurationKt.toDuration(j, DurationUnit.MICROSECONDS);
        }

        @Deprecated(message = "Use 'Double.milliseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
        /* renamed from: milliseconds-UwyO8pc, reason: not valid java name */
        public final /* synthetic */ long m3451millisecondsUwyO8pc(double d) {
            return DurationKt.toDuration(d, DurationUnit.MILLISECONDS);
        }

        @Deprecated(message = "Use 'Double.minutes' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
        /* renamed from: minutes-UwyO8pc, reason: not valid java name */
        public final /* synthetic */ long m3454minutesUwyO8pc(double d) {
            return DurationKt.toDuration(d, DurationUnit.MINUTES);
        }

        @Deprecated(message = "Use 'Double.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
        /* renamed from: nanoseconds-UwyO8pc, reason: not valid java name */
        public final /* synthetic */ long m3457nanosecondsUwyO8pc(double d) {
            return DurationKt.toDuration(d, DurationUnit.NANOSECONDS);
        }

        @Deprecated(message = "Use 'Long.seconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
        /* renamed from: seconds-UwyO8pc, reason: not valid java name */
        public final /* synthetic */ long m3466secondsUwyO8pc(long j) {
            return DurationKt.toDuration(j, DurationUnit.SECONDS);
        }

        /* renamed from: getDays-UwyO8pc, reason: not valid java name */
        private final long m3397getDaysUwyO8pc(double d) {
            return DurationKt.toDuration(d, DurationUnit.DAYS);
        }

        /* renamed from: getHours-UwyO8pc, reason: not valid java name */
        private final long m3403getHoursUwyO8pc(double d) {
            return DurationKt.toDuration(d, DurationUnit.HOURS);
        }

        /* renamed from: getMicroseconds-UwyO8pc, reason: not valid java name */
        private final long m3409getMicrosecondsUwyO8pc(double d) {
            return DurationKt.toDuration(d, DurationUnit.MICROSECONDS);
        }

        /* renamed from: getMilliseconds-UwyO8pc, reason: not valid java name */
        private final long m3417getMillisecondsUwyO8pc(long j) {
            return DurationKt.toDuration(j, DurationUnit.MILLISECONDS);
        }

        /* renamed from: getMinutes-UwyO8pc, reason: not valid java name */
        private final long m3423getMinutesUwyO8pc(long j) {
            return DurationKt.toDuration(j, DurationUnit.MINUTES);
        }

        /* renamed from: getNanoseconds-UwyO8pc, reason: not valid java name */
        private final long m3429getNanosecondsUwyO8pc(long j) {
            return DurationKt.toDuration(j, DurationUnit.NANOSECONDS);
        }

        /* renamed from: getSeconds-UwyO8pc, reason: not valid java name */
        private final long m3433getSecondsUwyO8pc(double d) {
            return DurationKt.toDuration(d, DurationUnit.SECONDS);
        }

        @Deprecated(message = "Use 'Double.days' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.days", imports = {"kotlin.time.Duration.Companion.days"}))
        /* renamed from: days-UwyO8pc, reason: not valid java name */
        public final /* synthetic */ long m3439daysUwyO8pc(double d) {
            return DurationKt.toDuration(d, DurationUnit.DAYS);
        }

        @Deprecated(message = "Use 'Double.hours' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
        /* renamed from: hours-UwyO8pc, reason: not valid java name */
        public final /* synthetic */ long m3445hoursUwyO8pc(double d) {
            return DurationKt.toDuration(d, DurationUnit.HOURS);
        }

        @Deprecated(message = "Use 'Double.microseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
        /* renamed from: microseconds-UwyO8pc, reason: not valid java name */
        public final /* synthetic */ long m3448microsecondsUwyO8pc(double d) {
            return DurationKt.toDuration(d, DurationUnit.MICROSECONDS);
        }

        @Deprecated(message = "Use 'Long.milliseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
        /* renamed from: milliseconds-UwyO8pc, reason: not valid java name */
        public final /* synthetic */ long m3453millisecondsUwyO8pc(long j) {
            return DurationKt.toDuration(j, DurationUnit.MILLISECONDS);
        }

        @Deprecated(message = "Use 'Long.minutes' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
        /* renamed from: minutes-UwyO8pc, reason: not valid java name */
        public final /* synthetic */ long m3456minutesUwyO8pc(long j) {
            return DurationKt.toDuration(j, DurationUnit.MINUTES);
        }

        @Deprecated(message = "Use 'Long.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
        /* renamed from: nanoseconds-UwyO8pc, reason: not valid java name */
        public final /* synthetic */ long m3459nanosecondsUwyO8pc(long j) {
            return DurationKt.toDuration(j, DurationUnit.NANOSECONDS);
        }

        @Deprecated(message = "Use 'Double.seconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
        /* renamed from: seconds-UwyO8pc, reason: not valid java name */
        public final /* synthetic */ long m3464secondsUwyO8pc(double d) {
            return DurationKt.toDuration(d, DurationUnit.SECONDS);
        }

        /* renamed from: getDays-UwyO8pc, reason: not valid java name */
        private final long m3398getDaysUwyO8pc(int i) {
            return DurationKt.toDuration(i, DurationUnit.DAYS);
        }

        /* renamed from: getHours-UwyO8pc, reason: not valid java name */
        private final long m3404getHoursUwyO8pc(int i) {
            return DurationKt.toDuration(i, DurationUnit.HOURS);
        }

        /* renamed from: getMicroseconds-UwyO8pc, reason: not valid java name */
        private final long m3410getMicrosecondsUwyO8pc(int i) {
            return DurationKt.toDuration(i, DurationUnit.MICROSECONDS);
        }

        /* renamed from: getMilliseconds-UwyO8pc, reason: not valid java name */
        private final long m3416getMillisecondsUwyO8pc(int i) {
            return DurationKt.toDuration(i, DurationUnit.MILLISECONDS);
        }

        /* renamed from: getMinutes-UwyO8pc, reason: not valid java name */
        private final long m3422getMinutesUwyO8pc(int i) {
            return DurationKt.toDuration(i, DurationUnit.MINUTES);
        }

        /* renamed from: getNanoseconds-UwyO8pc, reason: not valid java name */
        private final long m3428getNanosecondsUwyO8pc(int i) {
            return DurationKt.toDuration(i, DurationUnit.NANOSECONDS);
        }

        /* renamed from: getSeconds-UwyO8pc, reason: not valid java name */
        private final long m3434getSecondsUwyO8pc(int i) {
            return DurationKt.toDuration(i, DurationUnit.SECONDS);
        }

        @Deprecated(message = "Use 'Int.days' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.days", imports = {"kotlin.time.Duration.Companion.days"}))
        /* renamed from: days-UwyO8pc, reason: not valid java name */
        public final /* synthetic */ long m3440daysUwyO8pc(int i) {
            return DurationKt.toDuration(i, DurationUnit.DAYS);
        }

        @Deprecated(message = "Use 'Int.hours' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.hours", imports = {"kotlin.time.Duration.Companion.hours"}))
        /* renamed from: hours-UwyO8pc, reason: not valid java name */
        public final /* synthetic */ long m3446hoursUwyO8pc(int i) {
            return DurationKt.toDuration(i, DurationUnit.HOURS);
        }

        @Deprecated(message = "Use 'Int.microseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.microseconds", imports = {"kotlin.time.Duration.Companion.microseconds"}))
        /* renamed from: microseconds-UwyO8pc, reason: not valid java name */
        public final /* synthetic */ long m3449microsecondsUwyO8pc(int i) {
            return DurationKt.toDuration(i, DurationUnit.MICROSECONDS);
        }

        @Deprecated(message = "Use 'Int.milliseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.milliseconds", imports = {"kotlin.time.Duration.Companion.milliseconds"}))
        /* renamed from: milliseconds-UwyO8pc, reason: not valid java name */
        public final /* synthetic */ long m3452millisecondsUwyO8pc(int i) {
            return DurationKt.toDuration(i, DurationUnit.MILLISECONDS);
        }

        @Deprecated(message = "Use 'Int.minutes' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.minutes", imports = {"kotlin.time.Duration.Companion.minutes"}))
        /* renamed from: minutes-UwyO8pc, reason: not valid java name */
        public final /* synthetic */ long m3455minutesUwyO8pc(int i) {
            return DurationKt.toDuration(i, DurationUnit.MINUTES);
        }

        @Deprecated(message = "Use 'Int.nanoseconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.nanoseconds", imports = {"kotlin.time.Duration.Companion.nanoseconds"}))
        /* renamed from: nanoseconds-UwyO8pc, reason: not valid java name */
        public final /* synthetic */ long m3458nanosecondsUwyO8pc(int i) {
            return DurationKt.toDuration(i, DurationUnit.NANOSECONDS);
        }

        /* renamed from: parseIsoStringOrNull-FghU774, reason: not valid java name */
        public final Duration m3462parseIsoStringOrNullFghU774(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                return Duration.m3339boximpl(DurationKt.parseDuration(value, true));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        /* renamed from: parseOrNull-FghU774, reason: not valid java name */
        public final Duration m3463parseOrNullFghU774(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                return Duration.m3339boximpl(DurationKt.parseDuration(value, false));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        @Deprecated(message = "Use 'Int.seconds' extension property from Duration.Companion instead.", replaceWith = @ReplaceWith(expression = "value.seconds", imports = {"kotlin.time.Duration.Companion.seconds"}))
        /* renamed from: seconds-UwyO8pc, reason: not valid java name */
        public final /* synthetic */ long m3465secondsUwyO8pc(int i) {
            return DurationKt.toDuration(i, DurationUnit.SECONDS);
        }

        /* renamed from: parse-UwyO8pc, reason: not valid java name */
        public final long m3460parseUwyO8pc(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                return DurationKt.parseDuration(value, false);
            } catch (IllegalArgumentException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid duration string format: '");
                sb.append(value);
                sb.append("'.");
                throw new IllegalArgumentException(StringBuilderCache.release(sb), e);
            }
        }

        /* renamed from: parseIsoString-UwyO8pc, reason: not valid java name */
        public final long m3461parseIsoStringUwyO8pc(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            try {
                return DurationKt.parseDuration(value, true);
            } catch (IllegalArgumentException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid ISO duration string format: '");
                sb.append(value);
                sb.append("'.");
                throw new IllegalArgumentException(StringBuilderCache.release(sb), e);
            }
        }

        public final double convert(double d, DurationUnit sourceUnit, DurationUnit targetUnit) {
            Intrinsics.checkNotNullParameter(sourceUnit, "sourceUnit");
            Intrinsics.checkNotNullParameter(targetUnit, "targetUnit");
            return DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(d, sourceUnit, targetUnit);
        }
    }

    public String toString() {
        return m3390toStringimpl(this.rawValue);
    }

    static {
        m3341constructorimpl(0L);
        ZERO = 0L;
        INFINITE = DurationKt.durationOfMillis(4611686018427387903L);
        NEG_INFINITE = DurationKt.durationOfMillis(-4611686018427387903L);
    }

    public /* synthetic */ Duration(long j) {
        this.rawValue = j;
    }

    /* renamed from: getInWholeDays-impl, reason: not valid java name */
    public static final long m3356getInWholeDaysimpl(long j) {
        return m3387toLongimpl(j, DurationUnit.DAYS);
    }

    /* renamed from: getInWholeHours-impl, reason: not valid java name */
    public static final long m3357getInWholeHoursimpl(long j) {
        return m3387toLongimpl(j, DurationUnit.HOURS);
    }

    /* renamed from: getInWholeMicroseconds-impl, reason: not valid java name */
    public static final long m3358getInWholeMicrosecondsimpl(long j) {
        return m3387toLongimpl(j, DurationUnit.MICROSECONDS);
    }

    /* renamed from: getInWholeMinutes-impl, reason: not valid java name */
    public static final long m3360getInWholeMinutesimpl(long j) {
        return m3387toLongimpl(j, DurationUnit.MINUTES);
    }

    /* renamed from: getInWholeSeconds-impl, reason: not valid java name */
    public static final long m3362getInWholeSecondsimpl(long j) {
        return m3387toLongimpl(j, DurationUnit.SECONDS);
    }

    /* renamed from: isFinite-impl, reason: not valid java name */
    public static final boolean m3370isFiniteimpl(long j) {
        return !m3373isInfiniteimpl(j);
    }

    /* renamed from: compareTo-LRDsOJo, reason: not valid java name */
    public int m3395compareToLRDsOJo(long j) {
        return m3340compareToLRDsOJo(this.rawValue, j);
    }

    /* renamed from: getAbsoluteValue-UwyO8pc, reason: not valid java name */
    public static final long m3347getAbsoluteValueUwyO8pc(long j) {
        if (m3374isNegativeimpl(j)) {
            return m3394unaryMinusUwyO8pc(j);
        }
        return j;
    }

    /* renamed from: getStorageUnit-impl, reason: not valid java name */
    public static final DurationUnit m3366getStorageUnitimpl(long j) {
        if (m3372isInNanosimpl(j)) {
            return DurationUnit.NANOSECONDS;
        }
        return DurationUnit.MILLISECONDS;
    }

    /* renamed from: isInfinite-impl, reason: not valid java name */
    public static final boolean m3373isInfiniteimpl(long j) {
        if (j != INFINITE && j != NEG_INFINITE) {
            return false;
        }
        return true;
    }

    /* renamed from: unaryMinus-UwyO8pc, reason: not valid java name */
    public static final long m3394unaryMinusUwyO8pc(long j) {
        return DurationKt.durationOf(-m3368getValueimpl(j), ((int) j) & 1);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Duration duration) {
        return m3395compareToLRDsOJo(duration.m3396unboximpl());
    }

    /* renamed from: getHoursComponent-impl, reason: not valid java name */
    public static final int m3348getHoursComponentimpl(long j) {
        if (m3373isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m3357getInWholeHoursimpl(j) % 24);
    }

    /* renamed from: getInWholeMilliseconds-impl, reason: not valid java name */
    public static final long m3359getInWholeMillisecondsimpl(long j) {
        if (m3371isInMillisimpl(j) && m3370isFiniteimpl(j)) {
            return m3368getValueimpl(j);
        }
        return m3387toLongimpl(j, DurationUnit.MILLISECONDS);
    }

    /* renamed from: getMinutesComponent-impl, reason: not valid java name */
    public static final int m3363getMinutesComponentimpl(long j) {
        if (m3373isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m3360getInWholeMinutesimpl(j) % 60);
    }

    /* renamed from: getSecondsComponent-impl, reason: not valid java name */
    public static final int m3365getSecondsComponentimpl(long j) {
        if (m3373isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m3362getInWholeSecondsimpl(j) % 60);
    }

    /* renamed from: getInWholeNanoseconds-impl, reason: not valid java name */
    public static final long m3361getInWholeNanosecondsimpl(long j) {
        long jM3368getValueimpl = m3368getValueimpl(j);
        if (!m3372isInNanosimpl(j)) {
            if (jM3368getValueimpl > 9223372036854L) {
                return Long.MAX_VALUE;
            }
            if (jM3368getValueimpl < -9223372036854L) {
                return Long.MIN_VALUE;
            }
            return DurationKt.millisToNanos(jM3368getValueimpl);
        }
        return jM3368getValueimpl;
    }

    /* renamed from: getNanosecondsComponent-impl, reason: not valid java name */
    public static final int m3364getNanosecondsComponentimpl(long j) {
        long jM3368getValueimpl;
        if (m3373isInfiniteimpl(j)) {
            return 0;
        }
        if (m3371isInMillisimpl(j)) {
            jM3368getValueimpl = DurationKt.millisToNanos(m3368getValueimpl(j) % 1000);
        } else {
            jM3368getValueimpl = m3368getValueimpl(j) % 1000000000;
        }
        return (int) jM3368getValueimpl;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (r4 != false) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048 A[PHI: r5
      0x0048: PHI (r5v3 boolean) = (r5v1 boolean), (r5v0 boolean) binds: [B:27:0x0073, B:16:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    /* renamed from: toIsoString-impl, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String m3386toIsoStringimpl(long r13) {
        /*
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r7 = r13
            boolean r0 = m3374isNegativeimpl(r7)
            if (r0 == 0) goto L11
            r0 = 45
            r9.append(r0)
        L11:
            java.lang.String r0 = "PT"
            r9.append(r0)
            long r0 = m3347getAbsoluteValueUwyO8pc(r7)
            long r2 = m3357getInWholeHoursimpl(r0)
            int r6 = m3363getMinutesComponentimpl(r0)
            int r10 = m3365getSecondsComponentimpl(r0)
            int r11 = m3364getNanosecondsComponentimpl(r0)
            boolean r0 = m3373isInfiniteimpl(r7)
            if (r0 == 0) goto L35
            r2 = 9999999999999(0x9184e729fff, double:4.940656458412E-311)
        L35:
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r5 = 1
            if (r0 == 0) goto L78
            r4 = 1
        L3d:
            if (r10 != 0) goto L76
            if (r11 != 0) goto L76
            r1 = 0
        L42:
            if (r6 != 0) goto L73
            if (r1 == 0) goto L72
            if (r4 == 0) goto L60
        L48:
            r9.append(r2)
            r0 = 72
            r9.append(r0)
        L50:
            if (r5 == 0) goto L5a
            r9.append(r6)
            r0 = 77
            r9.append(r0)
        L5a:
            if (r1 != 0) goto L60
            if (r4 != 0) goto L68
            if (r5 != 0) goto L68
        L60:
            java.lang.String r13 = "S"
            r14 = 1
            r12 = 9
            m3338appendFractionalimpl(r7, r9, r10, r11, r12, r13, r14)
        L68:
            java.lang.String r1 = r9.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L72:
            r5 = 0
        L73:
            if (r4 == 0) goto L50
            goto L48
        L76:
            r1 = 1
            goto L42
        L78:
            r4 = 0
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.Duration.m3386toIsoStringimpl(long):java.lang.String");
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m3341constructorimpl(long j) {
        if (DurationJvmKt.getDurationAssertionsEnabled()) {
            if (m3372isInNanosimpl(j)) {
                long jM3368getValueimpl = m3368getValueimpl(j);
                if (-4611686018426999999L > jM3368getValueimpl || jM3368getValueimpl >= 4611686018427000000L) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(m3368getValueimpl(j));
                    sb.append(" ns is out of nanoseconds range");
                    throw new AssertionError(StringBuilderCache.release(sb));
                }
            } else {
                long jM3368getValueimpl2 = m3368getValueimpl(j);
                if (-4611686018427387903L <= jM3368getValueimpl2 && jM3368getValueimpl2 < 4611686018427387904L) {
                    long jM3368getValueimpl3 = m3368getValueimpl(j);
                    if (-4611686018426L <= jM3368getValueimpl3 && jM3368getValueimpl3 < 4611686018427L) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(m3368getValueimpl(j));
                        sb2.append(" ms is denormalized");
                        throw new AssertionError(StringBuilderCache.release(sb2));
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(m3368getValueimpl(j));
                    sb3.append(" ms is out of milliseconds range");
                    throw new AssertionError(StringBuilderCache.release(sb3));
                }
            }
        }
        return j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x006a, code lost:
    
        if (r5 == false) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0096 A[PHI: r8
      0x0096: PHI (r8v5 int) = (r8v4 int), (r8v3 int) binds: [B:46:0x0094, B:41:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: toString-impl, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m3390toStringimpl(long r19) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.time.Duration.m3390toStringimpl(long):java.lang.String");
    }

    /* renamed from: minus-LRDsOJo, reason: not valid java name */
    public static final long m3376minusLRDsOJo(long j, long j2) {
        return m3377plusLRDsOJo(j, m3394unaryMinusUwyO8pc(j2));
    }

    /* renamed from: div-LRDsOJo, reason: not valid java name */
    public static final double m3342divLRDsOJo(long j, long j2) {
        DurationUnit durationUnit = (DurationUnit) ComparisonsKt___ComparisonsJvmKt.maxOf(m3366getStorageUnitimpl(j), m3366getStorageUnitimpl(j2));
        return m3384toDoubleimpl(j, durationUnit) / m3384toDoubleimpl(j2, durationUnit);
    }

    /* renamed from: div-UwyO8pc, reason: not valid java name */
    public static final long m3343divUwyO8pc(long j, double d) {
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(d);
        if (iRoundToInt == d && iRoundToInt != 0) {
            return m3344divUwyO8pc(j, iRoundToInt);
        }
        DurationUnit durationUnitM3366getStorageUnitimpl = m3366getStorageUnitimpl(j);
        return DurationKt.toDuration(m3384toDoubleimpl(j, durationUnitM3366getStorageUnitimpl) / d, durationUnitM3366getStorageUnitimpl);
    }

    /* renamed from: times-UwyO8pc, reason: not valid java name */
    public static final long m3378timesUwyO8pc(long j, double d) {
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(d);
        if (iRoundToInt == d) {
            return m3379timesUwyO8pc(j, iRoundToInt);
        }
        DurationUnit durationUnitM3366getStorageUnitimpl = m3366getStorageUnitimpl(j);
        return DurationKt.toDuration(m3384toDoubleimpl(j, durationUnitM3366getStorageUnitimpl) * d, durationUnitM3366getStorageUnitimpl);
    }

    /* renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m3380toComponentsimpl(long j, Function2<? super Long, ? super Integer, ? extends T> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return action.invoke(Long.valueOf(m3362getInWholeSecondsimpl(j)), Integer.valueOf(m3364getNanosecondsComponentimpl(j)));
    }

    /* renamed from: toInt-impl, reason: not valid java name */
    public static final int m3385toIntimpl(long j, DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return (int) RangesKt___RangesKt.coerceIn(m3387toLongimpl(j, unit), -2147483648L, 2147483647L);
    }

    /* renamed from: compareTo-LRDsOJo, reason: not valid java name */
    public static int m3340compareToLRDsOJo(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 >= 0 && (((int) j3) & 1) != 0) {
            int i = (((int) j) & 1) - (((int) j2) & 1);
            if (m3374isNegativeimpl(j)) {
                return -i;
            }
            return i;
        }
        return Intrinsics.compare(j, j2);
    }

    /* renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m3383toComponentsimpl(long j, Function5<? super Long, ? super Integer, ? super Integer, ? super Integer, ? super Integer, ? extends T> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return action.invoke(Long.valueOf(m3356getInWholeDaysimpl(j)), Integer.valueOf(m3348getHoursComponentimpl(j)), Integer.valueOf(m3363getMinutesComponentimpl(j)), Integer.valueOf(m3365getSecondsComponentimpl(j)), Integer.valueOf(m3364getNanosecondsComponentimpl(j)));
    }

    /* renamed from: toDouble-impl, reason: not valid java name */
    public static final double m3384toDoubleimpl(long j, DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j == INFINITE) {
            return Double.POSITIVE_INFINITY;
        }
        if (j == NEG_INFINITE) {
            return Double.NEGATIVE_INFINITY;
        }
        return DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(m3368getValueimpl(j), m3366getStorageUnitimpl(j), unit);
    }

    /* renamed from: toLong-impl, reason: not valid java name */
    public static final long m3387toLongimpl(long j, DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j == INFINITE) {
            return Long.MAX_VALUE;
        }
        if (j == NEG_INFINITE) {
            return Long.MIN_VALUE;
        }
        return DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(m3368getValueimpl(j), m3366getStorageUnitimpl(j), unit);
    }

    /* renamed from: truncateTo-UwyO8pc$kotlin_stdlib, reason: not valid java name */
    public static final long m3393truncateToUwyO8pc$kotlin_stdlib(long j, DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        DurationUnit durationUnitM3366getStorageUnitimpl = m3366getStorageUnitimpl(j);
        if (unit.compareTo(durationUnitM3366getStorageUnitimpl) > 0 && !m3373isInfiniteimpl(j)) {
            return DurationKt.toDuration(m3368getValueimpl(j) - (m3368getValueimpl(j) % DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(1L, unit, durationUnitM3366getStorageUnitimpl)), durationUnitM3366getStorageUnitimpl);
        }
        return j;
    }

    /* renamed from: div-UwyO8pc, reason: not valid java name */
    public static final long m3344divUwyO8pc(long j, int i) {
        if (i == 0) {
            if (m3375isPositiveimpl(j)) {
                return INFINITE;
            }
            if (m3374isNegativeimpl(j)) {
                return NEG_INFINITE;
            }
            throw new IllegalArgumentException("Dividing zero duration by zero yields an undefined result.");
        }
        if (m3372isInNanosimpl(j)) {
            return DurationKt.durationOfNanos(m3368getValueimpl(j) / i);
        }
        if (m3373isInfiniteimpl(j)) {
            return m3379timesUwyO8pc(j, MathKt__MathJVMKt.getSign(i));
        }
        long j2 = i;
        long jM3368getValueimpl = m3368getValueimpl(j) / j2;
        if (-4611686018426L <= jM3368getValueimpl && jM3368getValueimpl < 4611686018427L) {
            return DurationKt.durationOfNanos(DurationKt.millisToNanos(jM3368getValueimpl) + (DurationKt.millisToNanos(m3368getValueimpl(j) - (jM3368getValueimpl * j2)) / j2));
        }
        return DurationKt.durationOfMillis(jM3368getValueimpl);
    }

    /* renamed from: plus-LRDsOJo, reason: not valid java name */
    public static final long m3377plusLRDsOJo(long j, long j2) {
        if (m3373isInfiniteimpl(j)) {
            if (m3370isFiniteimpl(j2) || (j2 ^ j) >= 0) {
                return j;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (m3373isInfiniteimpl(j2)) {
            return j2;
        }
        if ((((int) j) & 1) == (((int) j2) & 1)) {
            long jM3368getValueimpl = m3368getValueimpl(j) + m3368getValueimpl(j2);
            if (m3372isInNanosimpl(j)) {
                return DurationKt.durationOfNanosNormalized(jM3368getValueimpl);
            }
            return DurationKt.durationOfMillisNormalized(jM3368getValueimpl);
        }
        if (m3371isInMillisimpl(j)) {
            return m3337addValuesMixedRangesUwyO8pc(j, m3368getValueimpl(j), m3368getValueimpl(j2));
        }
        return m3337addValuesMixedRangesUwyO8pc(j, m3368getValueimpl(j2), m3368getValueimpl(j));
    }

    /* renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m3382toComponentsimpl(long j, Function4<? super Long, ? super Integer, ? super Integer, ? super Integer, ? extends T> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return action.invoke(Long.valueOf(m3357getInWholeHoursimpl(j)), Integer.valueOf(m3363getMinutesComponentimpl(j)), Integer.valueOf(m3365getSecondsComponentimpl(j)), Integer.valueOf(m3364getNanosecondsComponentimpl(j)));
    }

    /* renamed from: times-UwyO8pc, reason: not valid java name */
    public static final long m3379timesUwyO8pc(long j, int i) {
        if (m3373isInfiniteimpl(j)) {
            if (i != 0) {
                if (i <= 0) {
                    return m3394unaryMinusUwyO8pc(j);
                }
                return j;
            }
            throw new IllegalArgumentException("Multiplying infinite duration by zero yields an undefined result.");
        }
        if (i == 0) {
            return ZERO;
        }
        long jM3368getValueimpl = m3368getValueimpl(j);
        long j2 = i;
        long j3 = jM3368getValueimpl * j2;
        if (m3372isInNanosimpl(j)) {
            if (-2147483647L <= jM3368getValueimpl && jM3368getValueimpl < 2147483648L) {
                return DurationKt.durationOfNanos(j3);
            }
            if (j3 / j2 == jM3368getValueimpl) {
                return DurationKt.durationOfNanosNormalized(j3);
            }
            long jNanosToMillis = DurationKt.nanosToMillis(jM3368getValueimpl);
            long j4 = jNanosToMillis * j2;
            long jNanosToMillis2 = DurationKt.nanosToMillis((jM3368getValueimpl - DurationKt.millisToNanos(jNanosToMillis)) * j2) + j4;
            if (j4 / j2 == jNanosToMillis && (jNanosToMillis2 ^ j4) >= 0) {
                return DurationKt.durationOfMillis(RangesKt___RangesKt.coerceIn(jNanosToMillis2, (ClosedRange<Long>) new LongRange(-4611686018427387903L, 4611686018427387903L)));
            }
            if (MathKt__MathJVMKt.getSign(jM3368getValueimpl) * MathKt__MathJVMKt.getSign(i) > 0) {
                return INFINITE;
            }
            return NEG_INFINITE;
        }
        if (j3 / j2 == jM3368getValueimpl) {
            return DurationKt.durationOfMillis(RangesKt___RangesKt.coerceIn(j3, (ClosedRange<Long>) new LongRange(-4611686018427387903L, 4611686018427387903L)));
        }
        if (MathKt__MathJVMKt.getSign(jM3368getValueimpl) * MathKt__MathJVMKt.getSign(i) > 0) {
            return INFINITE;
        }
        return NEG_INFINITE;
    }

    /* renamed from: toComponents-impl, reason: not valid java name */
    public static final <T> T m3381toComponentsimpl(long j, Function3<? super Long, ? super Integer, ? super Integer, ? extends T> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return action.invoke(Long.valueOf(m3360getInWholeMinutesimpl(j)), Integer.valueOf(m3365getSecondsComponentimpl(j)), Integer.valueOf(m3364getNanosecondsComponentimpl(j)));
    }

    /* renamed from: addValuesMixedRanges-UwyO8pc, reason: not valid java name */
    public static final long m3337addValuesMixedRangesUwyO8pc(long j, long j2, long j3) {
        long jNanosToMillis = DurationKt.nanosToMillis(j3);
        long j4 = j2 + jNanosToMillis;
        if (-4611686018426L <= j4 && j4 < 4611686018427L) {
            return DurationKt.durationOfNanos(DurationKt.millisToNanos(j4) + (j3 - DurationKt.millisToNanos(jNanosToMillis)));
        }
        return DurationKt.durationOfMillis(RangesKt___RangesKt.coerceIn(j4, -4611686018427387903L, 4611686018427387903L));
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static final String m3391toStringimpl(long j, DurationUnit unit, int i) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (i >= 0) {
            double dM3384toDoubleimpl = m3384toDoubleimpl(j, unit);
            if (Double.isInfinite(dM3384toDoubleimpl)) {
                return String.valueOf(dM3384toDoubleimpl);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(DurationJvmKt.formatToExactDecimals(dM3384toDoubleimpl, RangesKt___RangesKt.coerceAtMost(i, 12)));
            sb.append(DurationUnitKt__DurationUnitKt.shortName(unit));
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("decimals must be not negative, but was ");
        sb2.append(i);
        String strRelease = StringBuilderCache.release(sb2);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    /* renamed from: toString-impl$default, reason: not valid java name */
    public static /* synthetic */ String m3392toStringimpl$default(long j, DurationUnit durationUnit, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return m3391toStringimpl(j, durationUnit, i);
    }

    /* renamed from: appendFractional-impl, reason: not valid java name */
    public static final void m3338appendFractionalimpl(long j, StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String strPadStart = StringsKt__StringsKt.padStart(String.valueOf(i2), i3, '0');
            int i4 = -1;
            int length = strPadStart.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (strPadStart.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (!z && i6 < 3) {
                sb.append((CharSequence) strPadStart, 0, i6);
            } else {
                sb.append((CharSequence) strPadStart, 0, ((i6 + 2) / 3) * 3);
            }
        }
        sb.append(str);
    }
}
