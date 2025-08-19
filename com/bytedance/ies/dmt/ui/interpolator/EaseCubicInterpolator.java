package com.bytedance.ies.dmt.ui.interpolator;

import android.graphics.PointF;
import android.view.animation.Interpolator;

/* loaded from: classes19.dex */
public class EaseCubicInterpolator implements Interpolator {
    public int LIZ;
    public final PointF mControlPoint1 = new PointF();
    public final PointF mControlPoint2 = new PointF();

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        double d;
        int i = this.LIZ;
        float f2 = f;
        while (true) {
            d = 1.0d;
            if (i >= 4096) {
                break;
            }
            f2 = (i * 1.0f) / 4096.0f;
            double d2 = f2;
            double d3 = 1.0d - d2;
            double d4 = d2 * d2;
            double d5 = d3 * d3;
            if ((d5 * d3 * 0.0d) + (d5 * 3.0d * d2 * this.mControlPoint1.x) + (d3 * 3.0d * d4 * this.mControlPoint2.x) + (d4 * d2 * 1.0d) >= f) {
                this.LIZ = i;
                break;
            }
            i++;
        }
        double d6 = f2;
        double d7 = 1.0d - d6;
        double d8 = d6 * d6;
        double d9 = d7 * d7;
        double d10 = (d9 * d7 * 0.0d) + (d9 * 3.0d * d6 * this.mControlPoint1.y) + (d7 * 3.0d * d8 * this.mControlPoint2.y) + (d8 * d6 * 1.0d);
        if (d10 > 0.999d) {
            this.LIZ = 0;
        } else {
            d = d10;
        }
        return (float) d;
    }
}
