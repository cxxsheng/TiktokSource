package com.ss.android.ugc.aweme.comment.util;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.widget.TextView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class CommentFoldAnimationUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS297S0000000_1.get$arr$(159));

    public static Animator LIZ(TextView view, int i, int i2, AnimatorListenerAdapter animatorListenerAdapter) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (i == i2) {
            Animator animator = (Animator) LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(animator, "<get-emptyAnimator>(...)");
            return animator;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(view, 107));
        if (valueAnimatorOfInt.isRunning()) {
            valueAnimatorOfInt.cancel();
        }
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, animatorListenerAdapter);
        return valueAnimatorOfInt;
    }
}
