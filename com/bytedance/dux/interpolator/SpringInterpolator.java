package com.bytedance.dux.interpolator;

import android.view.animation.Interpolator;

/* loaded from: classes12.dex */
public final class SpringInterpolator implements Interpolator {
    public final float LIZ;

    public SpringInterpolator(float f) {
        this.LIZ = 0.5f;
        this.LIZ = f;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (f != 0.0f && f != 1.0f) {
            double dPow = Math.pow(2.0d, (-10) * f);
            float f2 = this.LIZ;
            return (float) ((dPow * Math.sin(((f - (f2 / 4.0d)) * 6.283185307179586d) / f2)) + 1);
        }
        return f;
    }
}
