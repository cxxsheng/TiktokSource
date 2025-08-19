package com.bytedance.android.livesdk.utils;

import X.C937180aO1;
import X.C937190aO2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class WidgetAnimUtil {
    public static final WidgetAnimUtil INSTANCE = new WidgetAnimUtil();
    public static boolean LIZ;

    public final Animator startShowAlphaAnim(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        if (LIZ) {
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.04X6
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    view.setVisibility(0);
                }
            });
        }
        UtilityKotlinExtentionsKt.LJIL(view);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    public final Animator startHideAlphaAnim(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        Class cls = Boolean.TYPE;
        Boolean bool = Boolean.TRUE;
        Gson gson = C937190aO2.LIZ;
        Object objLJ = C937180aO1.LJ("live_enable_widget_gone_after_anchor_biz_panel", cls, bool, false);
        Intrinsics.checkNotNullExpressionValue(objLJ, "getValue(...)");
        boolean zBooleanValue = ((Boolean) objLJ).booleanValue();
        LIZ = zBooleanValue;
        if (zBooleanValue) {
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.04X5
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    view.setVisibility(8);
                }
            });
        }
        UtilityKotlinExtentionsKt.LJIJI(view);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }
}
