package com.bytedance.android.shopping.deepfeed.ui;

import X.C20618615fR;
import Y.AUListenerS225S0100000_42;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.bytedance.android.shopping.deepfeed.weights.DeepFeedProductHeaderView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class DeepFeedProductBannerIndicatorAnimator {
    public final DeepFeedProductHeaderView LIZ;
    public final AUListenerS225S0100000_42 LIZIZ;
    public final C20618615fR LIZJ;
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

    /* JADX WARN: Type inference failed for: r0v2, types: [X.15fR] */
    public DeepFeedProductBannerIndicatorAnimator(DeepFeedProductHeaderView banner) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        this.LIZ = banner;
        this.LIZIZ = new AUListenerS225S0100000_42(this, 3);
        this.LIZJ = new AnimatorListenerAdapter() { // from class: X.15fR
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZ().removeAllUpdateListeners();
                this.a.LIZ().removeAllListeners();
                DeepFeedProductHeaderView deepFeedProductHeaderView = this.a.LIZ;
                deepFeedProductHeaderView.b.LIZJ(1.0f);
                int i = deepFeedProductHeaderView.k + 1;
                deepFeedProductHeaderView.h = new RunnableC20619415fZ(deepFeedProductHeaderView);
                deepFeedProductHeaderView.a.smoothScrollToPosition(i);
            }
        };
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(28));
    }
}
