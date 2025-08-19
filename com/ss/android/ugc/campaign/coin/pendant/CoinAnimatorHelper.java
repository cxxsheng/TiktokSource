package com.ss.android.ugc.campaign.coin.pendant;

import X.C975203kp;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.os.Message;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class CoinAnimatorHelper extends TransmitHandler {
    public CoinPendantView r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public AnimatorSet f13763t;

    public CoinAnimatorHelper() {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
        } finally {
            StackCarrier.restore();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, android.animation.AnimatorSet] */
    public final AnimatorSet LJI(final C975203kp c975203kp, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03) {
        final float translationX;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (objectRef.element == 0) {
            objectRef.element = new AnimatorSet();
        }
        CoinPendantView coinPendantView = this.r;
        if (coinPendantView != null) {
            translationX = coinPendantView.getTranslationX();
        } else {
            translationX = 0.0f;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(c975203kp.LIZ, c975203kp.LIZIZ);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "ofInt(...)");
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ss.android.ugc.campaign.coin.pendant.CoinAnimatorHelper$playBubbleAnimator$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator animation) {
                CoinPendantView coinPendantView2;
                ConstraintLayout expandBubbleLayout;
                ViewGroup.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(animation, "animation");
                Object animatedValue = animation.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) animatedValue).intValue();
                CoinPendantView coinPendantView3 = this.a.r;
                if (coinPendantView3 != null && (expandBubbleLayout = coinPendantView3.getExpandBubbleLayout()) != null && (layoutParams = expandBubbleLayout.getLayoutParams()) != null) {
                    layoutParams.width = iIntValue;
                }
                CoinPendantView coinPendantView4 = this.a.r;
                if (coinPendantView4 != null && coinPendantView4.getCurrentFloatingState() == 2 && (coinPendantView2 = this.a.r) != null) {
                    coinPendantView2.setTranslationX((translationX - iIntValue) + c975203kp.LIZ);
                }
                ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(this.a, 541));
            }
        });
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(c975203kp.LIZJ, c975203kp.LIZLLL);
        valueAnimatorOfInt2.addUpdateListener(new AUListenerS189S0100000_1(this, 319));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(c975203kp.LJ, c975203kp.LJFF);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(this, 320));
        AnimatorSet animatorSet = (AnimatorSet) objectRef.element;
        if (animatorSet != null) {
            animatorSet.setDuration(c975203kp.LJI);
        }
        AnimatorSet animatorSet2 = (AnimatorSet) objectRef.element;
        if (animatorSet2 != null) {
            animatorSet2.playTogether(valueAnimatorOfInt, valueAnimatorOfInt2, valueAnimatorOfFloat);
        }
        Animator animator = (Animator) objectRef.element;
        if (animator != null) {
            TimonTransmit.android_animation_Animator_addListener(animator, new AnimatorListenerAdapter() { // from class: X.03kq
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    AnimatorSet animatorSet3 = objectRef.element;
                    if (animatorSet3 != null) {
                        TimonTransmit.android_animation_Animator_removeListener(animatorSet3, this);
                    }
                    Function0<Unit> function04 = function03;
                    if (function04 != null) {
                        function04.invoke();
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation, z);
                    Function0<Unit> function04 = function0;
                    if (function04 != null) {
                        function04.invoke();
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation, z);
                    objectRef.element = null;
                    Function0<Unit> function04 = function02;
                    if (function04 != null) {
                        function04.invoke();
                    }
                }
            });
        }
        AnimatorSet animatorSet3 = (AnimatorSet) objectRef.element;
        if (animatorSet3 != null) {
            animatorSet3.start();
        }
        return (AnimatorSet) objectRef.element;
    }
}
