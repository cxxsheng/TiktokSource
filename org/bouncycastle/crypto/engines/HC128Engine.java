package org.bouncycastle.crypto.engines;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.ttm.player.MediaPlayer;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.StreamCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

/* loaded from: classes41.dex */
public class HC128Engine implements StreamCipher {
    public int cnt;
    public int idx;
    public boolean initialised;
    public byte[] iv;
    public byte[] key;
    public int[] p = new int[512];
    public int[] q = new int[512];
    public byte[] buf = new byte[4];

    public static int dim(int i, int i2) {
        return mod512(i - i2);
    }

    public static int f1(int i) {
        return (i >>> 3) ^ (rotateRight(i, 7) ^ rotateRight(i, 18));
    }

    public static int f2(int i) {
        return (i >>> 10) ^ (rotateRight(i, 17) ^ rotateRight(i, 19));
    }

    private int g1(int i, int i2, int i3) {
        return (rotateRight(i, 10) ^ rotateRight(i3, 23)) + rotateRight(i2, 8);
    }

    private int g2(int i, int i2, int i3) {
        return (rotateLeft(i, 10) ^ rotateLeft(i3, 23)) + rotateLeft(i2, 8);
    }

    private byte getByte() {
        if (this.idx == 0) {
            int iStep = step();
            byte[] bArr = this.buf;
            bArr[0] = (byte) (iStep & 255);
            int i = iStep >> 8;
            bArr[1] = (byte) (i & 255);
            int i2 = i >> 8;
            bArr[2] = (byte) (i2 & 255);
            bArr[3] = (byte) ((i2 >> 8) & 255);
        }
        byte[] bArr2 = this.buf;
        int i3 = this.idx;
        byte b = bArr2[i3];
        this.idx = 3 & (i3 + 1);
        return b;
    }

    private int h1(int i) {
        int[] iArr = this.q;
        return iArr[i & 255] + iArr[((i >> 16) & 255) + 256];
    }

    private int h2(int i) {
        int[] iArr = this.p;
        return iArr[i & 255] + iArr[((i >> 16) & 255) + 256];
    }

    private void init() {
        int i = 16;
        if (this.key.length != 16) {
            throw new IllegalArgumentException("The key must be 128 bits long");
        }
        this.idx = 0;
        this.cnt = 0;
        int[] iArr = new int[OpenOptimizeTakePhotoMaxH.OPTION_H];
        int i2 = 0;
        do {
            int i3 = i2 >> 2;
            iArr[i3] = ((this.key[i2] & 255) << ((i2 & 3) * 8)) | iArr[i3];
            i2++;
        } while (i2 < 16);
        System.arraycopy(iArr, 0, iArr, 4, 4);
        int i4 = 0;
        while (true) {
            byte[] bArr = this.iv;
            if (i4 >= bArr.length || i4 >= 16) {
                break;
            }
            int i5 = (i4 >> 2) + 8;
            iArr[i5] = ((bArr[i4] & 255) << ((i4 & 3) * 8)) | iArr[i5];
            i4++;
        }
        System.arraycopy(iArr, 8, iArr, 12, 4);
        do {
            iArr[i] = f2(iArr[i - 2]) + iArr[i - 7] + f1(iArr[i - 15]) + iArr[i - 16] + i;
            i++;
        } while (i < 1280);
        System.arraycopy(iArr, 256, this.p, 0, 512);
        System.arraycopy(iArr, CameraPositionConfigMaxFrameSize.DEFAULT, this.q, 0, 512);
        int i6 = 0;
        do {
            this.p[i6] = step();
            i6++;
        } while (i6 < 512);
        int i7 = 0;
        do {
            this.q[i7] = step();
            i7++;
        } while (i7 < 512);
        this.cnt = 0;
    }

    public static int mod1024(int i) {
        return i & 1023;
    }

    public static int mod512(int i) {
        return i & MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME;
    }

    public static int rotateLeft(int i, int i2) {
        return (i >>> (-i2)) | (i << i2);
    }

    public static int rotateRight(int i, int i2) {
        return (i << (-i2)) | (i >>> i2);
    }

    private int step() {
        int iH2;
        int i;
        int iMod512 = mod512(this.cnt);
        if (this.cnt < 512) {
            int[] iArr = this.p;
            iArr[iMod512] = iArr[iMod512] + g1(iArr[dim(iMod512, 3)], this.p[dim(iMod512, 10)], this.p[dim(iMod512, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME)]);
            iH2 = h1(this.p[dim(iMod512, 12)]);
            i = this.p[iMod512];
        } else {
            int[] iArr2 = this.q;
            iArr2[iMod512] = iArr2[iMod512] + g2(iArr2[dim(iMod512, 3)], this.q[dim(iMod512, 10)], this.q[dim(iMod512, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME)]);
            iH2 = h2(this.q[dim(iMod512, 12)]);
            i = this.q[iMod512];
        }
        int i2 = i ^ iH2;
        this.cnt = mod1024(this.cnt + 1);
        return i2;
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public String getAlgorithmName() {
        return "HC-128";
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public void init(boolean z, CipherParameters cipherParameters) {
        CipherParameters parameters;
        if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            this.iv = parametersWithIV.getIV();
            parameters = parametersWithIV.getParameters();
        } else {
            this.iv = new byte[0];
            parameters = cipherParameters;
        }
        if (parameters instanceof KeyParameter) {
            this.key = ((KeyParameter) parameters).getKey();
            init();
            this.initialised = true;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid parameter passed to HC128 init - ");
            sb.append(cipherParameters.getClass().getName());
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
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
        for (int i4 = 0; i4 < i2; i4++) {
            bArr2[i3 + i4] = (byte) (bArr[i + i4] ^ getByte());
        }
        return i2;
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public void reset() {
        init();
    }

    @Override // org.bouncycastle.crypto.StreamCipher
    public byte returnByte(byte b) {
        return (byte) (b ^ getByte());
    }
}
