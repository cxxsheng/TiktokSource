package com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget;

import X.C1EV5;
import X.C1EV6;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.Transformation;
import androidx.core.view.ViewCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.MaterialProgressDrawable;
import java.util.ArrayList;

/* loaded from: classes46.dex */
public final class MaterialProgressDrawable extends Drawable implements Animatable {
    public static final Interpolator k = new LinearInterpolator();
    public static final FastOutSlowInInterpolator l = new FastOutSlowInInterpolator();

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f8660m = {ViewCompat.MEASURED_STATE_MASK};
    public final ArrayList<Animation> a = new ArrayList<>();
    public final C1EV5 b;
    public float c;
    public final Resources d;
    public final View e;
    public C1EV6 f;
    public float g;
    public double h;
    public double i;
    public boolean j;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return (int) this.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.b.LJIJJ;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        ArrayList<Animation> arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Animation animation = arrayList.get(i);
            if (animation.hasStarted() && !animation.hasEnded()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.e.clearAnimation();
        this.c = 0.0f;
        invalidateSelf();
        C1EV5 c1ev5 = this.b;
        if (c1ev5.LJIILJJIL) {
            c1ev5.LJIILJJIL = false;
            c1ev5.LIZ();
        }
        this.b.LIZIZ(0);
        C1EV5 c1ev52 = this.b;
        c1ev52.LJIIJJI = 0.0f;
        c1ev52.LJIIL = 0.0f;
        c1ev52.LJIILIIL = 0.0f;
        c1ev52.LJ = 0.0f;
        c1ev52.LIZ();
        c1ev52.LJFF = 0.0f;
        c1ev52.LIZ();
        c1ev52.LJI = 0.0f;
        c1ev52.LIZ();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        reset();
        C1EV5 c1ev5 = this.b;
        float f = c1ev5.LJ;
        c1ev5.LJIIJJI = f;
        float f2 = c1ev5.LJFF;
        c1ev5.LJIIL = f2;
        c1ev5.LJIILIIL = c1ev5.LJI;
        if (f2 != f) {
            this.j = true;
            setDuration(666L);
            this.e.startAnimation(this.f);
            return;
        }
        c1ev5.LIZIZ(0);
        C1EV5 c1ev52 = this.b;
        c1ev52.LJIIJJI = 0.0f;
        c1ev52.LJIIL = 0.0f;
        c1ev52.LJIILIIL = 0.0f;
        c1ev52.LJ = 0.0f;
        c1ev52.LIZ();
        c1ev52.LJFF = 0.0f;
        c1ev52.LIZ();
        c1ev52.LJI = 0.0f;
        c1ev52.LIZ();
        setDuration(1332L);
        this.e.startAnimation(this.f);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.b.LJIJJ = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        C1EV5 c1ev5 = this.b;
        c1ev5.LIZIZ.setColorFilter(colorFilter);
        c1ev5.LIZ();
    }

