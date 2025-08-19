package com.bytedance.android.shopping.inflow.cardui.product.header.animation;

import X.C342350DNm;
import Y.AUListenerS194S0100000_7;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.bytedance.android.shopping.inflow.cardui.product.header.ProductCardHeader;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class BannerIndicatorAnimator {
    public final ProductCardHeader LIZ;
    public final AUListenerS194S0100000_7 LIZIZ;
    public final C342350DNm LIZJ;
    public final Lazy LIZLLL;

    public final ValueAnimator LIZ() {
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ValueAnimator) value;
    }

    public final void LIZIZ() {
        if (LIZ().isRunning()) {
            return;
        }
        LIZ().addUpdateListener(this.LIZIZ);
        TimonTransmit.android_animation_Animator_addListener(LIZ(), this.LIZJ);
        LIZ().start();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0DNm] */
    public BannerIndicatorAnimator(ProductCardHeader banner) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        this.LIZ = banner;
        this.LIZIZ = new AUListenerS194S0100000_7(this, 11);
        this.LIZJ = new AnimatorListenerAdapter() { // from class: X.0DNm
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZ().removeAllUpdateListeners();
                this.a.LIZ().removeAllListeners();
                this.a.LIZ.LJ(1.0f, true);
            }
        };
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(31));
    }
}
