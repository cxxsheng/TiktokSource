package com.ss.android.ugc.campaign.coin.alienation.watch_video_experience;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.view.View;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class WatchExperienceAnimationHandler {
    public final WatchVideoExperienceBusinessOwner LIZ;
    public WeakReference<AnimatorSet> LIZIZ;
    public WeakReference<AnimatorSet> LIZJ;
    public WeakReference<ValueAnimator> LIZLLL;
    public WeakReference<ValueAnimator> LJ;
    public WeakReference<ValueAnimator> LJFF;
    public WeakReference<ValueAnimator> LJI;
    public WeakReference<AnimatorSet> LJII;
    public WeakReference<Function1<Boolean, Unit>> LJIIIIZZ;
    public final Lazy LJIIIZ;

    public final void LJ() {
        AnimatorSet animatorSet;
        WeakReference<AnimatorSet> weakReference = this.LJII;
        this.LJII = null;
        if (weakReference != null && (animatorSet = weakReference.get()) != null && animatorSet.isRunning()) {
            animatorSet.cancel();
        }
    }

    public final void LIZ() {
        Function1<Boolean, Unit> function1;
        LIZJ();
        WeakReference<Function1<Boolean, Unit>> weakReference = this.LJIIIIZZ;
        this.LJIIIIZZ = null;
        if (weakReference != null && (function1 = weakReference.get()) != null) {
            function1.invoke(Boolean.FALSE);
        }
        LIZIZ();
        LJ();
        LIZLLL();
    }

    public final void LIZIZ() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        WeakReference<ValueAnimator> weakReference = this.LIZLLL;
        this.LIZLLL = null;
        if (weakReference != null && (valueAnimator2 = weakReference.get()) != null && valueAnimator2.isRunning()) {
            valueAnimator2.cancel();
        }
        WeakReference<ValueAnimator> weakReference2 = this.LJ;
        this.LJ = null;
        if (weakReference2 != null && (valueAnimator = weakReference2.get()) != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
    }

    public final void LIZJ() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        WeakReference<AnimatorSet> weakReference = this.LIZIZ;
        this.LIZIZ = null;
        if (weakReference != null && (animatorSet2 = weakReference.get()) != null && animatorSet2.isRunning()) {
            animatorSet2.cancel();
        }
        WeakReference<AnimatorSet> weakReference2 = this.LIZJ;
        this.LIZJ = null;
        if (weakReference2 != null && (animatorSet = weakReference2.get()) != null && animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LJIIIZ.getValue(), null);
    }

    public final void LIZLLL() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        WeakReference<ValueAnimator> weakReference = this.LJFF;
        this.LJFF = null;
        if (weakReference != null && (valueAnimator2 = weakReference.get()) != null && valueAnimator2.isRunning()) {
            valueAnimator2.cancel();
        }
        WeakReference<ValueAnimator> weakReference2 = this.LJI;
        this.LJI = null;
        if (weakReference2 != null && (valueAnimator = weakReference2.get()) != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
    }

    public WatchExperienceAnimationHandler(WatchVideoExperienceBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy((WatchExperienceAnimationHandler$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchExperienceAnimationHandler$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "WatchExperienceAnimationHandler$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void LJFF(final LottieAnimationView lottieAnimationView) {
        LIZLLL();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) lottieAnimationView, 303));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03pF
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.cancelAnimation();
                }
                LottieAnimationView lottieAnimationView3 = lottieAnimationView;
                if (lottieAnimationView3 != null) {
                    lottieAnimationView3.setFrame(0);
                }
                LottieAnimationView lottieAnimationView4 = lottieAnimationView;
                if (lottieAnimationView4 != null) {
                    UIUtils.setViewVisibility(lottieAnimationView4, 8);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.cancelAnimation();
                }
                LottieAnimationView lottieAnimationView3 = lottieAnimationView;
                if (lottieAnimationView3 != null) {
                    lottieAnimationView3.setFrame(0);
                }
                LottieAnimationView lottieAnimationView4 = lottieAnimationView;
                if (lottieAnimationView4 != null) {
                    UIUtils.setViewVisibility(lottieAnimationView4, 8);
                }
            }
        });
        valueAnimatorOfFloat.start();
        this.LJI = new WeakReference<>(valueAnimatorOfFloat);
    }

    public final void LJI(final View view) {
        LIZIZ();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 304));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03cx
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view2 = view;
                if (view2 != null) {
                    UIUtils.setViewVisibility(view2, 0);
                }
            }
        });
        valueAnimatorOfFloat.start();
        this.LIZLLL = new WeakReference<>(valueAnimatorOfFloat);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(android.view.View r20, X.C1034103uK r21, com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r22, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r23) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchExperienceAnimationHandler.LJII(android.view.View, X.03uK, com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf, kotlin.jvm.functions.Function1):void");
    }
}
