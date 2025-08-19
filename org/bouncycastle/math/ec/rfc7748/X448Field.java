package org.bouncycastle.math.ec.rfc7748;

import org.bouncycastle.math.raw.Mod;

/* loaded from: classes41.dex */
public abstract class X448Field {
    public static final int[] P32 = {-1, -1, -1, -1, -1, -1, -1, -2, -1, -1, -1, -1, -1, -1};

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        int i = 0;
        do {
            iArr3[i] = iArr[i] + iArr2[i];
            i++;
        } while (i < 16);
    }

    public static void addOne(int[] iArr) {
        iArr[0] = iArr[0] + 1;
    }

    public static void addOne(int[] iArr, int i) {
        iArr[i] = iArr[i] + 1;
    }

    public static void carry(int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int i8 = iArr[7];
        int i9 = iArr[8];
        int i10 = iArr[9];
        int i11 = iArr[10];
        int i12 = iArr[11];
        int i13 = iArr[12];
        int i14 = iArr[13];
        int i15 = i2 + (i >>> 28);
        int i16 = i6 + (i5 >>> 28);
        int i17 = i10 + (i9 >>> 28);
        int i18 = i14 + (i13 >>> 28);
        int i19 = i3 + (i15 >>> 28);
        int i20 = i7 + (i16 >>> 28);
        int i21 = i11 + (i17 >>> 28);
        int i22 = iArr[14] + (i18 >>> 28);
        int i23 = i4 + (i19 >>> 28);
        int i24 = i8 + (i20 >>> 28);
        int i25 = i12 + (i21 >>> 28);
        int i26 = iArr[15] + (i22 >>> 28);
        int i27 = i26 >>> 28;
        int i28 = (i & 268435455) + i27;
        int i29 = (i5 & 268435455) + (i23 >>> 28);
        int i30 = (i9 & 268435455) + i27 + (i24 >>> 28);
        int i31 = (i13 & 268435455) + (i25 >>> 28);
        iArr[0] = i28 & 268435455;
        iArr[1] = (i15 & 268435455) + (i28 >>> 28);
        iArr[2] = i19 & 268435455;
        iArr[3] = i23 & 268435455;
        iArr[4] = i29 & 268435455;
        iArr[5] = (i16 & 268435455) + (i29 >>> 28);
        iArr[6] = i20 & 268435455;
        iArr[7] = i24 & 268435455;
        iArr[8] = i30 & 268435455;
        iArr[9] = (i17 & 268435455) + (i30 >>> 28);
        iArr[10] = i21 & 268435455;
        iArr[11] = i25 & 268435455;
        iArr[12] = i31 & 268435455;
        iArr[13] = (i18 & 268435455) + (i31 >>> 28);
        iArr[14] = i22 & 268435455;
        iArr[15] = i26 & 268435455;
    }

    public static void cmov(int i, int[] iArr, int i2, int[] iArr2, int i3) {
        int i4 = 0;
        do {
            int i5 = i3 + i4;
            int i6 = iArr2[i5];
            iArr2[i5] = i6 ^ ((iArr[i2 + i4] ^ i6) & i);
            i4++;
        } while (i4 < 16);
    }

    public static void cnegate(int i, int[] iArr) {
        int[] iArrCreate = create();
        sub(iArrCreate, iArr, iArrCreate);
        cmov(-i, iArrCreate, 0, iArr, 0);
    }

    public static void copy(int[] iArr, int i, int[] iArr2, int i2) {
        int i3 = 0;
        do {
            iArr2[i2 + i3] = iArr[i + i3];
            i3++;
        } while (i3 < 16);
    }

    public static int[] create() {
        return new int[16];
    }

    public static int[] createTable(int i) {
        return new int[i * 16];
    }

    public static void cswap(int i, int[] iArr, int[] iArr2) {
        int i2 = 0;
        int i3 = -i;
        do {
            int i4 = iArr[i2];
            int i5 = iArr2[i2];
            int i6 = (i4 ^ i5) & i3;
            iArr[i2] = i4 ^ i6;
            iArr2[i2] = i5 ^ i6;
            i2++;
        } while (i2 < 16);
    }

    public static void decode(byte[] bArr, int i, int[] iArr) {
        decode56(bArr, i, iArr, 0);
        decode56(bArr, i + 7, iArr, 2);
        decode56(bArr, i + 14, iArr, 4);
        decode56(bArr, i + 21, iArr, 6);
        decode56(bArr, i + 28, iArr, 8);
        decode56(bArr, i + 35, iArr, 10);
        decode56(bArr, i + 42, iArr, 12);
        decode56(bArr, i + 49, iArr, 14);
    }

    public static void decode(int[] iArr, int i, int[] iArr2) {
        decode224(iArr, i, iArr2, 0);
        decode224(iArr, i + 7, iArr2, 8);
    }

    public static void decode224(int[] iArr, int i, int[] iArr2, int i2) {
        int i3 = iArr[i];
        int i4 = iArr[i + 1];
        int i5 = iArr[i + 2];
        int i6 = iArr[i + 3];
        int i7 = iArr[i + 4];
        int i8 = iArr[i + 5];
        int i9 = iArr[i + 6];
        iArr2[i2] = i3 & 268435455;
        iArr2[i2 + 1] = ((i3 >>> 28) | (i4 << 4)) & 268435455;
        iArr2[i2 + 2] = ((i4 >>> 24) | (i5 << 8)) & 268435455;
        iArr2[i2 + 3] = ((i5 >>> 20) | (i6 << 12)) & 268435455;
        iArr2[i2 + 4] = ((i6 >>> 16) | (i7 << 16)) & 268435455;
        iArr2[i2 + 5] = ((i7 >>> 12) | (i8 << 20)) & 268435455;
        iArr2[i2 + 6] = ((i8 >>> 8) | (i9 << 24)) & 268435455;
        iArr2[i2 + 7] = i9 >>> 4;
    }

    public static int decode24(byte[] bArr, int i) {
        int i2 = i + 1;
        return ((bArr[i2 + 1] & 255) << 16) | (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
    }

    public static int decode32(byte[] bArr, int i) {
        int i2 = i + 1;
        int i3 = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i4 = i2 + 1;
        return (bArr[i4 + 1] << 24) | i3 | ((bArr[i4] & 255) << 16);
    }

    public static void decode56(byte[] bArr, int i, int[] iArr, int i2) {
        int iDecode32 = decode32(bArr, i);
        int iDecode24 = decode24(bArr, i + 4);
        iArr[i2] = 268435455 & iDecode32;
        iArr[i2 + 1] = (iDecode24 << 4) | (iDecode32 >>> 28);
    }

    public static void encode(int[] iArr, byte[] bArr, int i) {
        encode56(iArr, 0, bArr, i);
        encode56(iArr, 2, bArr, i + 7);
        encode56(iArr, 4, bArr, i + 14);
        encode56(iArr, 6, bArr, i + 21);
        encode56(iArr, 8, bArr, i + 28);
        encode56(iArr, 10, bArr, i + 35);
        encode56(iArr, 12, bArr, i + 42);
        encode56(iArr, 14, bArr, i + 49);
    }

    public static void encode(int[] iArr, int[] iArr2, int i) {
        encode224(iArr, 0, iArr2, i);
        encode224(iArr, 8, iArr2, i + 7);
    }

    public static void encode224(int[] iArr, int i, int[] iArr2, int i2) {
        int i3 = iArr[i];
        int i4 = iArr[i + 1];
        int i5 = iArr[i + 2];
        int i6 = iArr[i + 3];
        int i7 = iArr[i + 4];
        int i8 = iArr[i + 5];
        int i9 = iArr[i + 6];
        int i10 = iArr[i + 7];
        iArr2[i2] = i3 | (i4 << 28);
        iArr2[i2 + 1] = (i4 >>> 4) | (i5 << 24);
        iArr2[i2 + 2] = (i5 >>> 8) | (i6 << 20);
        iArr2[i2 + 3] = (i6 >>> 12) | (i7 << 16);
        iArr2[i2 + 4] = (i7 >>> 16) | (i8 << 12);
        iArr2[i2 + 5] = (i8 >>> 20) | (i9 << 8);
        iArr2[i2 + 6] = (i10 << 4) | (i9 >>> 24);
    }

    public static void encode24(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) i;
        int i3 = i2 + 1;
        bArr[i3] = (byte) (i >>> 8);
        bArr[i3 + 1] = (byte) (i >>> 16);
    }

    public static void encode32(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) i;
        int i3 = i2 + 1;
        bArr[i3] = (byte) (i >>> 8);
        int i4 = i3 + 1;
        bArr[i4] = (byte) (i >>> 16);
        bArr[i4 + 1] = (byte) (i >>> 24);
    }

    public static void encode56(int[] iArr, int i, byte[] bArr, int i2) {
        int i3 = iArr[i];
        int i4 = iArr[i + 1];
        encode32((i4 << 28) | i3, bArr, i2);
        encode24(i4 >>> 4, bArr, i2 + 4);
    }

    public static void inv(int[] iArr, int[] iArr2) {
        int[] iArrCreate = create();
        int[] iArr3 = new int[14];
        copy(iArr, 0, iArrCreate, 0);
        normalize(iArrCreate);
        encode(iArrCreate, iArr3, 0);
        Mod.modOddInverse(P32, iArr3, iArr3);
        decode(iArr3, 0, iArr2);
    }

    public static void invVar(int[] iArr, int[] iArr2) {
        int[] iArrCreate = create();
        int[] iArr3 = new int[14];
        copy(iArr, 0, iArrCreate, 0);
        normalize(iArrCreate);
        encode(iArrCreate, iArr3, 0);
        Mod.modOddInverseVar(P32, iArr3, iArr3);
        decode(iArr3, 0, iArr2);
    }

    public static int isZero(int[] iArr) {
        int i = 0;
        int i2 = 0;
        do {
            i2 |= iArr[i];
            i++;
        } while (i < 16);
        return (((i2 >>> 1) | (i2 & 1)) - 1) >> 31;
    }

    public static boolean isZeroVar(int[] iArr) {
        return isZero(iArr) != 0;
    }

    public static void mul(int[] iArr, int i, int[] iArr2) {
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        int i6 = iArr[4];
        int i7 = iArr[5];
        int i8 = iArr[6];
        int i9 = iArr[7];
        int i10 = iArr[8];
        int i11 = iArr[9];
        int i12 = iArr[10];
        int i13 = iArr[11];
        int i14 = iArr[12];
        int i15 = iArr[13];
        int i16 = iArr[14];
        int i17 = iArr[15];
        long j = i;
        long j2 = i3 * j;
        int i18 = ((int) j2) & 268435455;
        long j3 = i7 * j;
        int i19 = ((int) j3) & 268435455;
        long j4 = i11 * j;
        int i20 = ((int) j4) & 268435455;
        long j5 = i15 * j;
        int i21 = ((int) j5) & 268435455;
        long j6 = (j2 >>> 28) + (i4 * j);
        iArr2[2] = ((int) j6) & 268435455;
        long j7 = (j3 >>> 28) + (i8 * j);
        iArr2[6] = ((int) j7) & 268435455;
        long j8 = (j4 >>> 28) + (i12 * j);
        iArr2[10] = ((int) j8) & 268435455;
        long j9 = (j5 >>> 28) + (i16 * j);
        iArr2[14] = ((int) j9) & 268435455;
        long j10 = (j6 >>> 28) + (i5 * j);
        iArr2[3] = ((int) j10) & 268435455;
        long j11 = (j7 >>> 28) + (i9 * j);
        iArr2[7] = ((int) j11) & 268435455;
        long j12 = (j8 >>> 28) + (i13 * j);
        iArr2[11] = ((int) j12) & 268435455;
        long j13 = (j9 >>> 28) + (i17 * j);
        iArr2[15] = ((int) j13) & 268435455;
        long j14 = j13 >>> 28;
        long j15 = (j10 >>> 28) + (i6 * j);
        iArr2[4] = ((int) j15) & 268435455;
        long j16 = (j11 >>> 28) + j14 + (i10 * j);
        iArr2[8] = ((int) j16) & 268435455;
        long j17 = (j12 >>> 28) + (i14 * j);
        iArr2[12] = ((int) j17) & 268435455;
        long j18 = j14 + (i2 * j);
        iArr2[0] = ((int) j18) & 268435455;
        iArr2[1] = i18 + ((int) (j18 >>> 28));
        iArr2[5] = i19 + ((int) (j15 >>> 28));
        iArr2[9] = i20 + ((int) (j16 >>> 28));
        iArr2[13] = i21 + ((int) (j17 >>> 28));
    }

    public static void mul(int[] iArr, int[] iArr2, int[] iArr3) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int i8 = iArr[7];
        int i9 = iArr[8];
        int i10 = iArr[9];
        int i11 = iArr[10];
        int i12 = iArr[11];
        int i13 = iArr[12];
        int i14 = iArr[13];
        int i15 = iArr[14];
        int i16 = iArr[15];
        int i17 = iArr2[0];
        int i18 = iArr2[1];
        int i19 = iArr2[2];
        int i20 = iArr2[3];
        int i21 = iArr2[4];
        int i22 = iArr2[5];
        int i23 = iArr2[6];
        int i24 = iArr2[7];
        int i25 = iArr2[8];
        int i26 = iArr2[9];
        int i27 = iArr2[10];
        int i28 = iArr2[11];
        int i29 = iArr2[12];
        int i30 = iArr2[13];
        int i31 = iArr2[14];
        int i32 = iArr2[15];
        int i33 = i + i9;
        int i34 = i2 + i10;
        int i35 = i4 + i12;
        int i36 = i6 + i14;
        int i37 = i20 + i28;
        long j = i;
        long j2 = i17;
        long j3 = j * j2;
        long j4 = i8;
        long j5 = i18;
        long j6 = j4 * j5;
        long j7 = i7;
        long j8 = i19;
        long j9 = j6 + (j7 * j8);
        long j10 = i6;
        long j11 = i20;
        long j12 = j9 + (j10 * j11);
        long j13 = i5;
        long j14 = i21;
        long j15 = j12 + (j13 * j14);
        long j16 = i4;
        long j17 = i22;
        long j18 = j15 + (j16 * j17);
        long j19 = i3;
        long j20 = i23;
        long j21 = j18 + (j19 * j20);
        long j22 = i2;
        long j23 = i24;
        long j24 = j21 + (j22 * j23);
        long j25 = i9;
        long j26 = i25;
        long j27 = j25 * j26;
        long j28 = i16;
        long j29 = i26;
        long j30 = j28 * j29;
        long j31 = i15;
        long j32 = i27;
        long j33 = j30 + (j31 * j32);
        long j34 = i14;
        long j35 = i28;
        long j36 = j33 + (j34 * j35);
        long j37 = i13;
        long j38 = i29;
        long j39 = j36 + (j37 * j38);
        long j40 = i12;
        long j41 = i30;
        long j42 = j39 + (j40 * j41);
        long j43 = i11;
        long j44 = i31;
        long j45 = j42 + (j43 * j44);
        long j46 = i10;
        long j47 = i32;
        long j48 = j45 + (j46 * j47);
        long j49 = i33;
        long j50 = i17 + i25;
        long j51 = j49 * j50;
        long j52 = i8 + i16;
        long j53 = i18 + i26;
        long j54 = j52 * j53;
        long j55 = i7 + i15;
        long j56 = i19 + i27;
        long j57 = j54 + (j55 * j56);
        long j58 = i36;
        long j59 = i37;
        long j60 = j57 + (j58 * j59);
        long j61 = i5 + i13;
        long j62 = i21 + i29;
        long j63 = j60 + (j61 * j62);
        long j64 = i35;
        long j65 = i22 + i30;
        long j66 = j63 + (j64 * j65);
        long j67 = i3 + i11;
        long j68 = i23 + i31;
        long j69 = i34;
        long j70 = i24 + i32;
        long j71 = j66 + (j67 * j68) + (j69 * j70);
        long j72 = ((j3 + j27) + j71) - j24;
        int i38 = ((int) j72) & 268435455;
        long j73 = ((j48 + j51) - j3) + j71;
        int i39 = ((int) j73) & 268435455;
        long j74 = (j22 * j2) + (j * j5);
        long j75 = (j52 * j56) + (j55 * j59) + (j58 * j62) + (j61 * j65) + (j64 * j68) + (j67 * j70);
        long j76 = (j72 >>> 28) + (((j74 + ((j46 * j26) + (j25 * j29))) + j75) - ((((((j4 * j8) + (j7 * j11)) + (j10 * j14)) + (j13 * j17)) + (j16 * j20)) + (j19 * j23)));
        int i40 = ((int) j76) & 268435455;
        long j77 = (j73 >>> 28) + ((((((((j28 * j32) + (j31 * j35)) + (j34 * j38)) + (j37 * j41)) + (j40 * j44)) + (j43 * j47)) + ((j69 * j50) + (j49 * j53))) - j74) + j75;
        int i41 = ((int) j77) & 268435455;
        long j78 = (j19 * j2) + (j22 * j5) + (j * j8);
        long j79 = (j52 * j59) + (j55 * j62) + (j58 * j65) + (j61 * j68) + (j64 * j70);
        long j80 = (j76 >>> 28) + (((j78 + (((j43 * j26) + (j46 * j29)) + (j25 * j32))) + j79) - (((((j4 * j11) + (j7 * j14)) + (j10 * j17)) + (j13 * j20)) + (j16 * j23)));
        int i42 = ((int) j80) & 268435455;
        long j81 = (j77 >>> 28) + (((((((j28 * j35) + (j31 * j38)) + (j34 * j41)) + (j37 * j44)) + (j40 * j47)) + (((j67 * j50) + (j69 * j53)) + (j49 * j56))) - j78) + j79;
        int i43 = ((int) j81) & 268435455;
        long j82 = (j16 * j2) + (j19 * j5) + (j22 * j8) + (j * j11);
        long j83 = (j52 * j62) + (j55 * j65) + (j58 * j68) + (j61 * j70);
        long j84 = (j80 >>> 28) + (((j82 + ((((j40 * j26) + (j43 * j29)) + (j46 * j32)) + (j25 * j35))) + j83) - ((((j4 * j14) + (j7 * j17)) + (j10 * j20)) + (j13 * j23)));
        int i44 = ((int) j84) & 268435455;
        long j85 = (j81 >>> 28) + ((((((j28 * j38) + (j31 * j41)) + (j34 * j44)) + (j37 * j47)) + ((((j64 * j50) + (j67 * j53)) + (j69 * j56)) + (j49 * j59))) - j82) + j83;
        int i45 = ((int) j85) & 268435455;
        long j86 = (j13 * j2) + (j16 * j5) + (j19 * j8) + (j22 * j11) + (j * j14);
        long j87 = (j52 * j65) + (j55 * j68) + (j58 * j70);
        long j88 = (j84 >>> 28) + (((j86 + (((((j37 * j26) + (j40 * j29)) + (j43 * j32)) + (j46 * j35)) + (j25 * j38))) + j87) - (((j4 * j17) + (j7 * j20)) + (j10 * j23)));
        int i46 = ((int) j88) & 268435455;
        long j89 = (j85 >>> 28) + (((((j28 * j41) + (j31 * j44)) + (j34 * j47)) + (((((j61 * j50) + (j64 * j53)) + (j67 * j56)) + (j69 * j59)) + (j49 * j62))) - j86) + j87;
        int i47 = ((int) j89) & 268435455;
        long j90 = (j10 * j2) + (j13 * j5) + (j16 * j8) + (j19 * j11) + (j22 * j14) + (j * j17);
        long j91 = (j52 * j68) + (j55 * j70);
        long j92 = (j88 >>> 28) + (((j90 + ((((((j34 * j26) + (j37 * j29)) + (j40 * j32)) + (j43 * j35)) + (j46 * j38)) + (j25 * j41))) + j91) - ((j4 * j20) + (j7 * j23)));
        int i48 = ((int) j92) & 268435455;
        long j93 = (j89 >>> 28) + ((((j28 * j44) + (j31 * j47)) + ((((((j58 * j50) + (j61 * j53)) + (j64 * j56)) + (j67 * j59)) + (j69 * j62)) + (j49 * j65))) - j90) + j91;
        int i49 = ((int) j93) & 268435455;
        long j94 = (j7 * j2) + (j10 * j5) + (j13 * j8) + (j16 * j11) + (j19 * j14) + (j22 * j17) + (j * j20);
        long j95 = j52 * j70;
        long j96 = (j92 >>> 28) + (((j94 + (((((((j31 * j26) + (j34 * j29)) + (j37 * j32)) + (j40 * j35)) + (j43 * j38)) + (j46 * j41)) + (j25 * j44))) + j95) - (j4 * j23));
        int i50 = ((int) j96) & 268435455;
        long j97 = (j93 >>> 28) + (((j28 * j47) + (((((((j55 * j50) + (j58 * j53)) + (j61 * j56)) + (j64 * j59)) + (j67 * j62)) + (j69 * j65)) + (j49 * j68))) - j94) + j95;
        int i51 = ((int) j97) & 268435455;
        long j98 = (j2 * j4) + (j5 * j7) + (j10 * j8) + (j13 * j11) + (j16 * j14) + (j19 * j17) + (j22 * j20) + (j * j23);
        long j99 = (j52 * j50) + (j55 * j53) + (j58 * j56) + (j61 * j59) + (j64 * j62) + (j67 * j65) + (j69 * j68) + (j49 * j70);
        long j100 = (j96 >>> 28) + j98 + (j28 * j26) + (j29 * j31) + (j34 * j32) + (j37 * j35) + (j40 * j38) + (j43 * j41) + (j46 * j44) + (j25 * j47);
        int i52 = ((int) j100) & 268435455;
        long j101 = (j97 >>> 28) + (j99 - j98);
        int i53 = ((int) j101) & 268435455;
        long j102 = j101 >>> 28;
        long j103 = (j100 >>> 28) + j102 + i39;
        long j104 = j102 + i38;
        iArr3[0] = ((int) j104) & 268435455;
        iArr3[1] = i40 + ((int) (j104 >>> 28));
        iArr3[2] = i42;
        iArr3[3] = i44;
        iArr3[4] = i46;
        iArr3[5] = i48;
        iArr3[6] = i50;
        iArr3[7] = i52;
        iArr3[8] = ((int) j103) & 268435455;
        iArr3[9] = i41 + ((int) (j103 >>> 28));
        iArr3[10] = i43;
        iArr3[11] = i45;
        iArr3[12] = i47;
        iArr3[13] = i49;
        iArr3[14] = i51;
        iArr3[15] = i53;
    }

    public static void negate(int[] iArr, int[] iArr2) {
        sub(create(), iArr, iArr2);
    }

    public static void normalize(int[] iArr) {
        reduce(iArr, 1);
        reduce(iArr, -1);
    }

    public static void one(int[] iArr) {
        int i = 1;
        iArr[0] = 1;
        do {
            iArr[i] = 0;
            i++;
        } while (i < 16);
    }

    public static void powPm3d4(int[] iArr, int[] iArr2) {
        int[] iArrCreate = create();
        sqr(iArr, iArrCreate);
        mul(iArr, iArrCreate, iArrCreate);
        int[] iArrCreate2 = create();
        sqr(iArrCreate, iArrCreate2);
        mul(iArr, iArrCreate2, iArrCreate2);
        int[] iArrCreate3 = create();
        sqr(iArrCreate2, 3, iArrCreate3);
        mul(iArrCreate2, iArrCreate3, iArrCreate3);
        int[] iArrCreate4 = create();
        sqr(iArrCreate3, 3, iArrCreate4);
        mul(iArrCreate2, iArrCreate4, iArrCreate4);
        int[] iArrCreate5 = create();
        sqr(iArrCreate4, 9, iArrCreate5);
        mul(iArrCreate4, iArrCreate5, iArrCreate5);
        int[] iArrCreate6 = create();
        sqr(iArrCreate5, iArrCreate6);
        mul(iArr, iArrCreate6, iArrCreate6);
        int[] iArrCreate7 = create();
        sqr(iArrCreate6, 18, iArrCreate7);
        mul(iArrCreate5, iArrCreate7, iArrCreate7);
        int[] iArrCreate8 = create();
        sqr(iArrCreate7, 37, iArrCreate8);
        mul(iArrCreate7, iArrCreate8, iArrCreate8);
        int[] iArrCreate9 = create();
        sqr(iArrCreate8, 37, iArrCreate9);
        mul(iArrCreate7, iArrCreate9, iArrCreate9);
        int[] iArrCreate10 = create();
        sqr(iArrCreate9, 111, iArrCreate10);
        mul(iArrCreate9, iArrCreate10, iArrCreate10);
        int[] iArrCreate11 = create();
        sqr(iArrCreate10, iArrCreate11);
        mul(iArr, iArrCreate11, iArrCreate11);
        int[] iArrCreate12 = create();
        sqr(iArrCreate11, 223, iArrCreate12);
        mul(iArrCreate12, iArrCreate10, iArr2);
    }

    public static void reduce(int[] iArr, int i) {
        int i2;
        int i3 = iArr[15];
        int i4 = i3 & 268435455;
        long j = (i3 >>> 28) + i;
        int i5 = 0;
        long j2 = j;
        while (true) {
            i2 = 8;
            if (i5 >= 8) {
                break;
            }
            long j3 = j2 + (4294967295L & iArr[i5]);
            iArr[i5] = ((int) j3) & 268435455;
            j2 = j3 >> 28;
            i5++;
        }
        long j4 = j2 + j;
        do {
            long j5 = j4 + (iArr[i2] & 4294967295L);
            iArr[i2] = ((int) j5) & 268435455;
            j4 = j5 >> 28;
            i2++;
        } while (i2 < 15);
        iArr[15] = i4 + ((int) j4);
    }

    public static void sqr(int[] iArr, int i, int[] iArr2) {
        sqr(iArr, iArr2);
        while (true) {
            i--;
            if (i <= 0) {
                return;
            } else {
                sqr(iArr2, iArr2);
            }
        }
    }

    public static void sqr(int[] iArr, int[] iArr2) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int i8 = iArr[7];
        int i9 = iArr[8];
        int i10 = iArr[9];
        int i11 = iArr[10];
        int i12 = iArr[11];
        int i13 = iArr[12];
        int i14 = iArr[13];
        int i15 = iArr[14];
        int i16 = iArr[15];
        int i17 = i5 * 2;
        int i18 = i13 * 2;
        int i19 = i14 * 2;
        int i20 = i15 * 2;
        int i21 = i3 + i11;
        int i22 = i4 + i12;
        int i23 = i5 + i13;
        int i24 = i6 + i14;
        int i25 = i7 + i15;
        int i26 = i8 + i16;
        int i27 = i23 * 2;
        int i28 = i25 * 2;
        long j = i;
        long j2 = j * j;
        long j3 = i8;
        long j4 = i2 * 2;
        long j5 = j3 * j4;
        long j6 = i7;
        long j7 = i3 * 2;
        long j8 = j5 + (j6 * j7);
        long j9 = i6;
        long j10 = i4 * 2;
        long j11 = j8 + (j9 * j10);
        long j12 = i5;
        long j13 = j11 + (j12 * j12);
        long j14 = i9;
        long j15 = i16;
        long j16 = i10 * 2;
        long j17 = j15 * j16;
        long j18 = i15;
        long j19 = i11 * 2;
        long j20 = j17 + (j18 * j19);
        long j21 = i14;
        long j22 = i12 * 2;
        long j23 = j20 + (j21 * j22);
        long j24 = i13;
        long j25 = i + i9;
        long j26 = i26;
        long j27 = (r66 * 2) & 4294967295L;
        long j28 = i25;
        long j29 = (i21 * 2) & 4294967295L;
        long j30 = (j26 * j27) + (j28 * j29);
        long j31 = i24;
        long j32 = (i22 * 2) & 4294967295L;
        long j33 = j30 + (j31 * j32);
        long j34 = i23;
        long j35 = j33 + (j34 * j34);
        long j36 = ((j2 + (j14 * j14)) + j35) - j13;
        int i29 = ((int) j36) & 268435455;
        long j37 = (((j23 + (j24 * j24)) + (j25 * j25)) - j2) + j35;
        int i30 = ((int) j37) & 268435455;
        long j38 = i2;
        long j39 = i * 2;
        long j40 = j38 * j39;
        long j41 = i17;
        long j42 = (j3 * j7) + (j6 * j10) + (j9 * j41);
        long j43 = i10;
        long j44 = i9 * 2;
        long j45 = (j15 * j19) + (j18 * j22);
        long j46 = i18;
        long j47 = i2 + i10;
        long j48 = (r11 * 2) & 4294967295L;
        long j49 = i27 & 4294967295L;
        long j50 = (j26 * j29) + (j28 * j32) + (j31 * j49);
        long j51 = (j36 >>> 28) + (((j40 + (j43 * j44)) + j50) - j42);
        int i31 = ((int) j51) & 268435455;
        long j52 = (j37 >>> 28) + (((j45 + (j21 * j46)) + (j47 * j48)) - j40) + j50;
        int i32 = ((int) j52) & 268435455;
        long j53 = i3;
        long j54 = (j53 * j39) + (j38 * j38);
        long j55 = (j3 * j10) + (j6 * j41) + (j9 * j9);
        long j56 = i11;
        long j57 = i21;
        long j58 = (j26 * j32) + (j28 * j49) + (j31 * j31);
        long j59 = (j51 >>> 28) + (((j54 + ((j56 * j44) + (j43 * j43))) + j58) - j55);
        int i33 = ((int) j59) & 268435455;
        long j60 = (j52 >>> 28) + (((((j15 * j22) + (j18 * j46)) + (j21 * j21)) + ((j57 * j48) + (j47 * j47))) - j54) + j58;
        int i34 = ((int) j60) & 268435455;
        long j61 = i4;
        long j62 = (j61 * j39) + (j53 * j4);
        long j63 = i6 * 2;
        long j64 = (j3 * j41) + (j6 * j63);
        long j65 = i12;
        long j66 = i19;
        long j67 = i22;
        long j68 = (i24 * 2) & 4294967295L;
        long j69 = (j49 * j26) + (j28 * j68);
        long j70 = (j59 >>> 28) + (((j62 + ((j65 * j44) + (j56 * j16))) + j69) - j64);
        int i35 = ((int) j70) & 268435455;
        long j71 = (j60 >>> 28) + ((((j15 * j46) + (j18 * j66)) + ((j67 * j48) + (j57 * j27))) - j62) + j69;
        int i36 = ((int) j71) & 268435455;
        long j72 = (j12 * j39) + (j61 * j4) + (j53 * j53);
        long j73 = (j15 * j66) + (j18 * j18);
        long j74 = (j34 * j48) + (j67 * j27) + (j57 * j57);
        long j75 = (j26 * j68) + (j28 * j28);
        long j76 = (j70 >>> 28) + (((j72 + (((j24 * j44) + (j65 * j16)) + (j56 * j56))) + j75) - ((j3 * j63) + (j6 * j6)));
        int i37 = ((int) j76) & 268435455;
        long j77 = (j71 >>> 28) + ((j73 + j74) - j72) + j75;
        int i38 = ((int) j77) & 268435455;
        long j78 = (j9 * j39) + (j12 * j4) + (j61 * j7);
        long j79 = (i28 & 4294967295L) * j26;
        long j80 = (j76 >>> 28) + (((j78 + (((j21 * j44) + (j24 * j16)) + (j65 * j19))) + j79) - ((i7 * 2) * j3));
        int i39 = ((int) j80) & 268435455;
        long j81 = (j77 >>> 28) + (((i20 * j15) + (((j31 * j48) + (j34 * j27)) + (j67 * j29))) - j78) + j79;
        int i40 = ((int) j81) & 268435455;
        long j82 = (j6 * j39) + (j9 * j4) + (j12 * j7) + (j61 * j61);
        long j83 = j26 * j26;
        long j84 = (j80 >>> 28) + (((j82 + ((((j18 * j44) + (j21 * j16)) + (j24 * j19)) + (j65 * j65))) + j83) - (j3 * j3));
        int i41 = ((int) j84) & 268435455;
        long j85 = (j81 >>> 28) + (((j15 * j15) + ((((j28 * j48) + (j31 * j27)) + (j34 * j29)) + (j67 * j67))) - j82) + j83;
        int i42 = ((int) j85) & 268435455;
        long j86 = (j3 * j39) + (j6 * j4) + (j9 * j7) + (j12 * j10);
        long j87 = (j84 >>> 28) + (j44 * j15) + (j18 * j16) + (j21 * j19) + (j24 * j22) + j86;
        int i43 = ((int) j87) & 268435455;
        long j88 = (j85 >>> 28) + (((((j48 * j26) + (j28 * j27)) + (j31 * j29)) + (j34 * j32)) - j86);
        int i44 = ((int) j88) & 268435455;
        long j89 = j88 >>> 28;
        long j90 = (j87 >>> 28) + j89 + i30;
        long j91 = j89 + i29;
        iArr2[0] = ((int) j91) & 268435455;
        iArr2[1] = i31 + ((int) (j91 >>> 28));
        iArr2[2] = i33;
        iArr2[3] = i35;
        iArr2[4] = i37;
        iArr2[5] = i39;
        iArr2[6] = i41;
        iArr2[7] = i43;
        iArr2[8] = ((int) j90) & 268435455;
        iArr2[9] = i32 + ((int) (j90 >>> 28));
        iArr2[10] = i34;
        iArr2[11] = i36;
        iArr2[12] = i38;
        iArr2[13] = i40;
        iArr2[14] = i42;
        iArr2[15] = i44;
    }

    public static boolean sqrtRatioVar(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreate = create();
        int[] iArrCreate2 = create();
        sqr(iArr, iArrCreate);
        mul(iArrCreate, iArr2, iArrCreate);
        sqr(iArrCreate, iArrCreate2);
        mul(iArrCreate, iArr, iArrCreate);
        mul(iArrCreate2, iArr, iArrCreate2);
        mul(iArrCreate2, iArr2, iArrCreate2);
        int[] iArrCreate3 = create();
        powPm3d4(iArrCreate2, iArrCreate3);
        mul(iArrCreate3, iArrCreate, iArrCreate3);
        int[] iArrCreate4 = create();
        sqr(iArrCreate3, iArrCreate4);
        mul(iArrCreate4, iArr2, iArrCreate4);
        sub(iArr, iArrCreate4, iArrCreate4);
        normalize(iArrCreate4);
        if (!isZeroVar(iArrCreate4)) {
            return false;
        }
        copy(iArrCreate3, 0, iArr3, 0);
        return true;
    }

    public static void sub(int[] iArr, int[] iArr2, int[] iArr3) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int i8 = iArr[7];
        int i9 = iArr[8];
        int i10 = iArr[9];
        int i11 = iArr[10];
        int i12 = iArr[11];
        int i13 = iArr[12];
        int i14 = iArr[13];
        int i15 = iArr[14];
        int i16 = iArr[15];
        int i17 = iArr2[0];
        int i18 = iArr2[1];
        int i19 = iArr2[2];
        int i20 = iArr2[3];
        int i21 = iArr2[4];
        int i22 = iArr2[5];
        int i23 = iArr2[6];
        int i24 = iArr2[7];
        int i25 = iArr2[8];
        int i26 = iArr2[9];
        int i27 = iArr2[10];
        int i28 = iArr2[11];
        int i29 = iArr2[12];
        int i30 = iArr2[13];
        int i31 = (i2 + 536870910) - i18;
        int i32 = (i6 + 536870910) - i22;
        int i33 = (i10 + 536870910) - i26;
        int i34 = (i14 + 536870910) - i30;
        int i35 = ((i3 + 536870910) - i19) + (i31 >>> 28);
        int i36 = ((i7 + 536870910) - i23) + (i32 >>> 28);
        int i37 = ((i11 + 536870910) - i27) + (i33 >>> 28);
        int i38 = ((i15 + 536870910) - iArr2[14]) + (i34 >>> 28);
        int i39 = ((i4 + 536870910) - i20) + (i35 >>> 28);
        int i40 = ((i8 + 536870910) - i24) + (i36 >>> 28);
        int i41 = ((i12 + 536870910) - i28) + (i37 >>> 28);
        int i42 = ((i16 + 536870910) - iArr2[15]) + (i38 >>> 28);
        int i43 = i42 >>> 28;
        int i44 = ((i + 536870910) - i17) + i43;
        int i45 = ((i5 + 536870910) - i21) + (i39 >>> 28);
        int i46 = ((i9 + 536870908) - i25) + i43 + (i40 >>> 28);
        int i47 = ((i13 + 536870910) - i29) + (i41 >>> 28);
        iArr3[0] = i44 & 268435455;
        iArr3[1] = (i31 & 268435455) + (i44 >>> 28);
        iArr3[2] = i35 & 268435455;
        iArr3[3] = i39 & 268435455;
        iArr3[4] = i45 & 268435455;
        iArr3[5] = (i32 & 268435455) + (i45 >>> 28);
        iArr3[6] = i36 & 268435455;
        iArr3[7] = i40 & 268435455;
        iArr3[8] = i46 & 268435455;
        iArr3[9] = (i33 & 268435455) + (i46 >>> 28);
        iArr3[10] = i37 & 268435455;
        iArr3[11] = i41 & 268435455;
        iArr3[12] = i47 & 268435455;
        iArr3[13] = (i34 & 268435455) + (i47 >>> 28);
        iArr3[14] = i38 & 268435455;
        iArr3[15] = i42 & 268435455;
    }

    public static void subOne(int[] iArr) {
        int[] iArrCreate = create();
        iArrCreate[0] = 1;
        sub(iArr, iArrCreate, iArr);
    }

    public static void zero(int[] iArr) {
        int i = 0;
        do {
            iArr[i] = 0;
            i++;
        } while (i < 16);
    }
}
