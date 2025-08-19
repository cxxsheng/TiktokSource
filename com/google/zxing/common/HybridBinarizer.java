package com.google.zxing.common;

import com.google.zxing.LuminanceSource;
import java.lang.reflect.Array;

/* loaded from: classes30.dex */
public final class HybridBinarizer extends GlobalHistogramBinarizer {
    public BitMatrix LJ;

    @Override // com.google.zxing.common.GlobalHistogramBinarizer, com.google.zxing.Binarizer
    public final BitMatrix LIZ() {
        int iMin;
        int iMin2;
        BitMatrix bitMatrix = this.LJ;
        if (bitMatrix != null) {
            return bitMatrix;
        }
        LuminanceSource luminanceSource = this.LIZ;
        int i = luminanceSource.LIZ;
        int i2 = luminanceSource.LIZIZ;
        if (i >= 40 && i2 >= 40) {
            byte[] bArrLIZ = luminanceSource.LIZ();
            int i3 = i >> 3;
            if ((i & 7) != 0) {
                i3++;
            }
            int i4 = i2 >> 3;
            if ((i2 & 7) != 0) {
                i4++;
            }
            int i5 = i2 - 8;
            int i6 = i - 8;
            int i7 = 0;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i4, i3);
            int i8 = 0;
            while (i8 < i4) {
                int i9 = i8 << 3;
                if (i9 > i5) {
                    i9 = i5;
                }
                while (i7 < i3) {
                    int i10 = i7 << 3;
                    if (i10 > i6) {
                        i10 = i6;
                    }
                    int i11 = (i9 * i) + i10;
                    int i12 = 0;
                    int i13 = 0;
                    int i14 = 255;
                    int i15 = 0;
                    do {
                        int i16 = 0;
                        do {
                            int i17 = bArrLIZ[i11 + i16] & 255;
                            i13 += i17;
                            if (i17 < i14) {
                                i14 = i17;
                            }
                            if (i17 > i15) {
                                i15 = i17;
                            }
                            i16++;
                        } while (i16 < 8);
                        if (i15 - i14 > 24) {
                            while (true) {
                                i12++;
                                i11 += i;
                                if (i12 >= 8) {
                                    break;
                                }
                                int i18 = 0;
                                do {
                                    i13 += bArrLIZ[i11 + i18] & 255;
                                    i18++;
                                } while (i18 < 8);
                            }
                        }
                        i12++;
                        i11 += i;
                    } while (i12 < 8);
                    int i19 = i13 >> 6;
                    if (i15 - i14 <= 24) {
                        i19 = i14 / 2;
                        if (i8 > 0 && i7 > 0) {
                            int[] iArr2 = iArr[i8 - 1];
                            int i20 = i7 - 1;
                            int i21 = ((iArr2[i7] + (iArr[i8][i20] * 2)) + iArr2[i20]) / 4;
                            if (i14 < i21) {
                                i19 = i21;
                            }
                        }
                    }
                    iArr[i8][i7] = i19;
                    i7++;
                }
                i8++;
                i7 = 0;
            }
            BitMatrix bitMatrix2 = new BitMatrix(i, i2);
            for (int i22 = 0; i22 < i4; i22++) {
                int i23 = i22 << 3;
                if (i23 > i5) {
                    i23 = i5;
                }
                int i24 = i4 - 3;
                if (i22 < 2) {
                    iMin = 2;
                } else {
                    iMin = Math.min(i22, i24);
                }
                for (int i25 = 0; i25 < i3; i25++) {
                    int i26 = i25 << 3;
                    if (i26 > i6) {
                        i26 = i6;
                    }
                    int i27 = i3 - 3;
                    if (i25 < 2) {
                        iMin2 = 2;
                    } else {
                        iMin2 = Math.min(i25, i27);
                    }
                    int i28 = -2;
                    int i29 = 0;
                    do {
                        int[] iArr3 = iArr[iMin + i28];
                        i29 += iArr3[iMin2 - 2] + iArr3[iMin2 - 1] + iArr3[iMin2] + iArr3[iMin2 + 1] + iArr3[iMin2 + 2];
                        i28++;
                    } while (i28 <= 2);
                    int i30 = i29 / 25;
                    int i31 = (i23 * i) + i26;
                    int i32 = 0;
                    do {
                        int i33 = 0;
                        do {
                            if ((bArrLIZ[i31 + i33] & 255) <= i30) {
                                bitMatrix2.LJII(i26 + i33, i23 + i32);
                            }
                            i33++;
                        } while (i33 < 8);
                        i32++;
                        i31 += i;
                    } while (i32 < 8);
                }
            }
            this.LJ = bitMatrix2;
        } else {
            this.LJ = super.LIZ();
        }
        return this.LJ;
    }

    public HybridBinarizer(LuminanceSource luminanceSource) {
        super(luminanceSource);
    }
}
