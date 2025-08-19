package com.lynx.tasm.behavior.ui.shapes;

import X.C2232161CHz;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.utils.BorderRadius;

/* loaded from: classes43.dex */
public class BasicShape {
    public static Matrix sDensityScale;
    public static final double sqrt_2 = Math.sqrt(2.0d);
    public double[] exponents;
    public BorderRadius mCornerRadius;
    public int mCornerType;
    public int mHeight;
    public Path mPath;
    public int mType;
    public int mWidth;
    public Length[] params;

    public BasicShape(int i) {
        this.mType = i;
    }

    public static class Length {
        public int mUnit;
        public double mVal;

        public Length(double d, int i) {
            this.mVal = d;
            this.mUnit = i;
        }
    }

    private double lengthToDouble(Length length, double d) {
        if (length == null) {
            return 0.0d;
        }
        if (length.mUnit == 1) {
            return length.mVal * d;
        }
        return length.mVal;
    }

    public Path getPath(int i, int i2) {
        Path path;
        int i3 = this.mType;
        if (i3 == 3) {
            return this.mPath;
        }
        if (i3 == 0) {
            return null;
        }
        if (i == this.mWidth && i2 == this.mHeight && (path = this.mPath) != null) {
            return path;
        }
        this.mWidth = i;
        this.mHeight = i2;
        doDrawPath(i, i2);
        return this.mPath;
    }

    public BasicShape(String str, float f) {
        this.mType = 3;
        try {
            this.mPath = C2232161CHz.LIZLLL(str);
        } catch (RuntimeException unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Create path from data string failed. Check the path string. \n");
            sb.append(str);
            LLog.e("LynxBasicShape", StringBuilderCache.release(sb));
        }
        if (this.mPath == null) {
            LLog.e("LynxBasicShape", "Invalid path data string: " + str);
        } else {
            if (sDensityScale == null) {
                sDensityScale = new Matrix();
            }
            sDensityScale.setScale(f, f);
            this.mPath.transform(sDensityScale);
        }
    }

