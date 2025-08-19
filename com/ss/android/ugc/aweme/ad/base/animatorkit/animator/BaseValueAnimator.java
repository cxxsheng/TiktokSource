package com.ss.android.ugc.aweme.ad.base.animatorkit.animator;

import android.animation.ValueAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class BaseValueAnimator extends BaseAnimator {
    public Function1<? super ValueAnimator, Unit> LJIIIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseValueAnimator(int i, ValueAnimator animator) {
        super(i, animator);
        Intrinsics.checkNotNullParameter(animator, "animator");
        this.LJIIIZ = AFLambdaS387S0000000_29.get$arr$(30);
    }
}
