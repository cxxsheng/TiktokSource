package org.bouncycastle.pqc.crypto.sphincs;

import org.bouncycastle.util.Pack;

/* loaded from: classes41.dex */
public class Permute {
    public static void permute(int i, int[] iArr) {
        int i2 = 16;
        if (iArr.length != 16) {
            throw new IllegalArgumentException();
        }
        if (i % 2 != 0) {
            throw new IllegalArgumentException("Number of rounds must be even");
        }
        char c = 0;
        int i3 = iArr[0];
        int i4 = iArr[1];
        int i5 = iArr[2];
        int i6 = iArr[3];
        int iRotl = iArr[4];
        int iRotl2 = iArr[5];
        int iRotl3 = iArr[6];
        int i7 = 7;
        int iRotl4 = iArr[7];
        int i8 = 8;
        int i9 = iArr[8];
        int i10 = iArr[9];
        int i11 = iArr[10];
        int i12 = iArr[11];
        int iRotl5 = iArr[12];
        int iRotl6 = iArr[13];
        int iRotl7 = iArr[14];
        int iRotl8 = iArr[15];
        while (i > 0) {
            int i13 = i3 + iRotl;
            int iRotl9 = rotl(iRotl5 ^ i13, i2);
            int i14 = i9 + iRotl9;
            int iRotl10 = rotl(iRotl ^ i14, 12);
            int i15 = i13 + iRotl10;
            int iRotl11 = rotl(iRotl9 ^ i15, i8);
            int i16 = i14 + iRotl11;
            int iRotl12 = rotl(iRotl10 ^ i16, i7);
            int i17 = i4 + iRotl2;
            int iRotl13 = rotl(iRotl6 ^ i17, i2);
            int i18 = i10 + iRotl13;
            int iRotl14 = rotl(iRotl2 ^ i18, 12);
            int i19 = i17 + iRotl14;
            int iRotl15 = rotl(iRotl13 ^ i19, i8);
            int i20 = i18 + iRotl15;
            int iRotl16 = rotl(iRotl14 ^ i20, i7);
            int i21 = i5 + iRotl3;
            int iRotl17 = rotl(iRotl7 ^ i21, i2);
            int i22 = i11 + iRotl17;
            int iRotl18 = rotl(iRotl3 ^ i22, 12);
            int i23 = i21 + iRotl18;
            int iRotl19 = rotl(iRotl17 ^ i23, i8);
            int i24 = i22 + iRotl19;
            int iRotl20 = rotl(iRotl18 ^ i24, i7);
            int i25 = i6 + iRotl4;
            int iRotl21 = rotl(iRotl8 ^ i25, i2);
            int i26 = i12 + iRotl21;
            int iRotl22 = rotl(iRotl4 ^ i26, 12);
            int i27 = i25 + iRotl22;
            int iRotl23 = rotl(iRotl21 ^ i27, i8);
            int i28 = i26 + iRotl23;
            int iRotl24 = rotl(iRotl22 ^ i28, 7);
            int i29 = i15 + iRotl16;
            int iRotl25 = rotl(iRotl23 ^ i29, 16);
            int i30 = i24 + iRotl25;
            int iRotl26 = rotl(iRotl16 ^ i30, 12);
            i3 = i29 + iRotl26;
            iRotl8 = rotl(iRotl25 ^ i3, 8);
            i11 = i30 + iRotl8;
            i7 = 7;
            iRotl2 = rotl(iRotl26 ^ i11, 7);
            int i31 = i19 + iRotl20;
            int iRotl27 = rotl(iRotl11 ^ i31, 16);
            int i32 = i28 + iRotl27;
            int iRotl28 = rotl(iRotl20 ^ i32, 12);
            i4 = i31 + iRotl28;
            i8 = 8;
            iRotl5 = rotl(iRotl27 ^ i4, 8);
            i12 = i32 + iRotl5;
            iRotl3 = rotl(iRotl28 ^ i12, 7);
            int i33 = i23 + iRotl24;
            int iRotl29 = rotl(iRotl15 ^ i33, 16);
            int i34 = i16 + iRotl29;
            int iRotl30 = rotl(iRotl24 ^ i34, 12);
            i5 = i33 + iRotl30;
            iRotl6 = rotl(iRotl29 ^ i5, 8);
            i9 = i34 + iRotl6;
            iRotl4 = rotl(iRotl30 ^ i9, 7);
            int i35 = i27 + iRotl12;
            i2 = 16;
            int iRotl31 = rotl(iRotl19 ^ i35, 16);
            int i36 = i20 + iRotl31;
            int iRotl32 = rotl(iRotl12 ^ i36, 12);
            i6 = i35 + iRotl32;
            iRotl7 = rotl(iRotl31 ^ i6, 8);
            i10 = i36 + iRotl7;
            iRotl = rotl(iRotl32 ^ i10, 7);
            i -= 2;
            c = 0;
        }
        iArr[c] = i3;
        iArr[1] = i4;
        iArr[2] = i5;
        iArr[3] = i6;
        iArr[4] = iRotl;
        iArr[5] = iRotl2;
        iArr[6] = iRotl3;
        iArr[i7] = iRotl4;
        iArr[i8] = i9;
        iArr[9] = i10;
        iArr[10] = i11;
        iArr[11] = i12;
        iArr[12] = iRotl5;
        iArr[13] = iRotl6;
        iArr[14] = iRotl7;
        iArr[15] = iRotl8;
    }

    public static int rotl(int i, int i2) {
        return (i >>> (-i2)) | (i << i2);
    }

    public void chacha_permute(byte[] bArr, byte[] bArr2) {
        int[] iArr = new int[16];
        int i = 0;
        int i2 = 0;
        do {
            iArr[i2] = Pack.littleEndianToInt(bArr2, i2 * 4);
            i2++;
        } while (i2 < 16);
        permute(12, iArr);
        do {
            Pack.intToLittleEndian(iArr[i], bArr, i * 4);
            i++;
        } while (i < 16);
    }
}
