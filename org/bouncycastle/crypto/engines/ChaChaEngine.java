package org.bouncycastle.crypto.engines;

import com.bytedance.memoryx.StringBuilderCache;
import org.bouncycastle.util.Integers;
import org.bouncycastle.util.Pack;

/* loaded from: classes41.dex */
public class ChaChaEngine extends Salsa20Engine {
    public ChaChaEngine() {
    }

    public ChaChaEngine(int i) {
        super(i);
    }

    public static void chachaCore(int i, int[] iArr, int[] iArr2) {
        int i2 = 16;
        if (iArr.length != 16) {
            throw new IllegalArgumentException();
        }
        if (iArr2.length != 16) {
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
        int iRotateLeft = iArr[4];
        int iRotateLeft2 = iArr[5];
        int iRotateLeft3 = iArr[6];
        int i7 = 7;
        int iRotateLeft4 = iArr[7];
        int i8 = 8;
        int i9 = iArr[8];
        int i10 = iArr[9];
        int i11 = iArr[10];
        int i12 = iArr[11];
        int i13 = 12;
        int iRotateLeft5 = iArr[12];
        int iRotateLeft6 = iArr[13];
        int iRotateLeft7 = iArr[14];
        int iRotateLeft8 = iArr[15];
        while (i > 0) {
            int i14 = i3 + iRotateLeft;
            int iRotateLeft9 = Integers.rotateLeft(iRotateLeft5 ^ i14, i2);
            int i15 = i9 + iRotateLeft9;
            int iRotateLeft10 = Integers.rotateLeft(iRotateLeft ^ i15, i13);
            int i16 = i14 + iRotateLeft10;
            int iRotateLeft11 = Integers.rotateLeft(iRotateLeft9 ^ i16, i8);
            int i17 = i15 + iRotateLeft11;
            int iRotateLeft12 = Integers.rotateLeft(iRotateLeft10 ^ i17, i7);
            int i18 = i4 + iRotateLeft2;
            int iRotateLeft13 = Integers.rotateLeft(iRotateLeft6 ^ i18, i2);
            int i19 = i10 + iRotateLeft13;
            int iRotateLeft14 = Integers.rotateLeft(iRotateLeft2 ^ i19, i13);
            int i20 = i18 + iRotateLeft14;
            int iRotateLeft15 = Integers.rotateLeft(iRotateLeft13 ^ i20, i8);
            int i21 = i19 + iRotateLeft15;
            int iRotateLeft16 = Integers.rotateLeft(iRotateLeft14 ^ i21, i7);
            int i22 = i5 + iRotateLeft3;
            int iRotateLeft17 = Integers.rotateLeft(iRotateLeft7 ^ i22, i2);
            int i23 = i11 + iRotateLeft17;
            int iRotateLeft18 = Integers.rotateLeft(iRotateLeft3 ^ i23, i13);
            int i24 = i22 + iRotateLeft18;
            int iRotateLeft19 = Integers.rotateLeft(iRotateLeft17 ^ i24, i8);
            int i25 = i23 + iRotateLeft19;
            int iRotateLeft20 = Integers.rotateLeft(iRotateLeft18 ^ i25, i7);
            int i26 = i6 + iRotateLeft4;
            int iRotateLeft21 = Integers.rotateLeft(iRotateLeft8 ^ i26, 16);
            int i27 = i12 + iRotateLeft21;
            int iRotateLeft22 = Integers.rotateLeft(iRotateLeft4 ^ i27, i13);
            int i28 = i26 + iRotateLeft22;
            int iRotateLeft23 = Integers.rotateLeft(iRotateLeft21 ^ i28, 8);
            int i29 = i27 + iRotateLeft23;
            int iRotateLeft24 = Integers.rotateLeft(iRotateLeft22 ^ i29, 7);
            int i30 = i16 + iRotateLeft16;
            int iRotateLeft25 = Integers.rotateLeft(iRotateLeft23 ^ i30, 16);
            int i31 = i25 + iRotateLeft25;
            int iRotateLeft26 = Integers.rotateLeft(iRotateLeft16 ^ i31, 12);
            i3 = i30 + iRotateLeft26;
            iRotateLeft8 = Integers.rotateLeft(iRotateLeft25 ^ i3, 8);
            i11 = i31 + iRotateLeft8;
            iRotateLeft2 = Integers.rotateLeft(iRotateLeft26 ^ i11, 7);
            int i32 = i20 + iRotateLeft20;
            int iRotateLeft27 = Integers.rotateLeft(iRotateLeft11 ^ i32, 16);
            int i33 = i29 + iRotateLeft27;
            int iRotateLeft28 = Integers.rotateLeft(iRotateLeft20 ^ i33, 12);
            i4 = i32 + iRotateLeft28;
            iRotateLeft5 = Integers.rotateLeft(iRotateLeft27 ^ i4, 8);
            i12 = i33 + iRotateLeft5;
            iRotateLeft3 = Integers.rotateLeft(iRotateLeft28 ^ i12, 7);
            int i34 = i24 + iRotateLeft24;
            int iRotateLeft29 = Integers.rotateLeft(iRotateLeft15 ^ i34, 16);
            int i35 = i17 + iRotateLeft29;
            int iRotateLeft30 = Integers.rotateLeft(iRotateLeft24 ^ i35, 12);
            i5 = i34 + iRotateLeft30;
            iRotateLeft6 = Integers.rotateLeft(iRotateLeft29 ^ i5, 8);
            i9 = i35 + iRotateLeft6;
            iRotateLeft4 = Integers.rotateLeft(iRotateLeft30 ^ i9, 7);
            int i36 = i28 + iRotateLeft12;
            i2 = 16;
            int iRotateLeft31 = Integers.rotateLeft(iRotateLeft19 ^ i36, 16);
            int i37 = i21 + iRotateLeft31;
            int iRotateLeft32 = Integers.rotateLeft(iRotateLeft12 ^ i37, 12);
            i6 = i36 + iRotateLeft32;
            iRotateLeft7 = Integers.rotateLeft(iRotateLeft31 ^ i6, 8);
            i10 = i37 + iRotateLeft7;
            iRotateLeft = Integers.rotateLeft(iRotateLeft32 ^ i10, 7);
            i -= 2;
            c = 0;
            i13 = 12;
            i8 = 8;
            i7 = 7;
        }
        iArr2[c] = i3 + iArr[c];
        iArr2[1] = i4 + iArr[1];
        iArr2[2] = i5 + iArr[2];
        iArr2[3] = i6 + iArr[3];
        iArr2[4] = iRotateLeft + iArr[4];
        iArr2[5] = iRotateLeft2 + iArr[5];
        iArr2[6] = iRotateLeft3 + iArr[6];
        iArr2[i7] = iRotateLeft4 + iArr[i7];
        iArr2[i8] = i9 + iArr[i8];
        iArr2[9] = i10 + iArr[9];
        iArr2[10] = i11 + iArr[10];
        iArr2[11] = i12 + iArr[11];
        iArr2[i13] = iRotateLeft5 + iArr[i13];
        iArr2[13] = iRotateLeft6 + iArr[13];
        iArr2[14] = iRotateLeft7 + iArr[14];
        iArr2[15] = iRotateLeft8 + iArr[15];
    }

    @Override // org.bouncycastle.crypto.engines.Salsa20Engine
    public void advanceCounter() {
        int[] iArr = this.engineState;
        int i = iArr[12] + 1;
        iArr[12] = i;
        if (i == 0) {
            iArr[13] = iArr[13] + 1;
        }
    }

    @Override // org.bouncycastle.crypto.engines.Salsa20Engine
    public void advanceCounter(long j) {
        int i = (int) (j >>> 32);
        int i2 = (int) j;
        if (i > 0) {
            int[] iArr = this.engineState;
            iArr[13] = iArr[13] + i;
        }
        int[] iArr2 = this.engineState;
        int i3 = iArr2[12];
        int i4 = i2 + i3;
        iArr2[12] = i4;
        if (i3 == 0 || i4 >= i3) {
            return;
        }
        iArr2[13] = iArr2[13] + 1;
    }

    @Override // org.bouncycastle.crypto.engines.Salsa20Engine
    public void generateKeyStream(byte[] bArr) {
        chachaCore(this.rounds, this.engineState, this.x);
        Pack.intToLittleEndian(this.x, bArr, 0);
    }

    @Override // org.bouncycastle.crypto.engines.Salsa20Engine, org.bouncycastle.crypto.StreamCipher
    public String getAlgorithmName() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChaCha");
        sb.append(this.rounds);
        return StringBuilderCache.release(sb);
    }

