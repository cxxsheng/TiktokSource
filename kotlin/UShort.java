package kotlin;

import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.UIntRange;
import kotlin.ranges.URangesKt___URangesKt;

/* loaded from: classes17.dex */
public final class UShort implements Comparable<UShort> {
    public static final Companion Companion = new Companion(null);
    public final short data;

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ UShort m2141boximpl(short s) {
        return new UShort(s);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static short m2147constructorimpl(short s) {
        return s;
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m2153equalsimpl(short s, Object obj) {
        return (obj instanceof UShort) && s == ((UShort) obj).m2197unboximpl();
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2154equalsimpl0(short s, short s2) {
        return s == s2;
    }

    public static /* synthetic */ void getData$annotations() {
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m2159hashCodeimpl(short s) {
        return s;
    }

    /* renamed from: toByte-impl, reason: not valid java name */
    public static final byte m2185toByteimpl(short s) {
        return (byte) s;
    }

    /* renamed from: toInt-impl, reason: not valid java name */
    public static final int m2188toIntimpl(short s) {
        return s & 65535;
    }

    /* renamed from: toLong-impl, reason: not valid java name */
    public static final long m2189toLongimpl(short s) {
        return s & EnvExperiment.INTERVAL_MASK;
    }

    /* renamed from: toShort-impl, reason: not valid java name */
    public static final short m2190toShortimpl(short s) {
        return s;
    }

    /* renamed from: toUShort-Mh2AYeg, reason: not valid java name */
    public static final short m2195toUShortMh2AYeg(short s) {
        return s;
    }

    public boolean equals(Object obj) {
        return m2153equalsimpl(this.data, obj);
    }

    public int hashCode() {
        return m2159hashCodeimpl(this.data);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ short m2197unboximpl() {
        return this.data;
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    public String toString() {
        return m2191toStringimpl(this.data);
    }

    public /* synthetic */ UShort(short s) {
        this.data = s;
    }

    /* renamed from: dec-Mh2AYeg, reason: not valid java name */
    public static final short m2148decMh2AYeg(short s) {
        short s2 = (short) (s - 1);
        m2147constructorimpl(s2);
        return s2;
    }

    /* renamed from: inc-Mh2AYeg, reason: not valid java name */
    public static final short m2160incMh2AYeg(short s) {
        short s2 = (short) (s + 1);
        m2147constructorimpl(s2);
        return s2;
    }

    /* renamed from: inv-Mh2AYeg, reason: not valid java name */
    public static final short m2161invMh2AYeg(short s) {
        short s2 = (short) (~s);
        m2147constructorimpl(s2);
        return s2;
    }

    /* renamed from: toUByte-w2LRezQ, reason: not valid java name */
    public static final byte m2192toUBytew2LRezQ(short s) {
        byte b = (byte) s;
        UByte.m1884constructorimpl(b);
        return b;
    }

    /* renamed from: toUInt-pVg5ArA, reason: not valid java name */
    public static final int m2193toUIntpVg5ArA(short s) {
        int i = s & 65535;
        UInt.m1961constructorimpl(i);
        return i;
    }

    /* renamed from: toDouble-impl, reason: not valid java name */
    public static final double m2186toDoubleimpl(short s) {
        return UnsignedKt.uintToDouble(s & 65535);
    }

    /* renamed from: toFloat-impl, reason: not valid java name */
    public static final float m2187toFloatimpl(short s) {
        return (float) UnsignedKt.uintToDouble(s & 65535);
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m2191toStringimpl(short s) {
        return String.valueOf(s & 65535);
    }

    /* renamed from: toULong-s-VKNKU, reason: not valid java name */
    public static final long m2194toULongsVKNKU(short s) {
        long j = s & EnvExperiment.INTERVAL_MASK;
        ULong.m2040constructorimpl(j);
        return j;
    }

    /* renamed from: compareTo-xj2QHRw, reason: not valid java name */
    private int m2145compareToxj2QHRw(short s) {
        return Intrinsics.compare(m2197unboximpl() & 65535, s & 65535);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(UShort uShort) {
        return Intrinsics.compare(m2197unboximpl() & 65535, uShort.m2197unboximpl() & 65535);
    }

    /* renamed from: and-xj2QHRw, reason: not valid java name */
    public static final short m2140andxj2QHRw(short s, short s2) {
        short s3 = (short) (s & s2);
        m2147constructorimpl(s3);
        return s3;
    }

    /* renamed from: or-xj2QHRw, reason: not valid java name */
    public static final short m2170orxj2QHRw(short s, short s2) {
        short s3 = (short) (s | s2);
        m2147constructorimpl(s3);
        return s3;
    }

    /* renamed from: xor-xj2QHRw, reason: not valid java name */
    public static final short m2196xorxj2QHRw(short s, short s2) {
        short s3 = (short) (s ^ s2);
        m2147constructorimpl(s3);
        return s3;
    }

    /* renamed from: compareTo-7apg3OU, reason: not valid java name */
    public static final int m2142compareTo7apg3OU(short s, byte b) {
        return Intrinsics.compare(s & 65535, b & 255);
    }

    /* renamed from: compareTo-WZ4Q5Ns, reason: not valid java name */
    public static final int m2144compareToWZ4Q5Ns(short s, int i) {
        int i2 = s & 65535;
        UInt.m1961constructorimpl(i2);
        return Integer.compare(i2 ^ Integer.MIN_VALUE, i ^ Integer.MIN_VALUE);
    }

    /* renamed from: compareTo-xj2QHRw, reason: not valid java name */
    public static int m2146compareToxj2QHRw(short s, short s2) {
        return Intrinsics.compare(s & 65535, s2 & 65535);
    }

    /* renamed from: minus-VKZWuLQ, reason: not valid java name */
    public static final long m2163minusVKZWuLQ(short s, long j) {
        long j2 = s & EnvExperiment.INTERVAL_MASK;
        ULong.m2040constructorimpl(j2);
        long j3 = j2 - j;
        ULong.m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: minus-WZ4Q5Ns, reason: not valid java name */
    public static final int m2164minusWZ4Q5Ns(short s, int i) {
        int i2 = s & 65535;
        UInt.m1961constructorimpl(i2);
        int i3 = i2 - i;
        UInt.m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: minus-xj2QHRw, reason: not valid java name */
    public static final int m2165minusxj2QHRw(short s, short s2) {
        int i = s & 65535;
        UInt.m1961constructorimpl(i);
        int i2 = s2 & 65535;
        UInt.m1961constructorimpl(i2);
        int i3 = i - i2;
        UInt.m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: plus-VKZWuLQ, reason: not valid java name */
    public static final long m2172plusVKZWuLQ(short s, long j) {
        long j2 = s & EnvExperiment.INTERVAL_MASK;
        ULong.m2040constructorimpl(j2);
        long j3 = j2 + j;
        ULong.m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: plus-WZ4Q5Ns, reason: not valid java name */
    public static final int m2173plusWZ4Q5Ns(short s, int i) {
        int i2 = s & 65535;
        UInt.m1961constructorimpl(i2);
        int i3 = i2 + i;
        UInt.m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: plus-xj2QHRw, reason: not valid java name */
    public static final int m2174plusxj2QHRw(short s, short s2) {
        int i = s & 65535;
        UInt.m1961constructorimpl(i);
        int i2 = s2 & 65535;
        UInt.m1961constructorimpl(i2);
        int i3 = i + i2;
        UInt.m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: rangeUntil-xj2QHRw, reason: not valid java name */
    public static final UIntRange m2176rangeUntilxj2QHRw(short s, short s2) {
        int i = s & 65535;
        UInt.m1961constructorimpl(i);
        int i2 = s2 & 65535;
        UInt.m1961constructorimpl(i2);
        return URangesKt___URangesKt.m3284untilJ1ME1BU(i, i2);
    }

    /* renamed from: times-VKZWuLQ, reason: not valid java name */
    public static final long m2182timesVKZWuLQ(short s, long j) {
        long j2 = s & EnvExperiment.INTERVAL_MASK;
        ULong.m2040constructorimpl(j2);
        long j3 = j2 * j;
        ULong.m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: times-WZ4Q5Ns, reason: not valid java name */
    public static final int m2183timesWZ4Q5Ns(short s, int i) {
        int i2 = s & 65535;
        UInt.m1961constructorimpl(i2);
        int i3 = i2 * i;
        UInt.m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: times-xj2QHRw, reason: not valid java name */
    public static final int m2184timesxj2QHRw(short s, short s2) {
        int i = s & 65535;
        UInt.m1961constructorimpl(i);
        int i2 = s2 & 65535;
        UInt.m1961constructorimpl(i2);
        int i3 = i * i2;
        UInt.m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    public static final int m2143compareToVKZWuLQ(short s, long j) {
        long j2 = s & EnvExperiment.INTERVAL_MASK;
        ULong.m2040constructorimpl(j2);
        return Long.compare(j2 ^ Long.MIN_VALUE, j ^ Long.MIN_VALUE);
    }

    /* renamed from: div-7apg3OU, reason: not valid java name */
    public static final int m2149div7apg3OU(short s, byte b) {
        int i = s & 65535;
        UInt.m1961constructorimpl(i);
        int i2 = b & 255;
        UInt.m1961constructorimpl(i2);
        return (int) ((i & 4294967295L) / (i2 & 4294967295L));
    }

    /* renamed from: div-WZ4Q5Ns, reason: not valid java name */
    public static final int m2151divWZ4Q5Ns(short s, int i) {
        int i2 = s & 65535;
        UInt.m1961constructorimpl(i2);
        return (int) ((i2 & 4294967295L) / (i & 4294967295L));
    }

    /* renamed from: div-xj2QHRw, reason: not valid java name */
    public static final int m2152divxj2QHRw(short s, short s2) {
        int i = s & 65535;
        UInt.m1961constructorimpl(i);
        int i2 = s2 & 65535;
        UInt.m1961constructorimpl(i2);
        return (int) ((i & 4294967295L) / (i2 & 4294967295L));
    }

    /* renamed from: floorDiv-7apg3OU, reason: not valid java name */
    public static final int m2155floorDiv7apg3OU(short s, byte b) {
        int i = s & 65535;
        UInt.m1961constructorimpl(i);
        int i2 = b & 255;
        UInt.m1961constructorimpl(i2);
        return (int) ((i & 4294967295L) / (i2 & 4294967295L));
    }

    /* renamed from: floorDiv-WZ4Q5Ns, reason: not valid java name */
    public static final int m2157floorDivWZ4Q5Ns(short s, int i) {
        int i2 = s & 65535;
        UInt.m1961constructorimpl(i2);
        return (int) ((i2 & 4294967295L) / (i & 4294967295L));
    }

    /* renamed from: floorDiv-xj2QHRw, reason: not valid java name */
    public static final int m2158floorDivxj2QHRw(short s, short s2) {
        int i = s & 65535;
        UInt.m1961constructorimpl(i);
        int i2 = s2 & 65535;
        UInt.m1961constructorimpl(i2);
        return (int) ((i & 4294967295L) / (i2 & 4294967295L));
    }

    /* renamed from: minus-7apg3OU, reason: not valid java name */
    public static final int m2162minus7apg3OU(short s, byte b) {
        int i = s & 65535;
        UInt.m1961constructorimpl(i);
        int i2 = b & 255;
        UInt.m1961constructorimpl(i2);
        int i3 = i - i2;
        UInt.m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: mod-7apg3OU, reason: not valid java name */
    public static final byte m2166mod7apg3OU(short s, byte b) {
        UInt.m1961constructorimpl(s & 65535);
        UInt.m1961constructorimpl(b & 255);
        byte b2 = (byte) ((r4 & 4294967295L) % (r0 & 4294967295L));
        UByte.m1884constructorimpl(b2);
        return b2;
    }

    /* renamed from: mod-WZ4Q5Ns, reason: not valid java name */
    public static final int m2168modWZ4Q5Ns(short s, int i) {
        int i2 = s & 65535;
        UInt.m1961constructorimpl(i2);
        return (int) ((i2 & 4294967295L) % (i & 4294967295L));
    }

    /* renamed from: mod-xj2QHRw, reason: not valid java name */
    public static final short m2169modxj2QHRw(short s, short s2) {
        UInt.m1961constructorimpl(s & 65535);
        UInt.m1961constructorimpl(s2 & 65535);
        short s3 = (short) ((r5 & 4294967295L) % (r6 & 4294967295L));
        m2147constructorimpl(s3);
        return s3;
    }

    /* renamed from: plus-7apg3OU, reason: not valid java name */
    public static final int m2171plus7apg3OU(short s, byte b) {
        int i = s & 65535;
        UInt.m1961constructorimpl(i);
        int i2 = b & 255;
        UInt.m1961constructorimpl(i2);
        int i3 = i + i2;
        UInt.m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: rangeTo-xj2QHRw, reason: not valid java name */
    public static final UIntRange m2175rangeToxj2QHRw(short s, short s2) {
        int i = s & 65535;
        UInt.m1961constructorimpl(i);
        int i2 = s2 & 65535;
        UInt.m1961constructorimpl(i2);
        return new UIntRange(i, i2, null);
    }

    /* renamed from: rem-7apg3OU, reason: not valid java name */
    public static final int m2177rem7apg3OU(short s, byte b) {
        int i = s & 65535;
        UInt.m1961constructorimpl(i);
        int i2 = b & 255;
        UInt.m1961constructorimpl(i2);
        return (int) ((i & 4294967295L) % (i2 & 4294967295L));
    }

    /* renamed from: rem-WZ4Q5Ns, reason: not valid java name */
    public static final int m2179remWZ4Q5Ns(short s, int i) {
        int i2 = s & 65535;
        UInt.m1961constructorimpl(i2);
        return (int) ((i2 & 4294967295L) % (i & 4294967295L));
    }

    /* renamed from: rem-xj2QHRw, reason: not valid java name */
    public static final int m2180remxj2QHRw(short s, short s2) {
        int i = s & 65535;
        UInt.m1961constructorimpl(i);
        int i2 = s2 & 65535;
        UInt.m1961constructorimpl(i2);
        return (int) ((i & 4294967295L) % (i2 & 4294967295L));
    }

    /* renamed from: times-7apg3OU, reason: not valid java name */
    public static final int m2181times7apg3OU(short s, byte b) {
        int i = s & 65535;
        UInt.m1961constructorimpl(i);
        int i2 = b & 255;
        UInt.m1961constructorimpl(i2);
        int i3 = i * i2;
        UInt.m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: div-VKZWuLQ, reason: not valid java name */
    public static final long m2150divVKZWuLQ(short s, long j) {
        long j2 = s & EnvExperiment.INTERVAL_MASK;
        ULong.m2040constructorimpl(j2);
        if (j < 0) {
            if ((j2 ^ Long.MIN_VALUE) < (j ^ Long.MIN_VALUE)) {
                return 0L;
            }
            return 1L;
        }
        if (j2 >= 0) {
            return j2 / j;
        }
        int i = 1;
        long j3 = ((j2 >>> 1) / j) << 1;
        if (((j2 - (j3 * j)) ^ Long.MIN_VALUE) < (j ^ Long.MIN_VALUE)) {
            i = 0;
        }
        return j3 + i;
    }

    /* renamed from: floorDiv-VKZWuLQ, reason: not valid java name */
    public static final long m2156floorDivVKZWuLQ(short s, long j) {
        long j2 = s & EnvExperiment.INTERVAL_MASK;
        ULong.m2040constructorimpl(j2);
        if (j < 0) {
            if ((j2 ^ Long.MIN_VALUE) < (j ^ Long.MIN_VALUE)) {
                return 0L;
            }
            return 1L;
        }
        if (j2 >= 0) {
            return j2 / j;
        }
        int i = 1;
        long j3 = ((j2 >>> 1) / j) << 1;
        if (((j2 - (j3 * j)) ^ Long.MIN_VALUE) < (j ^ Long.MIN_VALUE)) {
            i = 0;
        }
        return j3 + i;
    }

    /* renamed from: mod-VKZWuLQ, reason: not valid java name */
    public static final long m2167modVKZWuLQ(short s, long j) {
        long j2 = s & EnvExperiment.INTERVAL_MASK;
        ULong.m2040constructorimpl(j2);
        if (j < 0) {
            if ((j2 ^ Long.MIN_VALUE) < (Long.MIN_VALUE ^ j)) {
                return j2;
            }
        } else {
            if (j2 >= 0) {
                return j2 % j;
            }
            j2 -= (((j2 >>> 1) / j) << 1) * j;
            if ((j2 ^ Long.MIN_VALUE) < (Long.MIN_VALUE ^ j)) {
                j = 0;
            }
        }
        return j2 - j;
    }

    /* renamed from: rem-VKZWuLQ, reason: not valid java name */
    public static final long m2178remVKZWuLQ(short s, long j) {
        long j2 = s & EnvExperiment.INTERVAL_MASK;
        ULong.m2040constructorimpl(j2);
        if (j < 0) {
            if ((j2 ^ Long.MIN_VALUE) < (Long.MIN_VALUE ^ j)) {
                return j2;
            }
        } else {
            if (j2 >= 0) {
                return j2 % j;
            }
            j2 -= (((j2 >>> 1) / j) << 1) * j;
            if ((j2 ^ Long.MIN_VALUE) < (Long.MIN_VALUE ^ j)) {
                j = 0;
            }
        }
        return j2 - j;
    }
}
