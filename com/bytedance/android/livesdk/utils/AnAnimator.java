package com.bytedance.android.livesdk.utils;

import Y.AUListenerS189S0100000_1;
import Y.AUListenerS192S0100000_4;
import Y.AUListenerS208S0200000_1;
import Y.AUListenerS225S0200000_32;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.Property;
import android.view.View;
import com.bytedance.android.livesdk.utils.animate.frame.FrameAnimatorSet;
import com.bytedance.android.livesdk.utils.animate.frame.ValueFrameAnimator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS584S0200000_8;
import kotlin.jvm.internal.ALambdaS938S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class AnAnimator {
    public final boolean LIZ;
    public final Animator LIZIZ;
    public final ArrayList<Animator> LIZJ;
    public List<? extends View> LIZLLL;
    public int LJ;
    public long LJFF;
    public Function0<Unit> LJI;
    public Function0<Unit> LJII;
    public TimeInterpolator LJIIIIZZ;
    public long LJIIIZ;

    public final Function0<Unit> getOnCancel() {
        return null;
    }

    public final Function0<Unit> getOnEnd() {
        return this.LJII;
    }

    public final Function0<Unit> getOnStart() {
        return this.LJI;
    }

    public final Animator createAnimator() {
        AnimatorSet animatorSet;
        FrameAnimatorSet frameAnimatorSet;
        Animator animator = this.LIZIZ;
        if (this.LJI != null || this.LJII != null) {
            TimonTransmit.android_animation_Animator_addListener(animator, new AnimatorListenerAdapter() { // from class: X.0rtz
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
        animator.setDuration(this.LJFF);
        animator.setInterpolator(this.LJIIIIZZ);
        animator.setStartDelay(this.LJIIIZ);
        if (this.LIZ) {
            if ((animator instanceof FrameAnimatorSet) && (frameAnimatorSet = (FrameAnimatorSet) animator) != null) {
                frameAnimatorSet.LIZJ(this.LIZJ);
            }
        } else if ((animator instanceof AnimatorSet) && (animatorSet = (AnimatorSet) animator) != null) {
            animatorSet.playTogether(this.LIZJ);
            return animator;
        }
        return animator;
    }

    public final void setDuration(long j) {
        this.LJFF = j;
    }

    public final void setInterpolator(TimeInterpolator timeInterpolator) {
        this.LJIIIIZZ = timeInterpolator;
    }

    public final void setOnEnd(Function0<Unit> function0) {
        this.LJII = function0;
    }

    public final void setOnStart(Function0<Unit> function0) {
        this.LJI = function0;
    }

    public final void setRepeatCount(int i) {
        this.LJ = i;
    }

    public final void setStartDelay(long j) {
        this.LJIIIZ = j;
    }

    public final void setTargets(List<? extends View> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LIZLLL = list;
    }

    public AnAnimator(boolean z) {
        Animator animatorSet;
        this.LIZ = z;
        if (z) {
            animatorSet = new FrameAnimatorSet();
        } else {
            animatorSet = new AnimatorSet();
        }
        this.LIZIZ = animatorSet;
        this.LIZJ = new ArrayList<>();
        this.LIZLLL = new ArrayList();
        this.LJFF = 300L;
    }

    public final void alpha(float[] values, Function1<Object, Unit> function1) {
        Intrinsics.checkNotNullParameter(values, "values");
        Property<View, Float> ALPHA = View.ALPHA;
        Intrinsics.checkNotNullExpressionValue(ALPHA, "ALPHA");
        property(ALPHA, Arrays.copyOf(values, values.length), function1);
    }

    public final void colors(int[] colors, Function2<? super View, ? super Integer, Unit> onUpdate) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(onUpdate, "onUpdate");
        intValues(Arrays.copyOf(colors, colors.length), new ArgbEvaluator(), onUpdate);
    }

    public final void rotation(float[] values, Function1<Object, Unit> function1) {
        Intrinsics.checkNotNullParameter(values, "values");
        Property<View, Float> ROTATION = View.ROTATION;
        Intrinsics.checkNotNullExpressionValue(ROTATION, "ROTATION");
        property(ROTATION, Arrays.copyOf(values, values.length), function1);
    }

    public final void scale(float[] values, Function1<Object, Unit> function1) {
        Intrinsics.checkNotNullParameter(values, "values");
        scaleX(Arrays.copyOf(values, values.length), function1);
        scaleY(Arrays.copyOf(values, values.length), function1);
    }

    public final void scaleX(float[] values, Function1<Object, Unit> function1) {
        Intrinsics.checkNotNullParameter(values, "values");
        Property<View, Float> SCALE_X = View.SCALE_X;
        Intrinsics.checkNotNullExpressionValue(SCALE_X, "SCALE_X");
        property(SCALE_X, Arrays.copyOf(values, values.length), function1);
    }

    public final void scaleY(float[] values, Function1<Object, Unit> function1) {
        Intrinsics.checkNotNullParameter(values, "values");
        Property<View, Float> SCALE_Y = View.SCALE_Y;
        Intrinsics.checkNotNullExpressionValue(SCALE_Y, "SCALE_Y");
        property(SCALE_Y, Arrays.copyOf(values, values.length), function1);
    }

    public final void translationX(float[] values, Function1<Object, Unit> function1) {
        Intrinsics.checkNotNullParameter(values, "values");
        Property<View, Float> TRANSLATION_X = View.TRANSLATION_X;
        Intrinsics.checkNotNullExpressionValue(TRANSLATION_X, "TRANSLATION_X");
        property(TRANSLATION_X, Arrays.copyOf(values, values.length), function1);
    }

    public final void translationY(float[] values, Function1<Object, Unit> function1) {
        Intrinsics.checkNotNullParameter(values, "values");
        Property<View, Float> TRANSLATION_Y = View.TRANSLATION_Y;
        Intrinsics.checkNotNullExpressionValue(TRANSLATION_Y, "TRANSLATION_Y");
        property(TRANSLATION_Y, Arrays.copyOf(values, values.length), function1);
    }

    public final void width(float[] values, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(values, "values");
        floatValues(Arrays.copyOf(values, values.length), null, new ALambdaS938S0100000_1(function1, (Function1<? super Integer, Unit>) 0));
    }

    public final void path(Path path, Function3<? super View, ? super Float, ? super Float, Unit> onUpdate) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(onUpdate, "onUpdate");
        PathMeasure pathMeasure = new PathMeasure(path, false);
        floatValues(new float[]{0.0f, pathMeasure.getLength()}, null, new ALambdaS584S0200000_8(pathMeasure, (PathMeasure) onUpdate, (Function3<? super View, ? super Float, ? super Float, Unit>) 10));
    }

    public final void floatValues(float[] values, TypeEvaluator<?> typeEvaluator, Function2<? super View, ? super Float, Unit> onUpdate) {
        ValueAnimator valueAnimatorOfFloat;
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(onUpdate, "onUpdate");
        if (this.LIZ) {
            ValueFrameAnimator valueFrameAnimatorLIZ = ValueFrameAnimator.Companion.LIZ(Arrays.copyOf(values, values.length));
            valueFrameAnimatorLIZ.e = "FloatFrameAnimator";
            valueAnimatorOfFloat = valueFrameAnimatorLIZ;
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(Arrays.copyOf(values, values.length));
        }
        if (this.LIZLLL.isEmpty()) {
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(onUpdate, 51));
            if (typeEvaluator != null) {
                valueAnimatorOfFloat.setEvaluator(typeEvaluator);
            }
            this.LIZJ.add(valueAnimatorOfFloat);
            return;
        }
        Iterator<T> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0200000_1(onUpdate, (View) it.next(), 5));
            if (typeEvaluator != null) {
                valueAnimatorOfFloat.setEvaluator(typeEvaluator);
            }
            this.LIZJ.add(valueAnimatorOfFloat);
        }
    }

    public final void intValues(int[] values, TypeEvaluator<?> typeEvaluator, Function2<? super View, ? super Integer, Unit> onUpdate) {
        ValueAnimator valueAnimatorOfInt;
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(onUpdate, "onUpdate");
        if (this.LIZ) {
            ValueFrameAnimator valueFrameAnimatorLIZIZ = ValueFrameAnimator.Companion.LIZIZ(Arrays.copyOf(values, values.length));
            valueFrameAnimatorLIZIZ.e = "IntFrameAnimator";
            valueAnimatorOfInt = valueFrameAnimatorLIZIZ;
        } else {
            valueAnimatorOfInt = ValueAnimator.ofInt(Arrays.copyOf(values, values.length));
        }
        if (this.LIZLLL.isEmpty()) {
            valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(onUpdate, 52));
            if (typeEvaluator != null) {
                valueAnimatorOfInt.setEvaluator(typeEvaluator);
            }
            this.LIZJ.add(valueAnimatorOfInt);
            return;
        }
        Iterator<T> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            valueAnimatorOfInt.addUpdateListener(new AUListenerS208S0200000_1(onUpdate, (View) it.next(), 6));
            if (typeEvaluator != null) {
                valueAnimatorOfInt.setEvaluator(typeEvaluator);
            }
            this.LIZJ.add(valueAnimatorOfInt);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void property(Property<View, Float> property, float[] values, Function1<Object, Unit> function1) {
        ObjectAnimator objectAnimatorOfFloat;
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(values, "values");
        for (View view : this.LIZLLL) {
            if (this.LIZ) {
                ValueFrameAnimator valueFrameAnimatorLIZ = ValueFrameAnimator.Companion.LIZ(Arrays.copyOf(values, values.length));
                valueFrameAnimatorLIZ.addUpdateListener(new AUListenerS225S0200000_32(property, view, 21));
                valueFrameAnimatorLIZ.e = "PropertyFrameAnimator";
                objectAnimatorOfFloat = valueFrameAnimatorLIZ;
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, property, Arrays.copyOf(values, values.length));
            }
            objectAnimatorOfFloat.setRepeatCount(this.LJ);
            if (function1 != null) {
                objectAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(function1, 4));
            }
            this.LIZJ.add(objectAnimatorOfFloat);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void property(Property<View, Integer> property, int[] values, Function1<Object, Unit> function1) {
        ObjectAnimator objectAnimatorOfInt;
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(values, "values");
        for (View view : this.LIZLLL) {
            if (this.LIZ) {
                ValueFrameAnimator valueFrameAnimatorLIZIZ = ValueFrameAnimator.Companion.LIZIZ(Arrays.copyOf(values, values.length));
                valueFrameAnimatorLIZIZ.addUpdateListener(new AUListenerS225S0200000_32(property, view, 22));
                valueFrameAnimatorLIZIZ.e = "PropertyFrameAnimator";
                objectAnimatorOfInt = valueFrameAnimatorLIZIZ;
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(view, property, Arrays.copyOf(values, values.length));
            }
            objectAnimatorOfInt.setRepeatCount(this.LJ);
            if (function1 != null) {
                objectAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(function1, 5));
            }
            this.LIZJ.add(objectAnimatorOfInt);
        }
    }
}
