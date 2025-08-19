package com.bytedance.map.api.animation;

import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* loaded from: classes49.dex */
public class AnimationStyle {
    public int LIZ;
    public float LIZIZ = 1.0f;
    public float LIZJ = 1.0f;
    public long LIZLLL = 250;
    public Interpolator LJ = new LinearInterpolator();
    public int mFillMode = 0;
    public int mRepeatCount = 0;
    public int mRepeatMode = 1;

    public long getDuration() {
        return this.LIZLLL;
    }

    public int getFillMode() {
        return this.mFillMode;
    }

    public float getFrom() {
        return this.LIZIZ;
    }

    public Interpolator getInterpolator() {
        return this.LJ;
    }

    public int getRepeatCount() {
        return this.mRepeatCount;
    }

    public int getRepeatMode() {
        return this.mRepeatMode;
    }

    public float getTo() {
        return this.LIZJ;
    }

    public int getType() {
        return this.LIZ;
    }

    public final void LIZ(int i) {
        this.mFillMode = i;
    }

    public final void LIZIZ(int i) {
        this.mRepeatCount = i;
    }

    public final void LIZJ(int i) {
        this.mRepeatMode = i;
    }
}
