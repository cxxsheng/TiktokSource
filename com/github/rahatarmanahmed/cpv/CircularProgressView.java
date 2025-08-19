package com.github.rahatarmanahmed.cpv;

import X.C0XNL;
import X.InterfaceC835300Wiz;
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
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class CircularProgressView extends View {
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
    public int f8168m;
    public int n;
    public int o;
    public List<InterfaceC835300Wiz> p;
    public float q;
    public float r;
    public ValueAnimator s;

    /* renamed from: t, reason: collision with root package name */
    public ValueAnimator f8169t;
    public AnimatorSet u;
    public float v;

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
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.s = null;
        }
        ValueAnimator valueAnimator2 = this.f8169t;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.f8169t = null;
        }
        AnimatorSet animatorSet = this.u;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.u = null;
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
        this.a.setStrokeCap(Paint.Cap.BUTT);
    }

    public final void LIZ() {
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.s.cancel();
        }
        ValueAnimator valueAnimator2 = this.f8169t;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.f8169t.cancel();
        }
        AnimatorSet animatorSet = this.u;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.u.cancel();
        }
        float f = 360.0f;
        if (!this.d) {
            float f2 = this.v;
            this.q = f2;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, f2 + 360.0f);
            this.s = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(this.f8168m);
            this.s.setInterpolator(new DecelerateInterpolator(2.0f));
            this.s.addUpdateListener(new AUListenerS205S0100000_20(this, 25));
            this.s.start();
            this.r = 0.0f;
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, this.f);
            this.f8169t = valueAnimatorOfFloat2;
            valueAnimatorOfFloat2.setDuration(this.n);
            this.f8169t.setInterpolator(new LinearInterpolator());
            this.f8169t.addUpdateListener(new AUListenerS205S0100000_20(this, 26));
            this.f8169t.start();
            return;
        }
        this.h = 15.0f;
        this.u = new AnimatorSet();
        AnimatorSet animatorSet2 = null;
        int i = 0;
        while (true) {
            int i2 = this.o;
            if (i >= i2) {
                break;
            }
            float f3 = i;
            float f4 = (((i2 - 1) * f) / i2) + 15.0f;
            float f5 = ((f4 - 15.0f) * f3) - 90.0f;
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(15.0f, f4);
            valueAnimatorOfFloat3.setDuration((this.l / this.o) / 2);
            valueAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator(1.0f));
            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS205S0100000_20(this, 122));
            float f6 = this.o;
            float f7 = (0.5f + f3) * 720.0f;
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat((f3 * 720.0f) / f6, f7 / f6);
            valueAnimatorOfFloat4.setDuration((this.l / this.o) / 2);
            valueAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat4.addUpdateListener(new AUListenerS205S0100000_20(this, 123));
            ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(f5, (f5 + f4) - 15.0f);
            valueAnimatorOfFloat5.setDuration((this.l / this.o) / 2);
            valueAnimatorOfFloat5.setInterpolator(new DecelerateInterpolator(1.0f));
            valueAnimatorOfFloat5.addUpdateListener(new AUListenerS1S0100002_20(this, f4, f5, 5));
            float f8 = this.o;
            ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(f7 / f8, ((f3 + 1.0f) * 720.0f) / f8);
            valueAnimatorOfFloat6.setDuration((this.l / this.o) / 2);
            valueAnimatorOfFloat6.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat6.addUpdateListener(new AUListenerS205S0100000_20(this, 124));
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.play(valueAnimatorOfFloat3).with(valueAnimatorOfFloat4);
            animatorSet3.play(valueAnimatorOfFloat5).with(valueAnimatorOfFloat6).after(valueAnimatorOfFloat4);
            AnimatorSet.Builder builderPlay = this.u.play(animatorSet3);
            if (animatorSet2 != null) {
                builderPlay.after(animatorSet2);
            }
            i++;
            animatorSet2 = animatorSet3;
            f = 360.0f;
        }
        TimonTransmit.android_animation_Animator_addListener(this.u, new AnimatorListenerAdapter() { // from class: X.0Wiy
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
        this.u.start();
        Iterator it = ((ArrayList) this.p).iterator();
        while (it.hasNext()) {
            ((InterfaceC835300Wiz) it.next()).LIZJ();
        }
    }

    public void setMaxProgress(float f) {
        this.g = f;
        invalidate();
    }

    public void setColor(int i) {
        this.k = i;
        LIZLLL();
        invalidate();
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
        float f;
        super.onDraw(canvas);
        if (isInEditMode()) {
            f = this.f;
        } else {
            f = this.r;
        }
        float f2 = (f / this.g) * 360.0f;
        if (!this.d) {
            canvas.drawArc(this.c, this.q, f2, false, this.a);
        } else {
            canvas.drawArc(this.c, this.q + this.i, this.h, false, this.a);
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
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setIndeterminate(boolean z) {
        boolean z2;
        boolean z3 = this.d;
        if (z3 == z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.d = z;
        if (z2) {
            LIZ();
        }
        if (z3 != z) {
            Iterator it = ((ArrayList) this.p).iterator();
            while (it.hasNext()) {
                ((InterfaceC835300Wiz) it.next()).LIZ();
            }
        }
    }

    public void setProgress(final float f) {
        this.f = f;
        if (!this.d) {
            ValueAnimator valueAnimator = this.f8169t;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f8169t.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.r, f);
            this.f8169t = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(this.n);
            this.f8169t.setInterpolator(new LinearInterpolator());
            this.f8169t.addUpdateListener(new AUListenerS205S0100000_20(this, 24));
            TimonTransmit.android_animation_Animator_addListener(this.f8169t, new AnimatorListenerAdapter(f) { // from class: X.0Wix
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Iterator it = ((ArrayList) this.a.p).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC835300Wiz) it.next()).LIZIZ();
                    }
                }
            });
            this.f8169t.start();
        }
        invalidate();
        Iterator it = ((ArrayList) this.p).iterator();
        while (it.hasNext()) {
            ((InterfaceC835300Wiz) it.next()).LIZLLL();
        }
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
        this.p = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040174, R.attr.__res_0x7f040178, R.attr.cpv_animAutostart, R.attr.__res_0x7f040457, R.attr.__res_0x7f040458, R.attr.__res_0x7f040459, R.attr.__res_0x7f04045a, R.attr.cpv_color, R.attr.cpv_indeterminate, R.attr.cpv_maxProgress, R.attr.__res_0x7f04045e, R.attr.cpv_startAngle, R.attr.cpv_thickness, R.attr.__res_0x7f040a2e, R.attr.__res_0x7f040a2f, R.attr.__res_0x7f040a30, R.attr.__res_0x7f040a31, R.attr.__res_0x7f040a32, R.attr.__res_0x7f040a33, R.attr.__res_0x7f040a35}, 0, 0);
        Resources resources = getResources();
        this.f = typedArrayObtainStyledAttributes.getFloat(10, resources.getInteger(R.integer.cpv_default_progress));
        this.g = typedArrayObtainStyledAttributes.getFloat(9, resources.getInteger(R.integer.cpv_default_max_progress));
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, resources.getDimensionPixelSize(R.dimen.cpv_default_thickness));
        this.d = typedArrayObtainStyledAttributes.getBoolean(8, resources.getBoolean(R.bool.cpv_default_is_indeterminate));
        this.e = typedArrayObtainStyledAttributes.getBoolean(2, resources.getBoolean(R.bool.cpv_default_anim_autostart));
        float f = typedArrayObtainStyledAttributes.getFloat(11, resources.getInteger(R.integer.cpv_default_start_angle));
        this.v = f;
        this.q = f;
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(getContext().getResources(), "colorAccent", "attr", getContext().getPackageName());
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            this.k = typedArrayObtainStyledAttributes.getColor(7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.cpv_default_color));
        } else if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
            TypedValue typedValue = new TypedValue();
            getContext().getTheme().resolveAttribute(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier, typedValue, true);
            this.k = typedValue.data;
        } else {
            this.k = getContext().obtainStyledAttributes(new int[]{android.R.attr.colorAccent}).getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.cpv_default_color));
        }
        this.l = typedArrayObtainStyledAttributes.getInteger(3, resources.getInteger(R.integer.cpv_default_anim_duration));
        this.f8168m = typedArrayObtainStyledAttributes.getInteger(5, resources.getInteger(R.integer.cpv_default_anim_swoop_duration));
        this.n = typedArrayObtainStyledAttributes.getInteger(6, resources.getInteger(R.integer.cpv_default_anim_sync_duration));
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
