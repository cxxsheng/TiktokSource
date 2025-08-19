package com.ss.android.ugc.aweme.feed.ui;

import X.AbstractC1399900mQL;
import X.C1399940mQP;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class LeftSlideGuideManager {
    public static final C1399940mQP LIZIZ = new Object() { // from class: X.0mQP
    };
    public final SparseArray<AbstractC1399900mQL> LIZ = new SparseArray<>();

    public final void LIZ(boolean z) {
        int iLIZLLL;
        int height;
        final AbstractC1399900mQL abstractC1399900mQL = this.LIZ.get(0);
        if (abstractC1399900mQL != null) {
            int iIntValue = abstractC1399900mQL.LIZJ.invoke().intValue();
            int iIntValue2 = abstractC1399900mQL.LIZIZ.invoke().intValue();
            abstractC1399900mQL.LJ.getLayoutParams().height = iIntValue;
            int iDip2Px = (int) UIUtils.dip2Px(abstractC1399900mQL.LIZ.getContext(), 80.0f);
            int iDip2Px2 = (int) UIUtils.dip2Px(abstractC1399900mQL.LIZ.getContext(), 10.0f);
            if (iIntValue2 == -1) {
                int i = iIntValue - iDip2Px;
                abstractC1399900mQL.LJ((i - abstractC1399900mQL.LJII.getHeight()) - iDip2Px2, 0, abstractC1399900mQL.LJIIL);
                if (!TextUtils.isEmpty(abstractC1399900mQL.LIZLLL.getText())) {
                    iLIZLLL = abstractC1399900mQL.LIZLLL(abstractC1399900mQL.LIZLLL.getText().toString());
                    height = ((i / 2) - (((iLIZLLL + iDip2Px2) + abstractC1399900mQL.LJII.getHeight()) / 2)) + iDip2Px;
                } else {
                    height = 0;
                    iLIZLLL = 0;
                }
            } else {
                abstractC1399900mQL.LJ((((iIntValue2 - iDip2Px) - abstractC1399900mQL.LJII.getHeight()) - iDip2Px2) - ((int) UIUtils.dip2Px(abstractC1399900mQL.LIZ.getContext(), 20.0f)), 0, abstractC1399900mQL.LJIIL);
                iLIZLLL = abstractC1399900mQL.LIZLLL(abstractC1399900mQL.LIZLLL.getText().toString());
                height = (((iIntValue2 - abstractC1399900mQL.LJII.getHeight()) - iDip2Px2) - iLIZLLL) - ((int) UIUtils.dip2Px(abstractC1399900mQL.LIZ.getContext(), 20.0f));
            }
            ViewGroup.LayoutParams layoutParams = abstractC1399900mQL.LIZLLL.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = height;
            ViewGroup.LayoutParams layoutParams2 = abstractC1399900mQL.LJII.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            int i2 = height + iLIZLLL;
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = iDip2Px2 + i2;
            ViewGroup.LayoutParams layoutParams3 = abstractC1399900mQL.LJFF.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = i2 - ((int) UIUtils.dip2Px(abstractC1399900mQL.LIZ.getContext(), 30.0f));
            if (z) {
                abstractC1399900mQL.LJIIIIZZ = true;
                abstractC1399900mQL.LJ.setAlpha(0.0f);
                abstractC1399900mQL.LIZLLL.setAlpha(0.0f);
                abstractC1399900mQL.LJII.setAlpha(0.0f);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(abstractC1399900mQL.LJI, "alpha", 0.0f, 0.3f);
                final ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(abstractC1399900mQL.LJI, "alpha", 0.3f, 0.0f);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(abstractC1399900mQL.LIZLLL, "alpha", 1.0f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(abstractC1399900mQL.LJ, "alpha", 0.2f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(abstractC1399900mQL.LJ, "alpha", 1.0f, 0.2f);
                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(abstractC1399900mQL.LJII, "alpha", 1.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(260L);
                objectAnimatorOfFloat2.setDuration(260L);
                objectAnimatorOfFloat3.setDuration(260L);
                objectAnimatorOfFloat4.setDuration(500L);
                objectAnimatorOfFloat5.setDuration(830L);
                final AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(objectAnimatorOfFloat3).with(objectAnimatorOfFloat6);
                animatorSet.play(objectAnimatorOfFloat4).after(objectAnimatorOfFloat3);
                animatorSet.play(objectAnimatorOfFloat5).after(objectAnimatorOfFloat4);
                animatorSet.setInterpolator(PathInterpolatorCompat.create(0.3f, 0.0f, 0.7f, 1.0f));
                Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.0f, 0.4f, 0.2f, 1.0f);
                objectAnimatorOfFloat.setInterpolator(interpolatorCreate);
                objectAnimatorOfFloat2.setInterpolator(interpolatorCreate);
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0mQN
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (!abstractC1399900mQL.LJFF.isAnimating()) {
                            abstractC1399900mQL.LJFF.playAnimation();
                        }
                    }
                });
                abstractC1399900mQL.LJFF.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0mQM
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        animatorSet.start();
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        animatorSet.start();
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        abstractC1399900mQL.LJFF(8, true);
                        animatorSet.cancel();
                        abstractC1399900mQL.LJIIIIZZ = false;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        AbstractC1399900mQL abstractC1399900mQL2 = abstractC1399900mQL;
                        abstractC1399900mQL2.LJ.setAlpha(0.0f);
                        abstractC1399900mQL2.LIZLLL.setAlpha(0.0f);
                        abstractC1399900mQL2.LJII.setAlpha(0.0f);
                        objectAnimatorOfFloat2.start();
                    }
                });
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0mQO
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        AbstractC1399900mQL abstractC1399900mQL2 = abstractC1399900mQL;
                        abstractC1399900mQL2.LJIIIIZZ = false;
                        abstractC1399900mQL2.LJFF(8, true);
                    }
                });
                abstractC1399900mQL.LJFF(0, true);
                objectAnimatorOfFloat.start();
            } else {
                abstractC1399900mQL.LJ.setAlpha(1.0f);
                abstractC1399900mQL.LIZLLL.setAlpha(1.0f);
                abstractC1399900mQL.LJII.setAlpha(1.0f);
                abstractC1399900mQL.LJFF(0, false);
                abstractC1399900mQL.LJIIJ.start();
            }
            abstractC1399900mQL.LJI();
            abstractC1399900mQL.LJIIJJI = false;
            abstractC1399900mQL.LIZ(z);
        }
    }
}
