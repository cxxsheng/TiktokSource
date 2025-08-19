package kotlin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.UIntRange;
import kotlin.ranges.URangesKt___URangesKt;

/* loaded from: classes17.dex */
public final class UByte implements Comparable<UByte> {
    public static final Companion Companion = new Companion(null);
    public final byte data;

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ UByte m1878boximpl(byte b) {
        return new UByte(b);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static byte m1884constructorimpl(byte b) {
        return b;
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m1890equalsimpl(byte b, Object obj) {
        return (obj instanceof UByte) && b == ((UByte) obj).m1934unboximpl();
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1891equalsimpl0(byte b, byte b2) {
        return b == b2;
    }

    public static /* synthetic */ void getData$annotations() {
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m1896hashCodeimpl(byte b) {
        return b;
    }

    /* renamed from: toByte-impl, reason: not valid java name */
    public static final byte m1922toByteimpl(byte b) {
        return b;
    }

    /* renamed from: toInt-impl, reason: not valid java name */
    public static final int m1925toIntimpl(byte b) {
        return b & 255;
    }

    /* renamed from: toLong-impl, reason: not valid java name */
    public static final long m1926toLongimpl(byte b) {
        return b & 255;
    }

    /* renamed from: toShort-impl, reason: not valid java name */
    public static final short m1927toShortimpl(byte b) {
        return (short) (b & 255);
    }

    /* renamed from: toUByte-w2LRezQ, reason: not valid java name */
    public static final byte m1929toUBytew2LRezQ(byte b) {
        return b;
    }

    public boolean equals(Object obj) {
        return m1890equalsimpl(this.data, obj);
    }

    public int hashCode() {
        return m1896hashCodeimpl(this.data);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ byte m1934unboximpl() {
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
        return m1928toStringimpl(this.data);
    }

    public /* synthetic */ UByte(byte b) {
        this.data = b;
    }

    /* renamed from: dec-w2LRezQ, reason: not valid java name */
    public static final byte m1885decw2LRezQ(byte b) {
        byte b2 = (byte) (b - 1);
        m1884constructorimpl(b2);
        return b2;
    }

    /* renamed from: inc-w2LRezQ, reason: not valid java name */
    public static final byte m1897incw2LRezQ(byte b) {
        byte b2 = (byte) (b + 1);
        m1884constructorimpl(b2);
        return b2;
    }

    /* renamed from: inv-w2LRezQ, reason: not valid java name */
    public static final byte m1898invw2LRezQ(byte b) {
        byte b2 = (byte) (~b);
        m1884constructorimpl(b2);
        return b2;
    }

    /* renamed from: toDouble-impl, reason: not valid java name */
    public static final double m1923toDoubleimpl(byte b) {
        return UnsignedKt.uintToDouble(b & 255);
    }

    /* renamed from: toFloat-impl, reason: not valid java name */
    public static final float m1924toFloatimpl(byte b) {
        return (float) UnsignedKt.uintToDouble(b & 255);
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m1928toStringimpl(byte b) {
        return String.valueOf(b & 255);
    }

    /* renamed from: toUInt-pVg5ArA, reason: not valid java name */
    public static final int m1930toUIntpVg5ArA(byte b) {
        int i = b & 255;
        UInt.m1961constructorimpl(i);
        return i;
    }

    /* renamed from: toULong-s-VKNKU, reason: not valid java name */
    public static final long m1931toULongsVKNKU(byte b) {
        long j = b & 255;
        ULong.m2040constructorimpl(j);
        return j;
    }

    /* renamed from: toUShort-Mh2AYeg, reason: not valid java name */
    public static final short m1932toUShortMh2AYeg(byte b) {
        short s = (short) (b & 255);
        UShort.m2147constructorimpl(s);
        return s;
    }

    /* renamed from: compareTo-7apg3OU, reason: not valid java name */
    private int m1879compareTo7apg3OU(byte b) {
        return Intrinsics.compare(m1934unboximpl() & 255, b & 255);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(UByte uByte) {
        return Intrinsics.compare(m1934unboximpl() & 255, uByte.m1934unboximpl() & 255);
    }

    /* renamed from: and-7apg3OU, reason: not valid java name */
    public static final byte m1877and7apg3OU(byte b, byte b2) {
        byte b3 = (byte) (b & b2);
        m1884constructorimpl(b3);
        return b3;
    }

    /* renamed from: or-7apg3OU, reason: not valid java name */
    public static final byte m1907or7apg3OU(byte b, byte b2) {
        byte b3 = (byte) (b | b2);
        m1884constructorimpl(b3);
        return b3;
    }

    /* renamed from: xor-7apg3OU, reason: not valid java name */
    public static final byte m1933xor7apg3OU(byte b, byte b2) {
        byte b3 = (byte) (b ^ b2);
        m1884constructorimpl(b3);
        return b3;
    }

    /* renamed from: compareTo-7apg3OU, reason: not valid java name */
    public static int m1880compareTo7apg3OU(byte b, byte b2) {
        return Intrinsics.compare(b & 255, b2 & 255);
    }

    /* renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    public static final int m1881compareToVKZWuLQ(byte b, long j) {
        long j2 = b & 255;
        ULong.m2040constructorimpl(j2);
        return Long.compare(j2 ^ Long.MIN_VALUE, j ^ Long.MIN_VALUE);
    }

    /* renamed from: compareTo-WZ4Q5Ns, reason: not valid java name */
    public static final int m1882compareToWZ4Q5Ns(byte b, int i) {
        int i2 = b & 255;
        UInt.m1961constructorimpl(i2);
        return Integer.compare(i2 ^ Integer.MIN_VALUE, i ^ Integer.MIN_VALUE);
    }

    /* renamed from: compareTo-xj2QHRw, reason: not valid java name */
    public static final int m1883compareToxj2QHRw(byte b, short s) {
        return Intrinsics.compare(b & 255, s & 65535);
    }

    /* renamed from: minus-7apg3OU, reason: not valid java name */
    public static final int m1899minus7apg3OU(byte b, byte b2) {
        int i = b & 255;
        UInt.m1961constructorimpl(i);
        int i2 = b2 & 255;
        UInt.m1961constructorimpl(i2);
        int i3 = i - i2;
        UInt.m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: minus-VKZWuLQ, reason: not valid java name */
    public static final long m1900minusVKZWuLQ(byte b, long j) {
        long j2 = b & 255;
        ULong.m2040constructorimpl(j2);
        long j3 = j2 - j;
        ULong.m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: minus-WZ4Q5Ns, reason: not valid java name */
    public static final int m1901minusWZ4Q5Ns(byte b, int i) {
        int i2 = b & 255;
        UInt.m1961constructorimpl(i2);
        int i3 = i2 - i;
        UInt.m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: plus-7apg3OU, reason: not valid java name */
    public static final int m1908plus7apg3OU(byte b, byte b2) {
        int i = b & 255;
        UInt.m1961constructorimpl(i);
        int i2 = b2 & 255;
        UInt.m1961constructorimpl(i2);
        int i3 = i + i2;
        UInt.m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: plus-VKZWuLQ, reason: not valid java name */
    public static final long m1909plusVKZWuLQ(byte b, long j) {
        long j2 = b & 255;
        ULong.m2040constructorimpl(j2);
        long j3 = j2 + j;
        ULong.m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: plus-WZ4Q5Ns, reason: not valid java name */
    public static final int m1910plusWZ4Q5Ns(byte b, int i) {
        int i2 = b & 255;
        UInt.m1961constructorimpl(i2);
        int i3 = i2 + i;
        UInt.m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: rangeUntil-7apg3OU, reason: not valid java name */
    public static final UIntRange m1913rangeUntil7apg3OU(byte b, byte b2) {
        int i = b & 255;
        UInt.m1961constructorimpl(i);
        int i2 = b2 & 255;
        UInt.m1961constructorimpl(i2);
        return URangesKt___URangesKt.m3284untilJ1ME1BU(i, i2);
    }

    /* renamed from: times-7apg3OU, reason: not valid java name */
    public static final int m1918times7apg3OU(byte b, byte b2) {
        int i = b & 255;
        UInt.m1961constructorimpl(i);
        int i2 = b2 & 255;
        UInt.m1961constructorimpl(i2);
        int i3 = i * i2;
        UInt.m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: times-VKZWuLQ, reason: not valid java name */
    public static final long m1919timesVKZWuLQ(byte b, long j) {
        long j2 = b & 255;
        ULong.m2040constructorimpl(j2);
        long j3 = j2 * j;
        ULong.m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: times-WZ4Q5Ns, reason: not valid java name */
    public static final int m1920timesWZ4Q5Ns(byte b, int i) {
        int i2 = b & 255;
        UInt.m1961constructorimpl(i2);
        int i3 = i2 * i;
        UInt.m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: div-7apg3OU, reason: not valid java name */
    public static final int m1886div7apg3OU(byte b, byte b2) {
        int i = b & 255;
        UInt.m1961constructorimpl(i);
        int i2 = b2 & 255;
        UInt.m1961constructorimpl(i2);
        return (int) ((i & 4294967295L) / (i2 & 4294967295L));
    }

    /* renamed from: div-WZ4Q5Ns, reason: not valid java name */
    public static final int m1888divWZ4Q5Ns(byte b, int i) {
        int i2 = b & 255;
        UInt.m1961constructorimpl(i2);
        return (int) ((i2 & 4294967295L) / (i & 4294967295L));
    }

    /* renamed from: div-xj2QHRw, reason: not valid java name */
    public static final int m1889divxj2QHRw(byte b, short s) {
        int i = b & 255;
        UInt.m1961constructorimpl(i);
        int i2 = s & 65535;
        UInt.m1961constructorimpl(i2);
        return (int) ((i & 4294967295L) / (i2 & 4294967295L));
    }

    /* renamed from: floorDiv-7apg3OU, reason: not valid java name */
    public static final int m1892floorDiv7apg3OU(byte b, byte b2) {
        int i = b & 255;
        UInt.m1961constructorimpl(i);
        int i2 = b2 & 255;
        UInt.m1961constructorimpl(i2);
        return (int) ((i & 4294967295L) / (i2 & 4294967295L));
    }

    /* renamed from: floorDiv-WZ4Q5Ns, reason: not valid java name */
    public static final int m1894floorDivWZ4Q5Ns(byte b, int i) {
        int i2 = b & 255;
        UInt.m1961constructorimpl(i2);
        return (int) ((i2 & 4294967295L) / (i & 4294967295L));
    }

    /* renamed from: floorDiv-xj2QHRw, reason: not valid java name */
    public static final int m1895floorDivxj2QHRw(byte b, short s) {
        int i = b & 255;
        UInt.m1961constructorimpl(i);
        int i2 = s & 65535;
        UInt.m1961constructorimpl(i2);
        return (int) ((i & 4294967295L) / (i2 & 4294967295L));
    }

    /* renamed from: minus-xj2QHRw, reason: not valid java name */
    public static final int m1902minusxj2QHRw(byte b, short s) {
        int i = b & 255;
        UInt.m1961constructorimpl(i);
        int i2 = s & 65535;
        UInt.m1961constructorimpl(i2);
        int i3 = i - i2;
        UInt.m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: mod-7apg3OU, reason: not valid java name */
    public static final byte m1903mod7apg3OU(byte b, byte b2) {
        UInt.m1961constructorimpl(b & 255);
        UInt.m1961constructorimpl(b2 & 255);
        byte b3 = (byte) ((r1 & 4294967295L) % (r0 & 4294967295L));
        m1884constructorimpl(b3);
        return b3;
    }

    /* renamed from: mod-WZ4Q5Ns, reason: not valid java name */
    public static final int m1905modWZ4Q5Ns(byte b, int i) {
        int i2 = b & 255;
        UInt.m1961constructorimpl(i2);
        return (int) ((i2 & 4294967295L) % (i & 4294967295L));
    }

    /* renamed from: mod-xj2QHRw, reason: not valid java name */
    public static final short m1906modxj2QHRw(byte b, short s) {
        UInt.m1961constructorimpl(b & 255);
        UInt.m1961constructorimpl(s & 65535);
        short s2 = (short) ((r1 & 4294967295L) % (r6 & 4294967295L));
        UShort.m2147constructorimpl(s2);
        return s2;
    }

    /* renamed from: plus-xj2QHRw, reason: not valid java name */
    public static final int m1911plusxj2QHRw(byte b, short s) {
        int i = b & 255;
        UInt.m1961constructorimpl(i);
        int i2 = s & 65535;
        UInt.m1961constructorimpl(i2);
        int i3 = i + i2;
        UInt.m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: rangeTo-7apg3OU, reason: not valid java name */
    public static final UIntRange m1912rangeTo7apg3OU(byte b, byte b2) {
        int i = b & 255;
        UInt.m1961constructorimpl(i);
        int i2 = b2 & 255;
        UInt.m1961constructorimpl(i2);
        return new UIntRange(i, i2, null);
    }

    /* renamed from: rem-7apg3OU, reason: not valid java name */
    public static final int m1914rem7apg3OU(byte b, byte b2) {
        int i = b & 255;
        UInt.m1961constructorimpl(i);
        int i2 = b2 & 255;
        UInt.m1961constructorimpl(i2);
        return (int) ((i & 4294967295L) % (i2 & 4294967295L));
    }

    /* renamed from: rem-WZ4Q5Ns, reason: not valid java name */
    public static final int m1916remWZ4Q5Ns(byte b, int i) {
        int i2 = b & 255;
        UInt.m1961constructorimpl(i2);
        return (int) ((i2 & 4294967295L) % (i & 4294967295L));
    }

    /* renamed from: rem-xj2QHRw, reason: not valid java name */
    public static final int m1917remxj2QHRw(byte b, short s) {
        int i = b & 255;
        UInt.m1961constructorimpl(i);
        int i2 = s & 65535;
        UInt.m1961constructorimpl(i2);
        return (int) ((i & 4294967295L) % (i2 & 4294967295L));
    }

    /* renamed from: times-xj2QHRw, reason: not valid java name */
    public static final int m1921timesxj2QHRw(byte b, short s) {
        int i = b & 255;
        UInt.m1961constructorimpl(i);
        int i2 = s & 65535;
        UInt.m1961constructorimpl(i2);
        int i3 = i * i2;
        UInt.m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: div-VKZWuLQ, reason: not valid java name */
    public static final long m1887divVKZWuLQ(byte b, long j) {
        long j2 = b & 255;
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
    public static final long m1893floorDivVKZWuLQ(byte b, long j) {
        long j2 = b & 255;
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
    public static final long m1904modVKZWuLQ(byte b, long j) {
        long j2 = b & 255;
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
    public static final long m1915remVKZWuLQ(byte b, long j) {
        long j2 = b & 255;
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
