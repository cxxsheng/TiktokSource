package org.bouncycastle.crypto.engines;

import com.bytedance.memoryx.StringBuilderCache;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.MaxBytesExceededException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.SkippingStreamCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.util.Integers;
import org.bouncycastle.util.Pack;
import org.bouncycastle.util.Strings;

/* loaded from: classes41.dex */
public class Salsa20Engine implements SkippingStreamCipher {
    public static final int[] TAU_SIGMA = Pack.littleEndianToInt(Strings.toByteArray("expand 16-byte kexpand 32-byte k"), 0, 8);
    public static final byte[] sigma = Strings.toByteArray("expand 32-byte k");
    public static final byte[] tau = Strings.toByteArray("expand 16-byte k");
    public int cW0;
    public int cW1;
    public int cW2;
    public int[] engineState;
    public int index;
    public boolean initialised;
    public byte[] keyStream;
    public int rounds;
    public int[] x;

    public Salsa20Engine() {
        this(20);
    }

    public Salsa20Engine(int i) {
        this.engineState = new int[16];
        this.x = new int[16];
        this.keyStream = new byte[64];
        if (i <= 0 || (i & 1) != 0) {
            throw new IllegalArgumentException("'rounds' must be a positive, even number");
        }
        this.rounds = i;
    }

    private boolean limitExceeded() {
        int i = this.cW0 + 1;
        this.cW0 = i;
        if (i == 0) {
            int i2 = this.cW1 + 1;
            this.cW1 = i2;
            if (i2 == 0) {
                int i3 = this.cW2 + 1;
                this.cW2 = i3;
                return (i3 & 32) != 0;
            }
        }
        return false;
    }

    private boolean limitExceeded(int i) {
        int i2 = this.cW0 + i;
        this.cW0 = i2;
        if (i2 >= i || i2 < 0) {
            return false;
        }
        int i3 = this.cW1 + 1;
        this.cW1 = i3;
        if (i3 != 0) {
            return false;
        }
        int i4 = this.cW2 + 1;
        this.cW2 = i4;
        return (i4 & 32) != 0;
    }

    private void resetLimitCounter() {
        this.cW0 = 0;
        this.cW1 = 0;
        this.cW2 = 0;
    }

