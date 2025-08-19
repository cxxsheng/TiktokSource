package com.bytedance.android.uicomponent.loading;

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
import com.xiaomi.camera.sdk.BuildConfig;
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
    public int f7317m;
    public int n;
    public int o;
    public float p;
    public AnimatorSet q;

    public int getColor() {
        return this.f7317m;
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

    public final void LIZIZ() {
        this.f = false;
        AnimatorSet animatorSet = this.q;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.q = null;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g = false;
        LIZIZ();
    }

    public final void LIZJ() {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        RectF rectF = this.c;
        int i = this.l;
        int i2 = this.b;
        rectF.set(paddingLeft + i, paddingTop + i, (i2 - paddingLeft) - i, (i2 - paddingTop) - i);
    }

    public final void LIZLLL() {
        this.a.setColor(this.f7317m);
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setStrokeWidth(this.l);
        this.a.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g = true;
        if (this.e || this.f) {
            LIZ();
        }
    }

    public final void LIZ() {
        if (!this.g) {
            this.f = true;
            return;
        }
        this.f = false;
        AnimatorSet animatorSet = this.q;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.q.cancel();
        }
        if (this.d) {
            float f = 15.0f;
            this.j = 15.0f;
            this.q = new AnimatorSet();
            AnimatorSet animatorSet2 = null;
            int i = 0;
            while (true) {
                int i2 = this.o;
                if (i < i2) {
                    float f2 = i;
                    float f3 = (((i2 - 1) * 360.0f) / i2) + f;
                    float f4 = ((f3 - f) * f2) - 90.0f;
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f3);
                    valueAnimatorOfFloat.setDuration((this.n / this.o) / 2);
                    valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.0f));
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS205S0100000_20(this, 119));
                    float f5 = this.o;
                    float f6 = (0.5f + f2) * 720.0f;
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat((f2 * 720.0f) / f5, f6 / f5);
                    valueAnimatorOfFloat2.setDuration((this.n / this.o) / 2);
                    valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                    valueAnimatorOfFloat2.addUpdateListener(new AUListenerS205S0100000_20(this, 120));
                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f4, (f4 + f3) - f);
                    AnimatorSet animatorSet3 = animatorSet2;
                    valueAnimatorOfFloat3.setDuration((this.n / this.o) / 2);
                    valueAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator(1.0f));
                    valueAnimatorOfFloat3.addUpdateListener(new AUListenerS1S0100002_20(this, f3, f4, 4));
                    float f7 = this.o;
                    ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f6 / f7, ((f2 + 1.0f) * 720.0f) / f7);
                    valueAnimatorOfFloat4.setDuration((this.n / this.o) / 2);
                    valueAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
                    valueAnimatorOfFloat4.addUpdateListener(new AUListenerS205S0100000_20(this, BuildConfig.VERSION_CODE));
                    animatorSet2 = new AnimatorSet();
                    animatorSet2.play(valueAnimatorOfFloat).with(valueAnimatorOfFloat2);
                    animatorSet2.play(valueAnimatorOfFloat3).with(valueAnimatorOfFloat4).after(valueAnimatorOfFloat2);
                    AnimatorSet.Builder builderPlay = this.q.play(animatorSet2);
                    if (animatorSet3 != null) {
                        builderPlay.after(animatorSet3);
                    }
                    i++;
                    f = 15.0f;
                } else {
                    TimonTransmit.android_animation_Animator_addListener(this.q, new AnimatorListenerAdapter() { // from class: X.0Wit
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
    }

    public void setMaxProgress(float f) {
        this.i = f;
        invalidate();
    }

    public void setProgress(float f) {
        this.h = f;
        invalidate();
    }

    public void setColor(int i) {
        this.f7317m = i;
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
        this.l = i;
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
        float f = (this.h / this.i) * 360.0f;
        if (!this.d) {
            canvas.drawArc(this.c, this.p, f, false, this.a);
        } else {
            canvas.drawArc(this.c, this.p + this.k, this.j, false, this.a);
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
                CatcherTrace.reportThrowable(e, "c.b.a.uic.loa5.CircularProgressView", "com_bytedance_android_uicomponent_loading_CircularProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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

    public CircularProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040174, R.attr.__res_0x7f040178, R.attr.cpv_animAutostart, R.attr.__res_0x7f040457, R.attr.__res_0x7f040458, R.attr.__res_0x7f040459, R.attr.__res_0x7f04045a, R.attr.cpv_color, R.attr.cpv_indeterminate, R.attr.cpv_maxProgress, R.attr.__res_0x7f04045e, R.attr.cpv_startAngle, R.attr.cpv_thickness, R.attr.__res_0x7f040a2e, R.attr.__res_0x7f040a2f, R.attr.__res_0x7f040a30, R.attr.__res_0x7f040a31, R.attr.__res_0x7f040a32, R.attr.__res_0x7f040a33, R.attr.__res_0x7f040a35}, 0, 0);
        Resources resources = getResources();
        this.h = typedArrayObtainStyledAttributes.getFloat(10, resources.getInteger(R.integer.cpv_default_progress));
        this.i = typedArrayObtainStyledAttributes.getFloat(9, resources.getInteger(R.integer.cpv_default_max_progress));
        this.l = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, resources.getDimensionPixelSize(R.dimen.cpv_default_thickness));
        this.d = typedArrayObtainStyledAttributes.getBoolean(8, resources.getBoolean(R.bool.cpv_default_is_indeterminate));
        this.e = typedArrayObtainStyledAttributes.getBoolean(2, resources.getBoolean(R.bool.cpv_default_anim_autostart));
        this.p = typedArrayObtainStyledAttributes.getFloat(11, resources.getInteger(R.integer.cpv_default_start_angle));
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(getContext().getResources(), "colorAccent", "attr", getContext().getPackageName());
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            this.f7317m = typedArrayObtainStyledAttributes.getColor(7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f0623da));
        } else if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
            TypedValue typedValue = new TypedValue();
            getContext().getTheme().resolveAttribute(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier, typedValue, true);
            this.f7317m = typedValue.data;
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(new int[]{android.R.attr.colorAccent});
            this.f7317m = typedArrayObtainStyledAttributes2.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f0623da));
            typedArrayObtainStyledAttributes2.recycle();
        }
        this.n = typedArrayObtainStyledAttributes.getInteger(3, resources.getInteger(R.integer.cpv_default_anim_duration));
        typedArrayObtainStyledAttributes.getInteger(5, resources.getInteger(R.integer.cpv_default_anim_swoop_duration));
        typedArrayObtainStyledAttributes.getInteger(6, resources.getInteger(R.integer.cpv_default_anim_sync_duration));
        this.o = typedArrayObtainStyledAttributes.getInteger(4, resources.getInteger(R.integer.cpv_default_anim_steps));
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
