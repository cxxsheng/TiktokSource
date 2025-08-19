package com.ss.android.ugc.aweme.sidebar.component.recentlyuser.liveanim;

import X.C0XO3;
import X.C10930049d;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class LiveAnimatorManager {
    public C0XO3 LIZ;
    public boolean LIZIZ;
    public AnimatorSet LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public LiveAnimatorManager() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 771));
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 770));
    }

    public final void LIZ() {
        if (!this.LIZIZ) {
            return;
        }
        this.LIZIZ = false;
        AnimatorSet animatorSet = this.LIZJ;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ValueAnimator valueAnimator = (ValueAnimator) this.LJ.getValue();
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = (ValueAnimator) this.LIZLLL.getValue();
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
    }

    public final void LIZIZ() {
        AnimatorSet.Builder builderPlay;
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        AnimatorSet animatorSet = this.LIZJ;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(800L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0XO1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ValueAnimator valueAnimator = (ValueAnimator) this.a.LJ.getValue();
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = (ValueAnimator) this.a.LIZLLL.getValue();
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
            }
        });
        this.LIZJ = animatorSet2;
        C0XO3 c0xo3 = this.LIZ;
        if (c0xo3 != null) {
            C10930049d c10930049d = c0xo3.LIZ;
            if (c10930049d != null) {
                c10930049d.postInvalidate();
            }
            AnimatorSet animatorSet3 = this.LIZJ;
            if (animatorSet3 != null && (builderPlay = animatorSet3.play((Animator) this.LIZLLL.getValue())) != null) {
                builderPlay.with((Animator) this.LJ.getValue());
            }
            AnimatorSet animatorSet4 = this.LIZJ;
            if (animatorSet4 != null) {
                animatorSet4.start();
            }
        }
    }
}
