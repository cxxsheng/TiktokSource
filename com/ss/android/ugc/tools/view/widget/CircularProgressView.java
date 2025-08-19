package com.ss.android.ugc.tools.view.widget;

import X.C0XNL;
import Y.AUListenerS1S0100002_20;
import Y.AUListenerS205S0100000_20;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class CircularProgressView extends View {
    public Paint a;
    public int b;
    public RectF c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public float h;
    public float i;
    public float j;
    public float k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f14104m;
    public int n;
    public int o;
    public int p;
    public float q;
    public ValueAnimator r;
    public AnimatorSet s;

    /* renamed from: t, reason: collision with root package name */
    public float f14105t;

    public int getColor() {
        return this.f14104m;
    }

    public float getMaxProgress() {
        return this.i;
    }

    public float getProgress() {
        return this.h;
    }

    public int getThickness() {
        return this.l;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g = false;
        LIZJ();
    }

    public final void LIZJ() {
        this.f = false;
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r = null;
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.s = null;
        }
    }

    public final void LIZLLL() {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        RectF rectF = this.c;
        int i = this.l;
        int i2 = this.b;
        rectF.set(paddingLeft + i, paddingTop + i, (i2 - paddingLeft) - i, (i2 - paddingTop) - i);
    }

    public final void LJ() {
        this.a.setColor(this.f14104m);
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setStrokeWidth(this.l);
        this.a.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g = true;
        if (this.e || this.f) {
            LIZIZ();
        }
    }

    public final void LIZIZ() {
        if (!this.g) {
            this.f = true;
            return;
        }
        this.f = false;
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.r.cancel();
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.s.cancel();
        }
        float f = 360.0f;
        if (!this.d) {
            float f2 = this.f14105t;
            this.q = f2;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, f2 + 360.0f);
            this.r = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(this.o);
            this.r.setInterpolator(new DecelerateInterpolator(2.0f));
            this.r.addUpdateListener(new AUListenerS205S0100000_20(this, 111));
            this.r.start();
            return;
        }
        this.j = 15.0f;
        this.s = new AnimatorSet();
        AnimatorSet animatorSet2 = null;
        int i = 0;
        while (true) {
            int i2 = this.p;
            if (i < i2) {
                float f3 = i;
                float f4 = (((i2 - 1) * f) / i2) + 15.0f;
                float f5 = ((f4 - 15.0f) * f3) - 90.0f;
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(15.0f, f4);
                valueAnimatorOfFloat2.setDuration((this.n / this.p) / 2);
                valueAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator(1.0f));
                valueAnimatorOfFloat2.addUpdateListener(new AUListenerS205S0100000_20(this, 113));
                float f6 = this.p;
                float f7 = (0.5f + f3) * 720.0f;
                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat((f3 * 720.0f) / f6, f7 / f6);
                valueAnimatorOfFloat3.setDuration((this.n / this.p) / 2);
                valueAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
                valueAnimatorOfFloat3.addUpdateListener(new AUListenerS205S0100000_20(this, 114));
                ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f5, (f5 + f4) - 15.0f);
                valueAnimatorOfFloat4.setDuration((this.n / this.p) / 2);
                valueAnimatorOfFloat4.setInterpolator(new DecelerateInterpolator(1.0f));
                valueAnimatorOfFloat4.addUpdateListener(new AUListenerS1S0100002_20(this, f4, f5, 3));
                float f8 = this.p;
                ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(f7 / f8, ((f3 + 1.0f) * 720.0f) / f8);
                valueAnimatorOfFloat5.setDuration((this.n / this.p) / 2);
                valueAnimatorOfFloat5.setInterpolator(new LinearInterpolator());
                valueAnimatorOfFloat5.addUpdateListener(new AUListenerS205S0100000_20(this, 115));
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.play(valueAnimatorOfFloat2).with(valueAnimatorOfFloat3);
                animatorSet3.play(valueAnimatorOfFloat4).with(valueAnimatorOfFloat5).after(valueAnimatorOfFloat3);
                AnimatorSet.Builder builderPlay = this.s.play(animatorSet3);
                if (animatorSet2 != null) {
                    builderPlay.after(animatorSet2);
                }
                i++;
                animatorSet2 = animatorSet3;
                f = 360.0f;
            } else {
                TimonTransmit.android_animation_Animator_addListener(this.s, new AnimatorListenerAdapter() { // from class: X.0Wiw
                    public DelegateAnimatorListener _d_p;
                    public boolean a;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        this.a = true;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        if (!this.a) {
                            this.b.LIZIZ();
                        }
                    }
                });
                this.s.start();
                return;
            }
        }
    }

    public void setAnimSwoopDuration(int i) {
        this.o = i;
    }

    public void setMaxProgress(float f) {
        this.i = f;
        invalidate();
    }

    public CircularProgressView(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        LIZ(null);
    }

    public void setColor(int i) {
        this.f14104m = i;
        LJ();
        invalidate();
    }

    public void setIndeterminate(boolean z) {
        if (this.d != z) {
            this.d = z;
            LIZIZ();
        }
    }

    public void setProgress(float f) {
        if (this.h == f) {
            return;
        }
        this.h = f;
        invalidate();
    }

    public void setThickness(int i) {
        this.l = i;
        LJ();
        LIZLLL();
        invalidate();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        int visibility = getVisibility();
        super.setVisibility(i);
        if (i != visibility) {
            if (i == 0) {
                LIZIZ();
            } else {
                if (i != 8 && i != 4) {
                    return;
                }
                LIZJ();
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        isInEditMode();
        float f = (this.h / this.i) * 360.0f;
        if (!this.d) {
            canvas.drawArc(this.c, this.q, f, false, this.a);
        } else {
            canvas.drawArc(this.c, this.q + this.k, this.j, false, this.a);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.w.CircularProgressView", "com_ss_android_ugc_tools_view_widget_CircularProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040174, R.attr.__res_0x7f040178, R.attr.cpv_animAutostart, R.attr.__res_0x7f040457, R.attr.__res_0x7f040458, R.attr.__res_0x7f040459, R.attr.__res_0x7f04045a, R.attr.cpv_color, R.attr.cpv_indeterminate, R.attr.cpv_maxProgress, R.attr.__res_0x7f04045e, R.attr.cpv_startAngle, R.attr.cpv_thickness, R.attr.__res_0x7f040a2e, R.attr.__res_0x7f040a2f, R.attr.__res_0x7f040a30, R.attr.__res_0x7f040a31, R.attr.__res_0x7f040a32, R.attr.__res_0x7f040a33, R.attr.__res_0x7f040a35}, 0, 0);
        Resources resources = getResources();
        this.h = typedArrayObtainStyledAttributes.getFloat(10, resources.getInteger(R.integer.cpv_default_progress));
        this.i = typedArrayObtainStyledAttributes.getFloat(9, resources.getInteger(R.integer.cpv_default_max_progress));
        this.l = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, resources.getDimensionPixelSize(R.dimen.cpv_default_thickness));
        this.d = typedArrayObtainStyledAttributes.getBoolean(8, resources.getBoolean(R.bool.cpv_default_is_indeterminate));
        this.e = typedArrayObtainStyledAttributes.getBoolean(2, resources.getBoolean(R.bool.cpv_default_anim_autostart));
        float f = typedArrayObtainStyledAttributes.getFloat(11, resources.getInteger(R.integer.cpv_default_start_angle));
        this.f14105t = f;
        this.q = f;
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(getContext().getResources(), "colorAccent", "attr", getContext().getPackageName());
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            this.f14104m = typedArrayObtainStyledAttributes.getColor(7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.cpv_default_color));
        } else if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
            TypedValue typedValue = new TypedValue();
            getContext().getTheme().resolveAttribute(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier, typedValue, true);
            this.f14104m = typedValue.data;
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(new int[]{android.R.attr.colorAccent});
            this.f14104m = typedArrayObtainStyledAttributes2.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.cpv_default_color));
            typedArrayObtainStyledAttributes2.recycle();
        }
        this.n = typedArrayObtainStyledAttributes.getInteger(3, resources.getInteger(R.integer.cpv_default_anim_duration));
        this.o = typedArrayObtainStyledAttributes.getInteger(5, resources.getInteger(R.integer.cpv_default_anim_swoop_duration));
        typedArrayObtainStyledAttributes.getInteger(6, resources.getInteger(R.integer.cpv_default_anim_sync_duration));
        this.p = typedArrayObtainStyledAttributes.getInteger(4, resources.getInteger(R.integer.cpv_default_anim_steps));
        typedArrayObtainStyledAttributes.recycle();
        this.a = new Paint(1);
        LJ();
        this.c = new RectF();
    }

    public CircularProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LIZ(attributeSet);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int measuredWidth = getMeasuredWidth() - paddingLeft;
        int measuredHeight = getMeasuredHeight() - paddingTop;
        if (measuredWidth >= measuredHeight) {
            measuredWidth = measuredHeight;
        }
        this.b = measuredWidth;
        setMeasuredDimension(paddingLeft + measuredWidth, measuredWidth + paddingTop);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i >= i2) {
            i = i2;
        }
        this.b = i;
        LIZLLL();
    }
}
