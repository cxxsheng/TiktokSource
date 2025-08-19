package kotlin.time;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.ComparableTimeMark;

/* loaded from: classes6.dex */
public interface TimeSource {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    /* loaded from: classes47.dex */
    public interface WithComparableMarks extends TimeSource {
        @Override // kotlin.time.TimeSource
        ComparableTimeMark markNow();
    }

    TimeMark markNow();

    /* loaded from: classes47.dex */
    public static final class Monotonic implements WithComparableMarks {
        public static final Monotonic INSTANCE = new Monotonic();

        public static final class ValueTimeMark implements ComparableTimeMark {
            public final long reading;

            /* renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ ValueTimeMark m3481boximpl(long j) {
                return new ValueTimeMark(j);
            }

            /* renamed from: constructor-impl, reason: not valid java name */
            public static long m3484constructorimpl(long j) {
                return j;
            }

            /* renamed from: equals-impl, reason: not valid java name */
            public static boolean m3486equalsimpl(long j, Object obj) {
                return (obj instanceof ValueTimeMark) && j == ((ValueTimeMark) obj).m3498unboximpl();
            }

            /* renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m3487equalsimpl0(long j, long j2) {
                return j == j2;
            }

            /* renamed from: hashCode-impl, reason: not valid java name */
            public static int m3490hashCodeimpl(long j) {
                return (int) (j ^ (j >>> 32));
            }

