package com.ss.android.ad.splash.core.ui.compliance.slide;

import X.C0X6T;
import X.C0X7D;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.AFLambdaS433S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ArrowDrawable extends Drawable implements Animatable {
    public final Paint a;
    public boolean b;
    public float c;
    public float d;
    public final Path e;
    public final float[] f;
    public final int[] g;
    public boolean h;
    public final C0X6T i;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.i.LIZIZ();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.h = true;
        this.i.LIZ();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        if (isRunning()) {
            return;
        }
        this.h = false;
        this.i.LIZJ(1);
    }

    public final void LIZ() {
        int length = this.f.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            this.f[i2] = this.c;
            i++;
            i2++;
        }
        int length2 = this.g.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length2) {
            this.g[i4] = 0;
            i3++;
            i4++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.b = true;
        float fHeight = bounds.height() - this.a.getStrokeWidth();
        this.d = fHeight;
        this.c = fHeight * 0.5f;
        invalidateSelf();
        this.i.LIZJ(4);
    }

    public ArrowDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(C0X7D.LIZJ(context, 1.5f));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setShadowLayer(3.0f, 0.0f, 0.0f, Integer.MIN_VALUE);
        this.a = paint;
        this.e = new Path();
        float[] fArr = new float[3];
        int i = 0;
        do {
            fArr[i] = 0.0f;
            i++;
        } while (i < 3);
        this.f = fArr;
        int[] iArr = new int[3];
        int i2 = 0;
        do {
            iArr[i2] = 0;
            i2++;
        } while (i2 < 3);
        this.g = iArr;
        this.i = new C0X6T(new ALambdaS851S0100000_20(this, 243), AFLambdaS433S0000000_20.get$arr$(9));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.b) {
            Path path = this.e;
            path.reset();
            path.moveTo(this.c, 0.0f);
            path.rLineTo(-this.c, this.d * 0.5f);
            path.rLineTo(this.c, this.d * 0.5f);
            this.b = false;
        }
        canvas.save();
        canvas.translate(this.a.getStrokeWidth(), (getBounds().height() - this.d) * 0.5f);
        int length = this.f.length;
        for (int i = 0; i < length; i++) {
            int i2 = this.g[i];
            float f = this.f[i];
            canvas.save();
            canvas.translate(f, 0.0f);
            this.a.setAlpha(i2);
            this.a.setShadowLayer(3.0f, 0.0f, 0.0f, Color.argb((i2 * 128) / 255, 0, 0, 0));
            canvas.drawPath(this.e, this.a);
            canvas.restore();
        }
        canvas.restore();
    }
}
