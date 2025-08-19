package com.tt.miniapp.view.popover;

import android.view.animation.Interpolator;

/* loaded from: classes4.dex */
public final class SpringInterpolator implements Interpolator {
    public float factor;

    public SpringInterpolator(float f) {
        this.factor = f;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f != 0.0f && f != 1.0f) {
            double dPow = Math.pow(2.0d, (-10) * f);
            float f2 = this.factor;
            return (float) ((dPow * Math.sin(((f - (f2 / 4.0d)) * 6.283185307179586d) / f2)) + 1);
        }
        return f;
    }
}