    public static void salsaCore(int i, int[] iArr, int[] iArr2) {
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
        int i2 = iArr[0];
        int iRotateLeft = iArr[1];
        int iRotateLeft2 = iArr[2];
        int iRotateLeft3 = iArr[3];
        int iRotateLeft4 = iArr[4];
        int iRotateLeft5 = iArr[5];
        int iRotateLeft6 = iArr[6];
        int i3 = 7;
        int iRotateLeft7 = iArr[7];
        int i4 = iArr[8];
        int i5 = 9;
        int iRotateLeft8 = iArr[9];
        int iRotateLeft9 = iArr[10];
        int iRotateLeft10 = iArr[11];
        int iRotateLeft11 = iArr[12];
        int i6 = 13;
        int iRotateLeft12 = iArr[13];
        int iRotateLeft13 = iArr[14];
        int iRotateLeft14 = iArr[15];
        while (i > 0) {
            int iRotateLeft15 = Integers.rotateLeft(i2 + iRotateLeft11, i3) ^ iRotateLeft4;
            int iRotateLeft16 = i4 ^ Integers.rotateLeft(iRotateLeft15 + i2, i5);
            int iRotateLeft17 = iRotateLeft11 ^ Integers.rotateLeft(iRotateLeft16 + iRotateLeft15, i6);
            int iRotateLeft18 = Integers.rotateLeft(iRotateLeft17 + iRotateLeft16, 18) ^ i2;
            int iRotateLeft19 = iRotateLeft8 ^ Integers.rotateLeft(iRotateLeft5 + iRotateLeft, i3);
            int iRotateLeft20 = iRotateLeft12 ^ Integers.rotateLeft(iRotateLeft19 + iRotateLeft5, i5);
            int iRotateLeft21 = iRotateLeft ^ Integers.rotateLeft(iRotateLeft20 + iRotateLeft19, i6);
            int iRotateLeft22 = Integers.rotateLeft(iRotateLeft21 + iRotateLeft20, 18) ^ iRotateLeft5;
            int iRotateLeft23 = iRotateLeft13 ^ Integers.rotateLeft(iRotateLeft9 + iRotateLeft6, 7);
            int iRotateLeft24 = iRotateLeft2 ^ Integers.rotateLeft(iRotateLeft23 + iRotateLeft9, 9);
            int iRotateLeft25 = iRotateLeft6 ^ Integers.rotateLeft(iRotateLeft24 + iRotateLeft23, 13);
            int iRotateLeft26 = iRotateLeft9 ^ Integers.rotateLeft(iRotateLeft25 + iRotateLeft24, 18);
            int iRotateLeft27 = iRotateLeft3 ^ Integers.rotateLeft(iRotateLeft14 + iRotateLeft10, 7);
            int iRotateLeft28 = iRotateLeft7 ^ Integers.rotateLeft(iRotateLeft27 + iRotateLeft14, 9);
            int iRotateLeft29 = iRotateLeft10 ^ Integers.rotateLeft(iRotateLeft28 + iRotateLeft27, 13);
            int iRotateLeft30 = iRotateLeft14 ^ Integers.rotateLeft(iRotateLeft29 + iRotateLeft28, 18);
            iRotateLeft = iRotateLeft21 ^ Integers.rotateLeft(iRotateLeft18 + iRotateLeft27, 7);
            iRotateLeft2 = iRotateLeft24 ^ Integers.rotateLeft(iRotateLeft + iRotateLeft18, 9);
            iRotateLeft3 = iRotateLeft27 ^ Integers.rotateLeft(iRotateLeft2 + iRotateLeft, 13);
            int iRotateLeft31 = iRotateLeft18 ^ Integers.rotateLeft(iRotateLeft3 + iRotateLeft2, 18);
            iRotateLeft6 = iRotateLeft25 ^ Integers.rotateLeft(iRotateLeft22 + iRotateLeft15, 7);
            iRotateLeft7 = iRotateLeft28 ^ Integers.rotateLeft(iRotateLeft6 + iRotateLeft22, 9);
            iRotateLeft4 = Integers.rotateLeft(iRotateLeft7 + iRotateLeft6, 13) ^ iRotateLeft15;
            iRotateLeft5 = iRotateLeft22 ^ Integers.rotateLeft(iRotateLeft4 + iRotateLeft7, 18);
            iRotateLeft10 = iRotateLeft29 ^ Integers.rotateLeft(iRotateLeft26 + iRotateLeft19, 7);
            int iRotateLeft32 = Integers.rotateLeft(iRotateLeft10 + iRotateLeft26, 9) ^ iRotateLeft16;
            i6 = 13;
            iRotateLeft8 = iRotateLeft19 ^ Integers.rotateLeft(iRotateLeft32 + iRotateLeft10, 13);
            iRotateLeft9 = iRotateLeft26 ^ Integers.rotateLeft(iRotateLeft8 + iRotateLeft32, 18);
            iRotateLeft11 = iRotateLeft17 ^ Integers.rotateLeft(iRotateLeft30 + iRotateLeft23, 7);
            iRotateLeft12 = iRotateLeft20 ^ Integers.rotateLeft(iRotateLeft11 + iRotateLeft30, 9);
            iRotateLeft13 = iRotateLeft23 ^ Integers.rotateLeft(iRotateLeft12 + iRotateLeft11, 13);
            iRotateLeft14 = iRotateLeft30 ^ Integers.rotateLeft(iRotateLeft13 + iRotateLeft12, 18);
            i -= 2;
            i4 = iRotateLeft32;
            i2 = iRotateLeft31;
            c = 0;
            i5 = 9;
            i3 = 7;
        }
        iArr2[c] = i2 + iArr[c];
        iArr2[1] = iRotateLeft + iArr[1];
        iArr2[2] = iRotateLeft2 + iArr[2];
        iArr2[3] = iRotateLeft3 + iArr[3];
        iArr2[4] = iRotateLeft4 + iArr[4];
        iArr2[5] = iRotateLeft5 + iArr[5];
        iArr2[6] = iRotateLeft6 + iArr[6];
        iArr2[i3] = iRotateLeft7 + iArr[i3];
        iArr2[8] = i4 + iArr[8];
        iArr2[i5] = iRotateLeft8 + iArr[i5];
        iArr2[10] = iRotateLeft9 + iArr[10];
        iArr2[11] = iRotateLeft10 + iArr[11];
        iArr2[12] = iRotateLeft11 + iArr[12];
        iArr2[i6] = iRotateLeft12 + iArr[i6];
        iArr2[14] = iRotateLeft13 + iArr[14];
        iArr2[15] = iRotateLeft14 + iArr[15];
    }

