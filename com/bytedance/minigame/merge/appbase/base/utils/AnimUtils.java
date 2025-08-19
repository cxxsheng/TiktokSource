package com.bytedance.minigame.merge.appbase.base.utils;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class AnimUtils {
    public static final AnimUtils INSTANCE = new AnimUtils();

    public interface AnimListener {

        public static final class DefaultImpls {
            public static void onEnd(AnimListener animListener) {
            }

            public static void onStart(AnimListener animListener) {
            }
        }

        void onEnd();

        void onStart();

        void onUpdate(float f);
    }

    public final void hideToParentBottom(final View v, ViewGroup parentVg, final AnimListener animListener) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(parentVg, "parentVg");
        final int height = parentVg.getHeight();
        final float y = v.getY();
        animate(200L, null, new AnimListener() { // from class: com.bytedance.minigame.merge.appbase.base.utils.AnimUtils.hideToParentBottom.1
            @Override // com.bytedance.minigame.merge.appbase.base.utils.AnimUtils.AnimListener
            public void onEnd() {
                AnimListener animListener2 = animListener;
                if (animListener2 != null) {
                    animListener2.onEnd();
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.base.utils.AnimUtils.AnimListener
            public void onStart() {
                AnimListener animListener2 = animListener;
                if (animListener2 != null) {
                    animListener2.onStart();
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.base.utils.AnimUtils.AnimListener
            public void onUpdate(float f) {
                v.setVisibility(0);
                View view = v;
                float f2 = y;
                view.setY(f2 + ((height - f2) * f));
                AnimListener animListener2 = animListener;
                if (animListener2 != null) {
                    animListener2.onUpdate(f);
                }
            }
        });
    }

    public final void animate(long j, TimeInterpolator timeInterpolator, final AnimListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.minigame.merge.appbase.base.utils.AnimUtils.animate.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                listener.onUpdate(((Float) animatedValue).floatValue());
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: com.bytedance.minigame.merge.appbase.base.utils.AnimUtils.animate.2
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                listener.onStart();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                valueAnimatorOfFloat.removeAllUpdateListeners();
                valueAnimatorOfFloat.removeAllListeners();
                listener.onEnd();
            }
        });
        valueAnimatorOfFloat.start();
    }

    public final void showFromParentBottom(final View v, ViewGroup parentVg, final AnimListener animListener) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(parentVg, "parentVg");
        int height = parentVg.getHeight();
        v.setY(height);
        final float y = v.getY();
        final int height2 = height - v.getHeight();
        animate(200L, null, new AnimListener() { // from class: com.bytedance.minigame.merge.appbase.base.utils.AnimUtils.showFromParentBottom.1
            @Override // com.bytedance.minigame.merge.appbase.base.utils.AnimUtils.AnimListener
            public void onEnd() {
                AnimListener animListener2 = animListener;
                if (animListener2 != null) {
                    animListener2.onEnd();
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.base.utils.AnimUtils.AnimListener
            public void onStart() {
                AnimListener animListener2 = animListener;
                if (animListener2 != null) {
                    animListener2.onStart();
                }
            }

            @Override // com.bytedance.minigame.merge.appbase.base.utils.AnimUtils.AnimListener
            public void onUpdate(float f) {
                v.setVisibility(0);
                View view = v;
                float f2 = y;
                view.setY(f2 + ((height2 - f2) * f));
                AnimListener animListener2 = animListener;
                if (animListener2 != null) {
                    animListener2.onUpdate(f);
                }
            }
        });
    }
}
