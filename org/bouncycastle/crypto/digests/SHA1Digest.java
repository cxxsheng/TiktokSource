package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;
import org.bouncycastle.util.Pack;

/* loaded from: classes41.dex */
public class SHA1Digest extends GeneralDigest implements EncodableDigest {
    public int H1;
    public int H2;
    public int H3;
    public int H4;
    public int H5;

    /* renamed from: X, reason: collision with root package name */
    public int[] f14282X;
    public int xOff;

    public SHA1Digest() {
        this.f14282X = new int[80];
        reset();
    }

    public SHA1Digest(SHA1Digest sHA1Digest) {
        super(sHA1Digest);
        this.f14282X = new int[80];
        copyIn(sHA1Digest);
    }

    public SHA1Digest(byte[] bArr) {
        super(bArr);
        this.f14282X = new int[80];
        this.H1 = Pack.bigEndianToInt(bArr, 16);
        this.H2 = Pack.bigEndianToInt(bArr, 20);
        this.H3 = Pack.bigEndianToInt(bArr, 24);
        this.H4 = Pack.bigEndianToInt(bArr, 28);
        this.H5 = Pack.bigEndianToInt(bArr, 32);
        this.xOff = Pack.bigEndianToInt(bArr, 36);
        for (int i = 0; i != this.xOff; i++) {
            this.f14282X[i] = Pack.bigEndianToInt(bArr, (i * 4) + 40);
        }
    }

    private void copyIn(SHA1Digest sHA1Digest) {
        this.H1 = sHA1Digest.H1;
        this.H2 = sHA1Digest.H2;
        this.H3 = sHA1Digest.H3;
        this.H4 = sHA1Digest.H4;
        this.H5 = sHA1Digest.H5;
        int[] iArr = sHA1Digest.f14282X;
        System.arraycopy(iArr, 0, this.f14282X, 0, iArr.length);
        this.xOff = sHA1Digest.xOff;
    }

    private int f(int i, int i2, int i3) {
        return ((~i) & i3) | (i2 & i);
    }

    private int g(int i, int i2, int i3) {
        return (i & i3) | (i & i2) | (i2 & i3);
    }

    private int h(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    @Override // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new SHA1Digest(this);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i) {
        finish();
        Pack.intToBigEndian(this.H1, bArr, i);
        Pack.intToBigEndian(this.H2, bArr, i + 4);
        Pack.intToBigEndian(this.H3, bArr, i + 8);
        Pack.intToBigEndian(this.H4, bArr, i + 12);
        Pack.intToBigEndian(this.H5, bArr, i + 16);
        reset();
        return 20;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "SHA-1";
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 20;
    }

