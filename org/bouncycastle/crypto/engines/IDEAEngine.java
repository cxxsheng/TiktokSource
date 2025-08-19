package org.bouncycastle.crypto.engines;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.KeyParameter;

/* loaded from: classes41.dex */
public class IDEAEngine implements BlockCipher {
    public int[] workingKey;

    private int bytesToWord(byte[] bArr, int i) {
        return ((bArr[i] << 8) & 65280) + (bArr[i + 1] & 255);
    }

    private int[] expandKey(byte[] bArr) {
        int i;
        int[] iArr = new int[52];
        int i2 = 0;
        if (bArr.length < 16) {
            byte[] bArr2 = new byte[16];
            System.arraycopy(bArr, 0, bArr2, 16 - bArr.length, bArr.length);
            bArr = bArr2;
        }
        do {
            iArr[i2] = bytesToWord(bArr, i2 * 2);
            i2++;
            i = 8;
        } while (i2 < 8);
        do {
            int i3 = i & 7;
            if (i3 < 6) {
                iArr[i] = (((iArr[i - 7] & NitaOptAB.OPEN_ALL) << 9) | (iArr[i - 6] >> 7)) & 65535;
            } else if (i3 == 6) {
                iArr[i] = (((iArr[i - 7] & NitaOptAB.OPEN_ALL) << 9) | (iArr[i - 14] >> 7)) & 65535;
            } else {
                iArr[i] = (((iArr[i - 15] & NitaOptAB.OPEN_ALL) << 9) | (iArr[i - 14] >> 7)) & 65535;
            }
            i++;
        } while (i < 52);
        return iArr;
    }

    private int[] generateWorkingKey(boolean z, byte[] bArr) {
        return z ? expandKey(bArr) : invertKey(expandKey(bArr));
    }

    private void ideaFunc(int[] iArr, byte[] bArr, int i, byte[] bArr2, int i2) {
        int iBytesToWord = bytesToWord(bArr, i);
        int iBytesToWord2 = bytesToWord(bArr, i + 2);
        int iBytesToWord3 = bytesToWord(bArr, i + 4);
        int iBytesToWord4 = bytesToWord(bArr, i + 6);
        int i3 = 0;
        int i4 = 0;
        do {
            int i5 = i4 + 1;
            int iMul = mul(iBytesToWord, iArr[i4]);
            int i6 = i5 + 1;
            int i7 = (iBytesToWord2 + iArr[i5]) & 65535;
            int i8 = i6 + 1;
            int i9 = (iBytesToWord3 + iArr[i6]) & 65535;
            int i10 = i8 + 1;
            int iMul2 = mul(iBytesToWord4, iArr[i8]);
            int i11 = i10 + 1;
            int iMul3 = mul(i9 ^ iMul, iArr[i10]);
            i4 = i11 + 1;
            int iMul4 = mul(((i7 ^ iMul2) + iMul3) & 65535, iArr[i11]);
            int i12 = (iMul3 + iMul4) & 65535;
            iBytesToWord = iMul ^ iMul4;
            iBytesToWord4 = iMul2 ^ i12;
            int i13 = iMul4 ^ i9;
            iBytesToWord3 = i12 ^ i7;
            i3++;
            iBytesToWord2 = i13;
        } while (i3 < 8);
        int i14 = i4 + 1;
        wordToBytes(mul(iBytesToWord, iArr[i4]), bArr2, i2);
        int i15 = i14 + 1;
        wordToBytes(iBytesToWord3 + iArr[i14], bArr2, i2 + 2);
        wordToBytes(iBytesToWord2 + iArr[i15], bArr2, i2 + 4);
        wordToBytes(mul(iBytesToWord4, iArr[i15 + 1]), bArr2, i2 + 6);
    }