    public void doDrawPath(int i, int i2) {
        double[] dArr;
        Path path = this.mPath;
        if (path == null) {
            this.mPath = new Path();
        } else {
            path.reset();
        }
        int i3 = this.mType;
        int i4 = 1;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 4) {
                    if (i3 == 5) {
                        doDrawBasicShapeInset(i, i2);
                        return;
                    }
                    return;
                }
                Length[] lengthArr = this.params;
                if (lengthArr == null || lengthArr.length != 4 || (dArr = this.exponents) == null || dArr.length != 2) {
                    return;
                }
                double d = i;
                float fLengthToDouble = (float) lengthToDouble(lengthArr[0], d);
                float fLengthToDouble2 = (float) lengthToDouble(this.params[1], d);
                float fLengthToDouble3 = (float) lengthToDouble(this.params[2], d);
                float fLengthToDouble4 = (float) lengthToDouble(this.params[3], i2);
                double[] dArr2 = this.exponents;
                float f = (float) dArr2[0];
                float f2 = (float) dArr2[1];
                if (fLengthToDouble == 0.0f && fLengthToDouble2 == 0.0f) {
                    return;
                }
                do {
                    addLameCurveToPath(this.mPath, fLengthToDouble, fLengthToDouble2, fLengthToDouble3, fLengthToDouble4, f, f2, i4);
                    i4++;
                } while (i4 <= 4);
                this.mPath.close();
                return;
            }
            Length[] lengthArr2 = this.params;
            if (lengthArr2 == null || lengthArr2.length != 4) {
                return;
            }
            double d2 = i;
            float fLengthToDouble5 = (float) lengthToDouble(lengthArr2[0], d2);
            float fLengthToDouble6 = (float) lengthToDouble(this.params[1], d2);
            float fLengthToDouble7 = (float) lengthToDouble(this.params[2], d2);
            float fLengthToDouble8 = (float) lengthToDouble(this.params[3], i2);
            if (fLengthToDouble5 == 0.0f && fLengthToDouble6 == 0.0f) {
                return;
            }
            this.mPath.addOval(fLengthToDouble7 - fLengthToDouble5, fLengthToDouble8 - fLengthToDouble6, fLengthToDouble7 + fLengthToDouble5, fLengthToDouble8 + fLengthToDouble6, Path.Direction.CW);
            return;
        }
        Length[] lengthArr3 = this.params;
        if (lengthArr3 == null || lengthArr3.length != 3) {
            return;
        }
        this.mPath.addCircle((float) lengthToDouble(this.params[1], i), (float) lengthToDouble(this.params[2], i2), (float) lengthToDouble(lengthArr3[0], Math.sqrt((i * i) + (i2 * i2)) / sqrt_2), Path.Direction.CW);
    }

    public static BasicShape CreateFromReadableArray(ReadableArray readableArray, float f) {
        if (readableArray != null && readableArray.size() > 1) {
            int size = readableArray.size();
            int i = 0;
            long j = readableArray.getLong(0);
            if (j == 3) {
                if (size != 2) {
                    return null;
                }
                return new BasicShape(readableArray.getString(1), f);
            }
            int i2 = 11;
            if (j == 4) {
                if (size != 11) {
                    return null;
                }
                BasicShape basicShape = new BasicShape(4);
                Length[] lengthArr = new Length[4];
                basicShape.params = lengthArr;
                lengthArr[0] = new Length(readableArray.getDouble(1), readableArray.getInt(2));
                basicShape.params[1] = new Length(readableArray.getDouble(3), readableArray.getInt(4));
                basicShape.params[2] = new Length(readableArray.getDouble(7), readableArray.getInt(8));
                basicShape.params[3] = new Length(readableArray.getDouble(9), readableArray.getInt(10));
                basicShape.exponents = new double[]{readableArray.getDouble(5), 0.0d};
                basicShape.exponents[1] = readableArray.getDouble(6);
                return basicShape;
            }
            if (j == 1) {
                if (size != 7) {
                    return null;
                }
                BasicShape basicShape2 = new BasicShape(1);
                Length[] lengthArr2 = new Length[3];
                basicShape2.params = lengthArr2;
                lengthArr2[0] = new Length(readableArray.getDouble(1), readableArray.getInt(2));
                basicShape2.params[1] = new Length(readableArray.getDouble(3), readableArray.getInt(4));
                basicShape2.params[2] = new Length(readableArray.getDouble(5), readableArray.getInt(6));
                return basicShape2;
            }
            if (j == 2) {
                if (size != 9) {
                    return null;
                }
                BasicShape basicShape3 = new BasicShape(2);
                Length[] lengthArr3 = new Length[4];
                basicShape3.params = lengthArr3;
                lengthArr3[0] = new Length(readableArray.getDouble(1), readableArray.getInt(2));
                basicShape3.params[1] = new Length(readableArray.getDouble(3), readableArray.getInt(4));
                basicShape3.params[2] = new Length(readableArray.getDouble(5), readableArray.getInt(6));
                basicShape3.params[3] = new Length(readableArray.getDouble(7), readableArray.getInt(8));
                return basicShape3;
            }
            if (j == 5) {
                BasicShape basicShape4 = new BasicShape(5);
                basicShape4.params = new Length[4];
                if (readableArray.size() == 9) {
                    basicShape4.mCornerType = 1;
                } else if (readableArray.size() == 25) {
                    basicShape4.mCornerType = 2;
                } else if (readableArray.size() == 27) {
                    basicShape4.mCornerType = 3;
                }
                int i3 = 0;
                do {
                    int i4 = i3 * 2;
                    basicShape4.params[i3] = new Length(readableArray.getDouble(i4 + 1), readableArray.getInt(i4 + 2));
                    i3++;
                } while (i3 < 4);
                int i5 = basicShape4.mCornerType;
                if (i5 != 2) {
                    if (i5 == 3) {
                        basicShape4.exponents = new double[]{readableArray.getDouble(9), 0.0d};
                        basicShape4.exponents[1] = readableArray.getDouble(10);
                    }
                    return basicShape4;
                }
                i2 = 9;
                basicShape4.mCornerRadius = new BorderRadius();
                do {
                    basicShape4.mCornerRadius.setCorner(i, BorderRadius.Corner.toCorner(readableArray, (i * 4) + i2));
                    i++;
                } while (i < 4);
                return basicShape4;
            }
        }
        return null;
    }

    private void doDrawBasicShapeInset(int i, int i2) {
        Length[] lengthArr = this.params;
        if (lengthArr != null && lengthArr.length == 4) {
            double d = i2;
            double dLengthToDouble = lengthToDouble(lengthArr[0], d);
            double d2 = i;
            double dLengthToDouble2 = lengthToDouble(this.params[1], d2);
            double dLengthToDouble3 = lengthToDouble(this.params[2], d);
            double dLengthToDouble4 = lengthToDouble(this.params[3], d2);
            double d3 = dLengthToDouble + dLengthToDouble3;
            double d4 = dLengthToDouble4 + dLengthToDouble2;
            if (d3 != 0.0d && d3 > d) {
                double d5 = d / d3;
                dLengthToDouble *= d5;
                dLengthToDouble3 *= d5;
            }
            if (d4 != 0.0d && d4 > d2) {
                double d6 = d2 / d4;
                dLengthToDouble4 *= d6;
                dLengthToDouble2 *= d6;
            }
            RectF rectF = new RectF((float) dLengthToDouble4, (float) dLengthToDouble, (float) (d2 - dLengthToDouble2), (float) (d - dLengthToDouble3));
            int i3 = this.mCornerType;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        this.mCornerRadius.updateSize(rectF.width(), rectF.height());
                        float[] array = this.mCornerRadius.getArray();
                        if (array.length < 8) {
                            return;
                        }
                        float f = array[4];
                        float f2 = array[5];
                        float f3 = rectF.right - f;
                        float f4 = rectF.bottom - f2;
                        double[] dArr = this.exponents;
                        float f5 = (float) dArr[0];
                        float f6 = (float) dArr[1];
                        addLameCurveToPath(this.mPath, f, f2, f3, f4, f5, f6, 1);
                        float f7 = array[7];
                        addLameCurveToPath(this.mPath, f7, f2, rectF.left + f7, rectF.bottom - f2, f5, f6, 2);
                        float f8 = array[0];
                        float f9 = array[1];
                        addLameCurveToPath(this.mPath, f8, f9, rectF.left + f8, rectF.top + f9, f5, f6, 3);
                        float f10 = array[2];
                        float f11 = array[3];
                        addLameCurveToPath(this.mPath, f10, f11, rectF.right - f10, rectF.top + f11, f5, f6, 4);
                        this.mPath.close();
                        return;
                    }
                    return;
                }
                this.mCornerRadius.updateSize(rectF.width(), rectF.height());
                this.mPath.addRoundRect(rectF, this.mCornerRadius.getArray(), Path.Direction.CW);
                return;
            }
            this.mPath.addRect(rectF, Path.Direction.CW);
        }
    }

    public static void addLameCurveToPath(Path path, float f, float f2, float f3, float f4, float f5, float f6, int i) {
        float f7;
        float f8 = -1.0f;
        if (i != 1 && i != 4) {
            f7 = -1.0f;
        } else {
            f7 = 1.0f;
        }
        if (i == 1 || i == 2) {
            f8 = 1.0f;
        }
        double d = 1.5707963267948966d;
        float f9 = (float) ((i - 1) * 1.5707963267948966d);
        while (true) {
            double d2 = f9;
            if (d2 < i * d) {
                double dCos = f7 * Math.cos(d2);
                double dSin = f8 * Math.sin(d2);
                double dPow = (f7 * f * Math.pow(dCos, 2.0f / f5)) + f3;
                double dPow2 = (f8 * f2 * Math.pow(dSin, 2.0f / f6)) + f4;
                if (f9 == 0.0f) {
                    path.moveTo((float) dPow, (float) dPow2);
                } else {
                    path.lineTo((float) dPow, (float) dPow2);
                }
                f9 = (float) (d2 + 0.01d);
                d = 1.5707963267948966d;
            } else {
                return;
            }
        }
    }
}
