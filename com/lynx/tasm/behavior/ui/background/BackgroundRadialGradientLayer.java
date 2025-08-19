package com.lynx.tasm.behavior.ui.background;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.utils.GradientUtils;

/* loaded from: classes46.dex */
public class BackgroundRadialGradientLayer extends BackgroundGradientLayer {
    public PointF mAt = new PointF(0.5f, 0.5f);
    public int mCenterX;
    public float mCenterXValue;
    public int mCenterY;
    public float mCenterYValue;
    public int mShape;
    public int mShapeSize;
    public int mShapeSizeXUnit;
    public float mShapeSizeXValue;
    public int mShapeSizeYUnit;
    public float mShapeSizeYValue;

    private float calculateValue(int i, float f, float f2) {
        if (i == 11) {
            return (f2 * f) / 100.0f;
        }
        switch (i) {
            case 32:
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return 0.0f;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return f2;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return f2 * 0.5f;
            default:
                return f;
        }
    }

    private void calculateCenter() {
        this.mAt.x = calculateValue(this.mCenterX, this.mCenterXValue, this.mWidth);
        this.mAt.y = calculateValue(this.mCenterY, this.mCenterYValue, this.mHeight);
    }

    public BackgroundRadialGradientLayer(ReadableArray readableArray) {
        this.mCenterX = 36;
        this.mCenterY = 36;
        this.mCenterXValue = 0.5f;
        this.mCenterYValue = 0.5f;
        if (readableArray == null) {
            LLog.e("RadialGradient", "native parser error, array is null");
            return;
        }
        if (readableArray.size() != 3) {
            LLog.e("RadialGradient", "native parser error, array.size must be 3");
        }
        ReadableArray array = readableArray.getArray(0);
        this.mShape = (int) array.getLong(0);
        this.mShapeSize = (int) array.getLong(1);
        this.mCenterX = (int) array.getLong(2);
        this.mCenterXValue = (float) array.getDouble(3);
        this.mCenterY = (int) array.getLong(4);
        this.mCenterYValue = (float) array.getDouble(5);
        if (this.mShapeSize == 4) {
            this.mShapeSizeXValue = (float) array.getDouble(10);
            this.mShapeSizeXUnit = array.getInt(11);
            this.mShapeSizeYValue = (float) array.getDouble(12);
            this.mShapeSizeYUnit = array.getInt(13);
        }
        setColorAndStop(readableArray.getArray(1), readableArray.getArray(2));
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(Rect rect) {
        PointF radius;
        float f;
        float f2;
        float f3;
        this.mWidth = rect.width();
        this.mHeight = rect.height();
        calculateCenter();
        PointF pointF = this.mAt;
        float f4 = pointF.x;
        float f5 = pointF.y;
        int i = this.mShapeSize;
        boolean z = true;
        if (i == 4) {
            if (this.mShapeSizeXUnit == 1) {
                f2 = this.mWidth * this.mShapeSizeXValue;
            } else {
                f2 = this.mShapeSizeXValue;
            }
            if (this.mShapeSizeYUnit == 1) {
                f3 = this.mHeight * this.mShapeSizeYValue;
            } else {
                f3 = this.mShapeSizeYValue;
            }
            radius = new PointF(f2, f3);
        } else {
            radius = GradientUtils.getRadius(this.mShape, i, f4, f5, this.mWidth, this.mHeight);
        }
        int[] iArr = this.mColors;
        if (iArr != null && iArr.length >= 2) {
            float[] fArr = this.mPositions;
            if (fArr != null && fArr.length != iArr.length) {
                this.mShader = null;
            } else {
                try {
                    float f6 = radius.x;
                    if (f6 != 0.0f && radius.y != 0.0f) {
                        z = false;
                    }
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = f6 / radius.y;
                    }
                    this.mShader = new RadialGradient(f4, f5, Math.max(radius.x, 1.0f), this.mColors, this.mPositions, Shader.TileMode.CLAMP);
                    if (f != 1.0f) {
                        Matrix matrix = new Matrix();
                        matrix.preScale(1.0f, 1.0f / f, f4, f5);
                        this.mShader.setLocalMatrix(matrix);
                    }
                } catch (Exception e) {
                    this.mShader = null;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("exception:\n");
                    sb.append(e.toString());
                    LLog.w("BackgroundRadialGradientLayer", StringBuilderCache.release(sb));
                }
            }
        } else {
            this.mShader = null;
        }
        super.setBounds(rect);
    }
}