            /* renamed from: toString-impl, reason: not valid java name */
            public static String m3495toStringimpl(long j) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ValueTimeMark(reading=");
                sb.append(j);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            @Override // kotlin.time.ComparableTimeMark
            public boolean equals(Object obj) {
                return m3486equalsimpl(this.reading, obj);
            }

            @Override // kotlin.time.ComparableTimeMark
            public int hashCode() {
                return m3490hashCodeimpl(this.reading);
            }

            public String toString() {
                return m3495toStringimpl(this.reading);
            }

            /* renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ long m3498unboximpl() {
                return this.reading;
            }

            @Override // kotlin.time.TimeMark
            /* renamed from: elapsedNow-UwyO8pc */
            public long mo3331elapsedNowUwyO8pc() {
                return m3485elapsedNowUwyO8pc(this.reading);
            }

            @Override // kotlin.time.TimeMark
            public boolean hasNotPassedNow() {
                return m3488hasNotPassedNowimpl(this.reading);
            }

            @Override // kotlin.time.TimeMark
            public boolean hasPassedNow() {
                return m3489hasPassedNowimpl(this.reading);
            }

            public /* synthetic */ ValueTimeMark(long j) {
                this.reading = j;
            }

            @Override // java.lang.Comparable
            public int compareTo(ComparableTimeMark comparableTimeMark) {
                return ComparableTimeMark.DefaultImpls.compareTo(this, comparableTimeMark);
            }

            /* renamed from: minus-LRDsOJo, reason: not valid java name */
            public long m3496minusLRDsOJo(long j) {
                return m3492minusLRDsOJo(this.reading, j);
            }

            /* renamed from: plus-LRDsOJo, reason: not valid java name */
            public long m3497plusLRDsOJo(long j) {
                return m3494plusLRDsOJo(this.reading, j);
            }

            /* renamed from: elapsedNow-UwyO8pc, reason: not valid java name */
            public static long m3485elapsedNowUwyO8pc(long j) {
                return MonotonicTimeSource.INSTANCE.m3474elapsedFrom6eNON_k(j);
            }

            /* renamed from: hasNotPassedNow-impl, reason: not valid java name */
            public static boolean m3488hasNotPassedNowimpl(long j) {
                return Duration.m3374isNegativeimpl(m3485elapsedNowUwyO8pc(j));
            }

            /* renamed from: hasPassedNow-impl, reason: not valid java name */
            public static boolean m3489hasPassedNowimpl(long j) {
                return !Duration.m3374isNegativeimpl(m3485elapsedNowUwyO8pc(j));
            }

            @Override // kotlin.time.TimeMark
            /* renamed from: minus-LRDsOJo */
            public /* bridge */ /* synthetic */ TimeMark mo3332minusLRDsOJo(long j) {
                return m3481boximpl(m3496minusLRDsOJo(j));
            }

            @Override // kotlin.time.ComparableTimeMark
            /* renamed from: minus-UwyO8pc */
            public long mo3333minusUwyO8pc(ComparableTimeMark other) {
                Intrinsics.checkNotNullParameter(other, "other");
                return m3493minusUwyO8pc(this.reading, other);
            }

            @Override // kotlin.time.TimeMark
            /* renamed from: plus-LRDsOJo */
            public /* bridge */ /* synthetic */ TimeMark mo3334plusLRDsOJo(long j) {
                return m3481boximpl(m3497plusLRDsOJo(j));
            }

            @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
            /* renamed from: minus-LRDsOJo */
            public /* bridge */ /* synthetic */ ComparableTimeMark mo3332minusLRDsOJo(long j) {
                return m3481boximpl(m3496minusLRDsOJo(j));
            }

            @Override // kotlin.time.ComparableTimeMark, kotlin.time.TimeMark
            /* renamed from: plus-LRDsOJo */
            public /* bridge */ /* synthetic */ ComparableTimeMark mo3334plusLRDsOJo(long j) {
                return m3481boximpl(m3497plusLRDsOJo(j));
            }

            /* renamed from: minus-6eNON_k, reason: not valid java name */
            public static final long m3491minus6eNON_k(long j, long j2) {
                return MonotonicTimeSource.INSTANCE.m3473differenceBetweenfRLX17w(j, j2);
            }

            /* renamed from: compareTo-6eNON_k, reason: not valid java name */
            public static final int m3482compareTo6eNON_k(long j, long j2) {
                return Duration.m3340compareToLRDsOJo(m3491minus6eNON_k(j, j2), Duration.Companion.m3444getZEROUwyO8pc());
            }

            /* renamed from: compareTo-impl, reason: not valid java name */
            public static int m3483compareToimpl(long j, ComparableTimeMark other) {
                Intrinsics.checkNotNullParameter(other, "other");
                return m3481boximpl(j).compareTo(other);
            }

            /* renamed from: minus-LRDsOJo, reason: not valid java name */
            public static long m3492minusLRDsOJo(long j, long j2) {
                return MonotonicTimeSource.INSTANCE.m3472adjustReading6QKq23U(j, Duration.m3394unaryMinusUwyO8pc(j2));
            }

            /* renamed from: minus-UwyO8pc, reason: not valid java name */
            public static long m3493minusUwyO8pc(long j, ComparableTimeMark other) {
                Intrinsics.checkNotNullParameter(other, "other");
                if (other instanceof ValueTimeMark) {
                    return m3491minus6eNON_k(j, ((ValueTimeMark) other).m3498unboximpl());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Subtracting or comparing time marks from different time sources is not possible: ");
                sb.append((Object) m3495toStringimpl(j));
                sb.append(" and ");
                sb.append(other);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }

            /* renamed from: plus-LRDsOJo, reason: not valid java name */
            public static long m3494plusLRDsOJo(long j, long j2) {
                return MonotonicTimeSource.INSTANCE.m3472adjustReading6QKq23U(j, j2);
            }
        }

        /* renamed from: markNow-z9LOYto, reason: not valid java name */
        public long m3480markNowz9LOYto() {
            return MonotonicTimeSource.INSTANCE.m3475markNowz9LOYto();
        }

        public String toString() {
            return MonotonicTimeSource.INSTANCE.toString();
        }

        @Override // kotlin.time.TimeSource
        public /* bridge */ /* synthetic */ TimeMark markNow() {
            return ValueTimeMark.m3481boximpl(m3480markNowz9LOYto());
        }

        @Override // kotlin.time.TimeSource.WithComparableMarks, kotlin.time.TimeSource
        public /* bridge */ /* synthetic */ ComparableTimeMark markNow() {
            return ValueTimeMark.m3481boximpl(m3480markNowz9LOYto());
        }
    }
}
