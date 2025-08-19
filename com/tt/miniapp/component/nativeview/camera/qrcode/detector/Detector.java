package com.tt.miniapp.component.nativeview.camera.qrcode.detector;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.camera.qrcode.BitMatrix;
import com.tt.miniapp.component.nativeview.camera.qrcode.DecodeHintType;
import com.tt.miniapp.component.nativeview.camera.qrcode.DetectorResult;
import com.tt.miniapp.component.nativeview.camera.qrcode.FormatException;
import com.tt.miniapp.component.nativeview.camera.qrcode.GridSampler;
import com.tt.miniapp.component.nativeview.camera.qrcode.MathUtils;
import com.tt.miniapp.component.nativeview.camera.qrcode.NotFoundException;
import com.tt.miniapp.component.nativeview.camera.qrcode.PerspectiveTransform;
import com.tt.miniapp.component.nativeview.camera.qrcode.ResultPoint;
import com.tt.miniapp.component.nativeview.camera.qrcode.ResultPointCallback;
import com.tt.miniapp.component.nativeview.camera.qrcode.decoder.Version;
import java.util.Map;

/* loaded from: classes30.dex */
public class Detector {
    public final BitMatrix image;
    public ResultPointCallback resultPointCallback;

    public final BitMatrix getImage() {
        return this.image;
    }

    public final ResultPointCallback getResultPointCallback() {
        return this.resultPointCallback;
    }

    public DetectorResult detect() {
        return detect(null);
    }

    public Detector(BitMatrix bitMatrix) {
        this.image = bitMatrix;
    }

