package kotlin.internal;

import kotlin.UInt;
import kotlin.ULong;

/* loaded from: classes47.dex */
public final class UProgressionUtilKt {
    /* renamed from: differenceModulo-WZ9TVnA, reason: not valid java name */
    public static final int m3076differenceModuloWZ9TVnA(int i, int i2, int i3) {
        long j = i3 & 4294967295L;
        int i4 = (int) ((i & 4294967295L) % j);
        int i5 = (int) ((i2 & 4294967295L) % j);
        int iCompare = Integer.compare(i4 ^ Integer.MIN_VALUE, Integer.MIN_VALUE ^ i5);
        int i6 = i4 - i5;
        UInt.m1961constructorimpl(i6);
        if (iCompare < 0) {
            int i7 = i6 + i3;
            UInt.m1961constructorimpl(i7);
            return i7;
        }
        return i6;
    }

    /* renamed from: getProgressionLastElement-Nkh28Cs, reason: not valid java name */
    public static final int m3079getProgressionLastElementNkh28Cs(int i, int i2, int i3) {
        if (i3 > 0) {
            if (Integer.compare(i ^ Integer.MIN_VALUE, Integer.MIN_VALUE ^ i2) < 0) {
                UInt.m1961constructorimpl(i3);
                int iM3076differenceModuloWZ9TVnA = i2 - m3076differenceModuloWZ9TVnA(i2, i, i3);
                UInt.m1961constructorimpl(iM3076differenceModuloWZ9TVnA);
                return iM3076differenceModuloWZ9TVnA;
            }
            return i2;
        }
        if (i3 < 0) {
            if (Integer.compare(i ^ Integer.MIN_VALUE, Integer.MIN_VALUE ^ i2) <= 0) {
                return i2;
            }
            int i4 = -i3;
            UInt.m1961constructorimpl(i4);
            int iM3076differenceModuloWZ9TVnA2 = i2 + m3076differenceModuloWZ9TVnA(i, i2, i4);
            UInt.m1961constructorimpl(iM3076differenceModuloWZ9TVnA2);
            return iM3076differenceModuloWZ9TVnA2;
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    /* renamed from: differenceModulo-sambcqE, reason: not valid java name */
    public static final long m3077differenceModulosambcqE(long j, long j2, long j3) {
        long j4;
        long j5 = 0;
        if (j3 < 0) {
            if ((j ^ Long.MIN_VALUE) >= (j3 ^ Long.MIN_VALUE)) {
                j -= j3;
            }
            if ((j2 ^ Long.MIN_VALUE) >= (j3 ^ Long.MIN_VALUE)) {
                j2 -= j3;
            }
        } else {
            if (j >= 0) {
                j %= j3;
            } else {
                long j6 = j - ((((j >>> 1) / j3) << 1) * j3);
                if ((j6 ^ Long.MIN_VALUE) >= (j3 ^ Long.MIN_VALUE)) {
                    j4 = j3;
                } else {
                    j4 = 0;
                }
                j = j6 - j4;
            }
            if (j2 >= 0) {
                j2 %= j3;
            } else {
                long j7 = j2 - ((((j2 >>> 1) / j3) << 1) * j3);
                if ((j7 ^ Long.MIN_VALUE) >= (j3 ^ Long.MIN_VALUE)) {
                    j5 = j3;
                }
                j2 = j7 - j5;
            }
        }
        int iCompare = Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE);
        long j8 = j - j2;
        ULong.m2040constructorimpl(j8);
        if (iCompare < 0) {
            long j9 = j8 + j3;
            ULong.m2040constructorimpl(j9);
            return j9;
        }
        return j8;
    }

    /* renamed from: getProgressionLastElement-7ftBX0g, reason: not valid java name */
    public static final long m3078getProgressionLastElement7ftBX0g(long j, long j2, long j3) {
        if (j3 > 0) {
            if (Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) >= 0) {
                return j2;
            }
            ULong.m2040constructorimpl(j3);
            long jM3077differenceModulosambcqE = j2 - m3077differenceModulosambcqE(j2, j, j3);
            ULong.m2040constructorimpl(jM3077differenceModulosambcqE);
            return jM3077differenceModulosambcqE;
        }
        if (j3 < 0) {
            if (Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) <= 0) {
                return j2;
            }
            long j4 = -j3;
            ULong.m2040constructorimpl(j4);
            long jM3077differenceModulosambcqE2 = j2 + m3077differenceModulosambcqE(j, j2, j4);
            ULong.m2040constructorimpl(jM3077differenceModulosambcqE2);
            return jM3077differenceModulosambcqE2;
        }
        throw new IllegalArgumentException("Step is zero.");
    }
}
