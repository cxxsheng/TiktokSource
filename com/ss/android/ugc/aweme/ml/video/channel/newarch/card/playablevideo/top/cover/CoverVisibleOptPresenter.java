package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.cover;

import X.AbstractC2204171B8i;
import X.C0ME3;
import X.C1685440tqt;
import X.C1686130ts0;
import X.C1686170ts4;
import X.C1687660tuT;
import Y.AUListenerS217S0100000_33;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelNewRouteExp;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.abtest.PlayableVideoNewArchCoverExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class CoverVisibleOptPresenter extends AbstractC2204171B8i {
    public final ValueAnimator a;

    public final void LIZ() {
        if (((Number) PlayableVideoNewArchCoverExp.LIZ.getValue()).intValue() > 0) {
            if (this.a.isRunning()) {
                this.a.cancel();
            }
            View rootView = getRootView();
            if (rootView != null) {
                rootView.setAlpha(1.0f);
            }
        }
        View rootView2 = getRootView();
        if (rootView2 != null) {
            ViewExtensionsKt.LJIIIIZZ(rootView2);
        }
    }

    public CoverVisibleOptPresenter() {
        long jIntValue;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
        this.a = valueAnimatorOfFloat;
        Lazy lazy = PlayableVideoNewArchCoverExp.LIZ;
        if (((Number) lazy.getValue()).intValue() > 0) {
            jIntValue = ((Number) lazy.getValue()).intValue();
        } else {
            jIntValue = 200;
        }
        valueAnimatorOfFloat.setDuration(jIntValue);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS217S0100000_33(this, 19));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0ttQ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View rootView = this.a.getRootView();
                if (rootView != null) {
                    rootView.setLayerType(2, null);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View rootView = this.a.getRootView();
                if (rootView != null) {
                    rootView.setLayerType(0, null);
                }
                View rootView2 = this.a.getRootView();
                if (rootView2 != null) {
                    ViewExtensionsKt.makeGone(rootView2);
                }
                View rootView3 = this.a.getRootView();
                if (rootView3 != null) {
                    rootView3.setAlpha(1.0f);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View rootView = this.a.getRootView();
                if (rootView != null) {
                    rootView.setLayerType(0, null);
                }
                View rootView2 = this.a.getRootView();
                if (rootView2 != null) {
                    ViewExtensionsKt.makeGone(rootView2);
                }
                View rootView3 = this.a.getRootView();
                if (rootView3 != null) {
                    rootView3.setAlpha(1.0f);
                }
            }
        });
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C1686130ts0.class), new ALambdaS917S0100000_33(this, 438));
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C1686170ts4.class), new ALambdaS917S0100000_33(this, 439));
        if (!((Boolean) MLChannelNewRouteExp.LIZLLL.getValue()).booleanValue()) {
            C0ME3 pageContext = getPageContext();
            pageContext.WE0(Reflection.getOrCreateKotlinClass(C1687660tuT.class), pageContext.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS917S0100000_33(this, 440));
            return;
        }
        C0ME3 pageContext2 = getPageContext();
        pageContext2.WE0(Reflection.getOrCreateKotlinClass(C1685440tqt.class), pageContext2.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS917S0100000_33(this, 441));
    }
}
