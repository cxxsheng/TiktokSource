package com.bytedance.ies.bullet.service.popup.ui;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import com.bytedance.ies.bullet.service.popup.ui.AnimController;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class AnimController {
    public AnimProcessType LIZ;
    public AnimProcessType LIZIZ;
    public long LIZJ;

    public enum AnimProcessType {
        NONE,
        DOING,
        DONE
    }

    public AnimController() {
        AnimProcessType animProcessType = AnimProcessType.NONE;
        this.LIZ = animProcessType;
        this.LIZIZ = animProcessType;
    }

    public final void LIZ(View view, ObjectAnimator objectAnimator, int i, final Function0<Unit> succUnits, Function1<? super Float, Unit> animProgressListener) throws InterruptedException {
        Intrinsics.checkNotNullParameter(succUnits, "succUnits");
        Intrinsics.checkNotNullParameter(animProgressListener, "animProgressListener");
        if (this.LIZIZ != AnimProcessType.NONE) {
            long jCurrentTimeMillis = this.LIZJ - System.currentTimeMillis();
            if (jCurrentTimeMillis > 0) {
                long j = i;
                if (jCurrentTimeMillis > j) {
                    Thread.sleep(j);
                } else {
                    Thread.sleep(jCurrentTimeMillis);
                }
            }
            succUnits.invoke();
            return;
        }
        if (objectAnimator == null) {
            succUnits.invoke();
            return;
        }
        if (view != null) {
            long j2 = i;
            ObjectAnimator duration = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f).setDuration(j2);
            Intrinsics.checkNotNullExpressionValue(duration, "ofFloat(maskView, \"alpha…ration(duration.toLong())");
            objectAnimator.setDuration(j2);
            TimonTransmit.android_animation_Animator_addListener(objectAnimator, new Animator.AnimatorListener() { // from class: X.0lLe
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    AnimController animController = this.a;
                    AnimController.AnimProcessType animProcessType = AnimController.AnimProcessType.DONE;
                    animController.getClass();
                    Intrinsics.checkNotNullParameter(animProcessType, "<set-?>");
                    animController.LIZIZ = animProcessType;
                    succUnits.invoke();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    AnimController animController = this.a;
                    AnimController.AnimProcessType animProcessType = AnimController.AnimProcessType.DONE;
                    animController.getClass();
                    Intrinsics.checkNotNullParameter(animProcessType, "<set-?>");
                    animController.LIZIZ = animProcessType;
                    succUnits.invoke();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    AnimController animController = this.a;
                    AnimController.AnimProcessType animProcessType = AnimController.AnimProcessType.DOING;
                    animController.getClass();
                    Intrinsics.checkNotNullParameter(animProcessType, "<set-?>");
                    animController.LIZIZ = animProcessType;
                }
            });
            objectAnimator.addUpdateListener(new AUListenerS189S0100000_1(animProgressListener, 71));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(duration, objectAnimator);
            animatorSet.start();
        } else {
            objectAnimator.setDuration(i);
            TimonTransmit.android_animation_Animator_addListener(objectAnimator, new Animator.AnimatorListener() { // from class: X.0lLe
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    AnimController animController = this.a;
                    AnimController.AnimProcessType animProcessType = AnimController.AnimProcessType.DONE;
                    animController.getClass();
                    Intrinsics.checkNotNullParameter(animProcessType, "<set-?>");
                    animController.LIZIZ = animProcessType;
                    succUnits.invoke();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    AnimController animController = this.a;
                    AnimController.AnimProcessType animProcessType = AnimController.AnimProcessType.DONE;
                    animController.getClass();
                    Intrinsics.checkNotNullParameter(animProcessType, "<set-?>");
                    animController.LIZIZ = animProcessType;
                    succUnits.invoke();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    AnimController animController = this.a;
                    AnimController.AnimProcessType animProcessType = AnimController.AnimProcessType.DOING;
                    animController.getClass();
                    Intrinsics.checkNotNullParameter(animProcessType, "<set-?>");
                    animController.LIZIZ = animProcessType;
                }
            });
            objectAnimator.addUpdateListener(new AUListenerS189S0100000_1(animProgressListener, 71));
            objectAnimator.start();
        }
        this.LIZJ = System.currentTimeMillis() + i;
    }
}
