package org.bouncycastle.pqc.crypto.gmss;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Array;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.pqc.crypto.gmss.util.GMSSRandom;
import org.bouncycastle.util.encoders.Hex;

/* loaded from: classes41.dex */
public class GMSSRootSig {
    public long big8;
    public int checksum;
    public int counter;
    public GMSSRandom gmssRandom;
    public byte[] hash;
    public int height;
    public int ii;
    public int k;
    public int keysize;
    public int mdsize;
    public Digest messDigestOTS;
    public int messagesize;
    public byte[] privateKeyOTS;
    public int r;
    public byte[] seed;
    public byte[] sign;
    public int steps;
    public int test;
    public long test8;
    public int w;

    public GMSSRootSig(Digest digest, int i, int i2) {
        this.messDigestOTS = digest;
        this.gmssRandom = new GMSSRandom(digest);
        this.mdsize = this.messDigestOTS.getDigestSize();
        this.w = i;
        this.height = i2;
        this.k = (1 << i) - 1;
        this.messagesize = (int) Math.ceil((r2 << 3) / i);
    }

    public GMSSRootSig(Digest digest, byte[][] bArr, int[] iArr) {
        this.messDigestOTS = digest;
        this.gmssRandom = new GMSSRandom(digest);
        this.counter = iArr[0];
        this.test = iArr[1];
        this.ii = iArr[2];
        this.r = iArr[3];
        this.steps = iArr[4];
        this.keysize = iArr[5];
        this.height = iArr[6];
        this.w = iArr[7];
        this.checksum = iArr[8];
        this.mdsize = this.messDigestOTS.getDigestSize();
        int i = this.w;
        this.k = (1 << i) - 1;
        this.messagesize = (int) Math.ceil((r2 << 3) / i);
        this.privateKeyOTS = bArr[0];
        this.seed = bArr[1];
        this.hash = bArr[2];
        this.sign = bArr[3];
        byte[] bArr2 = bArr[4];
        this.test8 = ((bArr2[1] & 255) << 8) | (bArr2[0] & 255) | ((bArr2[2] & 255) << 16) | ((bArr2[3] & 255) << 24) | ((bArr2[4] & 255) << 32) | ((bArr2[5] & 255) << 40) | ((bArr2[6] & 255) << 48) | ((bArr2[7] & 255) << 56);
        this.big8 = (bArr2[8] & 255) | ((bArr2[9] & 255) << 8) | ((bArr2[10] & 255) << 16) | ((bArr2[11] & 255) << 24) | ((bArr2[12] & 255) << 32) | ((bArr2[13] & 255) << 40) | ((bArr2[14] & 255) << 48) | ((bArr2[15] & 255) << 56);
    }

