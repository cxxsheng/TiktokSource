package com.ss.android.ugc.campaign.coin.alienation.net_animation_remind;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class NetAnimationCenterHandler {
    public WeakReference<AnimatorSet> LIZ;
    public WeakReference<AnimatorSet> LIZIZ;

    public final void LIZ(LottieAnimationView lottieAnimationView) {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        WeakReference<AnimatorSet> weakReference = this.LIZ;
        if (weakReference != null && (animatorSet2 = weakReference.get()) != null && animatorSet2.isRunning()) {
            animatorSet2.cancel();
        }
        this.LIZ = null;
        WeakReference<AnimatorSet> weakReference2 = this.LIZIZ;
        if (weakReference2 != null && (animatorSet = weakReference2.get()) != null && animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        this.LIZIZ = null;
        if (lottieAnimationView != null) {
            lottieAnimationView.clearAnimation();
        }
    }

    public final void LIZIZ(final LottieAnimationView lottieAnimationView, final Function0<Unit> onEnd) {
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        LIZ(lottieAnimationView);
        lottieAnimationView.playAnimation();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) lottieAnimationView, 283));
        valueAnimatorOfFloat.setDuration(167L);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.01f);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1((Object) lottieAnimationView, 284));
        valueAnimatorOfFloat2.setDuration(167L);
        valueAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.17f, 0.17f, 0.2f, 1.0f));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.01f, 1.0f);
        valueAnimatorOfFloat3.addUpdateListener(new AUListenerS189S0100000_1((Object) lottieAnimationView, 285));
        valueAnimatorOfFloat3.setDuration(167L);
        valueAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.8f, 0.0f, 0.67f, 1.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorOfFloat2, valueAnimatorOfFloat3);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(valueAnimatorOfFloat, animatorSet);
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationCenterHandler$showCenterAnimation$showPlayer$1$1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(onEnd, (Function0<String>) 486));
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(onEnd, (Function0<String>) 487));
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(lottieAnimationView, 488));
            }
        });
        animatorSet2.start();
        this.LIZ = new WeakReference<>(animatorSet2);
    }
}
