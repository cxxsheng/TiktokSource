package com.google.zxing.common;

import X.C1779130wI0;
import com.google.zxing.Binarizer;
import com.google.zxing.LuminanceSource;
import com.google.zxing.NotFoundException;

/* loaded from: classes30.dex */
public class GlobalHistogramBinarizer extends Binarizer {
    public static final byte[] LIZLLL = new byte[0];
    public byte[] LIZIZ;
    public final int[] LIZJ;

    @Override // com.google.zxing.Binarizer
    public BitMatrix LIZ() throws NotFoundException {
        LuminanceSource luminanceSource = this.LIZ;
        int i = luminanceSource.LIZ;
        int i2 = luminanceSource.LIZIZ;
        BitMatrix bitMatrix = new BitMatrix(i, i2);
        if (this.LIZIZ.length < i) {
            this.LIZIZ = new byte[i];
        }
        int i3 = 0;
        do {
            this.LIZJ[i3] = 0;
            i3++;
        } while (i3 < 32);
        int[] iArr = this.LIZJ;
        for (int i4 = 1; i4 < 5; i4++) {
            byte[] bArrLIZIZ = luminanceSource.LIZIZ((i2 * i4) / 5, this.LIZIZ);
            int i5 = (i << 2) / 5;
            for (int i6 = i / 5; i6 < i5; i6++) {
                int i7 = (bArrLIZIZ[i6] & 255) >> 3;
                iArr[i7] = iArr[i7] + 1;
            }
        }
        int iLIZJ = LIZJ(iArr);
        byte[] bArrLIZ = luminanceSource.LIZ();
        for (int i8 = 0; i8 < i2; i8++) {
            int i9 = i8 * i;
            for (int i10 = 0; i10 < i; i10++) {
                if ((bArrLIZ[i9 + i10] & 255) < iLIZJ) {
                    bitMatrix.LJII(i10, i8);
                }
            }
        }
        return bitMatrix;
    }

    public GlobalHistogramBinarizer(LuminanceSource luminanceSource) {
        super(luminanceSource);
        this.LIZIZ = LIZLLL;
        this.LIZJ = new int[32];
    }

    public static int LIZJ(int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            if (i5 > i) {
                i3 = i4;
                i = i5;
            }
            if (i5 > i2) {
                i2 = i5;
            }
        }
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = i8 - i3;
            int i10 = iArr[i8] * i9 * i9;
            if (i10 > i7) {
                i6 = i8;
                i7 = i10;
            }
        }
        if (i3 <= i6) {
            int i11 = i3;
            i3 = i6;
            i6 = i11;
        }
        if (i3 - i6 > length / 16) {
            int i12 = i3 - 1;
            int i13 = -1;
            int i14 = i12;
            while (i12 > i6) {
                int i15 = i12 - i6;
                int i16 = i15 * i15 * (i3 - i12) * (i2 - iArr[i12]);
                if (i16 > i13) {
                    i14 = i12;
                    i13 = i16;
                }
                i12--;
            }
            return i14 << 3;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.google.zxing.Binarizer
    public final C1779130wI0 LIZIZ(int i, C1779130wI0 c1779130wI0) throws NotFoundException {
        int i2;
        LuminanceSource luminanceSource = this.LIZ;
        int i3 = luminanceSource.LIZ;
        if (c1779130wI0 != null && c1779130wI0.b >= i3) {
            int length = c1779130wI0.a.length;
            for (int i4 = 0; i4 < length; i4++) {
                c1779130wI0.a[i4] = 0;
            }
        } else {
            c1779130wI0 = new C1779130wI0(i3);
        }
        if (this.LIZIZ.length < i3) {
            this.LIZIZ = new byte[i3];
        }
        int i5 = 0;
        do {
            this.LIZJ[i5] = 0;
            i5++;
        } while (i5 < 32);
        byte[] bArrLIZIZ = luminanceSource.LIZIZ(i, this.LIZIZ);
        int[] iArr = this.LIZJ;
        int i6 = 0;
        while (true) {
            i2 = 1;
            if (i6 >= i3) {
                break;
            }
            int i7 = (bArrLIZIZ[i6] & 255) >> 3;
            iArr[i7] = iArr[i7] + 1;
            i6++;
        }
        int iLIZJ = LIZJ(iArr);
        if (i3 >= 3) {
            int i8 = bArrLIZIZ[0] & 255;
            int i9 = bArrLIZIZ[1] & 255;
            while (i2 < i3 - 1) {
                int i10 = i2 + 1;
                int i11 = bArrLIZIZ[i10] & 255;
                if ((((i9 << 2) - i8) - i11) / 2 < iLIZJ) {
                    c1779130wI0.LJIILIIL(i2);
                }
                i8 = i9;
                i2 = i10;
                i9 = i11;
            }
        } else {
            for (int i12 = 0; i12 < i3; i12++) {
                if ((bArrLIZIZ[i12] & 255) < iLIZJ) {
                    c1779130wI0.LJIILIIL(i12);
                }
            }
        }
        return c1779130wI0;
    }
}