    private void oneStep() {
        long j;
        int i = this.w;
        if (8 % i == 0) {
            int i2 = this.test;
            if (i2 == 0) {
                this.privateKeyOTS = this.gmssRandom.nextSeed(this.seed);
                int i3 = this.ii;
                if (i3 < this.mdsize) {
                    byte[] bArr = this.hash;
                    byte b = bArr[i3];
                    this.test = this.k & b;
                    bArr[i3] = (byte) (b >>> this.w);
                } else {
                    int i4 = this.checksum;
                    this.test = this.k & i4;
                    this.checksum = i4 >>> this.w;
                }
            } else if (i2 > 0) {
                Digest digest = this.messDigestOTS;
                byte[] bArr2 = this.privateKeyOTS;
                digest.update(bArr2, 0, bArr2.length);
                byte[] bArr3 = new byte[this.messDigestOTS.getDigestSize()];
                this.privateKeyOTS = bArr3;
                this.messDigestOTS.doFinal(bArr3, 0);
                this.test--;
            }
            if (this.test == 0) {
                byte[] bArr4 = this.privateKeyOTS;
                byte[] bArr5 = this.sign;
                int i5 = this.counter;
                int i6 = this.mdsize;
                System.arraycopy(bArr4, 0, bArr5, i5 * i6, i6);
                int i7 = this.counter + 1;
                this.counter = i7;
                if (i7 % (8 / this.w) == 0) {
                    this.ii++;
                    return;
                }
                return;
            }
            return;
        }
        if (i < 8) {
            int i8 = this.test;
            if (i8 == 0) {
                int i9 = this.counter;
                if (i9 % 8 == 0) {
                    int i10 = this.ii;
                    int i11 = this.mdsize;
                    if (i10 < i11) {
                        this.big8 = 0L;
                        if (i9 < ((i11 / i) << 3)) {
                            for (int i12 = 0; i12 < this.w; i12++) {
                                long j2 = this.big8;
                                byte[] bArr6 = this.hash;
                                int i13 = this.ii;
                                this.big8 = j2 ^ ((bArr6[i13] & 255) << (i12 << 3));
                                this.ii = i13 + 1;
                            }
                        } else {
                            for (int i14 = 0; i14 < this.mdsize % this.w; i14++) {
                                long j3 = this.big8;
                                byte[] bArr7 = this.hash;
                                int i15 = this.ii;
                                this.big8 = j3 ^ ((bArr7[i15] & 255) << (i14 << 3));
                                this.ii = i15 + 1;
                            }
                        }
                    }
                }
                if (this.counter == this.messagesize) {
                    this.big8 = this.checksum;
                }
                this.test = (int) (this.big8 & this.k);
                this.privateKeyOTS = this.gmssRandom.nextSeed(this.seed);
            } else if (i8 > 0) {
                Digest digest2 = this.messDigestOTS;
                byte[] bArr8 = this.privateKeyOTS;
                digest2.update(bArr8, 0, bArr8.length);
                byte[] bArr9 = new byte[this.messDigestOTS.getDigestSize()];
                this.privateKeyOTS = bArr9;
                this.messDigestOTS.doFinal(bArr9, 0);
                this.test--;
            }
            if (this.test != 0) {
                return;
            }
            byte[] bArr10 = this.privateKeyOTS;
            byte[] bArr11 = this.sign;
            int i16 = this.counter;
            int i17 = this.mdsize;
            System.arraycopy(bArr10, 0, bArr11, i16 * i17, i17);
            this.big8 >>>= this.w;
        } else {
            if (i >= 57) {
                return;
            }
            long j4 = this.test8;
            if (j4 == 0) {
                this.big8 = 0L;
                this.ii = 0;
                int i18 = this.r;
                int i19 = i18 % 8;
                int i20 = i18 >>> 3;
                int i21 = this.mdsize;
                if (i20 < i21) {
                    if (i18 <= (i21 << 3) - i) {
                        int i22 = i18 + i;
                        this.r = i22;
                        i21 = (i22 + 7) >>> 3;
                    } else {
                        this.r = i18 + i;
                    }
                    while (true) {
                        j = this.big8;
                        if (i20 >= i21) {
                            break;
                        }
                        int i23 = this.hash[i20] & 255;
                        int i24 = this.ii;
                        this.big8 = j ^ (i23 << (i24 << 3));
                        this.ii = i24 + 1;
                        i20++;
                    }
                    long j5 = j >>> i19;
                    this.big8 = j5;
                    this.test8 = j5 & this.k;
                } else {
                    int i25 = this.checksum;
                    this.test8 = this.k & i25;
                    this.checksum = i25 >>> i;
                }
                this.privateKeyOTS = this.gmssRandom.nextSeed(this.seed);
            } else if (j4 > 0) {
                Digest digest3 = this.messDigestOTS;
                byte[] bArr12 = this.privateKeyOTS;
                digest3.update(bArr12, 0, bArr12.length);
                byte[] bArr13 = new byte[this.messDigestOTS.getDigestSize()];
                this.privateKeyOTS = bArr13;
                this.messDigestOTS.doFinal(bArr13, 0);
                this.test8--;
            }
            if (this.test8 != 0) {
                return;
            }
            byte[] bArr14 = this.privateKeyOTS;
            byte[] bArr15 = this.sign;
            int i26 = this.counter;
            int i27 = this.mdsize;
            System.arraycopy(bArr14, 0, bArr15, i26 * i27, i27);
        }
        this.counter++;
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

    public byte[] getSig() {
        return this.sign;
    }

    public byte[][] getStatByte() {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 5, this.mdsize);
        bArr[0] = this.privateKeyOTS;
        bArr[1] = this.seed;
        bArr[2] = this.hash;
        bArr[3] = this.sign;
        bArr[4] = getStatLong();
        return bArr;
    }

    public int[] getStatInt() {
        return new int[]{this.counter, this.test, this.ii, this.r, this.steps, this.keysize, this.height, this.w, this.checksum};
    }

    public byte[] getStatLong() {
        long j = this.test8;
        long j2 = this.big8;
        return new byte[]{(byte) (j & 255), (byte) ((j >> 8) & 255), (byte) ((j >> 16) & 255), (byte) ((j >> 24) & 255), (byte) ((j >> 32) & 255), (byte) ((j >> 40) & 255), (byte) ((j >> 48) & 255), (byte) ((j >> 56) & 255), (byte) (j2 & 255), (byte) ((j2 >> 8) & 255), (byte) ((j2 >> 16) & 255), (byte) ((j2 >> 24) & 255), (byte) ((j2 >> 32) & 255), (byte) ((j2 >> 40) & 255), (byte) ((j2 >> 48) & 255), (byte) ((j2 >> 56) & 255)};
    }