    public final DetectorResult detect(Map<DecodeHintType, ?> map) {
        ResultPointCallback resultPointCallback;
        if (map == null) {
            resultPointCallback = null;
        } else {
            resultPointCallback = (ResultPointCallback) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        }
        this.resultPointCallback = resultPointCallback;
        return processFinderPatternInfo(new FinderPatternFinder(this.image, resultPointCallback).find(map));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.tt.miniapp.component.nativeview.camera.qrcode.ResultPoint[]] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.tt.miniapp.component.nativeview.camera.qrcode.ResultPoint] */
    /* JADX WARN: Type inference failed for: r10v2, types: [int] */
    /* JADX WARN: Type inference failed for: r10v3, types: [int] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [com.tt.miniapp.component.nativeview.camera.qrcode.detector.AlignmentPattern] */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.tt.miniapp.component.nativeview.camera.qrcode.detector.Detector] */
    public final DetectorResult processFinderPatternInfo(FinderPatternInfo finderPatternInfo) throws FormatException, NotFoundException {
        ?? y;
        ResultPoint[] resultPointArr;
        FinderPattern topLeft = finderPatternInfo.getTopLeft();
        FinderPattern topRight = finderPatternInfo.getTopRight();
        FinderPattern bottomLeft = finderPatternInfo.getBottomLeft();
        float fCalculateModuleSize = calculateModuleSize(topLeft, topRight, bottomLeft);
        if (fCalculateModuleSize >= 1.0f) {
            int iComputeDimension = computeDimension(topLeft, topRight, bottomLeft, fCalculateModuleSize);
            Version provisionalVersionForDimension = Version.getProvisionalVersionForDimension(iComputeDimension);
            int dimensionForVersion = provisionalVersionForDimension.getDimensionForVersion() - 7;
            if (provisionalVersionForDimension.getAlignmentPatternCenters().length > 0) {
                float x = (topRight.getX() - topLeft.getX()) + bottomLeft.getX();
                float y2 = (topRight.getY() - topLeft.getY()) + bottomLeft.getY();
                float f = 1.0f - (3.0f / dimensionForVersion);
                int x2 = (int) (topLeft.getX() + ((x - topLeft.getX()) * f));
                y = (int) (topLeft.getY() + (f * (y2 - topLeft.getY())));
                int i = 4;
                do {
                    try {
                        y = findAlignmentInRegion(fCalculateModuleSize, x2, y, i);
                        break;
                    } catch (NotFoundException e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.cam1.qr.det19.det28", "prfin5pat1i", "com/tt/miniapp/component/nativeview/camera/qrcode/NotFoundException", ProfileManager.VERSION);
                        i <<= 1;
                    }
                } while (i <= 16);
                y = 0;
            } else {
                y = 0;
            }
            BitMatrix bitMatrixSampleGrid = sampleGrid(this.image, createTransform(topLeft, topRight, bottomLeft, y, iComputeDimension), iComputeDimension);
            if (y == 0) {
                resultPointArr = new ResultPoint[]{bottomLeft, topLeft, topRight};
            } else {
                resultPointArr = new ResultPoint[]{bottomLeft, topLeft, topRight, y};
            }
            return new DetectorResult(bitMatrixSampleGrid, resultPointArr);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private float calculateModuleSizeOneWay(ResultPoint resultPoint, ResultPoint resultPoint2) {
        float fSizeOfBlackWhiteBlackRunBothWays = sizeOfBlackWhiteBlackRunBothWays((int) resultPoint.getX(), (int) resultPoint.getY(), (int) resultPoint2.getX(), (int) resultPoint2.getY());
        float fSizeOfBlackWhiteBlackRunBothWays2 = sizeOfBlackWhiteBlackRunBothWays((int) resultPoint2.getX(), (int) resultPoint2.getY(), (int) resultPoint.getX(), (int) resultPoint.getY());
        if (Float.isNaN(fSizeOfBlackWhiteBlackRunBothWays)) {
            return fSizeOfBlackWhiteBlackRunBothWays2 / 7.0f;
        }
        if (Float.isNaN(fSizeOfBlackWhiteBlackRunBothWays2)) {
            return fSizeOfBlackWhiteBlackRunBothWays / 7.0f;
        }
        return (fSizeOfBlackWhiteBlackRunBothWays + fSizeOfBlackWhiteBlackRunBothWays2) / 14.0f;
    }

    public static BitMatrix sampleGrid(BitMatrix bitMatrix, PerspectiveTransform perspectiveTransform, int i) {
        return GridSampler.getInstance().sampleGrid(bitMatrix, i, i, perspectiveTransform);
    }

    public final float calculateModuleSize(ResultPoint resultPoint, ResultPoint resultPoint2, ResultPoint resultPoint3) {
        return (calculateModuleSizeOneWay(resultPoint, resultPoint2) + calculateModuleSizeOneWay(resultPoint, resultPoint3)) / 2.0f;
    }

    public static int computeDimension(ResultPoint resultPoint, ResultPoint resultPoint2, ResultPoint resultPoint3, float f) throws NotFoundException {
        int iRound = ((MathUtils.round(ResultPoint.distance(resultPoint, resultPoint2) / f) + MathUtils.round(ResultPoint.distance(resultPoint, resultPoint3) / f)) / 2) + 7;
        int i = iRound & 3;
        if (i != 0) {
            if (i != 2) {
                if (i == 3) {
                    throw NotFoundException.getNotFoundInstance();
                }
                return iRound;
            }
            return iRound - 1;
        }
        return iRound + 1;
    }

    private float sizeOfBlackWhiteBlackRun(int i, int i2, int i3, int i4) {
        boolean z;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z2;
        int i11 = i3;
        int i12 = i;
        int i13 = 1;
        if (Math.abs(i4 - i2) > Math.abs(i11 - i12)) {
            z = true;
            i5 = i2;
            i6 = i4;
        } else {
            z = false;
            i5 = i12;
            i12 = i2;
            i6 = i11;
            i11 = i4;
        }
        int iAbs = Math.abs(i6 - i5);
        int iAbs2 = Math.abs(i11 - i12);
        int i14 = (-iAbs) / 2;
        int i15 = -1;
        if (i5 < i6) {
            i7 = 1;
        } else {
            i7 = -1;
        }
        if (i12 < i11) {
            i15 = 1;
        }
        int i16 = i6 + i7;
        int i17 = i5;
        int i18 = i12;
        int i19 = 0;
        while (true) {
            if (i17 != i16) {
                if (z) {
                    i9 = i18;
                    i10 = i17;
                } else {
                    i9 = i17;
                    i10 = i18;
                }
                if (i19 == i13) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 == this.image.get(i9, i10)) {
                    if (i19 == 2) {
                        return MathUtils.distance(i17, i18, i5, i12);
                    }
                    i19++;
                }
                i14 += iAbs2;
                if (i14 > 0) {
                    if (i18 == i11) {
                        i8 = 2;
                        break;
                    }
                    i18 += i15;
                    i14 -= iAbs;
                }
                i17 += i7;
                i13 = 1;
            } else {
                i8 = 2;
                break;
            }
        }
        if (i19 == i8) {
            return MathUtils.distance(i16, i11, i5, i12);
        }
        return Float.NaN;
    }

    private float sizeOfBlackWhiteBlackRunBothWays(int i, int i2, int i3, int i4) {
        float width;
        float height;
        float fSizeOfBlackWhiteBlackRun = sizeOfBlackWhiteBlackRun(i, i2, i3, i4);
        int width2 = i - (i3 - i);
        int height2 = 0;
        if (width2 < 0) {
            width = i / (i - width2);
            width2 = 0;
        } else if (width2 >= this.image.getWidth()) {
            width = ((this.image.getWidth() - 1) - i) / (width2 - i);
            width2 = this.image.getWidth() - 1;
        } else {
            width = 1.0f;
        }
        float f = i2;
        int i5 = (int) (f - ((i4 - i2) * width));
        if (i5 < 0) {
            height = f / (i2 - i5);
        } else if (i5 >= this.image.getHeight()) {
            height = ((this.image.getHeight() - 1) - i2) / (i5 - i2);
            height2 = this.image.getHeight() - 1;
        } else {
            height2 = i5;
            height = 1.0f;
        }
        return (fSizeOfBlackWhiteBlackRun + sizeOfBlackWhiteBlackRun(i, i2, (int) (i + ((width2 - i) * height)), height2)) - 1.0f;
    }

    public final AlignmentPattern findAlignmentInRegion(float f, int i, int i2, float f2) throws NotFoundException {
        int i3 = (int) (f2 * f);
        int iMax = Math.max(0, i - i3);
        int iMin = Math.min(this.image.getWidth() - 1, i + i3) - iMax;
        float f3 = 3.0f * f;
        if (iMin >= f3) {
            int iMax2 = Math.max(0, i2 - i3);
            int iMin2 = Math.min(this.image.getHeight() - 1, i2 + i3) - iMax2;
            if (iMin2 >= f3) {
                return new AlignmentPatternFinder(this.image, iMax, iMax2, iMin, iMin2, f, this.resultPointCallback).find();
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static PerspectiveTransform createTransform(ResultPoint resultPoint, ResultPoint resultPoint2, ResultPoint resultPoint3, ResultPoint resultPoint4, int i) {
        float x;
        float y;
        float f;
        float f2 = i - 3.5f;
        if (resultPoint4 != null) {
            x = resultPoint4.getX();
            y = resultPoint4.getY();
            f = f2 - 3.0f;
        } else {
            x = (resultPoint2.getX() - resultPoint.getX()) + resultPoint3.getX();
            y = (resultPoint2.getY() - resultPoint.getY()) + resultPoint3.getY();
            f = f2;
        }
        return PerspectiveTransform.quadrilateralToQuadrilateral(3.5f, 3.5f, f2, 3.5f, f, f, 3.5f, f2, resultPoint.getX(), resultPoint.getY(), resultPoint2.getX(), resultPoint2.getY(), x, y, resultPoint3.getX(), resultPoint3.getY());
    }
}
