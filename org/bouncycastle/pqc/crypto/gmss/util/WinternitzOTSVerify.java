package org.bouncycastle.pqc.crypto.gmss.util;

import org.bouncycastle.crypto.Digest;

/* loaded from: classes41.dex */
public class WinternitzOTSVerify {
    public int mdsize;
    public Digest messDigestOTS;
    public int w;

    public WinternitzOTSVerify(Digest digest, int i) {
        this.w = i;
        this.messDigestOTS = digest;
        this.mdsize = digest.getDigestSize();
    }

    private void hashSignatureBlock(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        if (i2 < 1) {
            System.arraycopy(bArr, i, bArr2, i3, this.mdsize);
            return;
        }
        this.messDigestOTS.update(bArr, i, this.mdsize);
        while (true) {
            this.messDigestOTS.doFinal(bArr2, i3);
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                this.messDigestOTS.update(bArr2, i3, this.mdsize);
            }
        }
    }

    public byte[] Verify(byte[] bArr, byte[] bArr2) {
        int i;
        int i2;
        int i3 = this.mdsize;
        byte[] bArr3 = new byte[i3];
        this.messDigestOTS.update(bArr, 0, bArr.length);
        this.messDigestOTS.doFinal(bArr3, 0);
        int i4 = this.mdsize << 3;
        int i5 = this.w;
        int i6 = (i4 + (i5 - 1)) / i5;
        int log = getLog((i6 << i5) + 1);
        int i7 = this.w;
        int i8 = this.mdsize;
        int i9 = i8 * ((((log + i7) - 1) / i7) + i6);
        byte[] bArr4 = bArr2;
        if (i9 != bArr4.length) {
            return null;
        }
        byte[] bArr5 = new byte[i9];
        if (8 % i7 == 0) {
            int i10 = 8 / i7;
            int i11 = (1 << i7) - 1;
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < i3; i14++) {
                for (int i15 = 0; i15 < i10; i15++) {
                    int i16 = bArr3[i14] & i11;
                    i12 += i16;
                    int i17 = this.mdsize;
                    hashSignatureBlock(bArr4, i13 * i17, i11 - i16, bArr5, i13 * i17);
                    bArr3[i14] = (byte) (bArr3[i14] >>> this.w);
                    i13++;
                }
            }
            int i18 = (i6 << this.w) - i12;
            int i19 = 0;
            while (i19 < log) {
                int i20 = this.mdsize;
                hashSignatureBlock(bArr4, i13 * i20, i11 - (i18 & i11), bArr5, i13 * i20);
                int i21 = this.w;
                i18 >>>= i21;
                i13++;
                i19 += i21;
            }
            i2 = 0;
        } else {
            long j = 0;
            if (i7 < 8) {
                int i22 = i8 / i7;
                int i23 = (1 << i7) - 1;
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                for (int i27 = 0; i27 < i22; i27++) {
                    long j2 = 0;
                    for (int i28 = 0; i28 < this.w; i28++) {
                        j2 ^= (bArr3[i24] & 255) << (i28 << 3);
                        i24++;
                    }
                    int i29 = 0;
                    do {
                        int i30 = (int) (j2 & i23);
                        i25 += i30;
                        int i31 = this.mdsize;
                        bArr4 = bArr4;
                        hashSignatureBlock(bArr4, i26 * i31, i23 - i30, bArr5, i26 * i31);
                        j2 >>>= this.w;
                        i26++;
                        i29++;
                    } while (i29 < 8);
                }
                int i32 = this.mdsize % this.w;
                for (int i33 = 0; i33 < i32; i33++) {
                    j ^= (bArr3[i24] & 255) << (i33 << 3);
                    i24++;
                }
                int i34 = i32 << 3;
                int i35 = 0;
                while (i35 < i34) {
                    int i36 = (int) (j & i23);
                    i25 += i36;
                    int i37 = this.mdsize;
                    bArr4 = bArr4;
                    hashSignatureBlock(bArr4, i26 * i37, i23 - i36, bArr5, i26 * i37);
                    int i38 = this.w;
                    j >>>= i38;
                    i26++;
                    i35 += i38;
                }
                int i39 = (i6 << this.w) - i25;
                int i40 = 0;
                while (i40 < log) {
                    int i41 = this.mdsize;
                    hashSignatureBlock(bArr4, i26 * i41, i23 - (i39 & i23), bArr5, i26 * i41);
                    int i42 = this.w;
                    i39 >>>= i42;
                    i26++;
                    i40 += i42;
                }
            } else if (i7 < 57) {
                int i43 = (i8 << 3) - i7;
                int i44 = (1 << i7) - 1;
                byte[] bArr6 = new byte[i8];
                int i45 = 0;
                int i46 = 0;
                int i47 = 0;
                while (i45 <= i43) {
                    int i48 = i45 % 8;
                    i45 += this.w;
                    long j3 = 0;
                    int i49 = 0;
                    for (int i50 = i45 >>> 3; i50 < ((i45 + 7) >>> 3); i50++) {
                        j3 ^= (bArr3[i50] & 255) << (i49 << 3);
                        i49++;
                    }
                    long j4 = i44;
                    long j5 = (j3 >>> i48) & j4;
                    i46 = (int) (i46 + j5);
                    int i51 = this.mdsize;
                    System.arraycopy(bArr4, i47 * i51, bArr6, 0, i51);
                    while (j5 < j4) {
                        this.messDigestOTS.update(bArr6, 0, i8);
                        this.messDigestOTS.doFinal(bArr6, 0);
                        j5++;
                    }
                    int i52 = this.mdsize;
                    System.arraycopy(bArr6, 0, bArr5, i47 * i52, i52);
                    i47++;
                }
                int i53 = i45 >>> 3;
                if (i53 < this.mdsize) {
                    int i54 = i45 % 8;
                    int i55 = 0;
                    while (true) {
                        i = this.mdsize;
                        if (i53 >= i) {
                            break;
                        }
                        j ^= (bArr3[i53] & 255) << (i55 << 3);
                        i55++;
                        i53++;
                    }
                    long j6 = i44;
                    long j7 = (j >>> i54) & j6;
                    i46 = (int) (i46 + j7);
                    System.arraycopy(bArr4, i47 * i, bArr6, 0, i);
                    while (j7 < j6) {
                        this.messDigestOTS.update(bArr6, 0, i8);
                        this.messDigestOTS.doFinal(bArr6, 0);
                        j7++;
                    }
                    int i56 = this.mdsize;
                    System.arraycopy(bArr6, 0, bArr5, i47 * i56, i56);
                    i47++;
                }
                int i57 = (i6 << this.w) - i46;
                int i58 = 0;
                while (i58 < log) {
                    int i59 = this.mdsize;
                    System.arraycopy(bArr4, i47 * i59, bArr6, 0, i59);
                    for (long j8 = i57 & i44; j8 < i44; j8++) {
                        this.messDigestOTS.update(bArr6, 0, i8);
                        this.messDigestOTS.doFinal(bArr6, 0);
                    }
                    int i60 = this.mdsize;
                    System.arraycopy(bArr6, 0, bArr5, i47 * i60, i60);
                    int i61 = this.w;
                    i57 >>>= i61;
                    i47++;
                    i58 += i61;
                }
            }
            i2 = 0;
        }
        this.messDigestOTS.update(bArr5, i2, i9);
        byte[] bArr7 = new byte[this.mdsize];
        this.messDigestOTS.doFinal(bArr7, i2);
        return bArr7;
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

    public int getSignatureLength() {
        int digestSize = this.messDigestOTS.getDigestSize();
        int i = this.w;
        int i2 = ((digestSize << 3) + (i - 1)) / i;
        int log = getLog((i2 << i) + 1);
        return digestSize * (i2 + (((log + r1) - 1) / this.w));
    }
}
