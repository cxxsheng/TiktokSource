package com.ss.android.ad.splash.core.anim;

import X.C0X6T;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.AFLambdaS433S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class WaveDrawable extends Drawable implements Animatable {
    public static final RectF l = new RectF();
    public final Paint a;
    public RectF b;
    public RectF c;
    public float d;
    public final RectF e;
    public boolean f;
    public final C0X6T g;
    public final Path h;
    public long i;
    public final int j;
    public float k;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.g.LIZIZ();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f = true;
        this.g.LIZ();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        if (isRunning()) {
            return;
        }
        this.f = false;
        this.g.LIZJ(1);
    }

    public WaveDrawable() {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(1073741823);
        this.a = paint;
        RectF rectF = l;
        this.b = rectF;
        this.c = rectF;
        this.e = new RectF();
        this.g = new C0X6T(new ALambdaS851S0100000_20(this, 236), AFLambdaS433S0000000_20.get$arr$(6));
        this.h = new Path();
        this.j = -1;
        this.k = 1.0f;
    }

    public final void LIZ(int i) {
        this.a.setColor(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.f) {
            canvas.drawColor(0);
            return;
        }
        canvas.save();
        canvas.clipRect(this.c);
        canvas.clipPath(this.h, Region.Op.DIFFERENCE);
        float fHeight = this.d;
        if (fHeight == 0.0f) {
            fHeight = this.e.height() / 2;
        }
        canvas.drawRoundRect(this.e, fHeight, fHeight, this.a);
        canvas.restore();
    }

    public final void LIZIZ(RectF min, RectF max) {
        Intrinsics.checkNotNullParameter(min, "min");
        Intrinsics.checkNotNullParameter(max, "max");
        this.b = min;
        this.c = max;
        setBounds((int) max.left, (int) max.top, (int) max.right, (int) max.bottom);
        this.h.reset();
        float fHeight = this.d;
        if (fHeight == 0.0f) {
            fHeight = this.b.height() / 2;
        }
        this.h.addRoundRect(this.b, fHeight, fHeight, Path.Direction.CCW);
        if (this.b.width() == this.c.width() && this.b.height() == this.c.height()) {
            return;
        }
        this.g.LIZJ(4);
    }
}
