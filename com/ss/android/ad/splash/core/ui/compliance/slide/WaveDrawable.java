package com.ss.android.ad.splash.core.ui.compliance.slide;

import X.C0X6T;
import X.C0X7D;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.AFLambdaS433S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class WaveDrawable extends Drawable implements Animatable {
    public final Paint a;
    public final C0X6T b;
    public boolean c;
    public final Path d;
    public float e;
    public final float f;
    public long g;
    public long h;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.b.LIZIZ();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.b.LIZ();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        if (isRunning()) {
            return;
        }
        this.b.LIZJ(1);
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
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        Paint paint = this.a;
        float f = bounds.left;
        int i = bounds.top;
        paint.setShader(new LinearGradient(f, i, bounds.right, i, 1711276031, 0, Shader.TileMode.CLAMP));
        this.c = true;
        this.b.LIZJ(4);
    }

    public WaveDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setAlpha(0);
        this.a = paint;
        this.b = new C0X6T(new ALambdaS851S0100000_20(this, 245), AFLambdaS433S0000000_20.get$arr$(10));
        this.c = true;
        this.d = new Path();
        this.f = C0X7D.LIZJ(context, 15.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.c) {
            Path path = this.d;
            path.reset();
            path.moveTo(0.0f, 0.0f);
            path.lineTo(118.0f, 0.0f);
            float f = 2;
            float f2 = 1624.0f / f;
            path.quadTo(285.6f, f2, 118.0f, 1624.0f);
            path.lineTo(0.0f, 1624.0f);
            path.close();
            Matrix matrix = new Matrix();
            matrix.preTranslate((getBounds().width() - 204.0f) / 2.0f, (getBounds().height() - 1624.0f) / 2.0f);
            matrix.preRotate(180.0f, 204.0f / f, f2);
            matrix.preScale(getBounds().width() / 204.0f, getBounds().height() / 1624.0f, 102.0f, 812.0f);
            this.d.transform(matrix);
            this.c = false;
        }
        canvas.save();
        canvas.translate(this.e, 0.0f);
        canvas.drawPath(this.d, this.a);
        canvas.restore();
    }
}
