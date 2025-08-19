package kotlin;

import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.ULongRange;
import kotlin.ranges.URangesKt___URangesKt;

/* loaded from: classes17.dex */
public final class ULong implements Comparable<ULong> {
    public static final Companion Companion = new Companion(null);
    public final long data;

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ULong m2034boximpl(long j) {
        return new ULong(j);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static long m2040constructorimpl(long j) {
        return j;
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m2046equalsimpl(long j, Object obj) {
        return (obj instanceof ULong) && j == ((ULong) obj).m2092unboximpl();
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2047equalsimpl0(long j, long j2) {
        return j == j2;
    }

    public static /* synthetic */ void getData$annotations() {
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m2052hashCodeimpl(long j) {
        return (int) (j ^ (j >>> 32));
    }

    /* renamed from: toByte-impl, reason: not valid java name */
    public static final byte m2080toByteimpl(long j) {
        return (byte) j;
    }

    /* renamed from: toInt-impl, reason: not valid java name */
    public static final int m2083toIntimpl(long j) {
        return (int) j;
    }

    /* renamed from: toLong-impl, reason: not valid java name */
    public static final long m2084toLongimpl(long j) {
        return j;
    }

    /* renamed from: toShort-impl, reason: not valid java name */
    public static final short m2085toShortimpl(long j) {
        return (short) j;
    }

    /* renamed from: toULong-s-VKNKU, reason: not valid java name */
    public static final long m2089toULongsVKNKU(long j) {
        return j;
    }

    public boolean equals(Object obj) {
        return m2046equalsimpl(this.data, obj);
    }

    public int hashCode() {
        return m2052hashCodeimpl(this.data);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m2092unboximpl() {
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
        return m2086toStringimpl(this.data);
    }

    public /* synthetic */ ULong(long j) {
        this.data = j;
    }

    /* renamed from: dec-s-VKNKU, reason: not valid java name */
    public static final long m2041decsVKNKU(long j) {
        long j2 = j - 1;
        m2040constructorimpl(j2);
        return j2;
    }

    /* renamed from: inc-s-VKNKU, reason: not valid java name */
    public static final long m2053incsVKNKU(long j) {
        long j2 = j + 1;
        m2040constructorimpl(j2);
        return j2;
    }

    /* renamed from: inv-s-VKNKU, reason: not valid java name */
    public static final long m2054invsVKNKU(long j) {
        long j2 = ~j;
        m2040constructorimpl(j2);
        return j2;
    }

    /* renamed from: toDouble-impl, reason: not valid java name */
    public static final double m2081toDoubleimpl(long j) {
        return UnsignedKt.ulongToDouble(j);
    }

    /* renamed from: toFloat-impl, reason: not valid java name */
    public static final float m2082toFloatimpl(long j) {
        return (float) UnsignedKt.ulongToDouble(j);
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m2086toStringimpl(long j) {
        return UnsignedKt.ulongToString(j, 10);
    }

    /* renamed from: toUByte-w2LRezQ, reason: not valid java name */
    public static final byte m2087toUBytew2LRezQ(long j) {
        byte b = (byte) j;
        UByte.m1884constructorimpl(b);
        return b;
    }

    /* renamed from: toUInt-pVg5ArA, reason: not valid java name */
    public static final int m2088toUIntpVg5ArA(long j) {
        int i = (int) j;
        UInt.m1961constructorimpl(i);
        return i;
    }

    /* renamed from: toUShort-Mh2AYeg, reason: not valid java name */
    public static final short m2090toUShortMh2AYeg(long j) {
        short s = (short) j;
        UShort.m2147constructorimpl(s);
        return s;
    }

    /* renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    private int m2036compareToVKZWuLQ(long j) {
        return UnsignedKt.ulongCompare(m2092unboximpl(), j);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(ULong uLong) {
        return UnsignedKt.ulongCompare(m2092unboximpl(), uLong.m2092unboximpl());
    }

    /* renamed from: and-VKZWuLQ, reason: not valid java name */
    public static final long m2033andVKZWuLQ(long j, long j2) {
        long j3 = j & j2;
        m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: compareTo-VKZWuLQ, reason: not valid java name */
    public static int m2037compareToVKZWuLQ(long j, long j2) {
        return UnsignedKt.ulongCompare(j, j2);
    }

    /* renamed from: div-VKZWuLQ, reason: not valid java name */
    public static final long m2043divVKZWuLQ(long j, long j2) {
        return UnsignedKt.m2219ulongDivideeb3DHEI(j, j2);
    }

    /* renamed from: minus-VKZWuLQ, reason: not valid java name */
    public static final long m2056minusVKZWuLQ(long j, long j2) {
        long j3 = j - j2;
        m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: or-VKZWuLQ, reason: not valid java name */
    public static final long m2063orVKZWuLQ(long j, long j2) {
        long j3 = j | j2;
        m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: plus-VKZWuLQ, reason: not valid java name */
    public static final long m2065plusVKZWuLQ(long j, long j2) {
        long j3 = j + j2;
        m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: rangeUntil-VKZWuLQ, reason: not valid java name */
    public static final ULongRange m2069rangeUntilVKZWuLQ(long j, long j2) {
        return URangesKt___URangesKt.m3286untileb3DHEI(j, j2);
    }

    /* renamed from: rem-VKZWuLQ, reason: not valid java name */
    public static final long m2071remVKZWuLQ(long j, long j2) {
        return UnsignedKt.m2220ulongRemaindereb3DHEI(j, j2);
    }

    /* renamed from: shl-s-VKNKU, reason: not valid java name */
    public static final long m2074shlsVKNKU(long j, int i) {
        long j2 = j << i;
        m2040constructorimpl(j2);
        return j2;
    }

    /* renamed from: shr-s-VKNKU, reason: not valid java name */
    public static final long m2075shrsVKNKU(long j, int i) {
        long j2 = j >>> i;
        m2040constructorimpl(j2);
        return j2;
    }

    /* renamed from: times-VKZWuLQ, reason: not valid java name */
    public static final long m2077timesVKZWuLQ(long j, long j2) {
        long j3 = j * j2;
        m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: xor-VKZWuLQ, reason: not valid java name */
    public static final long m2091xorVKZWuLQ(long j, long j2) {
        long j3 = j ^ j2;
        m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: compareTo-7apg3OU, reason: not valid java name */
    public static final int m2035compareTo7apg3OU(long j, byte b) {
        long j2 = b & 255;
        m2040constructorimpl(j2);
        return Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE);
    }

    /* renamed from: minus-7apg3OU, reason: not valid java name */
    public static final long m2055minus7apg3OU(long j, byte b) {
        long j2 = b & 255;
        m2040constructorimpl(j2);
        long j3 = j - j2;
        m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: minus-WZ4Q5Ns, reason: not valid java name */
    public static final long m2057minusWZ4Q5Ns(long j, int i) {
        long j2 = i & 4294967295L;
        m2040constructorimpl(j2);
        long j3 = j - j2;
        m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: minus-xj2QHRw, reason: not valid java name */
    public static final long m2058minusxj2QHRw(long j, short s) {
        long j2 = s & EnvExperiment.INTERVAL_MASK;
        m2040constructorimpl(j2);
        long j3 = j - j2;
        m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: plus-7apg3OU, reason: not valid java name */
    public static final long m2064plus7apg3OU(long j, byte b) {
        long j2 = b & 255;
        m2040constructorimpl(j2);
        long j3 = j + j2;
        m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: plus-WZ4Q5Ns, reason: not valid java name */
    public static final long m2066plusWZ4Q5Ns(long j, int i) {
        long j2 = i & 4294967295L;
        m2040constructorimpl(j2);
        long j3 = j + j2;
        m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: plus-xj2QHRw, reason: not valid java name */
    public static final long m2067plusxj2QHRw(long j, short s) {
        long j2 = s & EnvExperiment.INTERVAL_MASK;
        m2040constructorimpl(j2);
        long j3 = j + j2;
        m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: rangeTo-VKZWuLQ, reason: not valid java name */
    public static final ULongRange m2068rangeToVKZWuLQ(long j, long j2) {
        return new ULongRange(j, j2, null);
    }

    /* renamed from: times-7apg3OU, reason: not valid java name */
    public static final long m2076times7apg3OU(long j, byte b) {
        long j2 = b & 255;
        m2040constructorimpl(j2);
        long j3 = j * j2;
        m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: times-WZ4Q5Ns, reason: not valid java name */
    public static final long m2078timesWZ4Q5Ns(long j, int i) {
        long j2 = i & 4294967295L;
        m2040constructorimpl(j2);
        long j3 = j * j2;
        m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: times-xj2QHRw, reason: not valid java name */
    public static final long m2079timesxj2QHRw(long j, short s) {
        long j2 = s & EnvExperiment.INTERVAL_MASK;
        m2040constructorimpl(j2);
        long j3 = j * j2;
        m2040constructorimpl(j3);
        return j3;
    }

    /* renamed from: compareTo-WZ4Q5Ns, reason: not valid java name */
    public static final int m2038compareToWZ4Q5Ns(long j, int i) {
        long j2 = i & 4294967295L;
        m2040constructorimpl(j2);
        return Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE);
    }

    /* renamed from: compareTo-xj2QHRw, reason: not valid java name */
    public static final int m2039compareToxj2QHRw(long j, short s) {
        long j2 = s & EnvExperiment.INTERVAL_MASK;
        m2040constructorimpl(j2);
        return Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE);
    }

    /* renamed from: div-7apg3OU, reason: not valid java name */
    public static final long m2042div7apg3OU(long j, byte b) {
        long j2 = b & 255;
        m2040constructorimpl(j2);
        if (j2 < 0) {
            if ((j ^ Long.MIN_VALUE) < (j2 ^ Long.MIN_VALUE)) {
                return 0L;
            }
            return 1L;
        }
        if (j >= 0) {
            return j / j2;
        }
        int i = 1;
        long j3 = ((j >>> 1) / j2) << 1;
        if (((j - (j3 * j2)) ^ Long.MIN_VALUE) < (j2 ^ Long.MIN_VALUE)) {
            i = 0;
        }
        return j3 + i;
    }

    /* renamed from: div-WZ4Q5Ns, reason: not valid java name */
    public static final long m2044divWZ4Q5Ns(long j, int i) {
        long j2 = i & 4294967295L;
        m2040constructorimpl(j2);
        if (j2 < 0) {
            if ((j ^ Long.MIN_VALUE) < (j2 ^ Long.MIN_VALUE)) {
                return 0L;
            }
            return 1L;
        }
        if (j >= 0) {
            return j / j2;
        }
        int i2 = 1;
        long j3 = ((j >>> 1) / j2) << 1;
        if (((j - (j3 * j2)) ^ Long.MIN_VALUE) < (j2 ^ Long.MIN_VALUE)) {
            i2 = 0;
        }
        return j3 + i2;
    }

    /* renamed from: div-xj2QHRw, reason: not valid java name */
    public static final long m2045divxj2QHRw(long j, short s) {
        long j2 = s & EnvExperiment.INTERVAL_MASK;
        m2040constructorimpl(j2);
        if (j2 < 0) {
            if ((j ^ Long.MIN_VALUE) < (j2 ^ Long.MIN_VALUE)) {
                return 0L;
            }
            return 1L;
        }
        if (j >= 0) {
            return j / j2;
        }
        int i = 1;
        long j3 = ((j >>> 1) / j2) << 1;
        if (((j - (j3 * j2)) ^ Long.MIN_VALUE) < (j2 ^ Long.MIN_VALUE)) {
            i = 0;
        }
        return j3 + i;
    }

    /* renamed from: floorDiv-7apg3OU, reason: not valid java name */
    public static final long m2048floorDiv7apg3OU(long j, byte b) {
        long j2 = b & 255;
        m2040constructorimpl(j2);
        if (j2 < 0) {
            if ((j ^ Long.MIN_VALUE) < (j2 ^ Long.MIN_VALUE)) {
                return 0L;
            }
            return 1L;
        }
        if (j >= 0) {
            return j / j2;
        }
        int i = 1;
        long j3 = ((j >>> 1) / j2) << 1;
        if (((j - (j3 * j2)) ^ Long.MIN_VALUE) < (j2 ^ Long.MIN_VALUE)) {
            i = 0;
        }
        return j3 + i;
    }

    /* renamed from: floorDiv-VKZWuLQ, reason: not valid java name */
    public static final long m2049floorDivVKZWuLQ(long j, long j2) {
        if (j2 < 0) {
            if ((j ^ Long.MIN_VALUE) < (j2 ^ Long.MIN_VALUE)) {
                return 0L;
            }
            return 1L;
        }
        if (j >= 0) {
            return j / j2;
        }
        int i = 1;
        long j3 = ((j >>> 1) / j2) << 1;
        if (((j - (j3 * j2)) ^ Long.MIN_VALUE) < (j2 ^ Long.MIN_VALUE)) {
            i = 0;
        }
        return j3 + i;
    }

    /* renamed from: floorDiv-WZ4Q5Ns, reason: not valid java name */
    public static final long m2050floorDivWZ4Q5Ns(long j, int i) {
        long j2 = i & 4294967295L;
        m2040constructorimpl(j2);
        if (j2 < 0) {
            if ((j ^ Long.MIN_VALUE) < (j2 ^ Long.MIN_VALUE)) {
                return 0L;
            }
            return 1L;
        }
        if (j >= 0) {
            return j / j2;
        }
        int i2 = 1;
        long j3 = ((j >>> 1) / j2) << 1;
        if (((j - (j3 * j2)) ^ Long.MIN_VALUE) < (j2 ^ Long.MIN_VALUE)) {
            i2 = 0;
        }
        return j3 + i2;
    }

    /* renamed from: floorDiv-xj2QHRw, reason: not valid java name */
    public static final long m2051floorDivxj2QHRw(long j, short s) {
        long j2 = s & EnvExperiment.INTERVAL_MASK;
        m2040constructorimpl(j2);
        if (j2 < 0) {
            if ((j ^ Long.MIN_VALUE) < (j2 ^ Long.MIN_VALUE)) {
                return 0L;
            }
            return 1L;
        }
        if (j >= 0) {
            return j / j2;
        }
        int i = 1;
        long j3 = ((j >>> 1) / j2) << 1;
        if (((j - (j3 * j2)) ^ Long.MIN_VALUE) < (j2 ^ Long.MIN_VALUE)) {
            i = 0;
        }
        return j3 + i;
    }

    /* renamed from: mod-7apg3OU, reason: not valid java name */
    public static final byte m2059mod7apg3OU(long j, byte b) {
        long j2 = b & 255;
        m2040constructorimpl(j2);
        if (j2 < 0) {
            if ((j ^ Long.MIN_VALUE) >= (Long.MIN_VALUE ^ j2)) {
                j -= j2;
            }
        } else if (j >= 0) {
            j %= j2;
        } else {
            j -= (((j >>> 1) / j2) << 1) * j2;
            if ((j ^ Long.MIN_VALUE) < (Long.MIN_VALUE ^ j2)) {
                j2 = 0;
            }
            j -= j2;
        }
        byte b2 = (byte) j;
        UByte.m1884constructorimpl(b2);
        return b2;
    }

    /* renamed from: mod-VKZWuLQ, reason: not valid java name */
    public static final long m2060modVKZWuLQ(long j, long j2) {
        if (j2 < 0) {
            if ((j ^ Long.MIN_VALUE) < (j2 ^ Long.MIN_VALUE)) {
                return j;
            }
        } else {
            if (j >= 0) {
                return j % j2;
            }
            j -= (((j >>> 1) / j2) << 1) * j2;
            if ((j ^ Long.MIN_VALUE) < (j2 ^ Long.MIN_VALUE)) {
                j2 = 0;
            }
        }
        return j - j2;
    }

    /* renamed from: mod-WZ4Q5Ns, reason: not valid java name */
    public static final int m2061modWZ4Q5Ns(long j, int i) {
        long j2 = i & 4294967295L;
        m2040constructorimpl(j2);
        if (j2 < 0) {
            if ((j ^ Long.MIN_VALUE) >= (Long.MIN_VALUE ^ j2)) {
                j -= j2;
            }
        } else if (j >= 0) {
            j %= j2;
        } else {
            j -= (((j >>> 1) / j2) << 1) * j2;
            if ((j ^ Long.MIN_VALUE) < (Long.MIN_VALUE ^ j2)) {
                j2 = 0;
            }
            j -= j2;
        }
        int i2 = (int) j;
        UInt.m1961constructorimpl(i2);
        return i2;
    }

    /* renamed from: mod-xj2QHRw, reason: not valid java name */
    public static final short m2062modxj2QHRw(long j, short s) {
        long j2 = s & EnvExperiment.INTERVAL_MASK;
        m2040constructorimpl(j2);
        if (j2 < 0) {
            if ((j ^ Long.MIN_VALUE) >= (Long.MIN_VALUE ^ j2)) {
                j -= j2;
            }
        } else if (j >= 0) {
            j %= j2;
        } else {
            j -= (((j >>> 1) / j2) << 1) * j2;
            if ((j ^ Long.MIN_VALUE) < (Long.MIN_VALUE ^ j2)) {
                j2 = 0;
            }
            j -= j2;
        }
        short s2 = (short) j;
        UShort.m2147constructorimpl(s2);
        return s2;
    }

    /* renamed from: rem-7apg3OU, reason: not valid java name */
    public static final long m2070rem7apg3OU(long j, byte b) {
        long j2 = b & 255;
        m2040constructorimpl(j2);
        if (j2 < 0) {
            if ((j ^ Long.MIN_VALUE) < (Long.MIN_VALUE ^ j2)) {
                return j;
            }
        } else {
            if (j >= 0) {
                return j % j2;
            }
            j -= (((j >>> 1) / j2) << 1) * j2;
            if ((j ^ Long.MIN_VALUE) < (Long.MIN_VALUE ^ j2)) {
                j2 = 0;
            }
        }
        return j - j2;
    }

    /* renamed from: rem-WZ4Q5Ns, reason: not valid java name */
    public static final long m2072remWZ4Q5Ns(long j, int i) {
        long j2 = i & 4294967295L;
        m2040constructorimpl(j2);
        if (j2 < 0) {
            if ((j ^ Long.MIN_VALUE) < (Long.MIN_VALUE ^ j2)) {
                return j;
            }
        } else {
            if (j >= 0) {
                return j % j2;
            }
            j -= (((j >>> 1) / j2) << 1) * j2;
            if ((j ^ Long.MIN_VALUE) < (Long.MIN_VALUE ^ j2)) {
                j2 = 0;
            }
        }
        return j - j2;
    }

    /* renamed from: rem-xj2QHRw, reason: not valid java name */
    public static final long m2073remxj2QHRw(long j, short s) {
        long j2 = s & EnvExperiment.INTERVAL_MASK;
        m2040constructorimpl(j2);
        if (j2 < 0) {
            if ((j ^ Long.MIN_VALUE) < (Long.MIN_VALUE ^ j2)) {
                return j;
            }
        } else {
            if (j >= 0) {
                return j % j2;
            }
            j -= (((j >>> 1) / j2) << 1) * j2;
            if ((j ^ Long.MIN_VALUE) < (Long.MIN_VALUE ^ j2)) {
                j2 = 0;
            }
        }
        return j - j2;
    }
}
