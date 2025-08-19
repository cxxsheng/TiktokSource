package kotlin.ranges;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes49.dex */
public final class ULongRange extends ULongProgression implements ClosedRange<ULong>, OpenEndRange<ULong> {
    public static final Companion Companion;
    public static final ULongRange EMPTY;

    public /* synthetic */ ULongRange(long j, long j2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2);
    }

    @Deprecated(message = "Can throw an exception when it's impossible to represent the value with ULong type, for example, when the range includes MAX_VALUE. It's recommended to use 'endInclusive' property that doesn't throw.")
    /* renamed from: getEndExclusive-s-VKNKU$annotations, reason: not valid java name */
    public static /* synthetic */ void m3252getEndExclusivesVKNKU$annotations() {
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ULongRange getEMPTY() {
            return ULongRange.EMPTY;
        }

        public Companion() {
        }
    }

    /* renamed from: getEndInclusive-s-VKNKU, reason: not valid java name */
    public long m3255getEndInclusivesVKNKU() {
        return m3249getLastsVKNKU();
    }

    /* renamed from: getStart-s-VKNKU, reason: not valid java name */
    public long m3256getStartsVKNKU() {
        return m3248getFirstsVKNKU();
    }

    @Override // kotlin.ranges.OpenEndRange
    public /* bridge */ /* synthetic */ Comparable getEndExclusive() {
        return ULong.m2034boximpl(m3254getEndExclusivesVKNKU());
    }

    @Override // kotlin.ranges.ClosedRange
    public /* bridge */ /* synthetic */ Comparable getEndInclusive() {
        return ULong.m2034boximpl(m3255getEndInclusivesVKNKU());
    }

    @Override // kotlin.ranges.ClosedRange, kotlin.ranges.OpenEndRange
    public /* bridge */ /* synthetic */ Comparable getStart() {
        return ULong.m2034boximpl(m3256getStartsVKNKU());
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        Companion = new Companion(defaultConstructorMarker);
        EMPTY = new ULongRange(-1L, 0L, defaultConstructorMarker);
    }

    @Override // kotlin.ranges.ULongProgression, kotlin.ranges.ClosedRange, kotlin.ranges.OpenEndRange
    public boolean isEmpty() {
        if (Long.compare(m3248getFirstsVKNKU() ^ Long.MIN_VALUE, m3249getLastsVKNKU() ^ Long.MIN_VALUE) > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: getEndExclusive-s-VKNKU, reason: not valid java name */
    public long m3254getEndExclusivesVKNKU() {
        if (m3249getLastsVKNKU() != -1) {
            long jM3249getLastsVKNKU = m3249getLastsVKNKU();
            long j = 1 & 4294967295L;
            ULong.m2040constructorimpl(j);
            long j2 = jM3249getLastsVKNKU + j;
            ULong.m2040constructorimpl(j2);
            return j2;
        }
        "Cannot return the exclusive upper bound of a range that includes MAX_VALUE.".toString();
        throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.");
    }

    @Override // kotlin.ranges.ULongProgression
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long jM3248getFirstsVKNKU = m3248getFirstsVKNKU();
        long jM3248getFirstsVKNKU2 = m3248getFirstsVKNKU() >>> 32;
        ULong.m2040constructorimpl(jM3248getFirstsVKNKU2);
        long j = jM3248getFirstsVKNKU ^ jM3248getFirstsVKNKU2;
        ULong.m2040constructorimpl(j);
        int i = ((int) j) * 31;
        long jM3249getLastsVKNKU = m3249getLastsVKNKU();
        long jM3249getLastsVKNKU2 = m3249getLastsVKNKU() >>> 32;
        ULong.m2040constructorimpl(jM3249getLastsVKNKU2);
        long j2 = jM3249getLastsVKNKU ^ jM3249getLastsVKNKU2;
        ULong.m2040constructorimpl(j2);
        return i + ((int) j2);
    }

    @Override // kotlin.ranges.ULongProgression
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) ULong.m2086toStringimpl(m3248getFirstsVKNKU()));
        sb.append("..");
        sb.append((Object) ULong.m2086toStringimpl(m3249getLastsVKNKU()));
        return StringBuilderCache.release(sb);
    }

    @Override // kotlin.ranges.ClosedRange, kotlin.ranges.OpenEndRange
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return m3253containsVKZWuLQ(((ULong) comparable).m2092unboximpl());
    }

    /* renamed from: contains-VKZWuLQ, reason: not valid java name */
    public boolean m3253containsVKZWuLQ(long j) {
        long j2 = j ^ Long.MIN_VALUE;
        if (Long.compare(m3248getFirstsVKNKU() ^ Long.MIN_VALUE, j2) <= 0 && Long.compare(j2, m3249getLastsVKNKU() ^ Long.MIN_VALUE) <= 0) {
            return true;
        }
        return false;
    }

    @Override // kotlin.ranges.ULongProgression
    public boolean equals(Object obj) {
        if (obj instanceof ULongRange) {
            if (!isEmpty() || !((ULongProgression) obj).isEmpty()) {
                ULongProgression uLongProgression = (ULongProgression) obj;
                if (m3248getFirstsVKNKU() == uLongProgression.m3248getFirstsVKNKU() && m3249getLastsVKNKU() == uLongProgression.m3249getLastsVKNKU()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public ULongRange(long j, long j2) {
        super(j, j2, 1L, null);
    }
}
