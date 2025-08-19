package com.bytedance.dux.drawable;

import Y.AUListenerS221S0100000_37;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.graphics.drawable.DrawableWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class RotatingDrawable extends DrawableWrapper implements Animatable {
    public float a;
    public final ValueAnimator b;
    public boolean c;
    public long d;

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.c;
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.c = false;
        ValueAnimator valueAnimator = this.b;
        valueAnimator.removeAllUpdateListeners();
        valueAnimator.cancel();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        ValueAnimator valueAnimator = this.b;
        valueAnimator.setInterpolator(new LinearInterpolator());
        valueAnimator.setDuration(this.d);
        valueAnimator.setRepeatMode(1);
        valueAnimator.setRepeatCount(-1);
        valueAnimator.addUpdateListener(new AUListenerS221S0100000_37(this, 7));
        this.b.start();
        this.c = true;
    }

    public RotatingDrawable(Drawable drawable) {
        super(drawable);
        this.b = ValueAnimator.ofInt(0, 360);
        new Matrix();
        this.d = 1000L;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getWrappedDrawable() == null) {
            return;
        }
        canvas.save();
        canvas.rotate(this.a, (getBounds().left + getBounds().right) / 2.0f, (getBounds().top + getBounds().bottom) / 2.0f);
        getWrappedDrawable().draw(canvas);
        canvas.restore();
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        if (bounds.width() < bounds.height()) {
            bounds.width();
            getWrappedDrawable().getIntrinsicWidth();
        } else {
            bounds.height();
            getWrappedDrawable().getIntrinsicHeight();
        }
    }
}
