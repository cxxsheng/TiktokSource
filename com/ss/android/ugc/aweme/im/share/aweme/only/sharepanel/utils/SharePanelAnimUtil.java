package com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.utils;

import X.InterpolatorC699100RNp;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS208S0100000_23;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SharePanelAnimUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(714));

    public static ValueAnimator LIZ(int i, View targetView) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        int height = targetView.getHeight();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(height, i);
        if (height == i) {
            Intrinsics.checkNotNull(valueAnimatorOfInt);
            return valueAnimatorOfInt;
        }
        valueAnimatorOfInt.setDuration(150L);
        valueAnimatorOfInt.setInterpolator((InterpolatorC699100RNp) LIZ.getValue());
        valueAnimatorOfInt.addUpdateListener(new AUListenerS208S0100000_23(targetView, 16));
        valueAnimatorOfInt.start();
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        return valueAnimatorOfInt;
    }

    public static void LIZIZ(RecyclerView targetView, boolean z) {
        float f;
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(targetView.getAlpha(), f);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.setInterpolator((InterpolatorC699100RNp) LIZ.getValue());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) targetView, 350));
        valueAnimatorOfFloat.start();
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
    }
}
