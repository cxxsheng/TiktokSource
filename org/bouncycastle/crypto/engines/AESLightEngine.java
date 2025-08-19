package org.bouncycastle.crypto.engines;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Array;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.util.Pack;

/* loaded from: classes41.dex */
public class AESLightEngine implements BlockCipher {
    public static final byte[] S = {99, 124, 119, 123, -14, 107, 111, -59, 48, 1, 103, 43, -2, -41, -85, 118, -54, -126, -55, 125, -6, 89, 71, -16, -83, -44, -94, -81, -100, -92, 114, -64, -73, -3, -109, 38, 54, 63, -9, -52, 52, -91, -27, -15, 113, -40, 49, 21, 4, -57, 35, -61, 24, -106, 5, -102, 7, 18, Byte.MIN_VALUE, -30, -21, 39, -78, 117, 9, -125, 44, 26, 27, 110, 90, -96, 82, 59, -42, -77, 41, -29, 47, -124, 83, -47, 0, -19, 32, -4, -79, 91, 106, -53, -66, 57, 74, 76, 88, -49, -48, -17, -86, -5, 67, 77, 51, -123, 69, -7, 2, Byte.MAX_VALUE, 80, 60, -97, -88, 81, -93, 64, -113, -110, -99, 56, -11, -68, -74, -38, 33, 16, -1, -13, -46, -51, 12, 19, -20, 95, -105, 68, 23, -60, -89, 126, 61, 100, 93, 25, 115, 96, -127, 79, -36, 34, 42, -112, -120, 70, -18, -72, 20, -34, 94, 11, -37, -32, 50, 58, 10, 73, 6, 36, 92, -62, -45, -84, 98, -111, -107, -28, 121, -25, -56, 55, 109, -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8, -70, 120, 37, 46, 28, -90, -76, -58, -24, -35, 116, 31, 75, -67, -117, -118, 112, 62, -75, 102, 72, 3, -10, 14, 97, 53, 87, -71, -122, -63, 29, -98, -31, -8, -104, 17, 105, -39, -114, -108, -101, 30, -121, -23, -50, 85, 40, -33, -116, -95, -119, 13, -65, -26, 66, 104, 65, -103, 45, 15, -80, 84, -69, 22};
    public static final byte[] Si = {82, 9, 106, -43, 48, 54, -91, 56, -65, 64, -93, -98, -127, -13, -41, -5, 124, -29, 57, -126, -101, 47, -1, -121, 52, -114, 67, 68, -60, -34, -23, -53, 84, 123, -108, 50, -90, -62, 35, 61, -18, 76, -107, 11, 66, -6, -61, 78, 8, 46, -95, 102, 40, -39, 36, -78, 118, 91, -94, 73, 109, -117, -47, 37, 114, -8, -10, 100, -122, 104, -104, 22, -44, -92, 92, -52, 93, 101, -74, -110, 108, 112, 72, 80, -3, -19, -71, -38, 94, 21, 70, 87, -89, -115, -99, -124, -112, -40, -85, 0, -116, -68, -45, 10, -9, -28, 88, 5, -72, -77, 69, 6, -48, 44, 30, -113, -54, 63, 15, 2, -63, -81, -67, 3, 1, 19, -118, 107, 58, -111, 17, 65, 79, 103, -36, -22, -105, -14, -49, -50, -16, -76, -26, 115, -106, -84, 116, 34, -25, -83, 53, -123, -30, -7, 55, -24, 28, 117, -33, 110, 71, -15, 26, 113, 29, 41, -59, -119, 111, -73, 98, 14, -86, 24, -66, 27, -4, 86, 62, 75, -58, -46, 121, 32, -102, -37, -64, -2, 120, -51, 90, -12, 31, -35, -88, 51, -120, 7, -57, 49, -79, 18, 16, 89, 39, Byte.MIN_VALUE, -20, 95, 96, 81, Byte.MAX_VALUE, -87, 25, -75, 74, 13, 45, -27, 122, -97, -109, -55, -100, -17, -96, -32, 59, 77, -82, 42, -11, -80, -56, -21, -69, 60, -125, 83, -103, 97, 23, 43, 4, 126, -70, 119, -42, 38, -31, 105, 20, 99, 85, 33, 12, 125};
    public static final int[] rcon = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 108, 216, 171, 77, 154, 47, 94, 188, 99, 198, 151, 53, 106, 212, 179, 125, 250, 239, 197, 145};
    public int C0;
    public int C1;
    public int C2;
    public int C3;
    public int ROUNDS;
    public int[][] WorkingKey = null;
    public boolean forEncryption;

    public static int FFmulX(int i) {
        return (((i & (-2139062144)) >>> 7) * 27) ^ ((2139062143 & i) << 1);
    }

    public static int FFmulX2(int i) {
        int i2 = (1061109567 & i) << 2;
        int i3 = i & (-1061109568);
        int i4 = i3 ^ (i3 >>> 1);
        return (i4 >>> 5) ^ (i2 ^ (i4 >>> 2));
    }

    private void decryptBlock(int[][] iArr) {
        int i = this.C0;
        int i2 = this.ROUNDS;
        int[] iArr2 = iArr[i2];
        int iInv_mcol = i ^ iArr2[0];
        int iInv_mcol2 = this.C1 ^ iArr2[1];
        int iInv_mcol3 = this.C2 ^ iArr2[2];
        int i3 = i2 - 1;
        int iInv_mcol4 = iArr2[3] ^ this.C3;
        while (true) {
            byte[] bArr = Si;
            int i4 = iInv_mcol & 255;
            if (i3 <= 1) {
                int iInv_mcol5 = inv_mcol((((bArr[i4] & 255) ^ ((bArr[(iInv_mcol4 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol3 >> 16) & 255] & 255) << 16)) ^ (bArr[(iInv_mcol2 >> 24) & 255] << 24)) ^ iArr[i3][0];
                int iInv_mcol6 = inv_mcol((((bArr[iInv_mcol2 & 255] & 255) ^ ((bArr[(iInv_mcol >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol4 >> 16) & 255] & 255) << 16)) ^ (bArr[(iInv_mcol3 >> 24) & 255] << 24)) ^ iArr[i3][1];
                int iInv_mcol7 = inv_mcol((((bArr[iInv_mcol3 & 255] & 255) ^ ((bArr[(iInv_mcol2 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol >> 16) & 255] & 255) << 16)) ^ (bArr[(iInv_mcol4 >> 24) & 255] << 24)) ^ iArr[i3][2];
                int iInv_mcol8 = inv_mcol((bArr[(iInv_mcol >> 24) & 255] << 24) ^ (((bArr[iInv_mcol4 & 255] & 255) ^ ((bArr[(iInv_mcol3 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol2 >> 16) & 255] & 255) << 16))) ^ iArr[i3][3];
                int i5 = (((bArr[iInv_mcol5 & 255] & 255) ^ ((bArr[(iInv_mcol8 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol7 >> 16) & 255] & 255) << 16)) ^ (bArr[(iInv_mcol6 >> 24) & 255] << 24);
                int[] iArr3 = iArr[0];
                this.C0 = i5 ^ iArr3[0];
                this.C1 = ((((bArr[iInv_mcol6 & 255] & 255) ^ ((bArr[(iInv_mcol5 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol8 >> 16) & 255] & 255) << 16)) ^ (bArr[(iInv_mcol7 >> 24) & 255] << 24)) ^ iArr3[1];
                this.C2 = ((((bArr[iInv_mcol7 & 255] & 255) ^ ((bArr[(iInv_mcol6 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol5 >> 16) & 255] & 255) << 16)) ^ (bArr[(iInv_mcol8 >> 24) & 255] << 24)) ^ iArr3[2];
                this.C3 = iArr3[3] ^ ((((bArr[iInv_mcol8 & 255] & 255) ^ ((bArr[(iInv_mcol7 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol6 >> 16) & 255] & 255) << 16)) ^ (bArr[(iInv_mcol5 >> 24) & 255] << 24));
                return;
            }
            int iInv_mcol9 = inv_mcol((((bArr[i4] & 255) ^ ((bArr[(iInv_mcol4 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol3 >> 16) & 255] & 255) << 16)) ^ (bArr[(iInv_mcol2 >> 24) & 255] << 24)) ^ iArr[i3][0];
            int iInv_mcol10 = inv_mcol((((bArr[iInv_mcol2 & 255] & 255) ^ ((bArr[(iInv_mcol >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol4 >> 16) & 255] & 255) << 16)) ^ (bArr[(iInv_mcol3 >> 24) & 255] << 24)) ^ iArr[i3][1];
            int iInv_mcol11 = inv_mcol((((bArr[iInv_mcol3 & 255] & 255) ^ ((bArr[(iInv_mcol2 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol >> 16) & 255] & 255) << 16)) ^ (bArr[(iInv_mcol4 >> 24) & 255] << 24)) ^ iArr[i3][2];
            int i6 = i3 - 1;
            int iInv_mcol12 = inv_mcol((bArr[(iInv_mcol >> 24) & 255] << 24) ^ (((bArr[iInv_mcol4 & 255] & 255) ^ ((bArr[(iInv_mcol3 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol2 >> 16) & 255] & 255) << 16))) ^ iArr[i3][3];
            iInv_mcol = inv_mcol((((bArr[iInv_mcol9 & 255] & 255) ^ ((bArr[(iInv_mcol12 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol11 >> 16) & 255] & 255) << 16)) ^ (bArr[(iInv_mcol10 >> 24) & 255] << 24)) ^ iArr[i6][0];
            iInv_mcol2 = inv_mcol((((bArr[iInv_mcol10 & 255] & 255) ^ ((bArr[(iInv_mcol9 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol12 >> 16) & 255] & 255) << 16)) ^ (bArr[(iInv_mcol11 >> 24) & 255] << 24)) ^ iArr[i6][1];
            iInv_mcol3 = inv_mcol((((bArr[iInv_mcol11 & 255] & 255) ^ ((bArr[(iInv_mcol10 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol9 >> 16) & 255] & 255) << 16)) ^ (bArr[(iInv_mcol12 >> 24) & 255] << 24)) ^ iArr[i6][2];
            i3 = i6 - 1;
            iInv_mcol4 = iArr[i6][3] ^ inv_mcol((((bArr[iInv_mcol12 & 255] & 255) ^ ((bArr[(iInv_mcol11 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol10 >> 16) & 255] & 255) << 16)) ^ (bArr[(iInv_mcol9 >> 24) & 255] << 24));
        }
    }

    private void encryptBlock(int[][] iArr) {
        int i = this.C0;
        int[] iArr2 = iArr[0];
        int iMcol = i ^ iArr2[0];
        int iMcol2 = this.C1 ^ iArr2[1];
        int iMcol3 = this.C2 ^ iArr2[2];
        int iMcol4 = iArr2[3] ^ this.C3;
        int i2 = 1;
        while (i2 < this.ROUNDS - 1) {
            byte[] bArr = S;
            int iMcol5 = mcol((((bArr[iMcol & 255] & 255) ^ ((bArr[(iMcol2 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iMcol3 >> 16) & 255] & 255) << 16)) ^ (bArr[(iMcol4 >> 24) & 255] << 24)) ^ iArr[i2][0];
            int iMcol6 = mcol((((bArr[iMcol2 & 255] & 255) ^ ((bArr[(iMcol3 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iMcol4 >> 16) & 255] & 255) << 16)) ^ (bArr[(iMcol >> 24) & 255] << 24)) ^ iArr[i2][1];
            int iMcol7 = mcol((((bArr[iMcol3 & 255] & 255) ^ ((bArr[(iMcol4 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iMcol >> 16) & 255] & 255) << 16)) ^ (bArr[(iMcol2 >> 24) & 255] << 24)) ^ iArr[i2][2];
            int i3 = bArr[iMcol4 & 255] & 255;
            int i4 = i2 + 1;
            int iMcol8 = mcol(((((bArr[(iMcol >> 8) & 255] & 255) << 8) ^ i3) ^ ((bArr[(iMcol2 >> 16) & 255] & 255) << 16)) ^ (bArr[(iMcol3 >> 24) & 255] << 24)) ^ iArr[i2][3];
            iMcol = mcol((((bArr[iMcol5 & 255] & 255) ^ ((bArr[(iMcol6 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iMcol7 >> 16) & 255] & 255) << 16)) ^ (bArr[(iMcol8 >> 24) & 255] << 24)) ^ iArr[i4][0];
            iMcol2 = mcol((((bArr[iMcol6 & 255] & 255) ^ ((bArr[(iMcol7 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iMcol8 >> 16) & 255] & 255) << 16)) ^ (bArr[(iMcol5 >> 24) & 255] << 24)) ^ iArr[i4][1];
            iMcol3 = mcol((((bArr[iMcol7 & 255] & 255) ^ ((bArr[(iMcol8 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iMcol5 >> 16) & 255] & 255) << 16)) ^ (bArr[(iMcol6 >> 24) & 255] << 24)) ^ iArr[i4][2];
            i2 = i4 + 1;
            iMcol4 = iArr[i4][3] ^ mcol((((bArr[iMcol8 & 255] & 255) ^ ((bArr[(iMcol5 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iMcol6 >> 16) & 255] & 255) << 16)) ^ (bArr[(iMcol7 >> 24) & 255] << 24));
        }
        byte[] bArr2 = S;
        int iMcol9 = mcol((((bArr2[iMcol & 255] & 255) ^ ((bArr2[(iMcol2 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(iMcol3 >> 16) & 255] & 255) << 16)) ^ (bArr2[(iMcol4 >> 24) & 255] << 24)) ^ iArr[i2][0];
        int iMcol10 = mcol((((bArr2[iMcol2 & 255] & 255) ^ ((bArr2[(iMcol3 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(iMcol4 >> 16) & 255] & 255) << 16)) ^ (bArr2[(iMcol >> 24) & 255] << 24)) ^ iArr[i2][1];
        int iMcol11 = mcol((((bArr2[iMcol3 & 255] & 255) ^ ((bArr2[(iMcol4 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(iMcol >> 16) & 255] & 255) << 16)) ^ (bArr2[(iMcol2 >> 24) & 255] << 24)) ^ iArr[i2][2];
        int iMcol12 = mcol(((((bArr2[(iMcol >> 8) & 255] & 255) << 8) ^ (bArr2[iMcol4 & 255] & 255)) ^ ((bArr2[(iMcol2 >> 16) & 255] & 255) << 16)) ^ (bArr2[(iMcol3 >> 24) & 255] << 24));
        int i5 = i2 + 1;
        int i6 = iMcol12 ^ iArr[i2][3];
        int i7 = (((bArr2[iMcol9 & 255] & 255) ^ ((bArr2[(iMcol10 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(iMcol11 >> 16) & 255] & 255) << 16)) ^ (bArr2[(i6 >> 24) & 255] << 24);
        int[] iArr3 = iArr[i5];
        this.C0 = iArr3[0] ^ i7;
        this.C1 = ((((bArr2[iMcol10 & 255] & 255) ^ ((bArr2[(iMcol11 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(i6 >> 16) & 255] & 255) << 16)) ^ (bArr2[(iMcol9 >> 24) & 255] << 24)) ^ iArr3[1];
        this.C2 = ((((bArr2[iMcol11 & 255] & 255) ^ ((bArr2[(i6 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(iMcol9 >> 16) & 255] & 255) << 16)) ^ (bArr2[(iMcol10 >> 24) & 255] << 24)) ^ iArr3[2];
        this.C3 = iArr3[3] ^ ((((bArr2[i6 & 255] & 255) ^ ((bArr2[(iMcol9 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(iMcol10 >> 16) & 255] & 255) << 16)) ^ (bArr2[(iMcol11 >> 24) & 255] << 24));
    }

    private int[][] generateWorkingKey(byte[] bArr, boolean z) {
        int length = bArr.length;
        if (length < 16 || length > 32 || (length & 7) != 0) {
            throw new IllegalArgumentException("Key length not 128/192/256 bits.");
        }
        int i = length >>> 2;
        int i2 = i + 6;
        this.ROUNDS = i2;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i2 + 1, 4);
        int i3 = 8;
        char c = 3;
        if (i == 4) {
            int iLittleEndianToInt = Pack.littleEndianToInt(bArr, 0);
            iArr[0][0] = iLittleEndianToInt;
            int iLittleEndianToInt2 = Pack.littleEndianToInt(bArr, 4);
            iArr[0][1] = iLittleEndianToInt2;
            int iLittleEndianToInt3 = Pack.littleEndianToInt(bArr, 8);
            iArr[0][2] = iLittleEndianToInt3;
            int iLittleEndianToInt4 = Pack.littleEndianToInt(bArr, 12);
            iArr[0][3] = iLittleEndianToInt4;
            int i4 = 1;
            do {
                iLittleEndianToInt ^= subWord(shift(iLittleEndianToInt4, 8)) ^ rcon[i4 - 1];
                int[] iArr2 = iArr[i4];
                iArr2[0] = iLittleEndianToInt;
                iLittleEndianToInt2 ^= iLittleEndianToInt;
                iArr2[1] = iLittleEndianToInt2;
                iLittleEndianToInt3 ^= iLittleEndianToInt2;
                iArr2[2] = iLittleEndianToInt3;
                iLittleEndianToInt4 ^= iLittleEndianToInt3;
                iArr2[3] = iLittleEndianToInt4;
                i4++;
            } while (i4 <= 10);
        } else if (i == 6) {
            int iLittleEndianToInt5 = Pack.littleEndianToInt(bArr, 0);
            iArr[0][0] = iLittleEndianToInt5;
            int iLittleEndianToInt6 = Pack.littleEndianToInt(bArr, 4);
            iArr[0][1] = iLittleEndianToInt6;
            int iLittleEndianToInt7 = Pack.littleEndianToInt(bArr, 8);
            iArr[0][2] = iLittleEndianToInt7;
            int iLittleEndianToInt8 = Pack.littleEndianToInt(bArr, 12);
            iArr[0][3] = iLittleEndianToInt8;
            int iLittleEndianToInt9 = Pack.littleEndianToInt(bArr, 16);
            int iLittleEndianToInt10 = Pack.littleEndianToInt(bArr, 20);
            int i5 = 1;
            int i6 = 1;
            while (true) {
                int[] iArr3 = iArr[i5];
                iArr3[0] = iLittleEndianToInt9;
                iArr3[1] = iLittleEndianToInt10;
                int iSubWord = subWord(shift(iLittleEndianToInt10, 8)) ^ i6;
                int i7 = i6 << 1;
                int i8 = iLittleEndianToInt5 ^ iSubWord;
                int[] iArr4 = iArr[i5];
                iArr4[2] = i8;
                int i9 = iLittleEndianToInt6 ^ i8;
                iArr4[3] = i9;
                int i10 = iLittleEndianToInt7 ^ i9;
                int[] iArr5 = iArr[i5 + 1];
                iArr5[0] = i10;
                int i11 = iLittleEndianToInt8 ^ i10;
                iArr5[1] = i11;
                int i12 = iLittleEndianToInt9 ^ i11;
                iArr5[2] = i12;
                int i13 = iLittleEndianToInt10 ^ i12;
                iArr5[3] = i13;
                int iSubWord2 = subWord(shift(i13, 8)) ^ i7;
                i6 = i7 << 1;
                iLittleEndianToInt5 = i8 ^ iSubWord2;
                int[] iArr6 = iArr[i5 + 2];
                iArr6[0] = iLittleEndianToInt5;
                iLittleEndianToInt6 = i9 ^ iLittleEndianToInt5;
                iArr6[1] = iLittleEndianToInt6;
                iLittleEndianToInt7 = i10 ^ iLittleEndianToInt6;
                iArr6[2] = iLittleEndianToInt7;
                iLittleEndianToInt8 = i11 ^ iLittleEndianToInt7;
                iArr6[3] = iLittleEndianToInt8;
                i5 += 3;
                if (i5 >= 13) {
                    break;
                }
                iLittleEndianToInt9 = i12 ^ iLittleEndianToInt8;
                iLittleEndianToInt10 = i13 ^ iLittleEndianToInt9;
            }
        } else {
            if (i != 8) {
                throw new IllegalStateException("Should never get here");
            }
            int iLittleEndianToInt11 = Pack.littleEndianToInt(bArr, 0);
            iArr[0][0] = iLittleEndianToInt11;
            int iLittleEndianToInt12 = Pack.littleEndianToInt(bArr, 4);
            iArr[0][1] = iLittleEndianToInt12;
            int iLittleEndianToInt13 = Pack.littleEndianToInt(bArr, 8);
            iArr[0][2] = iLittleEndianToInt13;
            int iLittleEndianToInt14 = Pack.littleEndianToInt(bArr, 12);
            iArr[0][3] = iLittleEndianToInt14;
            int iLittleEndianToInt15 = Pack.littleEndianToInt(bArr, 16);
            iArr[1][0] = iLittleEndianToInt15;
            int iLittleEndianToInt16 = Pack.littleEndianToInt(bArr, 20);
            iArr[1][1] = iLittleEndianToInt16;
            int iLittleEndianToInt17 = Pack.littleEndianToInt(bArr, 24);
            iArr[1][2] = iLittleEndianToInt17;
            int iLittleEndianToInt18 = Pack.littleEndianToInt(bArr, 28);
            iArr[1][3] = iLittleEndianToInt18;
            int i14 = 2;
            int i15 = 1;
            while (true) {
                int iSubWord3 = subWord(shift(iLittleEndianToInt18, i3)) ^ i15;
                i15 <<= 1;
                iLittleEndianToInt11 ^= iSubWord3;
                int[] iArr7 = iArr[i14];
                iArr7[0] = iLittleEndianToInt11;
                iLittleEndianToInt12 ^= iLittleEndianToInt11;
                iArr7[1] = iLittleEndianToInt12;
                iLittleEndianToInt13 ^= iLittleEndianToInt12;
                iArr7[2] = iLittleEndianToInt13;
                iLittleEndianToInt14 ^= iLittleEndianToInt13;
                iArr7[c] = iLittleEndianToInt14;
                int i16 = i14 + 1;
                if (i16 >= 15) {
                    break;
                }
                iLittleEndianToInt15 ^= subWord(iLittleEndianToInt14);
                int[] iArr8 = iArr[i16];
                iArr8[0] = iLittleEndianToInt15;
                iLittleEndianToInt16 ^= iLittleEndianToInt15;
                iArr8[1] = iLittleEndianToInt16;
                iLittleEndianToInt17 ^= iLittleEndianToInt16;
                iArr8[2] = iLittleEndianToInt17;
                iLittleEndianToInt18 ^= iLittleEndianToInt17;
                iArr8[3] = iLittleEndianToInt18;
                i14 = i16 + 1;
                i3 = 8;
                c = 3;
            }
        }
        if (!z) {
            for (int i17 = 1; i17 < this.ROUNDS; i17++) {
                int i18 = 0;
                do {
                    int[] iArr9 = iArr[i17];
                    iArr9[i18] = inv_mcol(iArr9[i18]);
                    i18++;
                } while (i18 < 4);
            }
        }
        return iArr;
    }

    public static int inv_mcol(int i) {
        int iShift = shift(i, 8) ^ i;
        int iFFmulX = i ^ FFmulX(iShift);
        int iFFmulX2 = iShift ^ FFmulX2(iFFmulX);
        return iFFmulX ^ (iFFmulX2 ^ shift(iFFmulX2, 16));
    }

    public static int mcol(int i) {
        int iShift = shift(i, 8);
        int i2 = i ^ iShift;
        return FFmulX(i2) ^ (iShift ^ shift(i2, 16));
    }

    private void packBlock(byte[] bArr, int i) {
        int i2 = i + 1;
        int i3 = this.C0;
        bArr[i] = (byte) i3;
        int i4 = i2 + 1;
        bArr[i2] = (byte) (i3 >> 8);
        int i5 = i4 + 1;
        bArr[i4] = (byte) (i3 >> 16);
        int i6 = i5 + 1;
        bArr[i5] = (byte) (i3 >> 24);
        int i7 = i6 + 1;
        int i8 = this.C1;
        bArr[i6] = (byte) i8;
        int i9 = i7 + 1;
        bArr[i7] = (byte) (i8 >> 8);
        int i10 = i9 + 1;
        bArr[i9] = (byte) (i8 >> 16);
        int i11 = i10 + 1;
        bArr[i10] = (byte) (i8 >> 24);
        int i12 = i11 + 1;
        int i13 = this.C2;
        bArr[i11] = (byte) i13;
        int i14 = i12 + 1;
        bArr[i12] = (byte) (i13 >> 8);
        int i15 = i14 + 1;
        bArr[i14] = (byte) (i13 >> 16);
        int i16 = i15 + 1;
        bArr[i15] = (byte) (i13 >> 24);
        int i17 = i16 + 1;
        int i18 = this.C3;
        bArr[i16] = (byte) i18;
        int i19 = i17 + 1;
        bArr[i17] = (byte) (i18 >> 8);
        bArr[i19] = (byte) (i18 >> 16);
        bArr[i19 + 1] = (byte) (i18 >> 24);
    }

    public static int shift(int i, int i2) {
        return (i << (-i2)) | (i >>> i2);
    }

    public static int subWord(int i) {
        byte[] bArr = S;
        return (bArr[(i >> 24) & 255] << 24) | (bArr[i & 255] & 255) | ((bArr[(i >> 8) & 255] & 255) << 8) | ((bArr[(i >> 16) & 255] & 255) << 16);
    }

    private void unpackBlock(byte[] bArr, int i) {
        int i2 = i + 1;
        int i3 = i2 + 1;
        int i4 = (bArr[i] & 255) | ((bArr[i2] & 255) << 8);
        int i5 = i3 + 1;
        int i6 = i4 | ((bArr[i3] & 255) << 16);
        int i7 = i5 + 1;
        this.C0 = i6 | (bArr[i5] << 24);
        int i8 = i7 + 1;
        int i9 = bArr[i7] & 255;
        int i10 = i8 + 1;
        int i11 = ((bArr[i8] & 255) << 8) | i9;
        int i12 = i10 + 1;
        int i13 = i11 | ((bArr[i10] & 255) << 16);
        int i14 = i12 + 1;
        this.C1 = i13 | (bArr[i12] << 24);
        int i15 = i14 + 1;
        int i16 = bArr[i14] & 255;
        int i17 = i15 + 1;
        int i18 = ((bArr[i15] & 255) << 8) | i16;
        int i19 = i17 + 1;
        int i20 = i18 | ((bArr[i17] & 255) << 16);
        int i21 = i19 + 1;
        this.C2 = i20 | (bArr[i19] << 24);
        int i22 = i21 + 1;
        int i23 = i22 + 1;
        this.C3 = (bArr[i23 + 1] << 24) | ((bArr[i22] & 255) << 8) | (bArr[i21] & 255) | ((bArr[i23] & 255) << 16);
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "AES";
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            this.WorkingKey = generateWorkingKey(((KeyParameter) cipherParameters).getKey(), z);
            this.forEncryption = z;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid parameter passed to AES init - ");
            sb.append(cipherParameters.getClass().getName());
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        if (this.WorkingKey == null) {
            throw new IllegalStateException("AES engine not initialised");
        }
        if (i + 16 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i2 + 16 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        boolean z = this.forEncryption;
        unpackBlock(bArr, i);
        int[][] iArr = this.WorkingKey;
        if (z) {
            encryptBlock(iArr);
        } else {
            decryptBlock(iArr);
        }
        packBlock(bArr2, i2);
        return 16;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }
}
