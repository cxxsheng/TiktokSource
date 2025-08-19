package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;
import org.bouncycastle.util.Pack;

/* loaded from: classes41.dex */
public class SM3Digest extends GeneralDigest {
    public static final int[] T = new int[64];
    public int[] V;
    public int[] W;
    public int[] inwords;
    public int xOff;

    static {
        int i;
        int i2 = 0;
        do {
            T[i2] = (2043430169 >>> (32 - i2)) | (2043430169 << i2);
            i2++;
            i = 16;
        } while (i2 < 16);
        do {
            int i3 = i % 32;
            T[i] = (2055708042 >>> (32 - i3)) | (2055708042 << i3);
            i++;
        } while (i < 64);
    }

    public SM3Digest() {
        this.V = new int[8];
        this.inwords = new int[16];
        this.W = new int[68];
        reset();
    }

    public SM3Digest(SM3Digest sM3Digest) {
        super(sM3Digest);
        this.V = new int[8];
        this.inwords = new int[16];
        this.W = new int[68];
        copyIn(sM3Digest);
    }

    private int FF0(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    private int FF1(int i, int i2, int i3) {
        return (i & i3) | (i & i2) | (i2 & i3);
    }

    private int GG0(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    private int GG1(int i, int i2, int i3) {
        return ((~i) & i3) | (i2 & i);
    }

    private int P0(int i) {
        return (i ^ ((i << 9) | (i >>> 23))) ^ ((i << 17) | (i >>> 15));
    }

    private int P1(int i) {
        return (i ^ ((i << 15) | (i >>> 17))) ^ ((i << 23) | (i >>> 9));
    }

    private void copyIn(SM3Digest sM3Digest) {
        int[] iArr = sM3Digest.V;
        int[] iArr2 = this.V;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
        int[] iArr3 = sM3Digest.inwords;
        int[] iArr4 = this.inwords;
        System.arraycopy(iArr3, 0, iArr4, 0, iArr4.length);
        this.xOff = sM3Digest.xOff;
    }

    @Override // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new SM3Digest(this);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i) {
        finish();
        Pack.intToBigEndian(this.V, bArr, i);
        reset();
        return 32;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "SM3";
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 32;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processBlock() {
        int i = 0;
        do {
            this.W[i] = this.inwords[i];
            i++;
        } while (i < 16);
        int i2 = 16;
        do {
            int[] iArr = this.W;
            int i3 = iArr[i2 - 3];
            int i4 = (i3 >>> 17) | (i3 << 15);
            int i5 = iArr[i2 - 13];
            iArr[i2] = (P1(i4 ^ (iArr[i2 - 16] ^ iArr[i2 - 9])) ^ ((i5 >>> 25) | (i5 << 7))) ^ this.W[i2 - 6];
            i2++;
        } while (i2 < 68);
        int[] iArr2 = this.V;
        int i6 = iArr2[0];
        int i7 = iArr2[1];
        int i8 = iArr2[2];
        int i9 = iArr2[3];
        int iP0 = iArr2[4];
        int i10 = iArr2[5];
        int i11 = iArr2[6];
        int i12 = iArr2[7];
        int i13 = 0;
        do {
            int i14 = (i6 << 12) | (i6 >>> 20);
            int i15 = i14 + iP0 + T[i13];
            int i16 = (i15 << 7) | (i15 >>> 25);
            int i17 = i16 ^ i14;
            int[] iArr3 = this.W;
            int i18 = iArr3[i13];
            int iFF0 = FF0(i6, i7, i8) + i9 + i17 + (iArr3[i13 + 4] ^ i18);
            int iGG0 = GG0(iP0, i10, i11) + i12 + i16 + i18;
            int i19 = (i10 << 19) | (i10 >>> 13);
            i13++;
            i10 = iP0;
            iP0 = P0(iGG0);
            i9 = i8;
            i8 = (i7 << 9) | (i7 >>> 23);
            i12 = i11;
            i11 = i19;
            i7 = i6;
            i6 = iFF0;
        } while (i13 < 16);
        int i20 = 16;
        do {
            int i21 = (i6 << 12) | (i6 >>> 20);
            int i22 = i21 + iP0 + T[i20];
            int i23 = (i22 << 7) | (i22 >>> 25);
            int i24 = i23 ^ i21;
            int[] iArr4 = this.W;
            int i25 = iArr4[i20];
            int iFF1 = FF1(i6, i7, i8) + i9 + i24 + (iArr4[i20 + 4] ^ i25);
            int iGG1 = GG1(iP0, i10, i11) + i12 + i23 + i25;
            int i26 = (i10 << 19) | (i10 >>> 13);
            i20++;
            i10 = iP0;
            iP0 = P0(iGG1);
            i9 = i8;
            i8 = (i7 >>> 23) | (i7 << 9);
            i7 = i6;
            i6 = iFF1;
            i12 = i11;
            i11 = i26;
        } while (i20 < 64);
        int[] iArr5 = this.V;
        iArr5[0] = i6 ^ iArr5[0];
        iArr5[1] = iArr5[1] ^ i7;
        iArr5[2] = iArr5[2] ^ i8;
        iArr5[3] = iArr5[3] ^ i9;
        iArr5[4] = iArr5[4] ^ iP0;
        iArr5[5] = iArr5[5] ^ i10;
        iArr5[6] = i11 ^ iArr5[6];
        iArr5[7] = iArr5[7] ^ i12;
        this.xOff = 0;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processLength(long j) {
        int i = this.xOff;
        if (i > 14) {
            this.inwords[i] = 0;
            this.xOff = i + 1;
            processBlock();
        }
        while (true) {
            int i2 = this.xOff;
            if (i2 >= 14) {
                int[] iArr = this.inwords;
                int i3 = i2 + 1;
                iArr[i2] = (int) (j >>> 32);
                this.xOff = i3 + 1;
                iArr[i3] = (int) j;
                return;
            }
            this.inwords[i2] = 0;
            this.xOff = i2 + 1;
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processWord(byte[] bArr, int i) {
        int i2 = i + 1;
        int i3 = ((bArr[i] & 255) << 24) | ((bArr[i2] & 255) << 16);
        int i4 = i2 + 1;
        int i5 = (bArr[i4 + 1] & 255) | i3 | ((bArr[i4] & 255) << 8);
        int[] iArr = this.inwords;
        int i6 = this.xOff;
        iArr[i6] = i5;
        int i7 = i6 + 1;
        this.xOff = i7;
        if (i7 >= 16) {
            processBlock();
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest, org.bouncycastle.crypto.Digest
    public void reset() {
        super.reset();
        int[] iArr = this.V;
        iArr[0] = 1937774191;
        iArr[1] = 1226093241;
        iArr[2] = 388252375;
        iArr[3] = -628488704;
        iArr[4] = -1452330820;
        iArr[5] = 372324522;
        iArr[6] = -477237683;
        iArr[7] = -1325724082;
        this.xOff = 0;
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        SM3Digest sM3Digest = (SM3Digest) memoable;
        super.copyIn((GeneralDigest) sM3Digest);
        copyIn(sM3Digest);
    }
}
