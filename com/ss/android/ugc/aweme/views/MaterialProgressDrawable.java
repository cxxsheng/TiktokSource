package com.ss.android.ugc.aweme.views;

import X.C2286431EUs;
import X.C2286441EUt;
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
import com.ss.android.ugc.aweme.views.MaterialProgressDrawable;
import java.util.ArrayList;

/* loaded from: classes46.dex */
public final class MaterialProgressDrawable extends Drawable implements Animatable {
    public static final Interpolator k = new LinearInterpolator();
    public static final FastOutSlowInInterpolator l = new FastOutSlowInInterpolator();

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f13684m = {ViewCompat.MEASURED_STATE_MASK};
    public final ArrayList<Animation> a = new ArrayList<>();
    public final C2286431EUs b;
    public float c;
    public final Resources d;
    public final View e;
    public C2286441EUt f;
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
        C2286431EUs c2286431EUs = this.b;
        if (c2286431EUs.LJIILJJIL) {
            c2286431EUs.LJIILJJIL = false;
            c2286431EUs.LIZ();
        }
        this.b.LIZIZ(0);
        C2286431EUs c2286431EUs2 = this.b;
        c2286431EUs2.LJIIJJI = 0.0f;
        c2286431EUs2.LJIIL = 0.0f;
        c2286431EUs2.LJIILIIL = 0.0f;
        c2286431EUs2.LJ = 0.0f;
        c2286431EUs2.LIZ();
        c2286431EUs2.LJFF = 0.0f;
        c2286431EUs2.LIZ();
        c2286431EUs2.LJI = 0.0f;
        c2286431EUs2.LIZ();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        reset();
        C2286431EUs c2286431EUs = this.b;
        float f = c2286431EUs.LJ;
        c2286431EUs.LJIIJJI = f;
        float f2 = c2286431EUs.LJFF;
        c2286431EUs.LJIIL = f2;
        c2286431EUs.LJIILIIL = c2286431EUs.LJI;
        if (f2 != f) {
            this.j = true;
            setDuration(666L);
            this.e.startAnimation(this.f);
            return;
        }
        c2286431EUs.LIZIZ(0);
        C2286431EUs c2286431EUs2 = this.b;
        c2286431EUs2.LJIIJJI = 0.0f;
        c2286431EUs2.LJIIL = 0.0f;
        c2286431EUs2.LJIILIIL = 0.0f;
        c2286431EUs2.LJ = 0.0f;
        c2286431EUs2.LIZ();
        c2286431EUs2.LJFF = 0.0f;
        c2286431EUs2.LIZ();
        c2286431EUs2.LJI = 0.0f;
        c2286431EUs2.LIZ();
        setDuration(1332L);
        this.e.startAnimation(this.f);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.b.LJIJJ = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        C2286431EUs c2286431EUs = this.b;
        c2286431EUs.LIZIZ.setColorFilter(colorFilter);
        c2286431EUs.LIZ();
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
        C2286431EUs c2286431EUs = this.b;
        RectF rectF = c2286431EUs.LIZ;
        rectF.set(bounds);
        float f = c2286431EUs.LJIIIIZZ;
        rectF.inset(f, f);
        float f2 = c2286431EUs.LJ;
        float f3 = c2286431EUs.LJI;
        float f4 = (f2 + f3) * 360.0f;
        float f5 = ((c2286431EUs.LJFF + f3) * 360.0f) - f4;
        c2286431EUs.LIZIZ.setColor(c2286431EUs.LJJ);
        canvas.drawArc(rectF, f4, f5, false, c2286431EUs.LIZIZ);
        if (c2286431EUs.LJIILJJIL) {
            Path path = c2286431EUs.LJIILL;
            if (path == null) {
                Path path2 = new Path();
                c2286431EUs.LJIILL = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float f6 = (((int) c2286431EUs.LJIIIIZZ) / 2) * c2286431EUs.LJIILLIIL;
            float fCos = (float) ((c2286431EUs.LJIIZILJ * Math.cos(0.0d)) + bounds.exactCenterX());
            float fSin = (float) ((c2286431EUs.LJIIZILJ * Math.sin(0.0d)) + bounds.exactCenterY());
            c2286431EUs.LJIILL.moveTo(0.0f, 0.0f);
            c2286431EUs.LJIILL.lineTo(c2286431EUs.LJIJ * c2286431EUs.LJIILLIIL, 0.0f);
            Path path3 = c2286431EUs.LJIILL;
            float f7 = c2286431EUs.LJIJ;
            float f8 = c2286431EUs.LJIILLIIL;
            path3.lineTo((f7 * f8) / 2.0f, c2286431EUs.LJIJI * f8);
            c2286431EUs.LJIILL.offset(fCos - f6, fSin);
            c2286431EUs.LJIILL.close();
            c2286431EUs.LIZJ.setColor(c2286431EUs.LJJ);
            canvas.rotate((f4 + f5) - 5.0f, bounds.exactCenterX(), bounds.exactCenterY());
            canvas.drawPath(c2286431EUs.LJIILL, c2286431EUs.LIZJ);
        }
        if (c2286431EUs.LJIJJ < 255) {
            c2286431EUs.LJIJJLI.setColor(c2286431EUs.LJIL);
            c2286431EUs.LJIJJLI.setAlpha(255 - c2286431EUs.LJIJJ);
            canvas.drawCircle(bounds.exactCenterX(), bounds.exactCenterY(), bounds.width() / 2, c2286431EUs.LJIJJLI);
        }
        canvas.restoreToCount(iSave);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.1EUv] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.1EUt, android.view.animation.Animation] */
    public MaterialProgressDrawable(Context context, View view) {
        ?? r1 = new Drawable.Callback() { // from class: X.1EUv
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
        final C2286431EUs c2286431EUs = new C2286431EUs(r1);
        this.b = c2286431EUs;
        c2286431EUs.LJIIIZ = f13684m;
        c2286431EUs.LIZIZ(0);
        LIZJ(1);
        ?? r12 = new Animation() { // from class: X.1EUt
            @Override // android.view.animation.Animation
            public final void applyTransformation(float f, Transformation transformation) {
                if (this.b.j) {
                    C2286431EUs c2286431EUs2 = c2286431EUs;
                    MaterialProgressDrawable.LIZIZ(f, c2286431EUs2);
                    float fFloor = (float) (Math.floor(c2286431EUs2.LJIILIIL / 0.8f) + 1.0d);
                    float radians = (float) Math.toRadians(c2286431EUs2.LJII / (c2286431EUs2.LJIIZILJ * 6.283185307179586d));
                    float f2 = c2286431EUs2.LJIIJJI;
                    c2286431EUs2.LJ = f2 + (((c2286431EUs2.LJIIL - radians) - f2) * f);
                    c2286431EUs2.LIZ();
                    c2286431EUs2.LJFF = c2286431EUs2.LJIIL;
                    c2286431EUs2.LIZ();
                    float f3 = c2286431EUs2.LJIILIIL;
                    c2286431EUs2.LJI = f3 + ((fFloor - f3) * f);
                    c2286431EUs2.LIZ();
                    return;
                }
                float radians2 = (float) Math.toRadians(r1.LJII / (c2286431EUs.LJIIZILJ * 6.283185307179586d));
                C2286431EUs c2286431EUs3 = c2286431EUs;
                float f4 = c2286431EUs3.LJIIL;
                float f5 = c2286431EUs3.LJIIJJI;
                float f6 = c2286431EUs3.LJIILIIL;
                this.b.getClass();
                MaterialProgressDrawable.LIZIZ(f, c2286431EUs3);
                if (f <= 0.5f) {
                    float interpolation = f5 + ((0.8f - radians2) * MaterialProgressDrawable.l.getInterpolation(f / 0.5f));
                    C2286431EUs c2286431EUs4 = c2286431EUs;
                    c2286431EUs4.LJ = interpolation;
                    c2286431EUs4.LIZ();
                }
                if (f > 0.5f) {
                    float interpolation2 = f4 + ((0.8f - radians2) * MaterialProgressDrawable.l.getInterpolation((f - 0.5f) / 0.5f));
                    C2286431EUs c2286431EUs5 = c2286431EUs;
                    c2286431EUs5.LJFF = interpolation2;
                    c2286431EUs5.LIZ();
                }
                C2286431EUs c2286431EUs6 = c2286431EUs;
                c2286431EUs6.LJI = f6 + (0.25f * f);
                c2286431EUs6.LIZ();
                MaterialProgressDrawable materialProgressDrawable = this.b;
                materialProgressDrawable.c = (f * 216.0f) + ((materialProgressDrawable.g / 5.0f) * 1080.0f);
                materialProgressDrawable.invalidateSelf();
            }
        };
        r12.setRepeatCount(-1);
        r12.setRepeatMode(1);
        r12.setInterpolator(k);
        r12.setAnimationListener(new Animation.AnimationListener() { // from class: X.1EUu
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                this.b.g = 0.0f;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
                C2286431EUs c2286431EUs2 = c2286431EUs;
                c2286431EUs2.LJIIJJI = c2286431EUs2.LJ;
                c2286431EUs2.LJIIL = c2286431EUs2.LJFF;
                c2286431EUs2.LJIILIIL = c2286431EUs2.LJI;
                c2286431EUs2.LIZIZ((c2286431EUs2.LJIIJ + 1) % c2286431EUs2.LJIIIZ.length);
                C2286431EUs c2286431EUs3 = c2286431EUs;
                c2286431EUs3.LJ = c2286431EUs3.LJFF;
                c2286431EUs3.LIZ();
                MaterialProgressDrawable materialProgressDrawable = this.b;
                if (materialProgressDrawable.j) {
                    materialProgressDrawable.j = false;
                    animation.setDuration(1332L);
                    C2286431EUs c2286431EUs4 = c2286431EUs;
                    if (c2286431EUs4.LJIILJJIL) {
                        c2286431EUs4.LJIILJJIL = false;
                        c2286431EUs4.LIZ();
                        return;
                    }
                    return;
                }
                materialProgressDrawable.g = (materialProgressDrawable.g + 1.0f) % 5.0f;
            }
        });
        this.f = r12;
    }

    public static void LIZIZ(float f, C2286431EUs c2286431EUs) {
        if (f > 0.75f) {
            float f2 = (f - 0.75f) / 0.25f;
            int[] iArr = c2286431EUs.LJIIIZ;
            int i = c2286431EUs.LJIIJ;
            int i2 = iArr[i];
            int i3 = iArr[(i + 1) % iArr.length];
            c2286431EUs.LJJ = ((((i2 >> 24) & 255) + ((int) ((((i3 >> 24) & 255) - r8) * f2))) << 24) | ((((i2 >> 16) & 255) + ((int) ((((i3 >> 16) & 255) - r7) * f2))) << 16) | ((((i2 >> 8) & 255) + ((int) ((((i3 >> 8) & 255) - r6) * f2))) << 8) | ((i2 & 255) + ((int) (f2 * ((i3 & 255) - r4))));
        }
    }

    public final void LIZ(double d, double d2, double d3, double d4, float f, float f2) {
        double dCeil;
        C2286431EUs c2286431EUs = this.b;
        float f3 = this.d.getDisplayMetrics().density;
        double d5 = f3;
        this.h = d * d5;
        this.i = d2 * d5;
        float f4 = ((float) d4) * f3;
        c2286431EUs.LJII = f4;
        c2286431EUs.LIZIZ.setStrokeWidth(f4);
        c2286431EUs.LIZ();
        c2286431EUs.LJIIZILJ = d3 * d5;
        c2286431EUs.LIZIZ(0);
        c2286431EUs.LJIJ = (int) (f * f3);
        c2286431EUs.LJIJI = (int) (f2 * f3);
        float fMin = Math.min((int) this.h, (int) this.i);
        double d6 = c2286431EUs.LJIIZILJ;
        if (d6 > 0.0d && fMin >= 0.0f) {
            dCeil = (fMin / 2.0f) - d6;
        } else {
            dCeil = Math.ceil(c2286431EUs.LJII / 2.0f);
        }
        c2286431EUs.LJIIIIZZ = (float) dCeil;
    }
}