    public final void LIZJ(int i) {
        if (i == 0) {
            LIZ(56.0d, 56.0d, 12.5d, 3.0d, 12.0f, 6.0f);
        } else {
            LIZ(40.0d, 40.0d, 8.75d, 2.5d, 10.0f, 5.0f);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int iSave = canvas.save();
        canvas.rotate(this.c, bounds.exactCenterX(), bounds.exactCenterY());
        C1EV5 c1ev5 = this.b;
        RectF rectF = c1ev5.LIZ;
        rectF.set(bounds);
        float f = c1ev5.LJIIIIZZ;
        rectF.inset(f, f);
        float f2 = c1ev5.LJ;
        float f3 = c1ev5.LJI;
        float f4 = (f2 + f3) * 360.0f;
        float f5 = ((c1ev5.LJFF + f3) * 360.0f) - f4;
        c1ev5.LIZIZ.setColor(c1ev5.LJJ);
        canvas.drawArc(rectF, f4, f5, false, c1ev5.LIZIZ);
        if (c1ev5.LJIILJJIL) {
            Path path = c1ev5.LJIILL;
            if (path == null) {
                Path path2 = new Path();
                c1ev5.LJIILL = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float f6 = (((int) c1ev5.LJIIIIZZ) / 2) * c1ev5.LJIILLIIL;
            float fCos = (float) ((c1ev5.LJIIZILJ * Math.cos(0.0d)) + bounds.exactCenterX());
            float fSin = (float) ((c1ev5.LJIIZILJ * Math.sin(0.0d)) + bounds.exactCenterY());
            c1ev5.LJIILL.moveTo(0.0f, 0.0f);
            c1ev5.LJIILL.lineTo(c1ev5.LJIJ * c1ev5.LJIILLIIL, 0.0f);
            Path path3 = c1ev5.LJIILL;
            float f7 = c1ev5.LJIJ;
            float f8 = c1ev5.LJIILLIIL;
            path3.lineTo((f7 * f8) / 2.0f, c1ev5.LJIJI * f8);
            c1ev5.LJIILL.offset(fCos - f6, fSin);
            c1ev5.LJIILL.close();
            c1ev5.LIZJ.setColor(c1ev5.LJJ);
            canvas.rotate((f4 + f5) - 5.0f, bounds.exactCenterX(), bounds.exactCenterY());
            canvas.drawPath(c1ev5.LJIILL, c1ev5.LIZJ);
        }
        if (c1ev5.LJIJJ < 255) {
            c1ev5.LJIJJLI.setColor(c1ev5.LJIL);
            c1ev5.LJIJJLI.setAlpha(255 - c1ev5.LJIJJ);
            canvas.drawCircle(bounds.exactCenterX(), bounds.exactCenterY(), bounds.width() / 2, c1ev5.LJIJJLI);
        }
        canvas.restoreToCount(iSave);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.1EV8] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.1EV6, android.view.animation.Animation] */
    public MaterialProgressDrawable(Context context, View view) {
        ?? r1 = new Drawable.Callback() { // from class: X.1EV8
            @Override // android.graphics.drawable.Drawable.Callback
            public final void invalidateDrawable(Drawable drawable) {
                this.a.invalidateSelf();
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
                this.a.unscheduleSelf(runnable);
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
                this.a.scheduleSelf(runnable, j);
            }
        };
        this.e = view;
        this.d = context.getResources();
        final C1EV5 c1ev5 = new C1EV5(r1);
        this.b = c1ev5;
        c1ev5.LJIIIZ = f8660m;
        c1ev5.LIZIZ(0);
        LIZJ(1);
        ?? r12 = new Animation() { // from class: X.1EV6
            @Override // android.view.animation.Animation
            public final void applyTransformation(float f, Transformation transformation) {
                if (this.b.j) {
                    C1EV5 c1ev52 = c1ev5;
                    MaterialProgressDrawable.LIZIZ(f, c1ev52);
                    float fFloor = (float) (Math.floor(c1ev52.LJIILIIL / 0.8f) + 1.0d);
                    float radians = (float) Math.toRadians(c1ev52.LJII / (c1ev52.LJIIZILJ * 6.283185307179586d));
                    float f2 = c1ev52.LJIIJJI;
                    c1ev52.LJ = f2 + (((c1ev52.LJIIL - radians) - f2) * f);
                    c1ev52.LIZ();
                    c1ev52.LJFF = c1ev52.LJIIL;
                    c1ev52.LIZ();
                    float f3 = c1ev52.LJIILIIL;
                    c1ev52.LJI = f3 + ((fFloor - f3) * f);
                    c1ev52.LIZ();
                    return;
                }
                float radians2 = (float) Math.toRadians(r1.LJII / (c1ev5.LJIIZILJ * 6.283185307179586d));
                C1EV5 c1ev53 = c1ev5;
                float f4 = c1ev53.LJIIL;
                float f5 = c1ev53.LJIIJJI;
                float f6 = c1ev53.LJIILIIL;
                this.b.getClass();
                MaterialProgressDrawable.LIZIZ(f, c1ev53);
                if (f <= 0.5f) {
                    float interpolation = f5 + ((0.8f - radians2) * MaterialProgressDrawable.l.getInterpolation(f / 0.5f));
                    C1EV5 c1ev54 = c1ev5;
                    c1ev54.LJ = interpolation;
                    c1ev54.LIZ();
                }
                if (f > 0.5f) {
                    float interpolation2 = f4 + ((0.8f - radians2) * MaterialProgressDrawable.l.getInterpolation((f - 0.5f) / 0.5f));
                    C1EV5 c1ev55 = c1ev5;
                    c1ev55.LJFF = interpolation2;
                    c1ev55.LIZ();
                }
                C1EV5 c1ev56 = c1ev5;
                c1ev56.LJI = f6 + (0.25f * f);
                c1ev56.LIZ();
                MaterialProgressDrawable materialProgressDrawable = this.b;
                materialProgressDrawable.c = (f * 216.0f) + ((materialProgressDrawable.g / 5.0f) * 1080.0f);
                materialProgressDrawable.invalidateSelf();
            }
        };
        r12.setRepeatCount(-1);
        r12.setRepeatMode(1);
        r12.setInterpolator(k);
        r12.setAnimationListener(new Animation.AnimationListener() { // from class: X.1EV7
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                this.b.g = 0.0f;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
                C1EV5 c1ev52 = c1ev5;
                c1ev52.LJIIJJI = c1ev52.LJ;
                c1ev52.LJIIL = c1ev52.LJFF;
                c1ev52.LJIILIIL = c1ev52.LJI;
                c1ev52.LIZIZ((c1ev52.LJIIJ + 1) % c1ev52.LJIIIZ.length);
                C1EV5 c1ev53 = c1ev5;
                c1ev53.LJ = c1ev53.LJFF;
                c1ev53.LIZ();
                MaterialProgressDrawable materialProgressDrawable = this.b;
                if (materialProgressDrawable.j) {
                    materialProgressDrawable.j = false;
                    animation.setDuration(1332L);
                    C1EV5 c1ev54 = c1ev5;
                    if (c1ev54.LJIILJJIL) {
                        c1ev54.LJIILJJIL = false;
                        c1ev54.LIZ();
                        return;
                    }
                    return;
                }
                materialProgressDrawable.g = (materialProgressDrawable.g + 1.0f) % 5.0f;
            }
        });
        this.f = r12;
    }

