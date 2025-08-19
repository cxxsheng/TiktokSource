package com.ss.android.ugc.aweme.ad.feed.quickpendant.presenter.normalad;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.uikit.animator.CubicBezierInterpolator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PendantAnimFactory {
    public static float LIZIZ(float f) {
        return UnitUtils.dp2px(f);
    }

    public static Function0 LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 0.25f, 1.1f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        final ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "ScaleY", 0.5f, 0.78f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
        objectAnimatorOfFloat.setDuration(240L);
        objectAnimatorOfFloat2.setDuration(240L);
        objectAnimatorOfFloat.setInterpolator(new CubicBezierInterpolator(0.6f, 0.0f, 0.4f, 1.0f));
        objectAnimatorOfFloat2.setInterpolator(new CubicBezierInterpolator(0.6f, 0.0f, 0.4f, 1.0f));
        final ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "translationY", LIZIZ(23.0f), LIZIZ(-25.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
        objectAnimatorOfFloat3.setDuration(240L);
        objectAnimatorOfFloat3.setInterpolator(new CubicBezierInterpolator(0.0f, 0.0f, 0.4f, 1.0f));
        final ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "scaleX", 1.1f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat4, "ofFloat(...)");
        final ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, "ScaleY", 0.78f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat5, "ofFloat(...)");
        objectAnimatorOfFloat4.setDuration(240L);
        objectAnimatorOfFloat5.setDuration(240L);
        objectAnimatorOfFloat4.setInterpolator(new CubicBezierInterpolator(0.6f, 0.0f, 0.7f, 1.0f));
        objectAnimatorOfFloat5.setInterpolator(new CubicBezierInterpolator(0.6f, 0.0f, 0.7f, 1.0f));
        final ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view, "translationY", LIZIZ(-25.0f), LIZIZ(6.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat6, "ofFloat(...)");
        objectAnimatorOfFloat6.setDuration(240L);
        objectAnimatorOfFloat6.setInterpolator(new CubicBezierInterpolator(0.6f, 0.0f, 0.7f, 1.0f));
        final ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, "translationY", LIZIZ(6.0f), LIZIZ(0.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat7, "ofFloat(...)");
        objectAnimatorOfFloat7.setDuration(240L);
        objectAnimatorOfFloat7.setInterpolator(new CubicBezierInterpolator(0.3f, 0.0f, 0.7f, 1.0f));
        return new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.ad.feed.quickpendant.presenter.normalad.PendantAnimFactory$createAnimation$invoke$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat4);
                animatorSet.start();
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat5);
                animatorSet2.start();
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.playSequentially(objectAnimatorOfFloat3, objectAnimatorOfFloat6, objectAnimatorOfFloat7);
                animatorSet3.start();
                return Unit.INSTANCE;
            }
        };
    }
}
