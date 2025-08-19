package kotlin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.UIntRange;
import kotlin.ranges.URangesKt___URangesKt;

/* loaded from: classes17.dex */
public final class UInt implements Comparable<UInt> {
    public static final Companion Companion = new Companion(null);
    public final int data;

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ UInt m1955boximpl(int i) {
        return new UInt(i);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static int m1961constructorimpl(int i) {
        return i;
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m1967equalsimpl(int i, Object obj) {
        return (obj instanceof UInt) && i == ((UInt) obj).m2013unboximpl();
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1968equalsimpl0(int i, int i2) {
        return i == i2;
    }

    public static /* synthetic */ void getData$annotations() {
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m1973hashCodeimpl(int i) {
        return i;
    }

    /* renamed from: toByte-impl, reason: not valid java name */
    public static final byte m2001toByteimpl(int i) {
        return (byte) i;
    }

    /* renamed from: toInt-impl, reason: not valid java name */
    public static final int m2004toIntimpl(int i) {
        return i;
    }

    /* renamed from: toLong-impl, reason: not valid java name */
    public static final long m2005toLongimpl(int i) {
        return i & 4294967295L;
    }

    /* renamed from: toShort-impl, reason: not valid java name */
    public static final short m2006toShortimpl(int i) {
        return (short) i;
    }

    /* renamed from: toUInt-pVg5ArA, reason: not valid java name */
    public static final int m2009toUIntpVg5ArA(int i) {
        return i;
    }

    public boolean equals(Object obj) {
        return m1967equalsimpl(this.data, obj);
    }

    public int hashCode() {
        int i = this.data;
        m1973hashCodeimpl(i);
        return i;
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2013unboximpl() {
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
        return m2007toStringimpl(this.data);
    }

    public /* synthetic */ UInt(int i) {
        this.data = i;
    }

    /* renamed from: dec-pVg5ArA, reason: not valid java name */
    public static final int m1962decpVg5ArA(int i) {
        int i2 = i - 1;
        m1961constructorimpl(i2);
        return i2;
    }

    /* renamed from: inc-pVg5ArA, reason: not valid java name */
    public static final int m1974incpVg5ArA(int i) {
        int i2 = i + 1;
        m1961constructorimpl(i2);
        return i2;
    }

    /* renamed from: inv-pVg5ArA, reason: not valid java name */
    public static final int m1975invpVg5ArA(int i) {
        int i2 = ~i;
        m1961constructorimpl(i2);
        return i2;
    }

    /* renamed from: toDouble-impl, reason: not valid java name */
    public static final double m2002toDoubleimpl(int i) {
        return UnsignedKt.uintToDouble(i);
    }

    /* renamed from: toFloat-impl, reason: not valid java name */
    public static final float m2003toFloatimpl(int i) {
        return (float) UnsignedKt.uintToDouble(i);
    }

    /* renamed from: toUByte-w2LRezQ, reason: not valid java name */
    public static final byte m2008toUBytew2LRezQ(int i) {
        byte b = (byte) i;
        UByte.m1884constructorimpl(b);
        return b;
    }

    /* renamed from: toUShort-Mh2AYeg, reason: not valid java name */
    public static final short m2011toUShortMh2AYeg(int i) {
        short s = (short) i;
        UShort.m2147constructorimpl(s);
        return s;
    }

    /* renamed from: compareTo-WZ4Q5Ns, reason: not valid java name */
    private int m1958compareToWZ4Q5Ns(int i) {
        return UnsignedKt.uintCompare(m2013unboximpl(), i);
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m2007toStringimpl(int i) {
        return String.valueOf(i & 4294967295L);
    }

    /* renamed from: toULong-s-VKNKU, reason: not valid java name */
    public static final long m2010toULongsVKNKU(int i) {
        long j = i & 4294967295L;
        ULong.m2040constructorimpl(j);
        return j;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(UInt uInt) {
        return UnsignedKt.uintCompare(m2013unboximpl(), uInt.m2013unboximpl());
    }

    /* renamed from: and-WZ4Q5Ns, reason: not valid java name */
    public static final int m1954andWZ4Q5Ns(int i, int i2) {
        int i3 = i & i2;
        m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: compareTo-WZ4Q5Ns, reason: not valid java name */
    public static int m1959compareToWZ4Q5Ns(int i, int i2) {
        return UnsignedKt.uintCompare(i, i2);
    }

    /* renamed from: div-WZ4Q5Ns, reason: not valid java name */
    public static final int m1965divWZ4Q5Ns(int i, int i2) {
        return UnsignedKt.m2217uintDivideJ1ME1BU(i, i2);
    }

    /* renamed from: minus-WZ4Q5Ns, reason: not valid java name */
    public static final int m1978minusWZ4Q5Ns(int i, int i2) {
        int i3 = i - i2;
        m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: or-WZ4Q5Ns, reason: not valid java name */
    public static final int m1984orWZ4Q5Ns(int i, int i2) {
        int i3 = i | i2;
        m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: plus-WZ4Q5Ns, reason: not valid java name */
    public static final int m1987plusWZ4Q5Ns(int i, int i2) {
        int i3 = i + i2;
        m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: rangeTo-WZ4Q5Ns, reason: not valid java name */
    public static final UIntRange m1989rangeToWZ4Q5Ns(int i, int i2) {
        return new UIntRange(i, i2, null);
    }

    /* renamed from: rangeUntil-WZ4Q5Ns, reason: not valid java name */
    public static final UIntRange m1990rangeUntilWZ4Q5Ns(int i, int i2) {
        return URangesKt___URangesKt.m3284untilJ1ME1BU(i, i2);
    }

    /* renamed from: rem-WZ4Q5Ns, reason: not valid java name */
    public static final int m1993remWZ4Q5Ns(int i, int i2) {
        return UnsignedKt.m2218uintRemainderJ1ME1BU(i, i2);
    }

    /* renamed from: shl-pVg5ArA, reason: not valid java name */
    public static final int m1995shlpVg5ArA(int i, int i2) {
        int i3 = i << i2;
        m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: shr-pVg5ArA, reason: not valid java name */
    public static final int m1996shrpVg5ArA(int i, int i2) {
        int i3 = i >>> i2;
        m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: times-WZ4Q5Ns, reason: not valid java name */
    public static final int m1999timesWZ4Q5Ns(int i, int i2) {
        int i3 = i * i2;
        m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: xor-WZ4Q5Ns, reason: not valid java name */
    public static final int m2012xorWZ4Q5Ns(int i, int i2) {
        int i3 = i ^ i2;
        m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: compareTo-7apg3OU, reason: not valid java name */
    public static final int m1956compareTo7apg3OU(int i, byte b) {
        int i2 = b & 255;
        m1961constructorimpl(i2);
        return Integer.compare(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE);
    }

    /* renamed from: compareTo-xj2QHRw, reason: not valid java name */
    public static final int m1960compareToxj2QHRw(int i, short s) {
        int i2 = s & 65535;
        m1961constructorimpl(i2);
        return Integer.compare(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE);
    }

    /* renamed from: floorDiv-WZ4Q5Ns, reason: not valid java name */
    public static final int m1971floorDivWZ4Q5Ns(int i, int i2) {
        return (int) ((i & 4294967295L) / (i2 & 4294967295L));
    }

    /* renamed from: minus-7apg3OU, reason: not valid java name */
    public static final int m1976minus7apg3OU(int i, byte b) {
        int i2 = b & 255;
        m1961constructorimpl(i2);
        int i3 = i - i2;
        m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: minus-VKZWuLQ, reason: not valid java name */
    public static final long m1977minusVKZWuLQ(int i, long j) {
        long j2 = i & 4294967295L;
        ULong.m2040constructorimpl(j2);
        long j3 = j2 - j;
        ULong.m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: minus-xj2QHRw, reason: not valid java name */
    public static final int m1979minusxj2QHRw(int i, short s) {
        int i2 = s & 65535;
        m1961constructorimpl(i2);
        int i3 = i - i2;
        m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: mod-WZ4Q5Ns, reason: not valid java name */
    public static final int m1982modWZ4Q5Ns(int i, int i2) {
        return (int) ((i & 4294967295L) % (i2 & 4294967295L));
    }

    /* renamed from: plus-7apg3OU, reason: not valid java name */
    public static final int m1985plus7apg3OU(int i, byte b) {
        int i2 = b & 255;
        m1961constructorimpl(i2);
        int i3 = i + i2;
        m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: plus-VKZWuLQ, reason: not valid java name */
    public static final long m1986plusVKZWuLQ(int i, long j) {
        long j2 = i & 4294967295L;
        ULong.m2040constructorimpl(j2);
        long j3 = j2 + j;
        ULong.m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: plus-xj2QHRw, reason: not valid java name */
    public static final int m1988plusxj2QHRw(int i, short s) {
        int i2 = s & 65535;
        m1961constructorimpl(i2);
        int i3 = i + i2;
        m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: times-7apg3OU, reason: not valid java name */
    public static final int m1997times7apg3OU(int i, byte b) {
        int i2 = b & 255;
        m1961constructorimpl(i2);
        int i3 = i * i2;
        m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: times-VKZWuLQ, reason: not valid java name */
    public static final long m1998timesVKZWuLQ(int i, long j) {
        long j2 = i & 4294967295L;
        ULong.m2040constructorimpl(j2);
        long j3 = j2 * j;
        ULong.m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: times-xj2QHRw, reason: not valid java name */
    public static final int m2000timesxj2QHRw(int i, short s) {
        int i2 = s & 65535;
        m1961constructorimpl(i2);
        int i3 = i * i2;
        m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    public static final int m1957compareToVKZWuLQ(int i, long j) {
        long j2 = i & 4294967295L;
        ULong.m2040constructorimpl(j2);
        return Long.compare(j2 ^ Long.MIN_VALUE, j ^ Long.MIN_VALUE);
    }

    /* renamed from: div-7apg3OU, reason: not valid java name */
    public static final int m1963div7apg3OU(int i, byte b) {
        int i2 = b & 255;
        m1961constructorimpl(i2);
        return (int) ((i & 4294967295L) / (i2 & 4294967295L));
    }

    /* renamed from: div-xj2QHRw, reason: not valid java name */
    public static final int m1966divxj2QHRw(int i, short s) {
        int i2 = s & 65535;
        m1961constructorimpl(i2);
        return (int) ((i & 4294967295L) / (i2 & 4294967295L));
    }

    /* renamed from: floorDiv-7apg3OU, reason: not valid java name */
    public static final int m1969floorDiv7apg3OU(int i, byte b) {
        int i2 = b & 255;
        m1961constructorimpl(i2);
        return (int) ((i & 4294967295L) / (i2 & 4294967295L));
    }

    /* renamed from: floorDiv-xj2QHRw, reason: not valid java name */
    public static final int m1972floorDivxj2QHRw(int i, short s) {
        int i2 = s & 65535;
        m1961constructorimpl(i2);
        return (int) ((i & 4294967295L) / (i2 & 4294967295L));
    }

    /* renamed from: mod-7apg3OU, reason: not valid java name */
    public static final byte m1980mod7apg3OU(int i, byte b) {
        m1961constructorimpl(b & 255);
        byte b2 = (byte) ((i & 4294967295L) % (r0 & 4294967295L));
        UByte.m1884constructorimpl(b2);
        return b2;
    }

    /* renamed from: mod-xj2QHRw, reason: not valid java name */
    public static final short m1983modxj2QHRw(int i, short s) {
        m1961constructorimpl(s & 65535);
        short s2 = (short) ((i & 4294967295L) % (r6 & 4294967295L));
        UShort.m2147constructorimpl(s2);
        return s2;
    }

    /* renamed from: rem-7apg3OU, reason: not valid java name */
    public static final int m1991rem7apg3OU(int i, byte b) {
        int i2 = b & 255;
        m1961constructorimpl(i2);
        return (int) ((i & 4294967295L) % (i2 & 4294967295L));
    }

    /* renamed from: rem-xj2QHRw, reason: not valid java name */
    public static final int m1994remxj2QHRw(int i, short s) {
        int i2 = s & 65535;
        m1961constructorimpl(i2);
        return (int) ((i & 4294967295L) % (i2 & 4294967295L));
    }

    /* renamed from: div-VKZWuLQ, reason: not valid java name */
    public static final long m1964divVKZWuLQ(int i, long j) {
        long j2 = i & 4294967295L;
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
        int i2 = 1;
        long j3 = ((j2 >>> 1) / j) << 1;
        if (((j2 - (j3 * j)) ^ Long.MIN_VALUE) < (j ^ Long.MIN_VALUE)) {
            i2 = 0;
        }
        return j3 + i2;
    }

    /* renamed from: floorDiv-VKZWuLQ, reason: not valid java name */
    public static final long m1970floorDivVKZWuLQ(int i, long j) {
        long j2 = i & 4294967295L;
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
        int i2 = 1;
        long j3 = ((j2 >>> 1) / j) << 1;
        if (((j2 - (j3 * j)) ^ Long.MIN_VALUE) < (j ^ Long.MIN_VALUE)) {
            i2 = 0;
        }
        return j3 + i2;
    }

    /* renamed from: mod-VKZWuLQ, reason: not valid java name */
    public static final long m1981modVKZWuLQ(int i, long j) {
        long j2 = i & 4294967295L;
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
    public static final long m1992remVKZWuLQ(int i, long j) {
        long j2 = i & 4294967295L;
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