    private int[] invertKey(int[] iArr) {
        int[] iArr2 = new int[52];
        int iMulInv = mulInv(iArr[0]);
        int i = 1;
        int iAddInv = addInv(iArr[1]);
        int iAddInv2 = addInv(iArr[2]);
        iArr2[51] = mulInv(iArr[3]);
        iArr2[50] = iAddInv2;
        iArr2[49] = iAddInv;
        int i2 = 48;
        iArr2[48] = iMulInv;
        int i3 = 4;
        do {
            int i4 = i3 + 1;
            int i5 = iArr[i3];
            int i6 = i4 + 1;
            int i7 = iArr[i4];
            int i8 = i2 - 1;
            iArr2[i8] = i7;
            int i9 = i8 - 1;
            iArr2[i9] = i5;
            int i10 = i6 + 1;
            int iMulInv2 = mulInv(iArr[i6]);
            int i11 = i10 + 1;
            int iAddInv3 = addInv(iArr[i10]);
            int i12 = i11 + 1;
            int iAddInv4 = addInv(iArr[i11]);
            i3 = i12 + 1;
            int i13 = i9 - 1;
            iArr2[i13] = mulInv(iArr[i12]);
            int i14 = i13 - 1;
            iArr2[i14] = iAddInv3;
            int i15 = i14 - 1;
            iArr2[i15] = iAddInv4;
            i2 = i15 - 1;
            iArr2[i2] = iMulInv2;
            i++;
        } while (i < 8);
        int i16 = i3 + 1;
        int i17 = iArr[i3];
        int i18 = i16 + 1;
        int i19 = iArr[i16];
        int i20 = i2 - 1;
        iArr2[i20] = i19;
        int i21 = i20 - 1;
        iArr2[i21] = i17;
        int i22 = i18 + 1;
        int iMulInv3 = mulInv(iArr[i18]);
        int i23 = i22 + 1;
        int iAddInv5 = addInv(iArr[i22]);
        int i24 = i23 + 1;
        int iAddInv6 = addInv(iArr[i23]);
        int i25 = i21 - 1;
        iArr2[i25] = mulInv(iArr[i24]);
        int i26 = i25 - 1;
        iArr2[i26] = iAddInv6;
        int i27 = i26 - 1;
        iArr2[i27] = iAddInv5;
        iArr2[i27 - 1] = iMulInv3;
        return iArr2;
    }

    private int mul(int i, int i2) {
        int i3;
        if (i == 0) {
            i3 = 65537 - i2;
        } else if (i2 == 0) {
            i3 = 65537 - i;
        } else {
            int i4 = i * i2;
            int i5 = i4 & 65535;
            int i6 = i4 >>> 16;
            i3 = (i5 - i6) + (i5 < i6 ? 1 : 0);
        }
        return i3 & 65535;
    }

    private int mulInv(int i) {
        if (i < 2) {
            return i;
        }
        int i2 = 65537 / i;
        int i3 = 65537 % i;
        int i4 = 1;
        while (i3 != 1) {
            int i5 = i / i3;
            i %= i3;
            i4 = (i4 + (i5 * i2)) & 65535;
            if (i == 1) {
                return i4;
            }
            int i6 = i3 / i;
            i3 %= i;
            i2 = (i2 + (i6 * i4)) & 65535;
        }
        return (1 - i2) & 65535;
    }

    private void wordToBytes(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) (i >>> 8);
        bArr[i2 + 1] = (byte) i;
    }

    public int addInv(int i) {
        return (-i) & 65535;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "IDEA";
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 8;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            this.workingKey = generateWorkingKey(z, ((KeyParameter) cipherParameters).getKey());
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalid parameter passed to IDEA init - ");
        sb.append(cipherParameters.getClass().getName());
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        int[] iArr = this.workingKey;
        if (iArr == null) {
            throw new IllegalStateException("IDEA engine not initialised");
        }
        if (i + 8 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i2 + 8 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        ideaFunc(iArr, bArr, i, bArr2, i2);
        return 8;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }
}
