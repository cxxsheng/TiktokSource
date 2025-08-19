package com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ui;

import Y.AUListenerS217S0100000_33;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class DynamicArcRectangleDrawable extends Drawable {
    public final Paint LIZ;
    public final Path LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public float LJ;
    public ValueAnimator LJFF;
    public int LJI;
    public final long LJII;
    public final AccelerateDecelerateInterpolator LJIIIIZZ;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public DynamicArcRectangleDrawable() {
        Paint paint = new Paint(1);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161616"));
        paint.setStyle(Paint.Style.FILL);
        this.LIZ = paint;
        this.LIZIZ = new Path();
        this.LJII = 200L;
        this.LJIIIIZZ = new AccelerateDecelerateInterpolator();
    }

    public final void LIZ() {
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        if (bounds.isEmpty()) {
            return;
        }
        float f = bounds.left;
        float f2 = bounds.right;
        float f3 = bounds.bottom;
        float f4 = f3 - this.LJ;
        this.LIZIZ.reset();
        Path path = this.LIZIZ;
        path.moveTo(f, f3);
        path.lineTo(f, f4);
        float f5 = this.LIZJ;
        if (f5 > 0.0f) {
            path.quadTo((f + f2) / 2, f4 - f5, f2, f4);
        } else {
            path.lineTo(f2, f4);
        }
        path.lineTo(f2, f3);
        path.close();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.LIZ.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.LIZ.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.drawPath(this.LIZIZ, this.LIZ);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        if (this.LJ == 0.0f) {
            this.LJ = bounds.height() * 0.8f;
        }
        if (this.LIZLLL == 0.0f) {
            this.LIZLLL = bounds.height() * 0.6f;
        }
        LIZ();
    }

    public final void LIZIZ(float f, float f2) {
        ValueAnimator valueAnimator = this.LJFF;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(this.LJII);
        valueAnimatorOfFloat.setInterpolator(this.LJIIIIZZ);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS217S0100000_33(this, 12));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0tWN
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                this.a.LJI = 0;
            }
        });
        valueAnimatorOfFloat.start();
        this.LJFF = valueAnimatorOfFloat;
    }
}