    @Override // org.bouncycastle.crypto.engines.Salsa20Engine
    public long getCounter() {
        int[] iArr = this.engineState;
        return (iArr[13] << 32) | (iArr[12] & 4294967295L);
    }

    @Override // org.bouncycastle.crypto.engines.Salsa20Engine
    public void resetCounter() {
        int[] iArr = this.engineState;
        iArr[13] = 0;
        iArr[12] = 0;
    }

    @Override // org.bouncycastle.crypto.engines.Salsa20Engine
    public void retreatCounter() {
        int[] iArr = this.engineState;
        int i = iArr[12];
        if (i == 0 && iArr[13] == 0) {
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
        int i2 = i - 1;
        iArr[12] = i2;
        if (i2 == -1) {
            iArr[13] = iArr[13] - 1;
        }
    }

    @Override // org.bouncycastle.crypto.engines.Salsa20Engine
    public void retreatCounter(long j) {
        int i = (int) (j >>> 32);
        int i2 = (int) j;
        if (i != 0) {
            int[] iArr = this.engineState;
            int i3 = iArr[13];
            if ((i3 & 4294967295L) < (i & 4294967295L)) {
                throw new IllegalStateException("attempt to reduce counter past zero.");
            }
            iArr[13] = i3 - i;
        }
        int[] iArr2 = this.engineState;
        int i4 = iArr2[12];
        if ((i4 & 4294967295L) >= (4294967295L & i2)) {
            iArr2[12] = i4 - i2;
            return;
        }
        int i5 = iArr2[13];
        if (i5 == 0) {
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
        iArr2[13] = i5 - 1;
        iArr2[12] = i4 - i2;
    }

    @Override // org.bouncycastle.crypto.engines.Salsa20Engine
    public void setKey(byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            if (bArr.length != 16 && bArr.length != 32) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getAlgorithmName());
                sb.append(" requires 128 bit or 256 bit key");
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            packTauOrSigma(bArr.length, this.engineState, 0);
            Pack.littleEndianToInt(bArr, 0, this.engineState, 4, 4);
            Pack.littleEndianToInt(bArr, bArr.length - 16, this.engineState, 8, 4);
        }
        Pack.littleEndianToInt(bArr2, 0, this.engineState, 14, 2);
    }
}
