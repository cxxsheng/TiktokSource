package kotlin.random;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.UIntRange;
import kotlin.ranges.ULongRange;

/* loaded from: classes49.dex */
public final class URandomKt {
    public static final int nextUInt(Random random) {
        Intrinsics.checkNotNullParameter(random, "<this>");
        int iNextInt = random.nextInt();
        UInt.m1961constructorimpl(iNextInt);
        return iNextInt;
    }

    public static final long nextULong(Random random) {
        Intrinsics.checkNotNullParameter(random, "<this>");
        long jNextLong = random.nextLong();
        ULong.m2040constructorimpl(jNextLong);
        return jNextLong;
    }

    public static final byte[] nextUBytes(Random random, int i) {
        Intrinsics.checkNotNullParameter(random, "<this>");
        byte[] bArrNextBytes = random.nextBytes(i);
        UByteArray.m1937constructorimpl(bArrNextBytes);
        return bArrNextBytes;
    }

    /* renamed from: nextUBytes-EVgfTAA, reason: not valid java name */
    public static final byte[] m3232nextUBytesEVgfTAA(Random nextUBytes, byte[] array) {
        Intrinsics.checkNotNullParameter(nextUBytes, "$this$nextUBytes");
        Intrinsics.checkNotNullParameter(array, "array");
        nextUBytes.nextBytes(array);
        return array;
    }

    /* renamed from: nextUInt-qCasIEU, reason: not valid java name */
    public static final int m3236nextUIntqCasIEU(Random nextUInt, int i) {
        Intrinsics.checkNotNullParameter(nextUInt, "$this$nextUInt");
        return m3235nextUInta8DCA5k(nextUInt, 0, i);
    }

    /* renamed from: nextULong-V1Xi4fY, reason: not valid java name */
    public static final long m3237nextULongV1Xi4fY(Random nextULong, long j) {
        Intrinsics.checkNotNullParameter(nextULong, "$this$nextULong");
        return m3238nextULongjmpaWc(nextULong, 0L, j);
    }

    /* renamed from: checkUIntRangeBounds-J1ME1BU, reason: not valid java name */
    public static final void m3230checkUIntRangeBoundsJ1ME1BU(int i, int i2) {
        if (Integer.compare(i2 ^ Integer.MIN_VALUE, Integer.MIN_VALUE ^ i) > 0) {
            return;
        }
        String strBoundsErrorMessage = RandomKt.boundsErrorMessage(UInt.m1955boximpl(i), UInt.m1955boximpl(i2));
        strBoundsErrorMessage.toString();
        throw new IllegalArgumentException(strBoundsErrorMessage);
    }

    /* renamed from: checkULongRangeBounds-eb3DHEI, reason: not valid java name */
    public static final void m3231checkULongRangeBoundseb3DHEI(long j, long j2) {
        if (Long.compare(j2 ^ Long.MIN_VALUE, Long.MIN_VALUE ^ j) > 0) {
            return;
        }
        String strBoundsErrorMessage = RandomKt.boundsErrorMessage(ULong.m2034boximpl(j), ULong.m2034boximpl(j2));
        strBoundsErrorMessage.toString();
        throw new IllegalArgumentException(strBoundsErrorMessage);
    }

