package org.bouncycastle.crypto.digests;

import org.bouncycastle.util.Memoable;

/* loaded from: classes41.dex */
public class MD4Digest extends GeneralDigest {
    public int H1;
    public int H2;
    public int H3;
    public int H4;

    /* renamed from: X, reason: collision with root package name */
    public int[] f14276X;
    public int xOff;

    public MD4Digest() {
        this.f14276X = new int[16];
        reset();
    }

    public MD4Digest(MD4Digest mD4Digest) {
        super(mD4Digest);
        this.f14276X = new int[16];
        copyIn(mD4Digest);
    }

    private int F(int i, int i2, int i3) {
        return ((~i) & i3) | (i2 & i);
    }

    private int G(int i, int i2, int i3) {
        return (i & i3) | (i & i2) | (i2 & i3);
    }

    private int H(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    private void copyIn(MD4Digest mD4Digest) {
        super.copyIn((GeneralDigest) mD4Digest);
        this.H1 = mD4Digest.H1;
        this.H2 = mD4Digest.H2;
        this.H3 = mD4Digest.H3;
        this.H4 = mD4Digest.H4;
        int[] iArr = mD4Digest.f14276X;
        System.arraycopy(iArr, 0, this.f14276X, 0, iArr.length);
        this.xOff = mD4Digest.xOff;
    }

    private int rotateLeft(int i, int i2) {
        return (i >>> (32 - i2)) | (i << i2);
    }

    private void unpackWord(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >>> 8);
        bArr[i2 + 2] = (byte) (i >>> 16);
        bArr[i2 + 3] = (byte) (i >>> 24);
    }

