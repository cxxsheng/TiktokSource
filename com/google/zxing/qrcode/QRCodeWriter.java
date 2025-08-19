package com.google.zxing.qrcode;

import X.InterfaceC1779070wHu;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.encoder.ByteMatrix;
import com.google.zxing.qrcode.encoder.Encoder;
import java.util.Map;

/* loaded from: classes30.dex */
public final class QRCodeWriter implements InterfaceC1779070wHu {
    @Override // X.InterfaceC1779070wHu
    public BitMatrix encode(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws NumberFormatException {
        if (!str.isEmpty()) {
            if (barcodeFormat == BarcodeFormat.QR_CODE) {
                if (i >= 0 && i2 >= 0) {
                    ErrorCorrectionLevel errorCorrectionLevelValueOf = ErrorCorrectionLevel.L;
                    int i3 = 4;
                    if (map != null) {
                        EncodeHintType encodeHintType = EncodeHintType.ERROR_CORRECTION;
                        if (map.containsKey(encodeHintType)) {
                            errorCorrectionLevelValueOf = ErrorCorrectionLevel.valueOf(map.get(encodeHintType).toString());
                        }
                        EncodeHintType encodeHintType2 = EncodeHintType.MARGIN;
                        if (map.containsKey(encodeHintType2)) {
                            i3 = Integer.parseInt(map.get(encodeHintType2).toString());
                        }
                    }
                    ByteMatrix matrix = Encoder.encode(str, errorCorrectionLevelValueOf, map).getMatrix();
                    if (matrix != null) {
                        int width = matrix.getWidth();
                        int height = matrix.getHeight();
                        int i4 = i3 << 1;
                        int i5 = width + i4;
                        int i6 = i4 + height;
                        int iMax = Math.max(i, i5);
                        int iMax2 = Math.max(i2, i6);
                        int iMin = Math.min(iMax / i5, iMax2 / i6);
                        int i7 = (iMax - (width * iMin)) / 2;
                        int i8 = (iMax2 - (height * iMin)) / 2;
                        BitMatrix bitMatrix = new BitMatrix(iMax, iMax2);
                        int i9 = 0;
                        while (i9 < height) {
                            int i10 = 0;
                            int i11 = i7;
                            while (i10 < width) {
                                if (matrix.get(i10, i9) == 1) {
                                    bitMatrix.LJIIIIZZ(i11, i8, iMin, iMin);
                                }
                                i10++;
                                i11 += iMin;
                            }
                            i9++;
                            i8 += iMin;
                        }
                        return bitMatrix;
                    }
                    throw new IllegalStateException();
                }
                throw new IllegalArgumentException("Requested dimensions are too small: " + i + 'x' + i2);
            }
            throw new IllegalArgumentException("Can only encode QR_CODE, but got ".concat(String.valueOf(barcodeFormat)));
        }
        throw new IllegalArgumentException("Found empty contents");
    }
}
