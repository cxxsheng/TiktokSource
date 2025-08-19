package com.bytedance.minigame.merge.appbase.titlebar;

import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RotateDrawable;
import android.view.animation.LinearInterpolator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AnimatedRotateDrawable extends RotateDrawable {
    public final ObjectAnimator mAnimator;

    public final boolean isRunning() {
        return this.mAnimator.isRunning();
    }

    public final void stop() {
        this.mAnimator.cancel();
    }

    @Override // android.graphics.drawable.DrawableWrapper
    public void setDrawable(Drawable drawable) {
        super.setDrawable(drawable);
    }

    @Override // android.graphics.drawable.RotateDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getDrawable() != null) {
            super.draw(canvas);
        }
    }

    public AnimatedRotateDrawable(Drawable.Callback callback, Drawable actualDrawable) {
        Intrinsics.checkNotNullParameter(actualDrawable, "actualDrawable");
        setCallback(callback);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "level", 0, 10000);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfInt, "ofInt(this, \"level\", 0, 10000)");
        this.mAnimator = objectAnimatorOfInt;
        objectAnimatorOfInt.setInterpolator(new LinearInterpolator());
        setDrawable(actualDrawable);
    }

    public final void startRotate(long j, int i, int i2) {
        startRotate(getFromDegrees(), getToDegrees(), j, i, i2);
    }

    public final void startRotate(float f, float f2, long j, int i, int i2) {
        this.mAnimator.cancel();
        setFromDegrees(f);
        setToDegrees(f2);
        this.mAnimator.setDuration(j);
        this.mAnimator.setRepeatMode(i);
        this.mAnimator.setRepeatCount(i2);
        this.mAnimator.start();
    }
}
