package com.google.zxing;

/* loaded from: classes30.dex */
public class ResultPoint {
    public final float LIZ;
    public final float LIZIZ;

    public final float getX() {
        return this.LIZ;
    }

    public final float getY() {
        return this.LIZIZ;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ);
    }

    public final String toString() {
        return "(" + this.LIZ + ',' + this.LIZIZ + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ResultPoint) {
            ResultPoint resultPoint = (ResultPoint) obj;
            if (this.LIZ == resultPoint.LIZ && this.LIZIZ == resultPoint.LIZIZ) {
                return true;
            }
        }
        return false;
    }

    public static void LIZIZ(ResultPoint[] resultPointArr) {
        ResultPoint resultPoint;
        ResultPoint resultPoint2;
        ResultPoint resultPoint3;
        float fLIZ = LIZ(resultPointArr[0], resultPointArr[1]);
        float fLIZ2 = LIZ(resultPointArr[1], resultPointArr[2]);
        float fLIZ3 = LIZ(resultPointArr[0], resultPointArr[2]);
        if (fLIZ2 >= fLIZ && fLIZ2 >= fLIZ3) {
            resultPoint = resultPointArr[0];
            resultPoint2 = resultPointArr[1];
            resultPoint3 = resultPointArr[2];
        } else if (fLIZ3 >= fLIZ2 && fLIZ3 >= fLIZ) {
            resultPoint = resultPointArr[1];
            resultPoint2 = resultPointArr[0];
            resultPoint3 = resultPointArr[2];
        } else {
            resultPoint = resultPointArr[2];
            resultPoint2 = resultPointArr[0];
            resultPoint3 = resultPointArr[1];
        }
        float f = resultPoint.LIZ;
        float f2 = resultPoint.LIZIZ;
        if (((resultPoint3.LIZ - f) * (resultPoint2.LIZIZ - f2)) - ((resultPoint3.LIZIZ - f2) * (resultPoint2.LIZ - f)) < 0.0f) {
            ResultPoint resultPoint4 = resultPoint3;
            resultPoint3 = resultPoint2;
            resultPoint2 = resultPoint4;
        }
        resultPointArr[0] = resultPoint2;
        resultPointArr[1] = resultPoint;
        resultPointArr[2] = resultPoint3;
    }

    public ResultPoint(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }

    public static float LIZ(ResultPoint resultPoint, ResultPoint resultPoint2) {
        float f = resultPoint.LIZ;
        float f2 = resultPoint.LIZIZ;
        double d = f - resultPoint2.LIZ;
        double d2 = f2 - resultPoint2.LIZIZ;
        return (float) Math.sqrt((d * d) + (d2 * d2));
    }
}
