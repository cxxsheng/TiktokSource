package com.ss.android.ugc.aweme.im.sdk.view;

import X.C0XNL;
import X.InterfaceC831030Wc6;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.view.RecyclerViewGradualItemLayoutX;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class RecyclerViewGradualItemLayoutX extends FrameLayout {
    public int a;
    public int b;
    public int c;
    public int d;
    public ValueAnimator e;
    public View f;
    public View g;
    public View h;
    public View i;
    public InterfaceC831030Wc6 j;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.v.RecyclerViewGradualItemLayoutX", "com_ss_android_ugc_aweme_im_sdk_view_RecyclerViewGradualItemLayoutX_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecyclerViewGradualItemLayoutX(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.c = -1;
        this.d = -1;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.c;
        if (i3 >= 0 && this.d >= 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(this.d, 1073741824));
            return;
        }
        this.a = i;
        this.b = i2;
        super.onMeasure(i, i2);
    }

    public final void LIZ(final View fromView, final View toView, final View fromGradualView, final View toGradualView) {
        Intrinsics.checkNotNullParameter(fromView, "fromView");
        Intrinsics.checkNotNullParameter(toView, "toView");
        Intrinsics.checkNotNullParameter(fromGradualView, "fromGradualView");
        Intrinsics.checkNotNullParameter(toGradualView, "toGradualView");
        this.f = fromView;
        this.g = toView;
        this.h = fromGradualView;
        this.i = toGradualView;
        int measuredWidth = fromView.getMeasuredWidth();
        int measuredHeight = fromView.getMeasuredHeight();
        if (measuredWidth == 0 || measuredHeight == 0) {
            measureChildWithMargins(fromView, this.a, 0, this.b, 0);
        }
        int measuredWidth2 = fromView.getMeasuredWidth();
        int measuredHeight2 = fromView.getMeasuredHeight();
        int measuredWidth3 = toView.getMeasuredWidth();
        final Ref.IntRef intRef = new Ref.IntRef();
        int measuredHeight3 = toView.getMeasuredHeight();
        intRef.element = measuredHeight3;
        if (measuredWidth3 == 0 || measuredHeight3 == 0) {
            measureChildWithMargins(toView, this.a, 0, this.b, 0);
        }
        int measuredWidth4 = toView.getMeasuredWidth();
        int measuredHeight4 = toView.getMeasuredHeight();
        intRef.element = measuredHeight4;
        final float f = measuredWidth4 / measuredWidth2;
        final float f2 = measuredHeight4 / measuredHeight2;
        float f3 = 1;
        final float f4 = f3 / f;
        final float f5 = f3 / f2;
        InterfaceC831030Wc6 interfaceC831030Wc6 = this.j;
        if (interfaceC831030Wc6 != null) {
            interfaceC831030Wc6.onAnimStart();
        }
        fromView.setAlpha(1.0f);
        fromView.setVisibility(0);
        toView.setAlpha(0.0f);
        toView.setVisibility(0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        valueAnimatorOfFloat.setDuration(320L);
        this.e = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.03rZ
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                float f6 = 1;
                float f7 = ((f - f6) * fFloatValue) + f6;
                float f8 = ((f2 - f6) * fFloatValue) + f6;
                fromView.setAlpha(f6 - fFloatValue);
                float f9 = f4;
                float f10 = f9 + ((f6 - f9) * fFloatValue);
                float f11 = f5;
                float f12 = f11 + ((f6 - f11) * fFloatValue);
                float fMax = Math.max(f10, f12);
                View view = toGradualView;
                Ref.IntRef intRef2 = intRef;
                view.setScaleX(fMax);
                view.setScaleY(fMax);
                view.setPivotX(0.0f);
                view.setPivotY(intRef2.element);
                toView.setAlpha(fFloatValue);
                ViewGroup.LayoutParams layoutParams = this.getLayoutParams();
                RecyclerViewGradualItemLayoutX recyclerViewGradualItemLayoutX = this;
                View view2 = fromGradualView;
                View view3 = toGradualView;
                recyclerViewGradualItemLayoutX.c = Math.max((int) (view2.getWidth() * f7), (int) (view3.getWidth() * f10));
                int iMax = Math.max((int) (view2.getHeight() * f8), (int) (view3.getHeight() * f12));
                recyclerViewGradualItemLayoutX.d = iMax;
                layoutParams.width = recyclerViewGradualItemLayoutX.c;
                layoutParams.height = iMax;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
                this.invalidate();
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0Wc5
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (this.a.e != null) {
                    fromView.setVisibility(8);
                    RecyclerViewGradualItemLayoutX recyclerViewGradualItemLayoutX = this.a;
                    recyclerViewGradualItemLayoutX.e = null;
                    recyclerViewGradualItemLayoutX.c = -1;
                    recyclerViewGradualItemLayoutX.d = -1;
                    View view = recyclerViewGradualItemLayoutX.h;
                    if (view != null) {
                        view.setScaleX(1.0f);
                        view.setScaleY(1.0f);
                        view.setPivotX(0.0f);
                        view.setPivotY(0.0f);
                    }
                    View view2 = recyclerViewGradualItemLayoutX.f;
                    if (view2 != null) {
                        view2.setAlpha(1.0f);
                    }
                    View view3 = recyclerViewGradualItemLayoutX.i;
                    if (view3 != null) {
                        view3.setScaleX(1.0f);
                        view3.setScaleY(1.0f);
                        view3.setPivotX(0.0f);
                        view3.setPivotY(0.0f);
                    }
                    View view4 = recyclerViewGradualItemLayoutX.g;
                    if (view4 != null) {
                        view4.setAlpha(1.0f);
                    }
                    ViewGroup.LayoutParams layoutParams = recyclerViewGradualItemLayoutX.getLayoutParams();
                    layoutParams.width = -2;
                    layoutParams.height = -2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerViewGradualItemLayoutX, layoutParams);
                    recyclerViewGradualItemLayoutX.invalidate();
                    InterfaceC831030Wc6 interfaceC831030Wc62 = this.a.j;
                    if (interfaceC831030Wc62 != null) {
                        interfaceC831030Wc62.onAnimEnd();
                    }
                }
            }
        });
        valueAnimatorOfFloat.start();
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (this.c > 0 && this.d > 0) {
            return;
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }
}
