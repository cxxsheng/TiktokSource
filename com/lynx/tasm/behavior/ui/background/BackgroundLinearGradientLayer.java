package com.lynx.tasm.behavior.ui.background;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Shader;
import com.GlobalProxyLancet;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.base.LLog;

/* loaded from: classes46.dex */
public class BackgroundLinearGradientLayer extends BackgroundGradientLayer {
    public double mAngle;
    public int mDirectionType;
    public boolean mEnableBitmapGradient;

    public static class FloatColor {
        public float a;
        public float b;
        public float g;
        public float r;

        public FloatColor() {
        }

        public void set(FloatColor floatColor) {
            this.a = floatColor.a;
            this.r = floatColor.r;
            this.g = floatColor.g;
            this.b = floatColor.b;
        }

        public void set(int i) {
            this.a = ((i >> 24) & 255) / 255.0f;
            this.r = ((i >> 16) & 255) / 255.0f;
            this.g = ((i >> 8) & 255) / 255.0f;
            this.b = (i & 255) / 255.0f;
        }
    }

    @Override // com.lynx.tasm.behavior.ui.background.BackgroundLayerDrawable
    public void setEnableBitmapGradient(boolean z) {
        this.mEnableBitmapGradient = z;
    }

    public BackgroundLinearGradientLayer(ReadableArray readableArray) {
        int i;
        if (readableArray == null) {
            LLog.e("LinearGradient", "native parse error array is null");
            return;
        }
        if (readableArray.size() < 3) {
            LLog.e("LinearGradient", "native parse error, array.size must be 4  ");
            return;
        }
        this.mAngle = readableArray.getDouble(0);
        setColorAndStop(readableArray.getArray(1), readableArray.getArray(2));
        if (readableArray.size() == 4) {
            i = readableArray.getInt(3);
        } else {
            i = 9;
        }
        this.mDirectionType = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0145  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setBounds(android.graphics.Rect r20) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.background.BackgroundLinearGradientLayer.setBounds(android.graphics.Rect):void");
    }

    public static void fillPixels(int[] iArr, float[] fArr, int i, int[] iArr2) {
        FloatColor floatColor = new FloatColor();
        floatColor.set(iArr[0]);
        FloatColor floatColor2 = new FloatColor();
        int i2 = 1;
        floatColor2.set(iArr[1]);
        float f = fArr[0];
        float f2 = fArr[1] - f;
        for (int i3 = 0; i3 < i; i3++) {
            float f3 = i3 / (i - 1.0f);
            if (f3 > fArr[i2]) {
                floatColor.set(floatColor2);
                f = fArr[i2];
                i2++;
                floatColor2.set(iArr[i2]);
                f2 = fArr[i2] - f;
            }
            mix(floatColor, floatColor2, (f3 - f) / f2, i3, iArr2);
        }
    }

    public static void mix(FloatColor floatColor, FloatColor floatColor2, float f, int i, int[] iArr) {
        float f2 = 1.0f - f;
        int i2 = (int) (((floatColor.r * f2) + (floatColor2.r * f)) * 255.0f);
        int i3 = (int) (((floatColor.g * f2) + (floatColor2.g * f)) * 255.0f);
        iArr[i] = (((int) (((floatColor.a * f2) + (floatColor2.a * f)) * 255.0f)) << 24) | (i2 << 16) | (i3 << 8) | ((int) (((floatColor.b * f2) + (floatColor2.b * f)) * 255.0f));
    }

    private void createBitmapShader(PointF pointF, PointF pointF2, int[] iArr, float[] fArr, float f) {
        int i;
        int i2;
        float[] fArr2 = fArr;
        int length = (int) PointF.length(pointF2.x - pointF.x, pointF2.y - pointF.y);
        if (length <= 0) {
            this.mShader = null;
            return;
        }
        int[] iArr2 = new int[length];
        if (fArr2 == null) {
            fArr2 = new float[iArr.length];
            if (iArr.length == 2) {
                fArr2[0] = 0.0f;
                fArr2[1] = 1.0f;
            } else if (iArr.length > 2) {
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    fArr2[i3] = i3 / (iArr.length - 1);
                }
            }
        }
        if (fArr2[0] != 0.0f) {
            i = 1;
        } else {
            i = 0;
        }
        if (fArr2[fArr2.length - 1] != 1.0f) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        int length2 = fArr2.length + i + i2;
        if (length2 != fArr2.length) {
            int[] iArr3 = new int[length2];
            float[] fArr3 = new float[length2];
            if (i != 0) {
                iArr3[0] = iArr[0];
                fArr3[0] = 0.0f;
            }
            System.arraycopy(iArr, 0, iArr3, i, iArr.length);
            System.arraycopy(fArr2, 0, fArr3, i, fArr2.length);
            if (i2 != 0) {
                int i4 = length2 - 1;
                iArr3[i4] = iArr[iArr.length - 1];
                fArr3[i4] = 1.0f;
            }
            fillPixels(iArr3, fArr3, length, iArr2);
        } else {
            fillPixels(iArr, fArr2, length, iArr2);
        }
        this.mShader = new BitmapShader(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iArr2, length, 1, Bitmap.Config.ARGB_8888), Shader.TileMode.CLAMP, Shader.TileMode.REPEAT);
        Matrix matrix = new Matrix();
        matrix.postRotate(f + 270.0f);
        matrix.postTranslate(pointF.x, pointF.y);
        this.mShader.setLocalMatrix(matrix);
    }
}
