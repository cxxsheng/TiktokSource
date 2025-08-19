package com.ss.android.ad.splash.core.ui.compliance.button;

import X.C0X6T;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.AFLambdaS433S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class BlingDrawable extends Drawable implements Animatable {
    public Drawable a;
    public float d;
    public boolean b = true;
    public final Path c = new Path();
    public final C0X6T e = new C0X6T(new ALambdaS851S0100000_20(this, 239), AFLambdaS433S0000000_20.get$arr$(7));

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.e.LIZIZ();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.e.LIZ();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        if (isRunning()) {
            return;
        }
        this.e.LIZJ(1);
    }

    public final void LIZ() {
        Drawable drawable = this.a;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(0, 0, (getBounds().height() * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight(), getBounds().height());
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.b = true;
        LIZ();
        this.e.LIZJ(4);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Drawable drawable = this.a;
        if (drawable == null) {
            return;
        }
        canvas.save();
        if (this.b) {
            this.c.reset();
            this.c.addRoundRect(new RectF(getBounds()), getBounds().height() / 2.0f, getBounds().height() / 2.0f, Path.Direction.CW);
        }
        canvas.clipPath(this.c);
        canvas.translate(((getBounds().width() + r2) * this.d) - drawable.getBounds().width(), 0.0f);
        drawable.draw(canvas);
        canvas.restore();
    }
}