    @Override // org.bouncycastle.crypto.digests.EncodableDigest
    public byte[] getEncodedState() {
        byte[] bArr = new byte[(this.xOff * 4) + 40];
        super.populateState(bArr);
        Pack.intToBigEndian(this.H1, bArr, 16);
        Pack.intToBigEndian(this.H2, bArr, 20);
        Pack.intToBigEndian(this.H3, bArr, 24);
        Pack.intToBigEndian(this.H4, bArr, 28);
        Pack.intToBigEndian(this.H5, bArr, 32);
        Pack.intToBigEndian(this.xOff, bArr, 36);
        for (int i = 0; i != this.xOff; i++) {
            Pack.intToBigEndian(this.f14282X[i], bArr, (i * 4) + 40);
        }
        return bArr;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processBlock() {
        int i = 16;
        do {
            int[] iArr = this.f14282X;
            int i2 = ((iArr[i - 3] ^ iArr[i - 8]) ^ iArr[i - 14]) ^ iArr[i - 16];
            iArr[i] = (i2 >>> 31) | (i2 << 1);
            i++;
        } while (i < 80);
        int iF = this.H1;
        int iF2 = this.H2;
        int i3 = this.H3;
        int i4 = this.H4;
        int i5 = this.H5;
        int i6 = 0;
        int i7 = 0;
        do {
            int i8 = i7 + 1;
            int iF3 = i5 + ((iF << 5) | (iF >>> 27)) + f(iF2, i3, i4) + this.f14282X[i7] + 1518500249;
            int i9 = (iF2 >>> 2) | (iF2 << 30);
            int i10 = i8 + 1;
            int iF4 = i4 + ((iF3 << 5) | (iF3 >>> 27)) + f(iF, i9, i3) + this.f14282X[i8] + 1518500249;
            int i11 = (iF >>> 2) | (iF << 30);
            int i12 = i10 + 1;
            int iF5 = i3 + ((iF4 << 5) | (iF4 >>> 27)) + f(iF3, i11, i9) + this.f14282X[i10] + 1518500249;
            i5 = (iF3 >>> 2) | (iF3 << 30);
            int i13 = i12 + 1;
            iF2 = i9 + ((iF5 << 5) | (iF5 >>> 27)) + f(iF4, i5, i11) + this.f14282X[i12] + 1518500249;
            i4 = (iF4 >>> 2) | (iF4 << 30);
            i7 = i13 + 1;
            iF = i11 + ((iF2 << 5) | (iF2 >>> 27)) + f(iF5, i4, i5) + this.f14282X[i13] + 1518500249;
            i3 = (iF5 >>> 2) | (iF5 << 30);
            i6++;
        } while (i6 < 4);
        int i14 = 0;
        do {
            int i15 = i7 + 1;
            int iH = i5 + ((iF << 5) | (iF >>> 27)) + h(iF2, i3, i4) + this.f14282X[i7] + 1859775393;
            int i16 = (iF2 >>> 2) | (iF2 << 30);
            int i17 = i15 + 1;
            int iH2 = i4 + ((iH << 5) | (iH >>> 27)) + h(iF, i16, i3) + this.f14282X[i15] + 1859775393;
            int i18 = (iF >>> 2) | (iF << 30);
            int i19 = i17 + 1;
            int iH3 = i3 + ((iH2 << 5) | (iH2 >>> 27)) + h(iH, i18, i16) + this.f14282X[i17] + 1859775393;
            i5 = (iH >>> 2) | (iH << 30);
            int i20 = i19 + 1;
            iF2 = i16 + ((iH3 << 5) | (iH3 >>> 27)) + h(iH2, i5, i18) + this.f14282X[i19] + 1859775393;
            i4 = (iH2 >>> 2) | (iH2 << 30);
            i7 = i20 + 1;
            iF = i18 + ((iF2 << 5) | (iF2 >>> 27)) + h(iH3, i4, i5) + this.f14282X[i20] + 1859775393;
            i3 = (iH3 >>> 2) | (iH3 << 30);
            i14++;
        } while (i14 < 4);
        int i21 = 0;
        do {
            int iG = i5 + (((((iF << 5) | (iF >>> 27)) + g(iF2, i3, i4)) + this.f14282X[i7]) - 1894007588);
            int iG2 = i4 + (((((iG << 5) | (iG >>> 27)) + g(iF, r7, i3)) + this.f14282X[r12]) - 1894007588);
            int iG3 = i3 + (((((iG2 << 5) | (iG2 >>> 27)) + g(iG, r8, r7)) + this.f14282X[r11]) - 1894007588);
            i5 = (iG >>> 2) | (iG << 30);
            iF2 = ((iF2 >>> 2) | (iF2 << 30)) + (((((iG3 << 5) | (iG3 >>> 27)) + g(iG2, i5, r8)) + this.f14282X[r12]) - 1894007588);
            i4 = (iG2 >>> 2) | (iG2 << 30);
            i7 = i7 + 1 + 1 + 1 + 1 + 1;
            iF = ((iF >>> 2) | (iF << 30)) + (((((iF2 << 5) | (iF2 >>> 27)) + g(iG3, i4, i5)) + this.f14282X[r11]) - 1894007588);
            i3 = (iG3 >>> 2) | (iG3 << 30);
            i21++;
        } while (i21 < 4);
        int i22 = 0;
        do {
            int iH4 = i5 + (((((iF << 5) | (iF >>> 27)) + h(iF2, i3, i4)) + this.f14282X[i7]) - 899497514);
            int iH5 = i4 + (((((iH4 << 5) | (iH4 >>> 27)) + h(iF, r7, i3)) + this.f14282X[r11]) - 899497514);
            int iH6 = i3 + (((((iH5 << 5) | (iH5 >>> 27)) + h(iH4, r8, r7)) + this.f14282X[r10]) - 899497514);
            i5 = (iH4 >>> 2) | (iH4 << 30);
            iF2 = ((iF2 >>> 2) | (iF2 << 30)) + (((((iH6 << 5) | (iH6 >>> 27)) + h(iH5, i5, r8)) + this.f14282X[r11]) - 899497514);
            i4 = (iH5 >>> 2) | (iH5 << 30);
            i7 = i7 + 1 + 1 + 1 + 1 + 1;
            iF = ((iF >>> 2) | (iF << 30)) + (((((iF2 << 5) | (iF2 >>> 27)) + h(iH6, i4, i5)) + this.f14282X[r10]) - 899497514);
            i3 = (iH6 >>> 2) | (iH6 << 30);
            i22++;
        } while (i22 <= 3);
        this.H1 += iF;
        this.H2 += iF2;
        this.H3 += i3;
        this.H4 += i4;
        this.H5 += i5;
        this.xOff = 0;
        int i23 = 0;
        do {
            this.f14282X[i23] = 0;
            i23++;
        } while (i23 < 16);
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processLength(long j) {
        if (this.xOff > 14) {
            processBlock();
        }
        int[] iArr = this.f14282X;
        iArr[14] = (int) (j >>> 32);
        iArr[15] = (int) j;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processWord(byte[] bArr, int i) {
        int i2 = i + 1;
        int i3 = (bArr[i] << 24) | ((bArr[i2] & 255) << 16);
        int i4 = i2 + 1;
        int i5 = (bArr[i4 + 1] & 255) | i3 | ((bArr[i4] & 255) << 8);
        int[] iArr = this.f14282X;
        int i6 = this.xOff;
        iArr[i6] = i5;
        int i7 = i6 + 1;
        this.xOff = i7;
        if (i7 == 16) {
            processBlock();
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest, org.bouncycastle.crypto.Digest
    public void reset() {
        super.reset();
        this.H1 = 1732584193;
        this.H2 = -271733879;
        this.H3 = -1732584194;
        this.H4 = 271733878;
        this.H5 = -1009589776;
        this.xOff = 0;
        int i = 0;
        while (true) {
            int[] iArr = this.f14282X;
            if (i == iArr.length) {
                return;
            }
            iArr[i] = 0;
            i++;
        }
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        SHA1Digest sHA1Digest = (SHA1Digest) memoable;
        super.copyIn((GeneralDigest) sHA1Digest);
        copyIn(sHA1Digest);
    }
}
