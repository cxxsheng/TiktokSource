package com.google.zxing.qrcode.encoder;

import java.lang.reflect.Array;
import java.util.Arrays;

/* loaded from: classes30.dex */
public final class ByteMatrix {
    public final byte[][] LIZ;
    public final int height;
    public final int width;

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.width * 2 * this.height) + 2);
        for (int i = 0; i < this.height; i++) {
            byte[] bArr = this.LIZ[i];
            for (int i2 = 0; i2 < this.width; i2++) {
                byte b = bArr[i2];
                if (b != 0) {
                    if (b != 1) {
                        sb.append("  ");
                    } else {
                        sb.append(" 1");
                    }
                } else {
                    sb.append(" 0");
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    public void clear(byte b) {
        for (byte[] bArr : this.LIZ) {
            Arrays.fill(bArr, b);
        }
    }

    public byte get(int i, int i2) {
        return this.LIZ[i2][i];
    }

    public ByteMatrix(int i, int i2) {
        this.LIZ = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i2, i);
        this.width = i;
        this.height = i2;
    }

    public final void LIZ(int i, int i2, int i3) {
        this.LIZ[i2][i] = (byte) i3;
    }

    public final void LIZIZ(int i, int i2, boolean z) {
        this.LIZ[i2][i] = z ? (byte) 1 : (byte) 0;
    }
}
