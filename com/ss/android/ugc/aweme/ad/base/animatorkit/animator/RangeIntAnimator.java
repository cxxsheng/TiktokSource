package com.ss.android.ugc.aweme.ad.base.animatorkit.animator;

import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.ValueAnimator;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class RangeIntAnimator extends BaseValueAnimator {
    /* JADX WARN: Illegal instructions before constructor call */
    public RangeIntAnimator(int[] values, Function1<? super Integer, Unit> doOnUpdate) {
        ValueAnimator valueAnimator;
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(doOnUpdate, "doOnUpdate");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(Arrays.copyOf(values, values.length));
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "ofInt(...)");
        super(12, valueAnimatorOfInt);
        ALambdaS885S0100000_1 aLambdaS885S0100000_1 = new ALambdaS885S0100000_1(doOnUpdate, (Function1<? super Boolean, Unit>) 56);
        Animator animator = this.LIZIZ;
        if ((animator instanceof ValueAnimator) && (valueAnimator = (ValueAnimator) animator) != null) {
            valueAnimator.addUpdateListener(new AUListenerS213S0100000_29(this, 33));
        }
        this.LJIIIZ = aLambdaS885S0100000_1;
    }
}
