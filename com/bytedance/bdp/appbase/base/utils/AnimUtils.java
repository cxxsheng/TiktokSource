package com.bytedance.bdp.appbase.base.utils;

import Y.AUListenerS233S0100000_51;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.bdp.appbase.base.utils.AnimUtils;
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
        animate(200L, null, new AnimListener() { // from class: X.1Gvb
            @Override // com.bytedance.bdp.appbase.base.utils.AnimUtils.AnimListener
            public final void onEnd() {
                AnimUtils.AnimListener animListener2 = animListener;
                if (animListener2 != null) {
                    animListener2.onEnd();
                }
            }

            @Override // com.bytedance.bdp.appbase.base.utils.AnimUtils.AnimListener
            public final void onStart() {
                AnimUtils.AnimListener animListener2 = animListener;
                if (animListener2 != null) {
                    animListener2.onStart();
                }
            }

            @Override // com.bytedance.bdp.appbase.base.utils.AnimUtils.AnimListener
            public final void onUpdate(float f) {
                v.setVisibility(0);
                View view = v;
                float f2 = y;
                view.setY(f2 + ((height - f2) * f));
                AnimUtils.AnimListener animListener2 = animListener;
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
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS233S0100000_51(listener, 2));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.1Gvc
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                listener.onStart();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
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
        animate(200L, null, new AnimListener() { // from class: X.1Gvd
            @Override // com.bytedance.bdp.appbase.base.utils.AnimUtils.AnimListener
            public final void onEnd() {
                AnimUtils.AnimListener animListener2 = animListener;
                if (animListener2 != null) {
                    animListener2.onEnd();
                }
            }

            @Override // com.bytedance.bdp.appbase.base.utils.AnimUtils.AnimListener
            public final void onStart() {
                AnimUtils.AnimListener animListener2 = animListener;
                if (animListener2 != null) {
                    animListener2.onStart();
                }
            }

            @Override // com.bytedance.bdp.appbase.base.utils.AnimUtils.AnimListener
            public final void onUpdate(float f) {
                v.setVisibility(0);
                View view = v;
                float f2 = y;
                view.setY(f2 + ((height2 - f2) * f));
                AnimUtils.AnimListener animListener2 = animListener;
                if (animListener2 != null) {
                    animListener2.onUpdate(f);
                }
            }
        });
    }
}
