package com.bytedance.minigame.merge.appbase.service.shortcut.dialog;

import android.view.animation.Interpolator;

/* loaded from: classes4.dex */
public class ShortCutCubicBezierInterpolator implements Interpolator {
    public final float mX1;
    public final float mX2;
    public final float mY1;
    public final float mY2;

    private float linearInterpolate(float f, float f2, float f3) {
        return f + ((f2 - f) * f3);
    }

    private float getX(float f) {
        return getCoordinate(f, this.mX1, this.mX2);
    }

    private float getY(float f) {
        return getCoordinate(f, this.mY1, this.mY2);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return getY(getTForXValue(f));
    }

    private float getTForXValue(float f) {
        float f2;
        float f3 = 0.0f;
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        float f4 = f;
        float f5 = 1.0f;
        float x = 0.0f;
        for (int i = 0; i < 8; i++) {
            x = getX(f4);
            double x2 = (getX(f4 + 1.0E-4f) - x) / 1.0E-4f;
            float f6 = x - f;
            if (Math.abs(f6) < 1.0E-4f) {
                return f4;
            }
            if (Math.abs(x2) < 9.999999747378752E-5d) {
                break;
            }
            if (x < f) {
                f3 = f4;
            } else {
                f5 = f4;
            }
            f4 = (float) (f4 - (f6 / x2));
        }
        for (int i2 = 0; Math.abs(x - f) > 1.0E-4f && i2 < 8; i2++) {
            if (x < f) {
                f2 = (f4 + f5) / 2.0f;
                f3 = f4;
            } else {
                f2 = (f4 + f3) / 2.0f;
                f5 = f4;
            }
            f4 = f2;
            x = getX(f4);
        }
        return f4;
    }

    private float getCoordinate(float f, float f2, float f3) {
        if (f != 0.0f && f != 1.0f) {
            float fLinearInterpolate = linearInterpolate(0.0f, f2, f);
            float fLinearInterpolate2 = linearInterpolate(f2, f3, f);
            return linearInterpolate(linearInterpolate(fLinearInterpolate, fLinearInterpolate2, f), linearInterpolate(fLinearInterpolate2, linearInterpolate(f3, 1.0f, f), f), f);
        }
        return f;
    }

    public ShortCutCubicBezierInterpolator(double d, double d2, double d3, double d4) {
        this((float) d, (float) d2, (float) d3, (float) d4);
    }

    public ShortCutCubicBezierInterpolator(float f, float f2, float f3, float f4) {
        this.mX1 = f;
        this.mY1 = f2;
        this.mX2 = f3;
        this.mY2 = f4;
    }
}
