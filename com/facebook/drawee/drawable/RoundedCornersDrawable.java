package com.facebook.drawee.drawable;

import X.C1892330zEa;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.common.internal.Preconditions;
import java.util.Arrays;

/* loaded from: classes32.dex */
public final class RoundedCornersDrawable extends ForwardingDrawable implements Rounded {
    public final Type a;
    public final RectF b;
    public RectF c;
    public Matrix d;
    public final float[] e;
    public final float[] f;
    public final Paint g;
    public boolean h;
    public float i;
    public int j;
    public int k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8164m;
    public final Path n;
    public final Path o;
    public final RectF p;

    public enum Type {
        OVERLAY_COLOR,
        CLIPPING
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final int getBorderColor() {
        return this.j;
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final float getBorderWidth() {
        return this.i;
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final float getPadding() {
        return this.l;
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final float[] getRadii() {
        return this.e;
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final boolean getScaleDownInsideBorders() {
        return this.f8164m;
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final boolean isCircle() {
        return this.h;
    }

    public final void LIZ() {
        float[] fArr;
        this.n.reset();
        this.o.reset();
        this.p.set(getBounds());
        RectF rectF = this.p;
        float f = this.l;
        rectF.inset(f, f);
        this.n.addRect(this.p, Path.Direction.CW);
        if (this.h) {
            this.n.addCircle(this.p.centerX(), this.p.centerY(), Math.min(this.p.width(), this.p.height()) / 2.0f, Path.Direction.CW);
        } else {
            this.n.addRoundRect(this.p, this.e, Path.Direction.CW);
        }
        RectF rectF2 = this.p;
        float f2 = this.l;
        rectF2.inset(-f2, -f2);
        RectF rectF3 = this.p;
        float f3 = this.i;
        rectF3.inset(f3 / 2.0f, f3 / 2.0f);
        if (this.h) {
            this.o.addCircle(this.p.centerX(), this.p.centerY(), Math.min(this.p.width(), this.p.height()) / 2.0f, Path.Direction.CW);
        } else {
            int i = 0;
            while (true) {
                fArr = this.f;
                if (i >= fArr.length) {
                    break;
                }
                fArr[i] = (this.e[i] + this.l) - (this.i / 2.0f);
                i++;
            }
            this.o.addRoundRect(this.p, fArr, Path.Direction.CW);
        }
        RectF rectF4 = this.p;
        float f4 = this.i;
        rectF4.inset((-f4) / 2.0f, (-f4) / 2.0f);
    }

    @Override // com.facebook.drawee.drawable.ForwardingDrawable, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        LIZ();
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final void setCircle(boolean z) {
        this.h = z;
        LIZ();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final void setPadding(float f) {
        this.l = f;
        LIZ();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final void setRadius(float f) {
        Arrays.fill(this.e, f);
        LIZ();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final void setScaleDownInsideBorders(boolean z) {
        this.f8164m = z;
        LIZ();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final void setRadii(float[] fArr) {
        boolean z;
        if (fArr == null) {
            Arrays.fill(this.e, 0.0f);
        } else {
            if (fArr.length == 8) {
                z = true;
            } else {
                z = false;
            }
            Preconditions.checkArgument(z, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.e, 0, 8);
        }
        LIZ();
        invalidateSelf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundedCornersDrawable(Drawable drawable) {
        super(drawable);
        Preconditions.checkNotNull(drawable);
        this.a = Type.OVERLAY_COLOR;
        this.b = new RectF();
        this.e = new float[8];
        this.f = new float[8];
        this.g = new Paint(1);
        this.h = false;
        this.i = 0.0f;
        this.j = 0;
        this.k = 0;
        this.l = 0.0f;
        this.f8164m = false;
        this.n = new Path();
        this.o = new Path();
        this.p = new RectF();
    }

    @Override // com.facebook.drawee.drawable.ForwardingDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.b.set(getBounds());
        int i = C1892330zEa.LIZ[this.a.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (this.f8164m) {
                    RectF rectF = this.c;
                    if (rectF == null) {
                        this.c = new RectF(this.b);
                        this.d = new Matrix();
                    } else {
                        rectF.set(this.b);
                    }
                    RectF rectF2 = this.c;
                    float f = this.i;
                    rectF2.inset(f, f);
                    this.d.setRectToRect(this.b, this.c, Matrix.ScaleToFit.FILL);
                    int iSave = canvas.save();
                    canvas.clipRect(this.b);
                    canvas.concat(this.d);
                    super.draw(canvas);
                    canvas.restoreToCount(iSave);
                } else {
                    super.draw(canvas);
                }
                this.g.setStyle(Paint.Style.FILL);
                this.g.setColor(this.k);
                this.g.setStrokeWidth(0.0f);
                this.n.setFillType(Path.FillType.EVEN_ODD);
                canvas.drawPath(this.n, this.g);
                if (this.h) {
                    float fWidth = ((this.b.width() - this.b.height()) + this.i) / 2.0f;
                    float fHeight = ((this.b.height() - this.b.width()) + this.i) / 2.0f;
                    if (fWidth > 0.0f) {
                        RectF rectF3 = this.b;
                        float f2 = rectF3.left;
                        canvas.drawRect(f2, rectF3.top, f2 + fWidth, rectF3.bottom, this.g);
                        RectF rectF4 = this.b;
                        float f3 = rectF4.right;
                        canvas.drawRect(f3 - fWidth, rectF4.top, f3, rectF4.bottom, this.g);
                    }
                    if (fHeight > 0.0f) {
                        RectF rectF5 = this.b;
                        float f4 = rectF5.left;
                        float f5 = rectF5.top;
                        canvas.drawRect(f4, f5, rectF5.right, f5 + fHeight, this.g);
                        RectF rectF6 = this.b;
                        float f6 = rectF6.left;
                        float f7 = rectF6.bottom;
                        canvas.drawRect(f6, f7 - fHeight, rectF6.right, f7, this.g);
                    }
                }
            }
        } else {
            int iSave2 = canvas.save();
            this.n.setFillType(Path.FillType.EVEN_ODD);
            canvas.clipPath(this.n);
            super.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        if (this.j != 0) {
            this.g.setStyle(Paint.Style.STROKE);
            this.g.setColor(this.j);
            this.g.setStrokeWidth(this.i);
            this.n.setFillType(Path.FillType.EVEN_ODD);
            canvas.drawPath(this.o, this.g);
        }
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final void setBorder(int i, float f) {
        this.j = i;
        this.i = f;
        LIZ();
        invalidateSelf();
    }
}
