package com.tt.miniapp.component.nativeview.camera.qrcode;

import java.lang.reflect.Array;

/* loaded from: classes30.dex */
public final class HybridBinarizer extends GlobalHistogramBinarizer {
    public BitMatrix matrix;

    public static int cap(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    @Override // com.tt.miniapp.component.nativeview.camera.qrcode.GlobalHistogramBinarizer, com.tt.miniapp.component.nativeview.camera.qrcode.Binarizer
    public BitMatrix getBlackMatrix() {
        BitMatrix bitMatrix = this.matrix;
        if (bitMatrix != null) {
            return bitMatrix;
        }
        LuminanceSource luminanceSource = getLuminanceSource();
        int width = luminanceSource.getWidth();
        int height = luminanceSource.getHeight();
        if (width >= 40 && height >= 40) {
            byte[] matrix = luminanceSource.getMatrix();
            int i = width >> 3;
            if ((width & 7) != 0) {
                i++;
            }
            int i2 = height >> 3;
            if ((height & 7) != 0) {
                i2++;
            }
            int[][] iArrCalculateBlackPoints = calculateBlackPoints(matrix, i, i2, width, height);
            BitMatrix bitMatrix2 = new BitMatrix(width, height);
            calculateThresholdForBlock(matrix, i, i2, width, height, iArrCalculateBlackPoints, bitMatrix2);
            this.matrix = bitMatrix2;
        } else {
            this.matrix = super.getBlackMatrix();
        }
        return this.matrix;
    }

    public HybridBinarizer(LuminanceSource luminanceSource) {
        super(luminanceSource);
    }

    @Override // com.tt.miniapp.component.nativeview.camera.qrcode.GlobalHistogramBinarizer, com.tt.miniapp.component.nativeview.camera.qrcode.Binarizer
    public Binarizer createBinarizer(LuminanceSource luminanceSource) {
        return new HybridBinarizer(luminanceSource);
    }

    public static int[][] calculateBlackPoints(byte[] bArr, int i, int i2, int i3, int i4) {
        int i5 = i4 - 8;
        int i6 = i3 - 8;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i2, i);
        for (int i7 = 0; i7 < i2; i7++) {
            int i8 = i7 << 3;
            if (i8 > i5) {
                i8 = i5;
            }
            for (int i9 = 0; i9 < i; i9++) {
                int i10 = i9 << 3;
                if (i10 > i6) {
                    i10 = i6;
                }
                int i11 = (i8 * i3) + i10;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 255;
                do {
                    int i16 = 0;
                    do {
                        int i17 = bArr[i11 + i16] & 255;
                        i13 += i17;
                        if (i17 < i15) {
                            i15 = i17;
                        }
                        if (i17 > i14) {
                            i14 = i17;
                        }
                        i16++;
                    } while (i16 < 8);
                    if (i14 - i15 > 24) {
                        while (true) {
                            i12++;
                            i11 += i3;
                            if (i12 >= 8) {
                                break;
                            }
                            int i18 = 0;
                            do {
                                i13 += bArr[i11 + i18] & 255;
                                i18++;
                            } while (i18 < 8);
                        }
                    }
                    i12++;
                    i11 += i3;
                } while (i12 < 8);
                int i19 = i13 >> 6;
                if (i14 - i15 <= 24) {
                    i19 = i15 / 2;
                    if (i7 > 0 && i9 > 0) {
                        int[] iArr2 = iArr[i7 - 1];
                        int i20 = i9 - 1;
                        int i21 = ((iArr2[i9] + (iArr[i7][i20] * 2)) + iArr2[i20]) / 4;
                        if (i15 < i21) {
                            i19 = i21;
                        }
                    }
                }
                iArr[i7][i9] = i19;
            }
        }
        return iArr;
    }

    public static void thresholdBlock(byte[] bArr, int i, int i2, int i3, int i4, BitMatrix bitMatrix) {
        int i5 = (i2 * i4) + i;
        int i6 = 0;
        while (i6 < 8) {
            int i7 = 0;
            do {
                if ((bArr[i5 + i7] & 255) <= i3) {
                    bitMatrix.set(i + i7, i2 + i6);
                }
                i7++;
            } while (i7 < 8);
            i6++;
            i5 += i4;
        }
    }

    public static void calculateThresholdForBlock(byte[] bArr, int i, int i2, int i3, int i4, int[][] iArr, BitMatrix bitMatrix) {
        int i5 = i4 - 8;
        int i6 = i3 - 8;
        for (int i7 = 0; i7 < i2; i7++) {
            int i8 = i7 << 3;
            if (i8 > i5) {
                i8 = i5;
            }
            int iCap = cap(i7, 2, i2 - 3);
            for (int i9 = 0; i9 < i; i9++) {
                int i10 = i9 << 3;
                if (i10 > i6) {
                    i10 = i6;
                }
                int iCap2 = cap(i9, 2, i - 3);
                int i11 = -2;
                int i12 = 0;
                do {
                    int[] iArr2 = iArr[iCap + i11];
                    i12 += iArr2[iCap2 - 2] + iArr2[iCap2 - 1] + iArr2[iCap2] + iArr2[iCap2 + 1] + iArr2[iCap2 + 2];
                    i11++;
                } while (i11 <= 2);
                thresholdBlock(bArr, i10, i8, i12 / 25, i3, bitMatrix);
            }
        }
    }
}
