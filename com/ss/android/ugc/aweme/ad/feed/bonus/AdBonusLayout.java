package com.ss.android.ugc.aweme.ad.feed.bonus;

import X.C0XNL;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class AdBonusLayout extends LinearLayout {
    public boolean a;
    public Path b;
    public boolean c;
    public float d;
    public Animator e;
    public boolean f;
    public float g;
    public Drawable h;

    public final Drawable getBlingDrawable() {
        return this.h;
    }

    public final float getCornerRadius() {
        return this.g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.e;
        if (animator != null) {
            animator.cancel();
        }
        this.f = false;
    }

    public final void LIZIZ() {
        Drawable drawable = this.h;
        if (drawable != null && this.c) {
            drawable.setBounds(0, 0, (getHeight() * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight(), getHeight());
            this.c = false;
        }
    }

    public final void LIZ() {
        Drawable drawable = this.h;
        if (drawable != null && getWidth() > 0 && drawable.getBounds().width() > 0) {
            Animator animator = this.e;
            if ((animator != null && animator.isStarted()) || this.f) {
                return;
            }
            this.f = true;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-drawable.getBounds().width(), getWidth());
            valueAnimatorOfFloat.setDuration(1600L);
            valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.32f, 0.94f, 0.6f, 1.0f));
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) this, 93));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.04Dv
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    this.a.setCurrentBlingTranslation(Float.NaN);
                }
            });
            this.e = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
        }
    }

    public final void setCurrentBlingTranslation(float f) {
        this.d = f;
        invalidate();
    }

    public final void setBlingDrawable(Drawable drawable) {
        this.h = drawable;
        this.c = true;
        invalidate();
    }

    public final void setCornerRadius(float f) {
        this.g = f;
        this.a = true;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        Drawable drawable = this.h;
        if (drawable != null && !Float.isNaN(this.d)) {
            LIZIZ();
            canvas.save();
            canvas.translate(this.d, 0.0f);
            drawable.draw(canvas);
            canvas.restore();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.bonus.AdBonusLayout", "com_ss_android_ugc_aweme_ad_feed_bonus_AdBonusLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.a && this.g > 0.0f) {
            this.a = false;
            Path path = this.b;
            if (path != null) {
                path.reset();
            } else {
                path = new Path();
            }
            float width = getWidth();
            float height = getHeight();
            float f = this.g;
            path.addRoundRect(0.0f, 0.0f, width, height, f, f, Path.Direction.CW);
            this.b = path;
        }
        Path path2 = this.b;
        if (path2 != null && !path2.isEmpty()) {
            canvas.clipPath(path2);
        }
        super.draw(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdBonusLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.c = true;
        this.d = Float.NaN;
        setWillNotDraw(false);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a = true;
        this.c = true;
        LIZIZ();
    }
}
