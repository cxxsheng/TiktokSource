package kotlin.ranges;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.UInt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes49.dex */
public final class UIntRange extends UIntProgression implements ClosedRange<UInt>, OpenEndRange<UInt> {
    public static final Companion Companion;
    public static final UIntRange EMPTY;

    public /* synthetic */ UIntRange(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2);
    }

    @Deprecated(message = "Can throw an exception when it's impossible to represent the value with UInt type, for example, when the range includes MAX_VALUE. It's recommended to use 'endInclusive' property that doesn't throw.")
    /* renamed from: getEndExclusive-pVg5ArA$annotations, reason: not valid java name */
    public static /* synthetic */ void m3243getEndExclusivepVg5ArA$annotations() {
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UIntRange getEMPTY() {
            return UIntRange.EMPTY;
        }

        public Companion() {
        }
    }

    /* renamed from: getEndInclusive-pVg5ArA, reason: not valid java name */
    public int m3246getEndInclusivepVg5ArA() {
        return m3240getLastpVg5ArA();
    }

    /* renamed from: getStart-pVg5ArA, reason: not valid java name */
    public int m3247getStartpVg5ArA() {
        return m3239getFirstpVg5ArA();
    }

    @Override // kotlin.ranges.OpenEndRange
    public /* bridge */ /* synthetic */ Comparable getEndExclusive() {
        return UInt.m1955boximpl(m3245getEndExclusivepVg5ArA());
    }

    @Override // kotlin.ranges.ClosedRange
    public /* bridge */ /* synthetic */ Comparable getEndInclusive() {
        return UInt.m1955boximpl(m3246getEndInclusivepVg5ArA());
    }

    @Override // kotlin.ranges.ClosedRange, kotlin.ranges.OpenEndRange
    public /* bridge */ /* synthetic */ Comparable getStart() {
        return UInt.m1955boximpl(m3247getStartpVg5ArA());
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        Companion = new Companion(defaultConstructorMarker);
        EMPTY = new UIntRange(-1, 0, defaultConstructorMarker);
    }

    /* renamed from: getEndExclusive-pVg5ArA, reason: not valid java name */
    public int m3245getEndExclusivepVg5ArA() {
        if (m3240getLastpVg5ArA() != -1) {
            int iM3240getLastpVg5ArA = m3240getLastpVg5ArA() + 1;
            UInt.m1961constructorimpl(iM3240getLastpVg5ArA);
            return iM3240getLastpVg5ArA;
        }
        "Cannot return the exclusive upper bound of a range that includes MAX_VALUE.".toString();
        throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.");
    }

    @Override // kotlin.ranges.UIntProgression
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (m3239getFirstpVg5ArA() * 31) + m3240getLastpVg5ArA();
    }

    @Override // kotlin.ranges.UIntProgression, kotlin.ranges.ClosedRange, kotlin.ranges.OpenEndRange
    public boolean isEmpty() {
        if (Integer.compare(m3239getFirstpVg5ArA() ^ Integer.MIN_VALUE, m3240getLastpVg5ArA() ^ Integer.MIN_VALUE) > 0) {
            return true;
        }
        return false;
    }

    @Override // kotlin.ranges.UIntProgression
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) UInt.m2007toStringimpl(m3239getFirstpVg5ArA()));
        sb.append("..");
        sb.append((Object) UInt.m2007toStringimpl(m3240getLastpVg5ArA()));
        return StringBuilderCache.release(sb);
    }

    @Override // kotlin.ranges.ClosedRange, kotlin.ranges.OpenEndRange
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return m3244containsWZ4Q5Ns(((UInt) comparable).m2013unboximpl());
    }

    /* renamed from: contains-WZ4Q5Ns, reason: not valid java name */
    public boolean m3244containsWZ4Q5Ns(int i) {
        int i2 = i ^ Integer.MIN_VALUE;
        if (Integer.compare(m3239getFirstpVg5ArA() ^ Integer.MIN_VALUE, i2) <= 0 && Integer.compare(i2, m3240getLastpVg5ArA() ^ Integer.MIN_VALUE) <= 0) {
            return true;
        }
        return false;
    }

    @Override // kotlin.ranges.UIntProgression
    public boolean equals(Object obj) {
        if (obj instanceof UIntRange) {
            if (!isEmpty() || !((UIntProgression) obj).isEmpty()) {
                UIntProgression uIntProgression = (UIntProgression) obj;
                if (m3239getFirstpVg5ArA() == uIntProgression.m3239getFirstpVg5ArA() && m3240getLastpVg5ArA() == uIntProgression.m3240getLastpVg5ArA()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public UIntRange(int i, int i2) {
        super(i, i2, 1, null);
    }
}
