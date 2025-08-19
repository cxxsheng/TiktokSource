package com.bytedance.android.livesdk.utils;

import X.C1610470rty;
import Y.AUListenerS225S0200000_32;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.View;
import com.bytedance.android.livesdk.utils.animate.frame.FrameAnimatorSet;
import com.bytedance.android.livesdk.utils.animate.frame.ValueFrameAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class ManyAnimator {
    public static final C1610470rty Companion = new C1610470rty();
    public static boolean animateFallback;
    public Animator currentAnimatorSet;
    public long duration = -1;
    public TimeInterpolator interpolator;
    public Function0<Unit> onCancel;
    public Function0<Unit> onEnd;
    public Function0<Unit> onStart;
    public ArrayList<Animator> plays;
    public final boolean useFrameAnimator;

    @JvmStatic
    public static final <T> ValueAnimator of(View view, String str, float... fArr) {
        Companion.getClass();
        return C1610470rty.LIZIZ(view, str, fArr);
    }

    @JvmStatic
    public static final ValueAnimator ofFloat(float... fArr) {
        Companion.getClass();
        return C1610470rty.LIZJ(fArr);
    }

    @JvmStatic
    public static final ValueAnimator ofInt(int... iArr) {
        Companion.getClass();
        return C1610470rty.LIZLLL(iArr);
    }

    public final long getDuration() {
        return this.duration;
    }

    public final TimeInterpolator getInterpolator() {
        return this.interpolator;
    }

    public final Function0<Unit> getOnCancel() {
        return this.onCancel;
    }

    public final Function0<Unit> getOnEnd() {
        return this.onEnd;
    }

    public final Function0<Unit> getOnStart() {
        return this.onStart;
    }

    public static final class Controller {
        public final ManyAnimator LIZ;

        public final void LIZ() {
            this.LIZ.cancel();
        }

        public final boolean LIZIZ() {
            return this.LIZ.isRunning();
        }

        public final void LIZJ() {
            this.LIZ.start();
        }

        public final void pause() {
            this.LIZ.pause();
        }

        public final void resume() {
            this.LIZ.resume();
        }

        public Controller(ManyAnimator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            this.LIZ = animator;
        }
    }

    public final void cancel() {
        this.currentAnimatorSet.cancel();
    }

    public final boolean isRunning() {
        return this.currentAnimatorSet.isRunning();
    }

    public final void pause() {
        this.currentAnimatorSet.pause();
    }

    public final void resume() {
        this.currentAnimatorSet.resume();
    }

    private final Animator createSequence() {
        AnimatorSet animatorSet;
        FrameAnimatorSet frameAnimatorSet;
        Animator animator = this.currentAnimatorSet;
        if (animator.getDuration() >= 0) {
            animator.setDuration(this.duration);
        }
        TimeInterpolator timeInterpolator = this.interpolator;
        if (timeInterpolator != null) {
            animator.setInterpolator(timeInterpolator);
        }
        if (this.onStart != null || this.onEnd != null || this.onCancel != null) {
            TimonTransmit.android_animation_Animator_addListener(animator, new AnimatorListenerAdapter() { // from class: X.0ru0
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> onCancel = this.a.getOnCancel();
                    if (onCancel != null) {
                        onCancel.invoke();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> onEnd = this.a.getOnEnd();
                    if (onEnd != null) {
                        onEnd.invoke();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> onStart = this.a.getOnStart();
                    if (onStart != null) {
                        onStart.invoke();
                    }
                }
            });
        }
        if (this.useFrameAnimator) {
            if ((animator instanceof FrameAnimatorSet) && (frameAnimatorSet = (FrameAnimatorSet) animator) != null) {
                frameAnimatorSet.LIZIZ(this.plays);
            }
        } else if ((animator instanceof AnimatorSet) && (animatorSet = (AnimatorSet) animator) != null) {
            animatorSet.playSequentially(this.plays);
            return animator;
        }
        return animator;
    }

    private final Animator createTogether() {
        AnimatorSet animatorSet;
        FrameAnimatorSet frameAnimatorSet;
        Animator animator = this.currentAnimatorSet;
        if (animator.getDuration() >= 0) {
            animator.setDuration(this.duration);
        }
        TimeInterpolator timeInterpolator = this.interpolator;
        if (timeInterpolator != null) {
            animator.setInterpolator(timeInterpolator);
        }
        if (this.onStart != null || this.onEnd != null || this.onCancel != null) {
            TimonTransmit.android_animation_Animator_addListener(animator, new AnimatorListenerAdapter() { // from class: X.0ru1
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> onCancel = this.a.getOnCancel();
                    if (onCancel != null) {
                        onCancel.invoke();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> onEnd = this.a.getOnEnd();
                    if (onEnd != null) {
                        onEnd.invoke();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> onStart = this.a.getOnStart();
                    if (onStart != null) {
                        onStart.invoke();
                    }
                }
            });
        }
        if (this.useFrameAnimator) {
            if ((animator instanceof FrameAnimatorSet) && (frameAnimatorSet = (FrameAnimatorSet) animator) != null) {
                frameAnimatorSet.LIZJ(this.plays);
            }
        } else if ((animator instanceof AnimatorSet) && (animatorSet = (AnimatorSet) animator) != null) {
            animatorSet.playTogether(this.plays);
            return animator;
        }
        return animator;
    }

    public final void start() {
        AnimatorSet animatorSet;
        FrameAnimatorSet frameAnimatorSet;
        this.currentAnimatorSet.cancel();
        this.currentAnimatorSet.removeAllListeners();
        if (this.onStart != null || this.onEnd != null || this.onCancel != null) {
            TimonTransmit.android_animation_Animator_addListener(this.currentAnimatorSet, new AnimatorListenerAdapter() { // from class: X.0ru2
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> onCancel = this.a.getOnCancel();
                    if (onCancel != null) {
                        onCancel.invoke();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> onEnd = this.a.getOnEnd();
                    if (onEnd != null) {
                        onEnd.invoke();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> onStart = this.a.getOnStart();
                    if (onStart != null) {
                        onStart.invoke();
                    }
                }
            });
        }
        if (this.useFrameAnimator) {
            Animator animator = this.currentAnimatorSet;
            if ((animator instanceof FrameAnimatorSet) && (frameAnimatorSet = (FrameAnimatorSet) animator) != null) {
                frameAnimatorSet.LIZIZ(this.plays);
            }
        } else {
            Animator animator2 = this.currentAnimatorSet;
            if ((animator2 instanceof AnimatorSet) && (animatorSet = (AnimatorSet) animator2) != null) {
                animatorSet.playSequentially(this.plays);
            }
        }
        this.currentAnimatorSet.start();
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setInterpolator(TimeInterpolator timeInterpolator) {
        this.interpolator = timeInterpolator;
    }

    public final void setOnCancel(Function0<Unit> function0) {
        this.onCancel = function0;
    }

    public final void setOnEnd(Function0<Unit> function0) {
        this.onEnd = function0;
    }

    public final void setOnStart(Function0<Unit> function0) {
        this.onStart = function0;
    }

    public ManyAnimator(boolean z) {
        Animator animatorSet;
        this.useFrameAnimator = z;
        if (z) {
            animatorSet = new FrameAnimatorSet();
        } else {
            animatorSet = new AnimatorSet();
        }
        this.currentAnimatorSet = animatorSet;
        this.plays = new ArrayList<>();
    }

    public final void sequence(Function1<? super ManyAnimator, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ManyAnimator manyAnimator = new ManyAnimator(this.useFrameAnimator);
        init.invoke(manyAnimator);
        this.plays.add(manyAnimator.createSequence());
    }

    public final void together(Function1<? super ManyAnimator, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ManyAnimator manyAnimator = new ManyAnimator(this.useFrameAnimator);
        init.invoke(manyAnimator);
        this.plays.add(manyAnimator.createTogether());
    }

    public final void delay(long j) {
        ValueAnimator valueAnimatorOfFloat;
        if (this.useFrameAnimator) {
            ValueFrameAnimator valueFrameAnimatorLIZ = ValueFrameAnimator.Companion.LIZ(0.0f, 1.0f);
            valueFrameAnimatorLIZ.e = "DelayFrameAnimator";
            valueAnimatorOfFloat = valueFrameAnimatorLIZ;
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        }
        valueAnimatorOfFloat.setDuration(j);
        this.plays.add(valueAnimatorOfFloat);
    }

    public final void play(Function1<? super AnAnimator, Unit> anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        AnAnimator anAnimator = new AnAnimator(this.useFrameAnimator);
        anim.invoke(anAnimator);
        Animator animatorCreateAnimator = anAnimator.createAnimator();
        long j = this.duration;
        if (j >= 0) {
            animatorCreateAnimator.setDuration(j);
        }
        TimeInterpolator timeInterpolator = this.interpolator;
        if (timeInterpolator != null) {
            animatorCreateAnimator.setInterpolator(timeInterpolator);
        }
        this.plays.add(animatorCreateAnimator);
    }

    @JvmStatic
    public static final <T> ValueAnimator ofFloat(T t2, Property<T, Float> property, float... values) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(values, "values");
        ValueAnimator valueAnimatorLIZJ = C1610470rty.LIZJ(Arrays.copyOf(values, values.length));
        valueAnimatorLIZJ.addUpdateListener(new AUListenerS225S0200000_32(property, t2, 24));
        return valueAnimatorLIZJ;
    }

    @JvmStatic
    public static final <T> ValueAnimator ofInt(T t2, Property<T, Integer> property, int... values) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(values, "values");
        ValueAnimator valueAnimatorLIZLLL = C1610470rty.LIZLLL(Arrays.copyOf(values, values.length));
        valueAnimatorLIZLLL.addUpdateListener(new AUListenerS225S0200000_32(property, t2, 25));
        return valueAnimatorLIZLLL;
    }
}
