package com.google.zxing.multi.qrcode;

import X.C1779220wI9;
import X.C1779250wIC;
import X.C1779330wIK;
import X.C1779410wIS;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.multi.qrcode.detector.MultiFinderPatternFinder;
import com.google.zxing.qrcode.QRCodeReader;
import com.google.zxing.qrcode.detector.FinderPatternFinder;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes30.dex */
public final class QRCodeMultiReader extends QRCodeReader {
    public static final Result[] LIZJ = new Result[0];
    public static final ResultPoint[] LIZLLL = new ResultPoint[0];

    public static final class SAComparator implements Serializable, Comparator<Result> {
        public SAComparator() {
        }

        @Override // java.util.Comparator
        public int compare(Result result, Result result2) {
            Map<ResultMetadataType, Object> resultMetadata = result.getResultMetadata();
            ResultMetadataType resultMetadataType = ResultMetadataType.STRUCTURED_APPEND_SEQUENCE;
            return Integer.compare(((Integer) resultMetadata.get(resultMetadataType)).intValue(), ((Integer) result2.getResultMetadata().get(resultMetadataType)).intValue());
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0wI6] */
    public Result[] decodeMultiple(BinaryBitmap binaryBitmap, Map<DecodeHintType, ?> map) {
        ArrayList arrayList = new ArrayList();
        final BitMatrix bitMatrixLIZ = binaryBitmap.LIZ();
        for (C1779330wIK c1779330wIK : new C1779250wIC(bitMatrixLIZ) { // from class: X.0wI6
            public static final C1779330wIK[] LIZJ = new C1779330wIK[0];

            /* JADX WARN: Multi-variable type inference failed */
            public final C1779330wIK[] LJFF(Map<DecodeHintType, ?> map2) {
                InterfaceC1779110wHy interfaceC1779110wHy;
                boolean z;
                C1779230wIA[][] c1779230wIAArr;
                BitMatrix bitMatrix = this.LIZ;
                if (map2 == null) {
                    interfaceC1779110wHy = null;
                } else {
                    interfaceC1779110wHy = (InterfaceC1779110wHy) map2.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
                }
                MultiFinderPatternFinder multiFinderPatternFinder = new MultiFinderPatternFinder(bitMatrix, interfaceC1779110wHy);
                int i = 0;
                if (map2 != null && map2.containsKey(DecodeHintType.TRY_HARDER)) {
                    z = true;
                } else {
                    z = false;
                }
                int height = bitMatrix.getHeight();
                int width = bitMatrix.getWidth();
                int i2 = (height * 3) / 388;
                int i3 = 3;
                if (i2 < 3 || z) {
                    i2 = 3;
                }
                int[] iArr = new int[5];
                for (int i4 = i2 - 1; i4 < height; i4 += i2) {
                    Arrays.fill(iArr, 0);
                    int i5 = 0;
                    for (int i6 = 0; i6 < width; i6++) {
                        if (bitMatrix.get(i6, i4)) {
                            if ((i5 & 1) == 1) {
                                i5++;
                            }
                            iArr[i5] = iArr[i5] + 1;
                        } else if ((i5 & 1) == 0) {
                            if (i5 == 4) {
                                if (FinderPatternFinder.LIZJ(iArr) && multiFinderPatternFinder.LIZLLL(iArr, i4, i6)) {
                                    Arrays.fill(iArr, 0);
                                    i5 = 0;
                                } else {
                                    FinderPatternFinder.LIZIZ(iArr);
                                    i5 = 3;
                                }
                            } else {
                                i5++;
                                iArr[i5] = iArr[i5] + 1;
                            }
                        } else {
                            iArr[i5] = iArr[i5] + 1;
                        }
                    }
                    if (FinderPatternFinder.LIZJ(iArr)) {
                        multiFinderPatternFinder.LIZLLL(iArr, i4, width);
                    }
                }
                ArrayList arrayList2 = (ArrayList) multiFinderPatternFinder.LIZIZ;
                int size = arrayList2.size();
                if (size >= 3) {
                    if (size == 3) {
                        c1779230wIAArr = new C1779230wIA[][]{arrayList2.toArray(MultiFinderPatternFinder.LJII)};
                    } else {
                        Collections.sort(arrayList2, new MultiFinderPatternFinder.ModuleSizeComparator());
                        ArrayList arrayList3 = new ArrayList();
                        int i7 = 0;
                        while (i7 < size - 2) {
                            C1779230wIA c1779230wIA = (C1779230wIA) arrayList2.get(i7);
                            if (c1779230wIA != null) {
                                int i8 = i7 + 1;
                                while (i8 < size - 1) {
                                    C1779230wIA c1779230wIA2 = (C1779230wIA) arrayList2.get(i8);
                                    if (c1779230wIA2 != null) {
                                        float f = c1779230wIA.LIZJ;
                                        float f2 = c1779230wIA2.LIZJ;
                                        float fMin = (f - f2) / Math.min(f, f2);
                                        float f3 = 0.5f;
                                        float f4 = 0.05f;
                                        if (Math.abs(c1779230wIA.LIZJ - c1779230wIA2.LIZJ) <= 0.5f || fMin < 0.05f) {
                                            int i9 = i8 + 1;
                                            while (i9 < size) {
                                                C1779230wIA c1779230wIA3 = (C1779230wIA) arrayList2.get(i9);
                                                if (c1779230wIA3 != null) {
                                                    float f5 = c1779230wIA2.LIZJ;
                                                    float f6 = c1779230wIA3.LIZJ;
                                                    float fMin2 = (f5 - f6) / Math.min(f5, f6);
                                                    if (Math.abs(c1779230wIA2.LIZJ - c1779230wIA3.LIZJ) <= f3 || fMin2 < f4) {
                                                        C1779230wIA[] c1779230wIAArr2 = new C1779230wIA[i3];
                                                        c1779230wIAArr2[i] = c1779230wIA;
                                                        c1779230wIAArr2[1] = c1779230wIA2;
                                                        c1779230wIAArr2[2] = c1779230wIA3;
                                                        ResultPoint.LIZIZ(c1779230wIAArr2);
                                                        C1779240wIB c1779240wIB = new C1779240wIB(c1779230wIAArr2);
                                                        float fLIZ = ResultPoint.LIZ(c1779240wIB.LIZIZ, c1779240wIB.LIZ);
                                                        float fLIZ2 = ResultPoint.LIZ(c1779240wIB.LIZJ, c1779240wIB.LIZ);
                                                        float fLIZ3 = ResultPoint.LIZ(c1779240wIB.LIZIZ, c1779240wIB.LIZJ);
                                                        float f7 = (fLIZ + fLIZ3) / (c1779230wIA.LIZJ * 2.0f);
                                                        if (f7 <= 180.0f && f7 >= 9.0f && Math.abs((fLIZ - fLIZ3) / Math.min(fLIZ, fLIZ3)) < 0.1f) {
                                                            double d = fLIZ;
                                                            double d2 = fLIZ3;
                                                            float fSqrt = (float) Math.sqrt((d * d) + (d2 * d2));
                                                            if (Math.abs((fLIZ2 - fSqrt) / Math.min(fLIZ2, fSqrt)) < 0.1f) {
                                                                arrayList3.add(c1779230wIAArr2);
                                                            }
                                                        }
                                                    }
                                                }
                                                i9++;
                                                i = 0;
                                                i3 = 3;
                                                f3 = 0.5f;
                                                f4 = 0.05f;
                                            }
                                        }
                                    }
                                    i8++;
                                    i = 0;
                                }
                            }
                            i7++;
                            i = 0;
                        }
                        if (!arrayList3.isEmpty()) {
                            c1779230wIAArr = (C1779230wIA[][]) arrayList3.toArray(MultiFinderPatternFinder.LJIIIIZZ);
                        } else {
                            throw NotFoundException.getNotFoundInstance();
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int length = c1779230wIAArr.length;
                    while (i < length) {
                        C1779230wIA[] c1779230wIAArr3 = c1779230wIAArr[i];
                        ResultPoint.LIZIZ(c1779230wIAArr3);
                        arrayList4.add(new C1779240wIB(c1779230wIAArr3));
                        i++;
                    }
                    boolean zIsEmpty = arrayList4.isEmpty();
                    C1779240wIB[] c1779240wIBArr = MultiFinderPatternFinder.LJI;
                    if (!zIsEmpty) {
                        c1779240wIBArr = (C1779240wIB[]) arrayList4.toArray(c1779240wIBArr);
                    }
                    if (c1779240wIBArr.length != 0) {
                        ArrayList arrayList5 = new ArrayList();
                        for (C1779240wIB c1779240wIB2 : c1779240wIBArr) {
                            try {
                                arrayList5.add(LIZJ(c1779240wIB2));
                            } catch (ReaderException unused) {
                            }
                        }
                        boolean zIsEmpty2 = arrayList5.isEmpty();
                        C1779330wIK[] c1779330wIKArr = LIZJ;
                        if (zIsEmpty2) {
                            return c1779330wIKArr;
                        }
                        return (C1779330wIK[]) arrayList5.toArray(c1779330wIKArr);
                    }
                    throw NotFoundException.getNotFoundInstance();
                }
                throw NotFoundException.getNotFoundInstance();
            }
        }.LJFF(map)) {
            try {
                C1779220wI9 c1779220wI9LIZ = this.LIZ.LIZ(c1779330wIK.LIZ, map);
                ResultPoint[] resultPointArr = c1779330wIK.LIZIZ;
                Object obj = c1779220wI9LIZ.LJ;
                if ((obj instanceof C1779410wIS) && ((C1779410wIS) obj).LIZ && resultPointArr != null && resultPointArr.length >= 3) {
                    ResultPoint resultPoint = resultPointArr[0];
                    resultPointArr[0] = resultPointArr[2];
                    resultPointArr[2] = resultPoint;
                }
                Result result = new Result(c1779220wI9LIZ.LIZIZ, c1779220wI9LIZ.LIZ, resultPointArr, BarcodeFormat.QR_CODE);
                List<byte[]> list = c1779220wI9LIZ.LIZJ;
                if (list != null) {
                    result.LIZIZ(ResultMetadataType.BYTE_SEGMENTS, list);
                }
                String str = c1779220wI9LIZ.LIZLLL;
                if (str != null) {
                    result.LIZIZ(ResultMetadataType.ERROR_CORRECTION_LEVEL, str);
                }
                if (c1779220wI9LIZ.LJFF >= 0 && c1779220wI9LIZ.LJI >= 0) {
                    result.LIZIZ(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(c1779220wI9LIZ.LJI));
                    result.LIZIZ(ResultMetadataType.STRUCTURED_APPEND_PARITY, Integer.valueOf(c1779220wI9LIZ.LJFF));
                }
                arrayList.add(result);
            } catch (ReaderException unused) {
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        Result[] resultArr = LIZJ;
        if (zIsEmpty) {
            return resultArr;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Result result2 = (Result) it.next();
            if (result2.getResultMetadata().containsKey(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE)) {
                arrayList3.add(result2);
            } else {
                arrayList2.add(result2);
            }
        }
        if (!arrayList3.isEmpty()) {
            Collections.sort(arrayList3, new SAComparator());
            StringBuilder sb = new StringBuilder();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Result result3 = (Result) it2.next();
                sb.append(result3.getText());
                byte[] rawBytes = result3.getRawBytes();
                byteArrayOutputStream.write(rawBytes, 0, rawBytes.length);
                Iterable<byte[]> iterable = (Iterable) result3.getResultMetadata().get(ResultMetadataType.BYTE_SEGMENTS);
                if (iterable != null) {
                    for (byte[] bArr : iterable) {
                        byteArrayOutputStream2.write(bArr, 0, bArr.length);
                    }
                }
            }
            Result result4 = new Result(sb.toString(), byteArrayOutputStream.toByteArray(), LIZLLL, BarcodeFormat.QR_CODE);
            if (byteArrayOutputStream2.size() > 0) {
                result4.LIZIZ(ResultMetadataType.BYTE_SEGMENTS, Collections.singletonList(byteArrayOutputStream2.toByteArray()));
            }
            arrayList2.add(result4);
            arrayList = arrayList2;
        }
        return (Result[]) arrayList.toArray(resultArr);
    }
}
