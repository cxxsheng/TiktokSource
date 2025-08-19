package com.bytedance.android.shopping.infeed.ui;

import X.C20618715fS;
import Y.AUListenerS225S0100000_42;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.bytedance.android.shopping.infeed.weights.InFeedProductHeaderView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class InFeedProductBannerIndicatorAnimator {
    public final InFeedProductHeaderView LIZ;
    public final AUListenerS225S0100000_42 LIZIZ;
    public final C20618715fS LIZJ;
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

    /* JADX WARN: Type inference failed for: r0v2, types: [X.15fS] */
    public InFeedProductBannerIndicatorAnimator(InFeedProductHeaderView banner) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        this.LIZ = banner;
        this.LIZIZ = new AUListenerS225S0100000_42(this, 4);
        this.LIZJ = new AnimatorListenerAdapter() { // from class: X.15fS
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZ().removeAllUpdateListeners();
                this.a.LIZ().removeAllListeners();
                InFeedProductHeaderView inFeedProductHeaderView = this.a.LIZ;
                inFeedProductHeaderView.c.LIZJ(1.0f);
                int i = inFeedProductHeaderView.l + 1;
                inFeedProductHeaderView.i = new RunnableC20619515fa(inFeedProductHeaderView);
                inFeedProductHeaderView.a.smoothScrollToPosition(i);
            }
        };
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(29));
    }
}
