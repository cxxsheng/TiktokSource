package org.bouncycastle.pqc.crypto.gmss.util;

import org.bouncycastle.crypto.Digest;

/* loaded from: classes41.dex */
public class WinternitzOTSignature {
    public int checksumsize;
    public GMSSRandom gmssRandom;
    public int keysize;
    public int mdsize;
    public Digest messDigestOTS;
    public int messagesize;
    public byte[][] privateKeyOTS;
    public int w;

    public WinternitzOTSignature(byte[] bArr, Digest digest, int i) {
        this.w = i;
        this.messDigestOTS = digest;
        this.gmssRandom = new GMSSRandom(digest);
        this.mdsize = this.messDigestOTS.getDigestSize();
        int i2 = (((r0 << 3) + i) - 1) / i;
        this.messagesize = i2;
        this.checksumsize = getLog((i2 << i) + 1);
        int i3 = this.messagesize + (((r0 + i) - 1) / i);
        this.keysize = i3;
        this.privateKeyOTS = new byte[i3][];
        int i4 = this.mdsize;
        byte[] bArr2 = new byte[i4];
        System.arraycopy(bArr, 0, bArr2, 0, i4);
        for (int i5 = 0; i5 < this.keysize; i5++) {
            this.privateKeyOTS[i5] = this.gmssRandom.nextSeed(bArr2);
        }
    }

