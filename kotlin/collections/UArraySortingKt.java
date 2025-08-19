package kotlin.collections;

import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class UArraySortingKt {
    /* renamed from: sortArray--nroSd4, reason: not valid java name */
    public static final void m2334sortArraynroSd4(long[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m2330quickSortnroSd4(array, i, i2 - 1);
    }

    /* renamed from: sortArray-4UcCI2c, reason: not valid java name */
    public static final void m2335sortArray4UcCI2c(byte[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m2331quickSort4UcCI2c(array, i, i2 - 1);
    }

    /* renamed from: sortArray-Aa5vz7o, reason: not valid java name */
    public static final void m2336sortArrayAa5vz7o(short[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m2332quickSortAa5vz7o(array, i, i2 - 1);
    }

    /* renamed from: sortArray-oBK06Vg, reason: not valid java name */
    public static final void m2337sortArrayoBK06Vg(int[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        m2333quickSortoBK06Vg(array, i, i2 - 1);
    }

    /* renamed from: quickSort--nroSd4, reason: not valid java name */
    public static final void m2330quickSortnroSd4(long[] jArr, int i, int i2) {
        int iM2326partitionnroSd4 = m2326partitionnroSd4(jArr, i, i2);
        int i3 = iM2326partitionnroSd4 - 1;
        if (i < i3) {
            m2330quickSortnroSd4(jArr, i, i3);
        }
        if (iM2326partitionnroSd4 < i2) {
            m2330quickSortnroSd4(jArr, iM2326partitionnroSd4, i2);
        }
    }

    /* renamed from: quickSort-4UcCI2c, reason: not valid java name */
    public static final void m2331quickSort4UcCI2c(byte[] bArr, int i, int i2) {
        int iM2327partition4UcCI2c = m2327partition4UcCI2c(bArr, i, i2);
        int i3 = iM2327partition4UcCI2c - 1;
        if (i < i3) {
            m2331quickSort4UcCI2c(bArr, i, i3);
        }
        if (iM2327partition4UcCI2c < i2) {
            m2331quickSort4UcCI2c(bArr, iM2327partition4UcCI2c, i2);
        }
    }

    /* renamed from: quickSort-Aa5vz7o, reason: not valid java name */
    public static final void m2332quickSortAa5vz7o(short[] sArr, int i, int i2) {
        int iM2328partitionAa5vz7o = m2328partitionAa5vz7o(sArr, i, i2);
        int i3 = iM2328partitionAa5vz7o - 1;
        if (i < i3) {
            m2332quickSortAa5vz7o(sArr, i, i3);
        }
        if (iM2328partitionAa5vz7o < i2) {
            m2332quickSortAa5vz7o(sArr, iM2328partitionAa5vz7o, i2);
        }
    }

    /* renamed from: quickSort-oBK06Vg, reason: not valid java name */
    public static final void m2333quickSortoBK06Vg(int[] iArr, int i, int i2) {
        int iM2329partitionoBK06Vg = m2329partitionoBK06Vg(iArr, i, i2);
        int i3 = iM2329partitionoBK06Vg - 1;
        if (i < i3) {
            m2333quickSortoBK06Vg(iArr, i, i3);
        }
        if (iM2329partitionoBK06Vg < i2) {
            m2333quickSortoBK06Vg(iArr, iM2329partitionoBK06Vg, i2);
        }
    }

    /* renamed from: partition--nroSd4, reason: not valid java name */
    public static final int m2326partitionnroSd4(long[] jArr, int i, int i2) {
        long j;
        long jM2100getsVKNKU = ULongArray.m2100getsVKNKU(jArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                j = jM2100getsVKNKU ^ Long.MIN_VALUE;
                if (Long.compare(ULongArray.m2100getsVKNKU(jArr, i) ^ Long.MIN_VALUE, j) >= 0) {
                    break;
                }
                i++;
            }
            while (Long.compare(ULongArray.m2100getsVKNKU(jArr, i2) ^ Long.MIN_VALUE, j) > 0) {
                i2--;
            }
            if (i <= i2) {
                long jM2100getsVKNKU2 = ULongArray.m2100getsVKNKU(jArr, i);
                ULongArray.m2105setk8EXiF4(jArr, i, ULongArray.m2100getsVKNKU(jArr, i2));
                ULongArray.m2105setk8EXiF4(jArr, i2, jM2100getsVKNKU2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* renamed from: partition-4UcCI2c, reason: not valid java name */
    public static final int m2327partition4UcCI2c(byte[] bArr, int i, int i2) {
        int i3;
        byte bM1942getw2LRezQ = UByteArray.m1942getw2LRezQ(bArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                i3 = bM1942getw2LRezQ & 255;
                if (Intrinsics.compare(UByteArray.m1942getw2LRezQ(bArr, i) & 255, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UByteArray.m1942getw2LRezQ(bArr, i2) & 255, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                byte bM1942getw2LRezQ2 = UByteArray.m1942getw2LRezQ(bArr, i);
                UByteArray.m1947setVurrAj0(bArr, i, UByteArray.m1942getw2LRezQ(bArr, i2));
                UByteArray.m1947setVurrAj0(bArr, i2, bM1942getw2LRezQ2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* renamed from: partition-oBK06Vg, reason: not valid java name */
    public static final int m2329partitionoBK06Vg(int[] iArr, int i, int i2) {
        int i3;
        int iM2021getpVg5ArA = UIntArray.m2021getpVg5ArA(iArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                i3 = iM2021getpVg5ArA ^ Integer.MIN_VALUE;
                if (Integer.compare(UIntArray.m2021getpVg5ArA(iArr, i) ^ Integer.MIN_VALUE, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Integer.compare(UIntArray.m2021getpVg5ArA(iArr, i2) ^ Integer.MIN_VALUE, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                int iM2021getpVg5ArA2 = UIntArray.m2021getpVg5ArA(iArr, i);
                UIntArray.m2026setVXSXFK8(iArr, i, UIntArray.m2021getpVg5ArA(iArr, i2));
                UIntArray.m2026setVXSXFK8(iArr, i2, iM2021getpVg5ArA2);
                i++;
                i2--;
            }
        }
        return i;
    }

    /* renamed from: partition-Aa5vz7o, reason: not valid java name */
    public static final int m2328partitionAa5vz7o(short[] sArr, int i, int i2) {
        int i3;
        short sM2205getMh2AYeg = UShortArray.m2205getMh2AYeg(sArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                i3 = sM2205getMh2AYeg & 65535;
                if (Intrinsics.compare(UShortArray.m2205getMh2AYeg(sArr, i) & 65535, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UShortArray.m2205getMh2AYeg(sArr, i2) & 65535, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                short sM2205getMh2AYeg2 = UShortArray.m2205getMh2AYeg(sArr, i);
                UShortArray.m2210set01HTLdE(sArr, i, UShortArray.m2205getMh2AYeg(sArr, i2));
                UShortArray.m2210set01HTLdE(sArr, i2, sM2205getMh2AYeg2);
                i++;
                i2--;
            }
        }
        return i;
    }
}
