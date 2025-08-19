package com.google.zxing;

/* loaded from: classes16.dex */
public final class PlanarYUVLuminanceSource extends LuminanceSource {
    public final byte[] LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;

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
        int i5 = (this.LJI * i3) + this.LJFF;
        if (i == i3) {
            System.arraycopy(this.LIZJ, i5, bArr, 0, i4);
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
            System.arraycopy(this.LIZJ, ((i + this.LJI) * this.LIZLLL) + this.LJFF, bArr, 0, i2);
            return bArr;
        }
        throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i)));
    }

    public PlanarYUVLuminanceSource(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        super(i5, i6);
        if (i3 + i5 <= i && i4 + i6 <= i2) {
            this.LIZJ = bArr;
            this.LIZLLL = i;
            this.LJ = i2;
            this.LJFF = i3;
            this.LJI = i4;
            if (z) {
                int i7 = (i4 * i) + i3;
                int i8 = 0;
                while (i8 < i6) {
                    int i9 = (i5 / 2) + i7;
                    int i10 = (i7 + i5) - 1;
                    int i11 = i7;
                    while (i11 < i9) {
                        byte b = bArr[i11];
                        bArr[i11] = bArr[i10];
                        bArr[i10] = b;
                        i11++;
                        i10--;
                    }
                    i8++;
                    i7 += this.LIZLLL;
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
    }
}
