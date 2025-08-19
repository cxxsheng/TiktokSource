package com.ss.android.ugc.aweme.plugin.common.ui;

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
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class PluginCircularProgressView extends View {
    public Paint a;
    public int b;
    public RectF c;
    public boolean d;
    public boolean e;
    public float f;
    public float g;
    public float h;
    public float i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f11655m;
    public int n;
    public float o;
    public ValueAnimator p;
    public AnimatorSet q;
    public float r;

    public int getColor() {
        return this.k;
    }

    public float getMaxProgress() {
        return this.g;
    }

    public float getProgress() {
        return this.f;
    }

    public int getThickness() {
        return this.j;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LIZIZ();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.e) {
            LIZ();
        }
    }

    public final void LIZIZ() {
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.p = null;
        }
        AnimatorSet animatorSet = this.q;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.q = null;
        }
    }

    public final void LIZJ() {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        RectF rectF = this.c;
        int i = this.j;
        int i2 = this.b;
        rectF.set(paddingLeft + i, paddingTop + i, (i2 - paddingLeft) - i, (i2 - paddingTop) - i);
    }

    public final void LIZLLL() {
        this.a.setColor(this.k);
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setStrokeWidth(this.j);
        this.a.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void LIZ() {
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.p.cancel();
        }
        AnimatorSet animatorSet = this.q;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.q.cancel();
        }
        float f = 360.0f;
        if (!this.d) {
            float f2 = this.r;
            this.o = f2;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, f2 + 360.0f);
            this.p = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(this.f11655m);
            this.p.setInterpolator(new DecelerateInterpolator(2.0f));
            this.p.addUpdateListener(new AUListenerS205S0100000_20(this, 70));
            this.p.start();
            return;
        }
        this.h = 15.0f;
        this.q = new AnimatorSet();
        AnimatorSet animatorSet2 = null;
        int i = 0;
        while (true) {
            int i2 = this.n;
            if (i < i2) {
                float f3 = i;
                float f4 = (((i2 - 1) * f) / i2) + 15.0f;
                float f5 = ((f4 - 15.0f) * f3) - 90.0f;
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(15.0f, f4);
                valueAnimatorOfFloat2.setDuration((this.l / this.n) / 2);
                valueAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator(1.0f));
                valueAnimatorOfFloat2.addUpdateListener(new AUListenerS205S0100000_20(this, 71));
                float f6 = this.n;
                float f7 = (0.5f + f3) * 720.0f;
                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat((f3 * 720.0f) / f6, f7 / f6);
                valueAnimatorOfFloat3.setDuration((this.l / this.n) / 2);
                valueAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
                valueAnimatorOfFloat3.addUpdateListener(new AUListenerS205S0100000_20(this, 72));
                ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f5, (f5 + f4) - 15.0f);
                valueAnimatorOfFloat4.setDuration((this.l / this.n) / 2);
                valueAnimatorOfFloat4.setInterpolator(new DecelerateInterpolator(1.0f));
                valueAnimatorOfFloat4.addUpdateListener(new AUListenerS1S0100002_20(this, f4, f5, 2));
                float f8 = this.n;
                ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(f7 / f8, ((f3 + 1.0f) * 720.0f) / f8);
                valueAnimatorOfFloat5.setDuration((this.l / this.n) / 2);
                valueAnimatorOfFloat5.setInterpolator(new LinearInterpolator());
                valueAnimatorOfFloat5.addUpdateListener(new AUListenerS205S0100000_20(this, 73));
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.play(valueAnimatorOfFloat2).with(valueAnimatorOfFloat3);
                animatorSet3.play(valueAnimatorOfFloat4).with(valueAnimatorOfFloat5).after(valueAnimatorOfFloat3);
                AnimatorSet.Builder builderPlay = this.q.play(animatorSet3);
                if (animatorSet2 != null) {
                    builderPlay.after(animatorSet2);
                }
                i++;
                animatorSet2 = animatorSet3;
                f = 360.0f;
            } else {
                TimonTransmit.android_animation_Animator_addListener(this.q, new AnimatorListenerAdapter() { // from class: X.0Wiu
                    public DelegateAnimatorListener _d_p;
                    public boolean a;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        this.a = true;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        if (!this.a) {
                            this.b.LIZ();
                        }
                    }
                });
                this.q.start();
                return;
            }
        }
    }

    public void setMaxProgress(float f) {
        this.g = f;
        invalidate();
    }

    public void setProgress(float f) {
        this.f = f;
        invalidate();
    }

    public void setColor(int i) {
        this.k = i;
        LIZLLL();
        invalidate();
    }

    public void setIndeterminate(boolean z) {
        if (this.d != z) {
            this.d = z;
            LIZ();
        }
    }

    public void setThickness(int i) {
        this.j = i;
        LIZLLL();
        LIZJ();
        invalidate();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        int visibility = getVisibility();
        super.setVisibility(i);
        if (i != visibility) {
            if (i == 0) {
                LIZ();
            } else {
                if (i != 8 && i != 4) {
                    return;
                }
                LIZIZ();
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        isInEditMode();
        float f = (this.f / this.g) * 360.0f;
        if (!this.d) {
            canvas.drawArc(this.c, this.o, f, false, this.a);
        } else {
            canvas.drawArc(this.c, this.o + this.i, this.h, false, this.a);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.com.ui.PluginCircularProgressView", "com_ss_android_ugc_aweme_plugin_common_ui_PluginCircularProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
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

    public PluginCircularProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.cpv_animAutostart, R.attr.__res_0x7f040457, R.attr.__res_0x7f040458, R.attr.__res_0x7f040459, R.attr.__res_0x7f04045a, R.attr.cpv_color, R.attr.cpv_indeterminate, R.attr.cpv_maxProgress, R.attr.__res_0x7f04045e, R.attr.cpv_startAngle, R.attr.cpv_thickness}, 0, 0);
        Resources resources = getResources();
        this.f = typedArrayObtainStyledAttributes.getFloat(8, resources.getInteger(R.integer.__res_0x7f0b00c6));
        this.g = typedArrayObtainStyledAttributes.getFloat(7, resources.getInteger(R.integer.__res_0x7f0b00c5));
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, resources.getDimensionPixelSize(R.dimen.__res_0x7f070931));
        this.d = typedArrayObtainStyledAttributes.getBoolean(6, resources.getBoolean(R.bool.__res_0x7f05000e));
        this.e = typedArrayObtainStyledAttributes.getBoolean(0, resources.getBoolean(R.bool.__res_0x7f05000d));
        float f = typedArrayObtainStyledAttributes.getFloat(9, resources.getInteger(R.integer.__res_0x7f0b00c7));
        this.r = f;
        this.o = f;
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(getContext().getResources(), "colorAccent", "attr", getContext().getPackageName());
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            this.k = typedArrayObtainStyledAttributes.getColor(5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f061599));
        } else if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
            TypedValue typedValue = new TypedValue();
            getContext().getTheme().resolveAttribute(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier, typedValue, true);
            this.k = typedValue.data;
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(new int[]{android.R.attr.colorAccent});
            this.k = typedArrayObtainStyledAttributes2.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f061599));
            typedArrayObtainStyledAttributes2.recycle();
        }
        this.l = typedArrayObtainStyledAttributes.getInteger(1, resources.getInteger(R.integer.__res_0x7f0b00c1));
        this.f11655m = typedArrayObtainStyledAttributes.getInteger(3, resources.getInteger(R.integer.__res_0x7f0b00c3));
        typedArrayObtainStyledAttributes.getInteger(4, resources.getInteger(R.integer.__res_0x7f0b00c4));
        this.n = typedArrayObtainStyledAttributes.getInteger(2, resources.getInteger(R.integer.__res_0x7f0b00c2));
        typedArrayObtainStyledAttributes.recycle();
        this.a = new Paint(1);
        LIZLLL();
        this.c = new RectF();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i >= i2) {
            i = i2;
        }
        this.b = i;
        LIZJ();
    }
}