    public static final int nextUInt(Random random, UIntRange range) {
        Intrinsics.checkNotNullParameter(random, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        if (!range.isEmpty()) {
            if (Integer.compare(range.m3240getLastpVg5ArA() ^ Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE) < 0) {
                int iM3239getFirstpVg5ArA = range.m3239getFirstpVg5ArA();
                int iM3240getLastpVg5ArA = range.m3240getLastpVg5ArA() + 1;
                UInt.m1961constructorimpl(iM3240getLastpVg5ArA);
                return m3235nextUInta8DCA5k(random, iM3239getFirstpVg5ArA, iM3240getLastpVg5ArA);
            }
            if (Integer.compare(range.m3239getFirstpVg5ArA() ^ Integer.MIN_VALUE, Integer.MIN_VALUE) > 0) {
                int iM3239getFirstpVg5ArA2 = range.m3239getFirstpVg5ArA() - 1;
                UInt.m1961constructorimpl(iM3239getFirstpVg5ArA2);
                int iM3235nextUInta8DCA5k = m3235nextUInta8DCA5k(random, iM3239getFirstpVg5ArA2, range.m3240getLastpVg5ArA()) + 1;
                UInt.m1961constructorimpl(iM3235nextUInta8DCA5k);
                return iM3235nextUInta8DCA5k;
            }
            return nextUInt(random);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot get random in empty range: ");
        sb.append(range);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static final long nextULong(Random random, ULongRange range) {
        Intrinsics.checkNotNullParameter(random, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        if (!range.isEmpty()) {
            if (Long.compare(range.m3249getLastsVKNKU() ^ Long.MIN_VALUE, Long.MAX_VALUE) < 0) {
                long jM3248getFirstsVKNKU = range.m3248getFirstsVKNKU();
                long jM3249getLastsVKNKU = range.m3249getLastsVKNKU();
                long j = 1 & 4294967295L;
                ULong.m2040constructorimpl(j);
                long j2 = jM3249getLastsVKNKU + j;
                ULong.m2040constructorimpl(j2);
                return m3238nextULongjmpaWc(random, jM3248getFirstsVKNKU, j2);
            }
            if (Long.compare(range.m3248getFirstsVKNKU() ^ Long.MIN_VALUE, Long.MIN_VALUE) > 0) {
                long jM3248getFirstsVKNKU2 = range.m3248getFirstsVKNKU();
                long j3 = 1 & 4294967295L;
                ULong.m2040constructorimpl(j3);
                long j4 = jM3248getFirstsVKNKU2 - j3;
                ULong.m2040constructorimpl(j4);
                long jM3238nextULongjmpaWc = m3238nextULongjmpaWc(random, j4, range.m3249getLastsVKNKU());
                ULong.m2040constructorimpl(j3);
                long j5 = jM3238nextULongjmpaWc + j3;
                ULong.m2040constructorimpl(j5);
                return j5;
            }
            return nextULong(random);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot get random in empty range: ");
        sb.append(range);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    /* renamed from: nextUInt-a8DCA5k, reason: not valid java name */
    public static final int m3235nextUInta8DCA5k(Random nextUInt, int i, int i2) {
        Intrinsics.checkNotNullParameter(nextUInt, "$this$nextUInt");
        m3230checkUIntRangeBoundsJ1ME1BU(i, i2);
        int iNextInt = nextUInt.nextInt(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE) ^ Integer.MIN_VALUE;
        UInt.m1961constructorimpl(iNextInt);
        return iNextInt;
    }

    /* renamed from: nextULong-jmpaW-c, reason: not valid java name */
    public static final long m3238nextULongjmpaWc(Random nextULong, long j, long j2) {
        Intrinsics.checkNotNullParameter(nextULong, "$this$nextULong");
        m3231checkULongRangeBoundseb3DHEI(j, j2);
        long jNextLong = nextULong.nextLong(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE) ^ Long.MIN_VALUE;
        ULong.m2040constructorimpl(jNextLong);
        return jNextLong;
    }

    /* renamed from: nextUBytes-Wvrt4B4, reason: not valid java name */
    public static final byte[] m3233nextUBytesWvrt4B4(Random nextUBytes, byte[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(nextUBytes, "$this$nextUBytes");
        Intrinsics.checkNotNullParameter(array, "array");
        nextUBytes.nextBytes(array, i, i2);
        return array;
    }

    /* renamed from: nextUBytes-Wvrt4B4$default, reason: not valid java name */
    public static /* synthetic */ byte[] m3234nextUBytesWvrt4B4$default(Random random, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UByteArray.m1943getSizeimpl(bArr);
        }
        m3233nextUBytesWvrt4B4(random, bArr, i, i2);
        return bArr;
    }
}
