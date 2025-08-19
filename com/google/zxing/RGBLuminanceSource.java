package com.google.zxing;

import com.ss.ttm.player.MediaPlayer;

/* loaded from: classes16.dex */
public final class RGBLuminanceSource extends LuminanceSource {
    public final byte[] LIZJ;
    public final int LIZLLL;
    public final int LJ;

    @Override // com.google.zxing.LuminanceSource
    public final byte[] LIZ() {
        int i = this.LIZ;
        int i2 = this.LIZIZ;
        int i3 = this.LIZLLL;
        if (i == i3 && i2 == this.LJ) {
            return this.LIZJ;
        }
        int i4 = i * i2;
        byte[] bArr = new byte[i4];
        int i5 = 0;
        if (i == i3) {
            System.arraycopy(this.LIZJ, 0, bArr, 0, i4);
            return bArr;
        }
        for (int i6 = 0; i6 < i2; i6++) {
            System.arraycopy(this.LIZJ, i5, bArr, i6 * i, i);
            i5 += this.LIZLLL;
        }
        return bArr;
    }

    @Override // com.google.zxing.LuminanceSource
    public final byte[] LIZIZ(int i, byte[] bArr) {
        if (i >= 0 && i < this.LIZIZ) {
            int i2 = this.LIZ;
            if (bArr == null || bArr.length < i2) {
                bArr = new byte[i2];
            }
            System.arraycopy(this.LIZJ, i * this.LIZLLL, bArr, 0, i2);
            return bArr;
        }
        throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i)));
    }

    public RGBLuminanceSource(int i, int i2, int[] iArr) {
        super(i, i2);
        this.LIZLLL = i;
        this.LJ = i2;
        int i3 = i * i2;
        this.LIZJ = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = iArr[i4];
            int i6 = i5 & 255;
            this.LIZJ[i4] = (byte) (((((i5 >> 16) & 255) + ((i5 >> 7) & MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR)) + i6) / 4);
        }
    }
}
