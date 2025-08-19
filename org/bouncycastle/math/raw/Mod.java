package org.bouncycastle.math.raw;

import java.util.Random;
import org.bouncycastle.util.Integers;

/* loaded from: classes41.dex */
public abstract class Mod {
    public static void add(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        int length = iArr.length;
        if (Nat.add(length, iArr2, iArr3, iArr4) != 0) {
            Nat.subFrom(length, iArr, iArr4);
        }
    }

    public static int add30(int i, int[] iArr, int[] iArr2) {
        int i2 = i - 1;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = i3 + iArr[i4] + iArr2[i4];
            iArr[i4] = 1073741823 & i5;
            i3 = i5 >> 30;
        }
        int i6 = i3 + iArr[i2] + iArr2[i2];
        iArr[i2] = i6;
        return i6 >> 30;
    }

    public static void checkedModOddInverse(int[] iArr, int[] iArr2, int[] iArr3) {
        if (modOddInverse(iArr, iArr2, iArr3) == 0) {
            throw new ArithmeticException("Inverse does not exist.");
        }
    }

    public static void checkedModOddInverseVar(int[] iArr, int[] iArr2, int[] iArr3) {
        if (!modOddInverseVar(iArr, iArr2, iArr3)) {
            throw new ArithmeticException("Inverse does not exist.");
        }
    }

    public static void cnegate30(int i, int i2, int[] iArr) {
        int i3 = i - 1;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = i4 + ((iArr[i5] ^ i2) - i2);
            iArr[i5] = 1073741823 & i6;
            i4 = i6 >> 30;
        }
        iArr[i3] = i4 + ((iArr[i3] ^ i2) - i2);
    }

    public static void cnormalize30(int i, int i2, int[] iArr, int[] iArr2) {
        int i3 = i - 1;
        int i4 = iArr[i3] >> 31;
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            int i7 = i5 + (((iArr[i6] + (iArr2[i6] & i4)) ^ i2) - i2);
            iArr[i6] = 1073741823 & i7;
            i5 = i7 >> 30;
        }
        int i8 = i5 + (((iArr[i3] + (i4 & iArr2[i3])) ^ i2) - i2);
        iArr[i3] = i8;
        int i9 = i8 >> 31;
        int i10 = 0;
        for (int i11 = 0; i11 < i3; i11++) {
            int i12 = i10 + iArr[i11] + (iArr2[i11] & i9);
            iArr[i11] = i12 & 1073741823;
            i10 = i12 >> 30;
        }
        iArr[i3] = i10 + iArr[i3] + (i9 & iArr2[i3]);
    }

    public static void decode30(int i, int[] iArr, int i2, int[] iArr2, int i3) {
        int i4 = 0;
        long j = 0;
        while (i > 0) {
            while (i4 < Math.min(32, i)) {
                j |= iArr[i2] << i4;
                i4 += 30;
                i2++;
            }
            iArr2[i3] = (int) j;
            j >>>= 32;
            i4 -= 32;
            i -= 32;
            i3++;
        }
    }

    public static int divsteps30(int i, int i2, int i3, int[] iArr) {
        int i4 = 1;
        int i5 = 1;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < 30; i8++) {
            int i9 = i >> 31;
            int i10 = -(i3 & 1);
            int i11 = i3 + (((i2 ^ i9) - i9) & i10);
            i7 += ((i4 ^ i9) - i9) & i10;
            i5 += ((i6 ^ i9) - i9) & i10;
            int i12 = i9 & i10;
            i = (i ^ i12) - (i12 + 1);
            i2 += i11 & i12;
            i3 = i11 >> 1;
            i4 = (i4 + (i7 & i12)) << 1;
            i6 = (i6 + (i12 & i5)) << 1;
        }
        iArr[0] = i4;
        iArr[1] = i6;
        iArr[2] = i7;
        iArr[3] = i5;
        return i;
    }

    public static int divsteps30Var(int i, int i2, int i3, int[] iArr) {
        int i4;
        int i5 = 1;
        int i6 = 1;
        int i7 = 0;
        int i8 = 0;
        int i9 = 30;
        while (true) {
            int iNumberOfTrailingZeros = Integers.numberOfTrailingZeros(((-1) << i9) | i3);
            int i10 = i3 >> iNumberOfTrailingZeros;
            i5 <<= iNumberOfTrailingZeros;
            i7 <<= iNumberOfTrailingZeros;
            i -= iNumberOfTrailingZeros;
            i9 -= iNumberOfTrailingZeros;
            if (i9 <= 0) {
                iArr[0] = i5;
                iArr[1] = i7;
                iArr[2] = i8;
                iArr[3] = i6;
                return i;
            }
            if (i < 0) {
                i = -i;
                int i11 = -i2;
                int i12 = -i5;
                int i13 = -i7;
                int i14 = i + 1;
                if (i14 > i9) {
                    i14 = i9;
                }
                i4 = ((-1) >>> (32 - i14)) & 63 & (i10 * i11 * ((i10 * i10) - 2));
                i2 = i10;
                i10 = i11;
                i5 = i8;
                i8 = i12;
                i7 = i6;
                i6 = i13;
            } else {
                int i15 = i + 1;
                if (i15 > i9) {
                    i15 = i9;
                }
                i4 = ((-1) >>> (32 - i15)) & 15 & ((-((((i2 + 1) & 4) << 1) + i2)) * i10);
            }
            i3 = i10 + (i2 * i4);
            i8 += i5 * i4;
            i6 += i4 * i7;
        }
    }

    public static void encode30(int i, int[] iArr, int i2, int[] iArr2, int i3) {
        int i4 = 0;
        long j = 0;
        while (i > 0) {
            if (i4 < Math.min(30, i)) {
                j |= (iArr[i2] & 4294967295L) << i4;
                i4 += 32;
                i2++;
            }
            iArr2[i3] = ((int) j) & 1073741823;
            j >>>= 30;
            i4 -= 30;
            i -= 30;
            i3++;
        }
    }

    public static int getMaximumDivsteps(int i) {
        return ((i * 49) + (i < 46 ? 80 : 47)) / 17;
    }

    public static int inverse32(int i) {
        int i2 = (2 - (i * i)) * i;
        int i3 = i2 * (2 - (i * i2));
        int i4 = i3 * (2 - (i * i3));
        return i4 * (2 - (i * i4));
    }

    public static void invert(int[] iArr, int[] iArr2, int[] iArr3) {
        checkedModOddInverseVar(iArr, iArr2, iArr3);
    }

    public static int modOddInverse(int[] iArr, int[] iArr2, int[] iArr3) {
        int length = iArr.length;
        int iNumberOfLeadingZeros = (length << 5) - Integers.numberOfLeadingZeros(iArr[length - 1]);
        int i = (iNumberOfLeadingZeros + 29) / 30;
        int[] iArr4 = new int[4];
        int[] iArr5 = new int[i];
        int[] iArr6 = new int[i];
        int[] iArr7 = new int[i];
        int[] iArr8 = new int[i];
        int[] iArr9 = new int[i];
        int i2 = 0;
        iArr6[0] = 1;
        encode30(iNumberOfLeadingZeros, iArr2, 0, iArr8, 0);
        encode30(iNumberOfLeadingZeros, iArr, 0, iArr9, 0);
        System.arraycopy(iArr9, 0, iArr7, 0, i);
        int iInverse32 = inverse32(iArr9[0]);
        int maximumDivsteps = getMaximumDivsteps(iNumberOfLeadingZeros);
        int iDivsteps30 = -1;
        int i3 = 0;
        while (i3 < maximumDivsteps) {
            iDivsteps30 = divsteps30(iDivsteps30, iArr7[i2], iArr8[i2], iArr4);
            updateDE30(i, iArr5, iArr6, iArr4, iInverse32, iArr9);
            updateFG30(i, iArr7, iArr8, iArr4);
            i3 += 30;
            i2 = 0;
        }
        int i4 = iArr7[i - 1] >> 31;
        cnegate30(i, i4, iArr7);
        cnormalize30(i, i4, iArr5, iArr9);
        decode30(iNumberOfLeadingZeros, iArr5, i2, iArr3, i2);
        return Nat.equalTo(i, iArr7, 1) & Nat.equalToZero(i, iArr8);
    }

    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    public static boolean modOddInverseVar(int[] iArr, int[] iArr2, int[] iArr3) {
        int length = iArr.length;
        int iNumberOfLeadingZeros = (length << 5) - Integers.numberOfLeadingZeros(iArr[length - 1]);
        int i = (iNumberOfLeadingZeros + 29) / 30;
        int[] iArr4 = new int[4];
        int[] iArr5 = new int[i];
        int[] iArr6 = new int[i];
        int[] iArr7 = new int[i];
        int[] iArr8 = new int[i];
        int[] iArr9 = new int[i];
        ?? r10 = 0;
        iArr6[0] = 1;
        encode30(iNumberOfLeadingZeros, iArr2, 0, iArr8, 0);
        encode30(iNumberOfLeadingZeros, iArr, 0, iArr9, 0);
        System.arraycopy(iArr9, 0, iArr7, 0, i);
        int i2 = i - 1;
        int iNumberOfLeadingZeros2 = (-1) - (Integers.numberOfLeadingZeros(iArr8[i2] | 1) - (((i * 30) + 2) - iNumberOfLeadingZeros));
        int iInverse32 = inverse32(iArr9[0]);
        int maximumDivsteps = getMaximumDivsteps(iNumberOfLeadingZeros);
        int i3 = i;
        int i4 = 0;
        while (!Nat.isZero(i3, iArr8)) {
            if (i4 >= maximumDivsteps) {
                return r10;
            }
            i4 += 30;
            iNumberOfLeadingZeros2 = divsteps30Var(iNumberOfLeadingZeros2, iArr7[r10], iArr8[r10], iArr4);
            int[] iArr10 = iArr6;
            updateDE30(i, iArr5, iArr6, iArr4, iInverse32, iArr9);
            updateFG30(i3, iArr7, iArr8, iArr4);
            int i5 = i3 - 1;
            int i6 = iArr7[i5];
            int i7 = iArr8[i5];
            int i8 = i3 - 2;
            if (((i8 >> 31) | ((i6 >> 31) ^ i6) | ((i7 >> 31) ^ i7)) == 0) {
                iArr7[i8] = (i6 << 30) | iArr7[i8];
                iArr8[i8] = iArr8[i8] | (i7 << 30);
                i3--;
            }
            r10 = 0;
            iArr6 = iArr10;
        }
        int i9 = iArr7[i3 - 1] >> 31;
        int iNegate30 = iArr5[i2] >> 31;
        if (iNegate30 < 0) {
            iNegate30 = add30(i, iArr5, iArr9);
        }
        if (i9 < 0) {
            iNegate30 = negate30(i, iArr5);
            negate30(i3, iArr7);
        }
        if (!Nat.isOne(i3, iArr7)) {
            return r10;
        }
        if (iNegate30 < 0) {
            add30(i, iArr5, iArr9);
        }
        decode30(iNumberOfLeadingZeros, iArr5, r10, iArr3, r10);
        return true;
    }

    public static int negate30(int i, int[] iArr) {
        int i2 = i - 1;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = i3 - iArr[i4];
            iArr[i4] = 1073741823 & i5;
            i3 = i5 >> 30;
        }
        int i6 = i3 - iArr[i2];
        iArr[i2] = i6;
        return i6 >> 30;
    }

    public static int[] random(int[] iArr) {
        int length = iArr.length;
        Random random = new Random();
        int[] iArrCreate = Nat.create(length);
        int i = length - 1;
        int i2 = iArr[i];
        int i3 = i2 | (i2 >>> 1);
        int i4 = i3 | (i3 >>> 2);
        int i5 = i4 | (i4 >>> 4);
        int i6 = i5 | (i5 >>> 8);
        int i7 = i6 | (i6 >>> 16);
        do {
            for (int i8 = 0; i8 != length; i8++) {
                iArrCreate[i8] = random.nextInt();
            }
            iArrCreate[i] = iArrCreate[i] & i7;
        } while (Nat.gte(length, iArrCreate, iArr));
        return iArrCreate;
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        int length = iArr.length;
        if (Nat.sub(length, iArr2, iArr3, iArr4) != 0) {
            Nat.addTo(length, iArr, iArr4);
        }
    }

    public static void updateDE30(int i, int[] iArr, int[] iArr2, int[] iArr3, int i2, int[] iArr4) {
        int i3 = iArr3[0];
        int i4 = iArr3[1];
        int i5 = iArr3[2];
        int i6 = iArr3[3];
        int i7 = i - 1;
        int i8 = iArr[i7] >> 31;
        int i9 = iArr2[i7] >> 31;
        int i10 = (i3 & i8) + (i4 & i9);
        int i11 = (i8 & i5) + (i9 & i6);
        int i12 = iArr4[0];
        long j = i3;
        long j2 = iArr[0];
        long j3 = j * j2;
        long j4 = i4;
        long j5 = iArr2[0];
        long j6 = j3 + (j4 * j5);
        long j7 = i5;
        long j8 = i6;
        long j9 = (j2 * j7) + (j5 * j8);
        long j10 = i12;
        long j11 = i10 - (((((int) j6) * i2) + i10) & 1073741823);
        long j12 = i11 - (((((int) j9) * i2) + i11) & 1073741823);
        long j13 = (j6 + (j10 * j11)) >> 30;
        long j14 = (j9 + (j10 * j12)) >> 30;
        for (int i13 = 1; i13 < i; i13++) {
            int i14 = iArr4[i13];
            long j15 = iArr[i13];
            long j16 = iArr2[i13];
            long j17 = (j * j15) + (j4 * j16);
            long j18 = i14;
            long j19 = j13 + j17 + (j18 * j11);
            long j20 = j14 + (j15 * j7) + (j16 * j8) + (j18 * j12);
            int i15 = i13 - 1;
            iArr[i15] = ((int) j19) & 1073741823;
            j13 = j19 >> 30;
            iArr2[i15] = ((int) j20) & 1073741823;
            j14 = j20 >> 30;
        }
        iArr[i7] = (int) j13;
        iArr2[i7] = (int) j14;
    }

    public static void updateFG30(int i, int[] iArr, int[] iArr2, int[] iArr3) {
        int i2 = iArr3[0];
        int i3 = 1;
        int i4 = iArr3[1];
        int i5 = iArr3[2];
        int i6 = iArr3[3];
        long j = i2;
        long j2 = iArr[0];
        long j3 = i4;
        long j4 = iArr2[0];
        long j5 = i5;
        long j6 = i6;
        long j7 = ((j * j2) + (j3 * j4)) >> 30;
        long j8 = ((j2 * j5) + (j4 * j6)) >> 30;
        int i7 = 1;
        while (i7 < i) {
            long j9 = iArr[i7];
            long j10 = iArr2[i7];
            long j11 = j7 + (j * j9) + (j3 * j10);
            long j12 = j8 + (j9 * j5) + (j10 * j6);
            int i8 = i7 - 1;
            iArr[i8] = ((int) j11) & 1073741823;
            j7 = j11 >> 30;
            iArr2[i8] = 1073741823 & ((int) j12);
            j8 = j12 >> 30;
            i7++;
            i3 = 1;
        }
        int i9 = i - i3;
        iArr[i9] = (int) j7;
        iArr2[i9] = (int) j8;
    }
}