    public static void LIZIZ(float f, C1EV5 c1ev5) {
        if (f > 0.75f) {
            float f2 = (f - 0.75f) / 0.25f;
            int[] iArr = c1ev5.LJIIIZ;
            int i = c1ev5.LJIIJ;
            int i2 = iArr[i];
            int i3 = iArr[(i + 1) % iArr.length];
            c1ev5.LJJ = ((((i2 >> 24) & 255) + ((int) ((((i3 >> 24) & 255) - r8) * f2))) << 24) | ((((i2 >> 16) & 255) + ((int) ((((i3 >> 16) & 255) - r7) * f2))) << 16) | ((((i2 >> 8) & 255) + ((int) ((((i3 >> 8) & 255) - r6) * f2))) << 8) | ((i2 & 255) + ((int) (f2 * ((i3 & 255) - r4))));
        }
    }

    public final void LIZ(double d, double d2, double d3, double d4, float f, float f2) {
        double dCeil;
        C1EV5 c1ev5 = this.b;
        float f3 = this.d.getDisplayMetrics().density;
        double d5 = f3;
        this.h = d * d5;
        this.i = d2 * d5;
        float f4 = ((float) d4) * f3;
        c1ev5.LJII = f4;
        c1ev5.LIZIZ.setStrokeWidth(f4);
        c1ev5.LIZ();
        c1ev5.LJIIZILJ = d3 * d5;
        c1ev5.LIZIZ(0);
        c1ev5.LJIJ = (int) (f * f3);
        c1ev5.LJIJI = (int) (f2 * f3);
        float fMin = Math.min((int) this.h, (int) this.i);
        double d6 = c1ev5.LJIIZILJ;
        if (d6 > 0.0d && fMin >= 0.0f) {
            dCeil = (fMin / 2.0f) - d6;
        } else {
            dCeil = Math.ceil(c1ev5.LJII / 2.0f);
        }
        c1ev5.LJIIIIZZ = (float) dCeil;
    }
}
