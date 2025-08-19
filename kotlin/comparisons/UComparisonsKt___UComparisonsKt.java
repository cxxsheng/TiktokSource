package kotlin.comparisons;

import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class UComparisonsKt___UComparisonsKt {
    /* renamed from: maxOf-5PvTz6A, reason: not valid java name */
    public static final short m3051maxOf5PvTz6A(short s, short s2) {
        if (Intrinsics.compare(s & 65535, 65535 & s2) < 0) {
            return s2;
        }
        return s;
    }

    /* renamed from: maxOf-J1ME1BU, reason: not valid java name */
    public static int m3052maxOfJ1ME1BU(int i, int i2) {
        if (Integer.compare(i ^ Integer.MIN_VALUE, Integer.MIN_VALUE ^ i2) < 0) {
            return i2;
        }
        return i;
    }

    /* renamed from: maxOf-Kr8caGY, reason: not valid java name */
    public static final byte m3053maxOfKr8caGY(byte b, byte b2) {
        if (Intrinsics.compare(b & 255, b2 & 255) < 0) {
            return b2;
        }
        return b;
    }

    /* renamed from: maxOf-eb3DHEI, reason: not valid java name */
    public static long m3060maxOfeb3DHEI(long j, long j2) {
        if (Long.compare(j ^ Long.MIN_VALUE, Long.MIN_VALUE ^ j2) < 0) {
            return j2;
        }
        return j;
    }

    /* renamed from: minOf-5PvTz6A, reason: not valid java name */
    public static final short m3063minOf5PvTz6A(short s, short s2) {
        if (Intrinsics.compare(s & 65535, 65535 & s2) > 0) {
            return s2;
        }
        return s;
    }

    /* renamed from: minOf-J1ME1BU, reason: not valid java name */
    public static int m3064minOfJ1ME1BU(int i, int i2) {
        if (Integer.compare(i ^ Integer.MIN_VALUE, Integer.MIN_VALUE ^ i2) > 0) {
            return i2;
        }
        return i;
    }

    /* renamed from: minOf-Kr8caGY, reason: not valid java name */
    public static final byte m3065minOfKr8caGY(byte b, byte b2) {
        if (Intrinsics.compare(b & 255, b2 & 255) > 0) {
            return b2;
        }
        return b;
    }

    /* renamed from: minOf-eb3DHEI, reason: not valid java name */
    public static long m3072minOfeb3DHEI(long j, long j2) {
        if (Long.compare(j ^ Long.MIN_VALUE, Long.MIN_VALUE ^ j2) > 0) {
            return j2;
        }
        return j;
    }

    /* renamed from: maxOf-Md2H83M, reason: not valid java name */
    public static final int m3054maxOfMd2H83M(int i, int... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(other);
        for (int i2 = 0; i2 < iM2022getSizeimpl; i2++) {
            i = m3052maxOfJ1ME1BU(i, UIntArray.m2021getpVg5ArA(other, i2));
        }
        return i;
    }

    /* renamed from: maxOf-R03FKyM, reason: not valid java name */
    public static final long m3055maxOfR03FKyM(long j, long... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(other);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            j = m3060maxOfeb3DHEI(j, ULongArray.m2100getsVKNKU(other, i));
        }
        return j;
    }

    /* renamed from: maxOf-Wr6uiD8, reason: not valid java name */
    public static final byte m3058maxOfWr6uiD8(byte b, byte... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(other);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            b = m3053maxOfKr8caGY(b, UByteArray.m1942getw2LRezQ(other, i));
        }
        return b;
    }

    /* renamed from: maxOf-t1qELG4, reason: not valid java name */
    public static final short m3062maxOft1qELG4(short s, short... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(other);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            s = m3051maxOf5PvTz6A(s, UShortArray.m2205getMh2AYeg(other, i));
        }
        return s;
    }

    /* renamed from: minOf-Md2H83M, reason: not valid java name */
    public static final int m3066minOfMd2H83M(int i, int... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iM2022getSizeimpl = UIntArray.m2022getSizeimpl(other);
        for (int i2 = 0; i2 < iM2022getSizeimpl; i2++) {
            i = m3064minOfJ1ME1BU(i, UIntArray.m2021getpVg5ArA(other, i2));
        }
        return i;
    }

    /* renamed from: minOf-R03FKyM, reason: not valid java name */
    public static final long m3067minOfR03FKyM(long j, long... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iM2101getSizeimpl = ULongArray.m2101getSizeimpl(other);
        for (int i = 0; i < iM2101getSizeimpl; i++) {
            j = m3072minOfeb3DHEI(j, ULongArray.m2100getsVKNKU(other, i));
        }
        return j;
    }

    /* renamed from: minOf-Wr6uiD8, reason: not valid java name */
    public static final byte m3070minOfWr6uiD8(byte b, byte... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iM1943getSizeimpl = UByteArray.m1943getSizeimpl(other);
        for (int i = 0; i < iM1943getSizeimpl; i++) {
            b = m3065minOfKr8caGY(b, UByteArray.m1942getw2LRezQ(other, i));
        }
        return b;
    }

    /* renamed from: minOf-t1qELG4, reason: not valid java name */
    public static final short m3074minOft1qELG4(short s, short... other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iM2206getSizeimpl = UShortArray.m2206getSizeimpl(other);
        for (int i = 0; i < iM2206getSizeimpl; i++) {
            s = m3063minOf5PvTz6A(s, UShortArray.m2205getMh2AYeg(other, i));
        }
        return s;
    }

    /* renamed from: maxOf-VKSA0NQ, reason: not valid java name */
    public static final short m3056maxOfVKSA0NQ(short s, short s2, short s3) {
        return m3051maxOf5PvTz6A(s, m3051maxOf5PvTz6A(s2, s3));
    }

    /* renamed from: maxOf-WZ9TVnA, reason: not valid java name */
    public static final int m3057maxOfWZ9TVnA(int i, int i2, int i3) {
        return m3052maxOfJ1ME1BU(i, m3052maxOfJ1ME1BU(i2, i3));
    }

    /* renamed from: maxOf-b33U2AM, reason: not valid java name */
    public static final byte m3059maxOfb33U2AM(byte b, byte b2, byte b3) {
        return m3053maxOfKr8caGY(b, m3053maxOfKr8caGY(b2, b3));
    }

    /* renamed from: maxOf-sambcqE, reason: not valid java name */
    public static final long m3061maxOfsambcqE(long j, long j2, long j3) {
        return m3060maxOfeb3DHEI(j, m3060maxOfeb3DHEI(j2, j3));
    }

    /* renamed from: minOf-VKSA0NQ, reason: not valid java name */
    public static final short m3068minOfVKSA0NQ(short s, short s2, short s3) {
        return m3063minOf5PvTz6A(s, m3063minOf5PvTz6A(s2, s3));
    }

    /* renamed from: minOf-WZ9TVnA, reason: not valid java name */
    public static final int m3069minOfWZ9TVnA(int i, int i2, int i3) {
        return m3064minOfJ1ME1BU(i, m3064minOfJ1ME1BU(i2, i3));
    }

    /* renamed from: minOf-b33U2AM, reason: not valid java name */
    public static final byte m3071minOfb33U2AM(byte b, byte b2, byte b3) {
        return m3065minOfKr8caGY(b, m3065minOfKr8caGY(b2, b3));
    }

    /* renamed from: minOf-sambcqE, reason: not valid java name */
    public static final long m3073minOfsambcqE(long j, long j2, long j3) {
        return m3072minOfeb3DHEI(j, m3072minOfeb3DHEI(j2, j3));
    }
}