    private void hashPrivateKeyBlock(int i, int i2, byte[] bArr, int i3) {
        if (i2 < 1) {
            System.arraycopy(this.privateKeyOTS[i], 0, bArr, i3, this.mdsize);
            return;
        }
        this.messDigestOTS.update(this.privateKeyOTS[i], 0, this.mdsize);
        while (true) {
            this.messDigestOTS.doFinal(bArr, i3);
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                this.messDigestOTS.update(bArr, i3, this.mdsize);
            }
        }
    }

    public int getLog(int i) {
        int i2 = 1;
        int i3 = 2;
        while (i3 < i) {
            i3 <<= 1;
            i2++;
        }
        return i2;
    }

    public byte[][] getPrivateKey() {
        return this.privateKeyOTS;
    }

    public byte[] getPublicKey() {
        int i = this.keysize * this.mdsize;
        byte[] bArr = new byte[i];
        int i2 = (1 << this.w) - 1;
        int i3 = 0;
        for (int i4 = 0; i4 < this.keysize; i4++) {
            hashPrivateKeyBlock(i4, i2, bArr, i3);
            i3 += this.mdsize;
        }
        this.messDigestOTS.update(bArr, 0, i);
        byte[] bArr2 = new byte[this.mdsize];
        this.messDigestOTS.doFinal(bArr2, 0);
        return bArr2;
    }

    public byte[] getSignature(byte[] bArr) {
        int i;
        int i2 = this.keysize;
        int i3 = this.mdsize;
        byte[] bArr2 = new byte[i2 * i3];
        byte[] bArr3 = new byte[i3];
        int i4 = 0;
        this.messDigestOTS.update(bArr, 0, bArr.length);
        this.messDigestOTS.doFinal(bArr3, 0);
        int i5 = this.w;
        if (8 % i5 == 0) {
            int i6 = 8 / i5;
            int i7 = (1 << i5) - 1;
            int i8 = 0;
            int i9 = 0;
            for (int i10 = 0; i10 < i3; i10++) {
                for (int i11 = 0; i11 < i6; i11++) {
                    int i12 = bArr3[i10] & i7;
                    i8 += i12;
                    hashPrivateKeyBlock(i9, i12, bArr2, this.mdsize * i9);
                    bArr3[i10] = (byte) (bArr3[i10] >>> this.w);
                    i9++;
                }
            }
            int i13 = (this.messagesize << this.w) - i8;
            while (i4 < this.checksumsize) {
                hashPrivateKeyBlock(i9, i13 & i7, bArr2, this.mdsize * i9);
                int i14 = this.w;
                i13 >>>= i14;
                i9++;
                i4 += i14;
            }
        } else if (i5 < 8) {
            int i15 = this.mdsize / i5;
            int i16 = (1 << i5) - 1;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            for (int i20 = 0; i20 < i15; i20++) {
                long j = 0;
                for (int i21 = 0; i21 < this.w; i21++) {
                    j ^= (bArr3[i17] & 255) << (i21 << 3);
                    i17++;
                }
                int i22 = 0;
                do {
                    int i23 = ((int) j) & i16;
                    i19 += i23;
                    hashPrivateKeyBlock(i18, i23, bArr2, this.mdsize * i18);
                    j >>>= this.w;
                    i18++;
                    i22++;
                } while (i22 < 8);
            }
            int i24 = this.mdsize % this.w;
            long j2 = 0;
            for (int i25 = 0; i25 < i24; i25++) {
                j2 ^= (bArr3[i17] & 255) << (i25 << 3);
                i17++;
            }
            int i26 = i24 << 3;
            int i27 = 0;
            while (i27 < i26) {
                int i28 = ((int) j2) & i16;
                i19 += i28;
                hashPrivateKeyBlock(i18, i28, bArr2, this.mdsize * i18);
                int i29 = this.w;
                j2 >>>= i29;
                i18++;
                i27 += i29;
            }
            int i30 = (this.messagesize << this.w) - i19;
            while (i4 < this.checksumsize) {
                hashPrivateKeyBlock(i18, i30 & i16, bArr2, this.mdsize * i18);
                int i31 = this.w;
                i30 >>>= i31;
                i18++;
                i4 += i31;
            }
        } else if (i5 < 57) {
            int i32 = this.mdsize;
            int i33 = (i32 << 3) - i5;
            int i34 = (1 << i5) - 1;
            byte[] bArr4 = new byte[i32];
            int i35 = 0;
            int i36 = 0;
            int i37 = 0;
            while (i35 <= i33) {
                int i38 = i35 % 8;
                i35 += this.w;
                int i39 = 0;
                long j3 = 0;
                for (int i40 = i35 >>> 3; i40 < ((i35 + 7) >>> 3); i40++) {
                    j3 ^= (bArr3[i40] & 255) << (i39 << 3);
                    i39++;
                }
                long j4 = (j3 >>> i38) & i34;
                i37 = (int) (i37 + j4);
                System.arraycopy(this.privateKeyOTS[i36], 0, bArr4, 0, this.mdsize);
                while (j4 > 0) {
                    this.messDigestOTS.update(bArr4, 0, i32);
                    this.messDigestOTS.doFinal(bArr4, 0);
                    j4--;
                }
                int i41 = this.mdsize;
                System.arraycopy(bArr4, 0, bArr2, i36 * i41, i41);
                i36++;
            }
            int i42 = i35 >>> 3;
            if (i42 < this.mdsize) {
                int i43 = i35 % 8;
                int i44 = 0;
                long j5 = 0;
                while (true) {
                    i = this.mdsize;
                    if (i42 >= i) {
                        break;
                    }
                    j5 ^= (bArr3[i42] & 255) << (i44 << 3);
                    i44++;
                    i42++;
                }
                long j6 = (j5 >>> i43) & i34;
                i37 = (int) (i37 + j6);
                System.arraycopy(this.privateKeyOTS[i36], 0, bArr4, 0, i);
                while (j6 > 0) {
                    this.messDigestOTS.update(bArr4, 0, i32);
                    this.messDigestOTS.doFinal(bArr4, 0);
                    j6--;
                }
                int i45 = this.mdsize;
                System.arraycopy(bArr4, 0, bArr2, i36 * i45, i45);
                i36++;
            }
            int i46 = (this.messagesize << this.w) - i37;
            int i47 = 0;
            while (i47 < this.checksumsize) {
                System.arraycopy(this.privateKeyOTS[i36], 0, bArr4, 0, this.mdsize);
                for (long j7 = i46 & i34; j7 > 0; j7--) {
                    this.messDigestOTS.update(bArr4, 0, i32);
                    this.messDigestOTS.doFinal(bArr4, 0);
                }
                int i48 = this.mdsize;
                System.arraycopy(bArr4, 0, bArr2, i36 * i48, i48);
                int i49 = this.w;
                i46 >>>= i49;
                i36++;
                i47 += i49;
            }
        }
        return bArr2;
    }
}
