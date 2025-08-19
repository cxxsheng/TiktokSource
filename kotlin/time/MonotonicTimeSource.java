package kotlin.time;

import kotlin.time.TimeSource;

/* loaded from: classes47.dex */
public final class MonotonicTimeSource implements TimeSource.WithComparableMarks {
    public static final MonotonicTimeSource INSTANCE = new MonotonicTimeSource();
    public static final long zero = System.nanoTime();

    public String toString() {
        return "TimeSource(System.nanoTime())";
    }

    private final long read() {
        return System.nanoTime() - zero;
    }

    /* renamed from: markNow-z9LOYto, reason: not valid java name */
    public long m3475markNowz9LOYto() {
        long j = read();
        TimeSource.Monotonic.ValueTimeMark.m3484constructorimpl(j);
        return j;
    }

    @Override // kotlin.time.TimeSource
    public /* bridge */ /* synthetic */ TimeMark markNow() {
        return TimeSource.Monotonic.ValueTimeMark.m3481boximpl(m3475markNowz9LOYto());
    }

    @Override // kotlin.time.TimeSource.WithComparableMarks, kotlin.time.TimeSource
    public /* bridge */ /* synthetic */ ComparableTimeMark markNow() {
        return TimeSource.Monotonic.ValueTimeMark.m3481boximpl(m3475markNowz9LOYto());
    }

    /* renamed from: elapsedFrom-6eNON_k, reason: not valid java name */
    public final long m3474elapsedFrom6eNON_k(long j) {
        return LongSaturatedMathKt.saturatingDiff(read(), j, DurationUnit.NANOSECONDS);
    }

    /* renamed from: differenceBetween-fRLX17w, reason: not valid java name */
    public final long m3473differenceBetweenfRLX17w(long j, long j2) {
        return LongSaturatedMathKt.saturatingOriginsDiff(j, j2, DurationUnit.NANOSECONDS);
    }

    /* renamed from: adjustReading-6QKq23U, reason: not valid java name */
    public final long m3472adjustReading6QKq23U(long j, long j2) {
        long jM3470saturatingAddNuflL3o = LongSaturatedMathKt.m3470saturatingAddNuflL3o(j, DurationUnit.NANOSECONDS, j2);
        TimeSource.Monotonic.ValueTimeMark.m3484constructorimpl(jM3470saturatingAddNuflL3o);
        return jM3470saturatingAddNuflL3o;
    }
}