    @Override // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new MD4Digest(this);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i) {
        finish();
        unpackWord(this.H1, bArr, i);
        unpackWord(this.H2, bArr, i + 4);
        unpackWord(this.H3, bArr, i + 8);
        unpackWord(this.H4, bArr, i + 12);
        reset();
        return 16;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "MD4";
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processBlock() {
        int i = this.H1;
        int i2 = this.H2;
        int i3 = this.H3;
        int i4 = this.H4;
        int iRotateLeft = rotateLeft(i + F(i2, i3, i4) + this.f14276X[0], 3);
        int iRotateLeft2 = rotateLeft(i4 + F(iRotateLeft, i2, i3) + this.f14276X[1], 7);
        int iRotateLeft3 = rotateLeft(i3 + F(iRotateLeft2, iRotateLeft, i2) + this.f14276X[2], 11);
        int iRotateLeft4 = rotateLeft(i2 + F(iRotateLeft3, iRotateLeft2, iRotateLeft) + this.f14276X[3], 19);
        int iRotateLeft5 = rotateLeft(iRotateLeft + F(iRotateLeft4, iRotateLeft3, iRotateLeft2) + this.f14276X[4], 3);
        int iRotateLeft6 = rotateLeft(iRotateLeft2 + F(iRotateLeft5, iRotateLeft4, iRotateLeft3) + this.f14276X[5], 7);
        int iRotateLeft7 = rotateLeft(iRotateLeft3 + F(iRotateLeft6, iRotateLeft5, iRotateLeft4) + this.f14276X[6], 11);
        int iRotateLeft8 = rotateLeft(iRotateLeft4 + F(iRotateLeft7, iRotateLeft6, iRotateLeft5) + this.f14276X[7], 19);
        int iRotateLeft9 = rotateLeft(iRotateLeft5 + F(iRotateLeft8, iRotateLeft7, iRotateLeft6) + this.f14276X[8], 3);
        int iRotateLeft10 = rotateLeft(iRotateLeft6 + F(iRotateLeft9, iRotateLeft8, iRotateLeft7) + this.f14276X[9], 7);
        int iRotateLeft11 = rotateLeft(iRotateLeft7 + F(iRotateLeft10, iRotateLeft9, iRotateLeft8) + this.f14276X[10], 11);
        int iRotateLeft12 = rotateLeft(iRotateLeft8 + F(iRotateLeft11, iRotateLeft10, iRotateLeft9) + this.f14276X[11], 19);
        int iRotateLeft13 = rotateLeft(iRotateLeft9 + F(iRotateLeft12, iRotateLeft11, iRotateLeft10) + this.f14276X[12], 3);
        int iRotateLeft14 = rotateLeft(iRotateLeft10 + F(iRotateLeft13, iRotateLeft12, iRotateLeft11) + this.f14276X[13], 7);
        int iRotateLeft15 = rotateLeft(iRotateLeft11 + F(iRotateLeft14, iRotateLeft13, iRotateLeft12) + this.f14276X[14], 11);
        int iRotateLeft16 = rotateLeft(iRotateLeft12 + F(iRotateLeft15, iRotateLeft14, iRotateLeft13) + this.f14276X[15], 19);
        int iRotateLeft17 = rotateLeft(iRotateLeft13 + G(iRotateLeft16, iRotateLeft15, iRotateLeft14) + this.f14276X[0] + 1518500249, 3);
        int iRotateLeft18 = rotateLeft(iRotateLeft14 + G(iRotateLeft17, iRotateLeft16, iRotateLeft15) + this.f14276X[4] + 1518500249, 5);
        int iRotateLeft19 = rotateLeft(iRotateLeft15 + G(iRotateLeft18, iRotateLeft17, iRotateLeft16) + this.f14276X[8] + 1518500249, 9);
        int iRotateLeft20 = rotateLeft(iRotateLeft16 + G(iRotateLeft19, iRotateLeft18, iRotateLeft17) + this.f14276X[12] + 1518500249, 13);
        int iRotateLeft21 = rotateLeft(iRotateLeft17 + G(iRotateLeft20, iRotateLeft19, iRotateLeft18) + this.f14276X[1] + 1518500249, 3);
        int iRotateLeft22 = rotateLeft(iRotateLeft18 + G(iRotateLeft21, iRotateLeft20, iRotateLeft19) + this.f14276X[5] + 1518500249, 5);
        int iRotateLeft23 = rotateLeft(iRotateLeft19 + G(iRotateLeft22, iRotateLeft21, iRotateLeft20) + this.f14276X[9] + 1518500249, 9);
        int iRotateLeft24 = rotateLeft(iRotateLeft20 + G(iRotateLeft23, iRotateLeft22, iRotateLeft21) + this.f14276X[13] + 1518500249, 13);
        int iRotateLeft25 = rotateLeft(iRotateLeft21 + G(iRotateLeft24, iRotateLeft23, iRotateLeft22) + this.f14276X[2] + 1518500249, 3);
        int iRotateLeft26 = rotateLeft(iRotateLeft22 + G(iRotateLeft25, iRotateLeft24, iRotateLeft23) + this.f14276X[6] + 1518500249, 5);
        int iRotateLeft27 = rotateLeft(iRotateLeft23 + G(iRotateLeft26, iRotateLeft25, iRotateLeft24) + this.f14276X[10] + 1518500249, 9);
        int iRotateLeft28 = rotateLeft(iRotateLeft24 + G(iRotateLeft27, iRotateLeft26, iRotateLeft25) + this.f14276X[14] + 1518500249, 13);
        int iRotateLeft29 = rotateLeft(iRotateLeft25 + G(iRotateLeft28, iRotateLeft27, iRotateLeft26) + this.f14276X[3] + 1518500249, 3);
        int iRotateLeft30 = rotateLeft(iRotateLeft26 + G(iRotateLeft29, iRotateLeft28, iRotateLeft27) + this.f14276X[7] + 1518500249, 5);
        int iRotateLeft31 = rotateLeft(iRotateLeft27 + G(iRotateLeft30, iRotateLeft29, iRotateLeft28) + this.f14276X[11] + 1518500249, 9);
        int iRotateLeft32 = rotateLeft(iRotateLeft28 + G(iRotateLeft31, iRotateLeft30, iRotateLeft29) + this.f14276X[15] + 1518500249, 13);
        int iRotateLeft33 = rotateLeft(iRotateLeft29 + H(iRotateLeft32, iRotateLeft31, iRotateLeft30) + this.f14276X[0] + 1859775393, 3);
        int iRotateLeft34 = rotateLeft(iRotateLeft30 + H(iRotateLeft33, iRotateLeft32, iRotateLeft31) + this.f14276X[8] + 1859775393, 9);
        int iRotateLeft35 = rotateLeft(iRotateLeft31 + H(iRotateLeft34, iRotateLeft33, iRotateLeft32) + this.f14276X[4] + 1859775393, 11);
        int iRotateLeft36 = rotateLeft(iRotateLeft32 + H(iRotateLeft35, iRotateLeft34, iRotateLeft33) + this.f14276X[12] + 1859775393, 15);
        int iRotateLeft37 = rotateLeft(iRotateLeft33 + H(iRotateLeft36, iRotateLeft35, iRotateLeft34) + this.f14276X[2] + 1859775393, 3);
        int iRotateLeft38 = rotateLeft(iRotateLeft34 + H(iRotateLeft37, iRotateLeft36, iRotateLeft35) + this.f14276X[10] + 1859775393, 9);
        int iRotateLeft39 = rotateLeft(iRotateLeft35 + H(iRotateLeft38, iRotateLeft37, iRotateLeft36) + this.f14276X[6] + 1859775393, 11);
        int iRotateLeft40 = rotateLeft(iRotateLeft36 + H(iRotateLeft39, iRotateLeft38, iRotateLeft37) + this.f14276X[14] + 1859775393, 15);
        int iRotateLeft41 = rotateLeft(iRotateLeft37 + H(iRotateLeft40, iRotateLeft39, iRotateLeft38) + this.f14276X[1] + 1859775393, 3);
        int iRotateLeft42 = rotateLeft(iRotateLeft38 + H(iRotateLeft41, iRotateLeft40, iRotateLeft39) + this.f14276X[9] + 1859775393, 9);
        int iRotateLeft43 = rotateLeft(iRotateLeft39 + H(iRotateLeft42, iRotateLeft41, iRotateLeft40) + this.f14276X[5] + 1859775393, 11);
        int iRotateLeft44 = rotateLeft(iRotateLeft40 + H(iRotateLeft43, iRotateLeft42, iRotateLeft41) + this.f14276X[13] + 1859775393, 15);
        int iRotateLeft45 = rotateLeft(iRotateLeft41 + H(iRotateLeft44, iRotateLeft43, iRotateLeft42) + this.f14276X[3] + 1859775393, 3);
        int iRotateLeft46 = rotateLeft(iRotateLeft42 + H(iRotateLeft45, iRotateLeft44, iRotateLeft43) + this.f14276X[11] + 1859775393, 9);
        int iRotateLeft47 = rotateLeft(iRotateLeft43 + H(iRotateLeft46, iRotateLeft45, iRotateLeft44) + this.f14276X[7] + 1859775393, 11);
        int iRotateLeft48 = rotateLeft(iRotateLeft44 + H(iRotateLeft47, iRotateLeft46, iRotateLeft45) + this.f14276X[15] + 1859775393, 15);
        this.H1 += iRotateLeft45;
        this.H2 += iRotateLeft48;
        this.H3 += iRotateLeft47;
        this.H4 += iRotateLeft46;
        this.xOff = 0;
        int i5 = 0;
        while (true) {
            int[] iArr = this.f14276X;
            if (i5 == iArr.length) {
                return;
            }
            iArr[i5] = 0;
            i5++;
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processLength(long j) {
        if (this.xOff > 14) {
            processBlock();
        }
        int[] iArr = this.f14276X;
        iArr[14] = (int) ((-1) & j);
        iArr[15] = (int) (j >>> 32);
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    public void processWord(byte[] bArr, int i) {
        int[] iArr = this.f14276X;
        int i2 = this.xOff;
        int i3 = i2 + 1;
        this.xOff = i3;
        iArr[i2] = ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        if (i3 == 16) {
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
        this.xOff = 0;
        int i = 0;
        while (true) {
            int[] iArr = this.f14276X;
            if (i == iArr.length) {
                return;
            }
            iArr[i] = 0;
            i++;
        }
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        copyIn((MD4Digest) memoable);
    }
}
