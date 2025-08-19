package com.google.zxing;

/* loaded from: classes16.dex */
public abstract class LuminanceSource {
    public final int LIZ;
    public final int LIZIZ;

    public abstract byte[] LIZ();

    public abstract byte[] LIZIZ(int i, byte[] bArr);

    public final String toString() {
        char c;
        int i = this.LIZ;
        byte[] bArrLIZIZ = new byte[i];
        StringBuilder sb = new StringBuilder(this.LIZIZ * (i + 1));
        for (int i2 = 0; i2 < this.LIZIZ; i2++) {
            bArrLIZIZ = LIZIZ(i2, bArrLIZIZ);
            for (int i3 = 0; i3 < this.LIZ; i3++) {
                int i4 = bArrLIZIZ[i3] & 255;
                if (i4 < 64) {
                    c = '#';
                } else if (i4 < 128) {
                    c = '+';
                } else if (i4 < 192) {
                    c = '.';
                } else {
                    c = ' ';
                }
                sb.append(c);
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    public LuminanceSource(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
