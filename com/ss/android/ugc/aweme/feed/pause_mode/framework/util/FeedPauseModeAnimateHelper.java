package com.ss.android.ugc.aweme.feed.pause_mode.framework.util;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedPauseModeAnimateHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS297S0000000_1.get$arr$(379));

    public static Animator LIZIZ(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        int height = view.getHeight();
        if (height <= 0) {
            return null;
        }
        if (!z) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            view.setVisibility(8);
            return null;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(height, 0);
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(view, 130));
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.start();
        }
        return valueAnimatorOfInt;
    }

    public static void LIZJ(View view, boolean z) {
        if (view == null) {
            return;
        }
        if (!z) {
            view.setAlpha(1.0f);
            view.setVisibility(0);
            return;
        }
        view.setVisibility(0);
        view.setAlpha(0.0f);
        ViewPropertyAnimator duration = view.animate().alpha(1.0f).setDuration(200L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        duration.start();
    }

    public static void LIZ(final View view, final boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (!z2) {
            view.setAlpha(0.0f);
            if (z) {
                view.setVisibility(8);
                return;
            } else {
                view.setVisibility(4);
                return;
            }
        }
        view.setAlpha(1.0f);
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction = view.animate().alpha(0.0f).setDuration(200L).withEndAction(new Runnable() { // from class: X.03Xr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z) {
                    view.setVisibility(8);
                } else {
                    view.setVisibility(4);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorWithEndAction, "withEndAction(...)");
        viewPropertyAnimatorWithEndAction.start();
    }
}
