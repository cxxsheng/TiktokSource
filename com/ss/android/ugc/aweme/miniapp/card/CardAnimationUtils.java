package com.ss.android.ugc.aweme.miniapp.card;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;

/* loaded from: classes45.dex */
public class CardAnimationUtils {
    public static void LIZ(float f, float f2, MicroAppVideoCardView microAppVideoCardView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(microAppVideoCardView, "translationX", f, f2);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(microAppVideoCardView, "translationY", 0.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(200L);
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.start();
    }
}
