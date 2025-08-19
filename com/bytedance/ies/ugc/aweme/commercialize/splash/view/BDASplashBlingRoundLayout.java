package com.bytedance.ies.ugc.aweme.commercialize.splash.view;

import X.C0XNL;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class BDASplashBlingRoundLayout extends RelativeLayout {
    public static final /* synthetic */ int k = 0;
    public Paint a;
    public Paint b;
    public boolean c;
    public Path d;
    public boolean e;
    public float f;
    public Animator g;
    public boolean h;
    public float i;
    public Drawable j;

    public final Animator getBlingAnimatorSet() {
        return this.g;
    }

    public final Drawable getBlingDrawable() {
        return this.j;
    }

    public final float getCornerRadius() {
        return this.i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.g;
        if (animator != null) {
            animator.cancel();
        }
    }

    public final void LIZIZ() {
        Drawable drawable = this.j;
        if (drawable != null && this.e) {
            drawable.setBounds(0, 0, (getHeight() * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight(), getHeight());
            this.e = false;
        }
    }

    public final void setBlingAnimatorSet(Animator animator) {
        this.g = animator;
    }

    private final void setStartColor(int i) {
        Paint paint = this.b;
        if (paint != null) {
            paint.setColor(i);
        }
    }

    public final void setCurrentBlingTranslation(float f) {
        this.f = f;
        invalidate();
    }

    public final void setBlingDrawable(Drawable drawable) {
        this.j = drawable;
        this.e = true;
        invalidate();
    }

    public final void setCornerRadius(float f) {
        this.i = f;
        this.c = true;
        invalidate();
    }

    public final void setButtonColor(int i) {
        setBackgroundDrawable(null);
        if (this.b == null) {
            Paint paint = new Paint(1);
            paint.setStyle(Paint.Style.FILL);
            this.b = paint;
        }
        setStartColor(i);
        this.h = false;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        Drawable drawable = this.j;
        if (drawable != null && !Float.isNaN(this.f)) {
            LIZIZ();
            canvas.save();
            canvas.translate(this.f, 0.0f);
            drawable.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float strokeWidth;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Paint paint = this.a;
        if (paint != null) {
            strokeWidth = paint.getStrokeWidth();
        } else {
            strokeWidth = 0.0f;
        }
        Paint paint2 = this.b;
        if (paint2 != null) {
            LIZ(canvas, paint2, strokeWidth);
        }
        Paint paint3 = this.a;
        if (paint3 != null) {
            LIZ(canvas, paint3, strokeWidth * 0.5f);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.v.BDASplashBlingRoundLayout", "com_bytedance_ies_ugc_aweme_commercialize_splash_view_BDASplashBlingRoundLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.c && this.i > 0.0f) {
            this.c = false;
            Path path = this.d;
            if (path != null) {
                path.reset();
            } else {
                path = new Path();
            }
            float width = getWidth();
            float height = getHeight();
            float f = this.i;
            path.addRoundRect(0.0f, 0.0f, width, height, f, f, Path.Direction.CW);
            this.d = path;
        }
        Path path2 = this.d;
        if (path2 != null && !path2.isEmpty()) {
            canvas.clipPath(path2);
        }
        super.draw(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BDASplashBlingRoundLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = true;
        this.e = true;
        this.f = Float.NaN;
        setWillNotDraw(false);
    }

    public final void LIZJ(float f, int i) {
        if (this.a == null) {
            Paint paint = new Paint(1);
            paint.setStyle(Paint.Style.STROKE);
            this.a = paint;
        }
        Paint paint2 = this.a;
        if (paint2 != null) {
            paint2.setColor(i);
            paint2.setStrokeWidth(f);
        }
        invalidate();
    }

    public final void LIZ(Canvas canvas, Paint paint, float f) {
        RectF rectF = new RectF(f, f, getWidth() - f, getHeight() - f);
        float fMin = Math.min(this.i, Math.min(rectF.width(), rectF.height()) * 0.5f);
        canvas.drawRoundRect(rectF, fMin, fMin, paint);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.c = true;
        this.e = true;
        LIZIZ();
    }
}