    public void advanceCounter() {
        int[] iArr = this.engineState;
        int i = iArr[8] + 1;
        iArr[8] = i;
        if (i == 0) {
            iArr[9] = iArr[9] + 1;
        }
    }

    public void advanceCounter(long j) {
        int i = (int) (j >>> 32);
        int i2 = (int) j;
        if (i > 0) {
            int[] iArr = this.engineState;
            iArr[9] = iArr[9] + i;
        }
        int[] iArr2 = this.engineState;
        int i3 = iArr2[8];
        int i4 = i2 + i3;
        iArr2[8] = i4;
        if (i3 == 0 || i4 >= i3) {
            return;
        }
        iArr2[9] = iArr2[9] + 1;
    }

    public void generateKeyStream(byte[] bArr) {
        salsaCore(this.rounds, this.engineState, this.x);
        Pack.intToLittleEndian(this.x, bArr, 0);
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public String getAlgorithmName() {
        if (this.rounds == 20) {
            return "Salsa20";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Salsa20");
        sb.append("/");
        sb.append(this.rounds);
        return StringBuilderCache.release(sb);
    }

    public long getCounter() {
        int[] iArr = this.engineState;
        return (iArr[9] << 32) | (iArr[8] & 4294967295L);
    }

    public int getNonceSize() {
        return 8;
    }

    @Override // org.bouncycastle.crypto.SkippingCipher
    public long getPosition() {
        return (getCounter() * 64) + this.index;
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public void init(boolean z, CipherParameters cipherParameters) {
        if (!(cipherParameters instanceof ParametersWithIV)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getAlgorithmName());
            sb.append(" Init parameters must include an IV");
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
        byte[] iv = parametersWithIV.getIV();
        if (iv == null || iv.length != getNonceSize()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(getAlgorithmName());
            sb2.append(" requires exactly ");
            sb2.append(getNonceSize());
            sb2.append(" bytes of IV");
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
        CipherParameters parameters = parametersWithIV.getParameters();
        if (parameters == null) {
            if (!this.initialised) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(getAlgorithmName());
                sb3.append(" KeyParameter can not be null for first initialisation");
                throw new IllegalStateException(StringBuilderCache.release(sb3));
            }
            setKey(null, iv);
        } else {
            if (!(parameters instanceof KeyParameter)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(getAlgorithmName());
                sb4.append(" Init parameters must contain a KeyParameter (or null for re-init)");
                throw new IllegalArgumentException(StringBuilderCache.release(sb4));
            }
            setKey(((KeyParameter) parameters).getKey(), iv);
        }
        reset();
        this.initialised = true;
    }

    public void packTauOrSigma(int i, int[] iArr, int i2) {
        int i3 = (i - 16) / 4;
        int[] iArr2 = TAU_SIGMA;
        iArr[i2] = iArr2[i3];
        iArr[i2 + 1] = iArr2[i3 + 1];
        iArr[i2 + 2] = iArr2[i3 + 2];
        iArr[i2 + 3] = iArr2[i3 + 3];
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public int processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        if (!this.initialised) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getAlgorithmName());
            sb.append(" not initialised");
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        if (i + i2 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i3 + i2 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        if (limitExceeded(i2)) {
            throw new MaxBytesExceededException("2^70 byte limit per IV would be exceeded; Change IV");
        }
        for (int i4 = 0; i4 < i2; i4++) {
            byte[] bArr3 = this.keyStream;
            int i5 = this.index;
            bArr2[i4 + i3] = (byte) (bArr3[i5] ^ bArr[i4 + i]);
            int i6 = (i5 + 1) & 63;
            this.index = i6;
            if (i6 == 0) {
                advanceCounter();
                generateKeyStream(this.keyStream);
            }
        }
        return i2;
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public void reset() {
        this.index = 0;
        resetLimitCounter();
        resetCounter();
        generateKeyStream(this.keyStream);
    }

    public void resetCounter() {
        int[] iArr = this.engineState;
        iArr[9] = 0;
        iArr[8] = 0;
    }

    public void retreatCounter() {
        int[] iArr = this.engineState;
        int i = iArr[8];
        if (i == 0 && iArr[9] == 0) {
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
        int i2 = i - 1;
        iArr[8] = i2;
        if (i2 == -1) {
            iArr[9] = iArr[9] - 1;
        }
    }

    public void retreatCounter(long j) {
        int i = (int) (j >>> 32);
        int i2 = (int) j;
        if (i != 0) {
            int[] iArr = this.engineState;
            int i3 = iArr[9];
            if ((i3 & 4294967295L) < (i & 4294967295L)) {
                throw new IllegalStateException("attempt to reduce counter past zero.");
            }
            iArr[9] = i3 - i;
        }
        int[] iArr2 = this.engineState;
        int i4 = iArr2[8];
        if ((i4 & 4294967295L) >= (4294967295L & i2)) {
            iArr2[8] = i4 - i2;
            return;
        }
        int i5 = iArr2[9];
        if (i5 == 0) {
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
        iArr2[9] = i5 - 1;
        iArr2[8] = i4 - i2;
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public byte returnByte(byte b) {
        if (limitExceeded()) {
            throw new MaxBytesExceededException("2^70 byte limit per IV; Change IV");
        }
        byte[] bArr = this.keyStream;
        int i = this.index;
        byte b2 = (byte) (b ^ bArr[i]);
        int i2 = (i + 1) & 63;
        this.index = i2;
        if (i2 == 0) {
            advanceCounter();
            generateKeyStream(this.keyStream);
        }
        return b2;
    }

    @Override // org.bouncycastle.crypto.SkippingCipher
    public long seekTo(long j) {
        reset();
        skip(j);
        return j;
    }

    public void setKey(byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            if (bArr.length != 16 && bArr.length != 32) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getAlgorithmName());
                sb.append(" requires 128 bit or 256 bit key");
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            int length = (bArr.length - 16) / 4;
            int[] iArr = this.engineState;
            int[] iArr2 = TAU_SIGMA;
            iArr[0] = iArr2[length];
            iArr[5] = iArr2[length + 1];
            iArr[10] = iArr2[length + 2];
            iArr[15] = iArr2[length + 3];
            Pack.littleEndianToInt(bArr, 0, iArr, 1, 4);
            Pack.littleEndianToInt(bArr, bArr.length - 16, this.engineState, 11, 4);
        }
        Pack.littleEndianToInt(bArr2, 0, this.engineState, 6, 2);
    }

    @Override // org.bouncycastle.crypto.SkippingCipher
    public long skip(long j) {
        long j2;
        if (j >= 0) {
            if (j >= 64) {
                long j3 = j / 64;
                advanceCounter(j3);
                j2 = j - (j3 * 64);
            } else {
                j2 = j;
            }
            int i = this.index;
            int i2 = (((int) j2) + i) & 63;
            this.index = i2;
            if (i2 < i) {
                advanceCounter();
            }
        } else {
            long j4 = -j;
            if (j4 >= 64) {
                long j5 = j4 / 64;
                retreatCounter(j5);
                j4 -= j5 * 64;
            }
            for (long j6 = 0; j6 < j4; j6++) {
                if (this.index == 0) {
                    retreatCounter();
                }
                this.index = (this.index - 1) & 63;
            }
        }
        generateKeyStream(this.keyStream);
        return j;
    }
}
