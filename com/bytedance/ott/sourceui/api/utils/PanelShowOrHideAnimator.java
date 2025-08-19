package com.bytedance.ott.sourceui.api.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class PanelShowOrHideAnimator extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
    public DelegateAnimatorListener _d_p;
    public boolean isReverse;
    public ValueAnimator mAnimator;
    public final View maskBgView;
    public Function0<Unit> onFinish;
    public final View panelView;

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (this.isReverse) {
            this.panelView.setTranslationX(r1.getWidth());
            this.panelView.setVisibility(4);
            View view = this.maskBgView;
            if (view != null) {
                view.setVisibility(4);
            }
        } else {
            this.panelView.setTranslationX(0.0f);
            this.panelView.setVisibility(0);
            View view2 = this.maskBgView;
            if (view2 != null) {
                view2.setAlpha(1.0f);
            }
            View view3 = this.maskBgView;
            if (view3 != null) {
                view3.setVisibility(0);
            }
        }
        Function0<Unit> function0 = this.onFinish;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        if (!this.isReverse) {
            this.panelView.setTranslationX(r1.getWidth());
            this.panelView.setVisibility(0);
            View view = this.maskBgView;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.maskBgView;
            if (view2 != null) {
                view2.setAlpha(0.0f);
            }
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        if (valueAnimator != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue instanceof Float) {
                if (this.isReverse) {
                    animatedValue = Float.valueOf(1.0f - ((Number) animatedValue).floatValue());
                }
                Number number = (Number) animatedValue;
                this.panelView.setTranslationX((1.0f - number.floatValue()) * this.panelView.getWidth());
                View view = this.maskBgView;
                if (view != null) {
                    view.setAlpha(number.floatValue());
                }
            }
        }
    }

    public PanelShowOrHideAnimator(View view, View view2) {
        this.panelView = view;
        this.maskBgView = view2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, this);
        valueAnimatorOfFloat.addUpdateListener(this);
        this.mAnimator = valueAnimatorOfFloat;
        this.isReverse = true;
    }

    public final void start(boolean z, Function0<Unit> function0, boolean z2) {
        this.onFinish = function0;
        if (z) {
            if (this.isReverse) {
                this.isReverse = false;
                ValueAnimator mAnimator = this.mAnimator;
                Intrinsics.checkExpressionValueIsNotNull(mAnimator, "mAnimator");
                mAnimator.setStartDelay(0L);
                if (!z2) {
                    this.mAnimator.start();
                    return;
                } else {
                    onAnimationEnd(null);
                    return;
                }
            }
            return;
        }
        if (this.isReverse) {
            return;
        }
        this.isReverse = true;
        ValueAnimator mAnimator2 = this.mAnimator;
        Intrinsics.checkExpressionValueIsNotNull(mAnimator2, "mAnimator");
        mAnimator2.setStartDelay(0L);
        if (!z2) {
            this.mAnimator.start();
        } else {
            onAnimationEnd(null);
        }
    }
}
