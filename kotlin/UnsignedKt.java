package kotlin;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* loaded from: classes17.dex */
public final class UnsignedKt {
    public static final double uintToDouble(int i) {
        return (Integer.MAX_VALUE & i) + (((i >>> 31) << 30) * 2);
    }

    public static final long uintToLong(int i) {
        return i & 4294967295L;
    }

    public static final double ulongToDouble(long j) {
        return ((j >>> 11) * 2048) + (j & 2047);
    }

    public static final int floatToUInt(float f) {
        return doubleToUInt(f);
    }

    public static final long floatToULong(float f) {
        return doubleToULong(f);
    }

    public static final float uintToFloat(int i) {
        return (float) uintToDouble(i);
    }

    public static final float ulongToFloat(long j) {
        return (float) ulongToDouble(j);
    }

    public static final String ulongToString(long j) {
        return ulongToString(j, 10);
    }

    public static final long uintToULong(int i) {
        long j = i & 4294967295L;
        ULong.m2040constructorimpl(j);
        return j;
    }

    public static final String uintToString(int i) {
        return String.valueOf(i & 4294967295L);
    }

    public static final int doubleToUInt(double d) {
        if (Double.isNaN(d) || d <= uintToDouble(0)) {
            return 0;
        }
        if (d >= uintToDouble(-1)) {
            return -1;
        }
        if (d <= 2.147483647E9d) {
            int i = (int) d;
            UInt.m1961constructorimpl(i);
            return i;
        }
        int i2 = (int) (d - UserPublishActiveness.INVALID_VALUE);
        UInt.m1961constructorimpl(i2);
        UInt.m1961constructorimpl(UserPublishActiveness.INVALID_VALUE);
        int i3 = i2 + UserPublishActiveness.INVALID_VALUE;
        UInt.m1961constructorimpl(i3);
        return i3;
    }

    public static final long doubleToULong(double d) {
        if (Double.isNaN(d) || d <= ulongToDouble(0L)) {
            return 0L;
        }
        if (d >= ulongToDouble(-1L)) {
            return -1L;
        }
        if (d < 9.223372036854776E18d) {
            long j = (long) d;
            ULong.m2040constructorimpl(j);
            return j;
        }
        long j2 = (long) (d - 9.223372036854776E18d);
        ULong.m2040constructorimpl(j2);
        long j3 = j2 - Long.MIN_VALUE;
        ULong.m2040constructorimpl(j3);
        return j3;
    }

    public static final int uintCompare(int i, int i2) {
        return Intrinsics.compare(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE);
    }

    /* renamed from: uintDivide-J1ME1BU, reason: not valid java name */
    public static final int m2217uintDivideJ1ME1BU(int i, int i2) {
        int i3 = (int) ((i & 4294967295L) / (i2 & 4294967295L));
        UInt.m1961constructorimpl(i3);
        return i3;
    }

    /* renamed from: uintRemainder-J1ME1BU, reason: not valid java name */
    public static final int m2218uintRemainderJ1ME1BU(int i, int i2) {
        int i3 = (int) ((i & 4294967295L) % (i2 & 4294967295L));
        UInt.m1961constructorimpl(i3);
        return i3;
    }

    public static final String uintToString(int i, int i2) {
        return ulongToString(i & 4294967295L, i2);
    }

    public static final int ulongCompare(long j, long j2) {
        return Intrinsics.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE);
    }

    /* renamed from: ulongRemainder-eb3DHEI, reason: not valid java name */
    public static final long m2220ulongRemaindereb3DHEI(long j, long j2) {
        if (j2 < 0) {
            if (Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) >= 0) {
                long j3 = j - j2;
                ULong.m2040constructorimpl(j3);
                return j3;
            }
            return j;
        }
        if (j >= 0) {
            long j4 = j % j2;
            ULong.m2040constructorimpl(j4);
            return j4;
        }
        long j5 = j - ((((j >>> 1) / j2) << 1) * j2);
        ULong.m2040constructorimpl(j5);
        ULong.m2040constructorimpl(j2);
        if (Long.compare(j5 ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) < 0) {
            j2 = 0;
        }
        long j6 = j5 - j2;
        ULong.m2040constructorimpl(j6);
        return j6;
    }

    /* renamed from: ulongDivide-eb3DHEI, reason: not valid java name */
    public static final long m2219ulongDivideeb3DHEI(long j, long j2) {
        if (j2 < 0) {
            if (Long.compare(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) < 0) {
                ULong.m2040constructorimpl(0L);
                return 0L;
            }
            ULong.m2040constructorimpl(1L);
            return 1L;
        }
        if (j >= 0) {
            long j3 = j / j2;
            ULong.m2040constructorimpl(j3);
            return j3;
        }
        int i = 1;
        long j4 = ((j >>> 1) / j2) << 1;
        long j5 = j - (j4 * j2);
        ULong.m2040constructorimpl(j5);
        ULong.m2040constructorimpl(j2);
        if (Long.compare(j5 ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) < 0) {
            i = 0;
        }
        long j6 = j4 + i;
        ULong.m2040constructorimpl(j6);
        return j6;
    }

    public static final String ulongToString(long j, int i) {
        if (j >= 0) {
            CharsKt.checkRadix(i);
            String string = Long.toString(j, i);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        long j2 = i;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        StringBuilder sb = StringBuilderCache.get();
        CharsKt.checkRadix(i);
        String string2 = Long.toString(j3, i);
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        sb.append(string2);
        CharsKt.checkRadix(i);
        String string3 = Long.toString(j4, i);
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        sb.append(string3);
        return StringBuilderCache.release(sb);
    }
}