    public void initSign(byte[] bArr, byte[] bArr2) {
        int i;
        int i2;
        this.hash = new byte[this.mdsize];
        this.messDigestOTS.update(bArr2, 0, bArr2.length);
        byte[] bArr3 = new byte[this.messDigestOTS.getDigestSize()];
        this.hash = bArr3;
        this.messDigestOTS.doFinal(bArr3, 0);
        int i3 = this.mdsize;
        byte[] bArr4 = new byte[i3];
        System.arraycopy(this.hash, 0, bArr4, 0, i3);
        int log = getLog((this.messagesize << this.w) + 1);
        int i4 = this.w;
        if (8 % i4 == 0) {
            int i5 = 8 / i4;
            i = 0;
            for (int i6 = 0; i6 < this.mdsize; i6++) {
                for (int i7 = 0; i7 < i5; i7++) {
                    byte b = bArr4[i6];
                    i += this.k & b;
                    bArr4[i6] = (byte) (b >>> this.w);
                }
            }
            int i8 = (this.messagesize << this.w) - i;
            this.checksum = i8;
            int i9 = 0;
            while (i9 < log) {
                i += this.k & i8;
                int i10 = this.w;
                i8 >>>= i10;
                i9 += i10;
            }
        } else if (i4 < 8) {
            int i11 = this.mdsize / i4;
            int i12 = 0;
            i = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                long j = 0;
                for (int i14 = 0; i14 < this.w; i14++) {
                    j ^= (bArr4[i12] & 255) << (i14 << 3);
                    i12++;
                }
                int i15 = 0;
                do {
                    i += (int) (this.k & j);
                    j >>>= this.w;
                    i15++;
                } while (i15 < 8);
            }
            int i16 = this.mdsize % this.w;
            long j2 = 0;
            for (int i17 = 0; i17 < i16; i17++) {
                j2 ^= (bArr4[i12] & 255) << (i17 << 3);
                i12++;
            }
            int i18 = i16 << 3;
            int i19 = 0;
            while (i19 < i18) {
                i += (int) (this.k & j2);
                int i20 = this.w;
                j2 >>>= i20;
                i19 += i20;
            }
            int i21 = (this.messagesize << this.w) - i;
            this.checksum = i21;
            int i22 = 0;
            while (i22 < log) {
                i += this.k & i21;
                int i23 = this.w;
                i21 >>>= i23;
                i22 += i23;
            }
        } else if (i4 < 57) {
            int i24 = 0;
            i = 0;
            while (true) {
                i2 = this.mdsize;
                int i25 = this.w;
                if (i24 > (i2 << 3) - i25) {
                    break;
                }
                int i26 = i24 % 8;
                i24 += i25;
                int i27 = 0;
                long j3 = 0;
                for (int i28 = i24 >>> 3; i28 < ((i24 + 7) >>> 3); i28++) {
                    j3 ^= (bArr4[i28] & 255) << (i27 << 3);
                    i27++;
                }
                i = (int) (i + ((j3 >>> i26) & this.k));
            }
            int i29 = i24 >>> 3;
            if (i29 < i2) {
                int i30 = i24 % 8;
                int i31 = 0;
                long j4 = 0;
                while (i29 < this.mdsize) {
                    j4 ^= (bArr4[i29] & 255) << (i31 << 3);
                    i31++;
                    i29++;
                }
                i = (int) (i + ((j4 >>> i30) & this.k));
            }
            int i32 = (this.messagesize << this.w) - i;
            this.checksum = i32;
            int i33 = 0;
            while (i33 < log) {
                i += this.k & i32;
                int i34 = this.w;
                i32 >>>= i34;
                i33 += i34;
            }
        } else {
            i = 0;
        }
        this.keysize = this.messagesize + ((int) Math.ceil(log / this.w));
        this.steps = (int) Math.ceil((r4 + i) / (1 << this.height));
        int i35 = this.keysize;
        int i36 = this.mdsize;
        this.sign = new byte[i35 * i36];
        this.counter = 0;
        this.test = 0;
        this.ii = 0;
        this.test8 = 0L;
        this.r = 0;
        this.privateKeyOTS = new byte[i36];
        byte[] bArr5 = new byte[i36];
        this.seed = bArr5;
        System.arraycopy(bArr, 0, bArr5, 0, i36);
    }

    public String toString() throws IllegalArgumentException, NegativeArraySizeException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(this.big8);
        sb.append("  ");
        String strRelease = StringBuilderCache.release(sb);
        int[] statInt = getStatInt();
        int i = 0;
        Array.newInstance((Class<?>) Byte.TYPE, 5, this.mdsize);
        byte[][] statByte = getStatByte();
        for (int i2 = 0; i2 < 9; i2++) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(statInt[i2]);
            sb2.append(" ");
            strRelease = StringBuilderCache.release(sb2);
        }
        do {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(new String(Hex.encode(statByte[i])));
            sb3.append(" ");
            strRelease = StringBuilderCache.release(sb3);
            i++;
        } while (i < 5);
        return strRelease;
    }

    public boolean updateSign() {
        for (int i = 0; i < this.steps; i++) {
            if (this.counter < this.keysize) {
                oneStep();
            }
            if (this.counter == this.keysize) {
                return true;
            }
        }
        return false;
    }
}
