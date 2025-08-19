package com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down;

import X.C04CE;
import X.C1034103uK;
import X.C1040703vO;
import X.InterfaceC1021603sJ;
import X.InterfaceC1028803tT;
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
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantCenterText;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfAmount;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterText;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfText;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S0311000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class UnLoginCountDownAnimationHandler {
    public final UnLoginCountDownBusinessOwner LIZ;
    public WeakReference<AnimatorSet> LIZIZ;
    public WeakReference<AnimatorSet> LIZJ;
    public WeakReference<ValueAnimator> LIZLLL;
    public WeakReference<ValueAnimator> LJ;
    public WeakReference<ValueAnimator> LJFF;
    public WeakReference<ValueAnimator> LJI;
    public WeakReference<AnimatorSet> LJII;
    public WeakReference<Function1<Boolean, Unit>> LJIIIIZZ;
    public final Lazy LJIIIZ;

    public final void LIZ() {
        AnimatorSet animatorSet;
        Function1<Boolean, Unit> function1;
        LIZJ();
        WeakReference<Function1<Boolean, Unit>> weakReference = this.LJIIIIZZ;
        if (weakReference != null && (function1 = weakReference.get()) != null) {
            function1.invoke(Boolean.FALSE);
        }
        this.LJIIIIZZ = null;
        LIZIZ();
        WeakReference<AnimatorSet> weakReference2 = this.LJII;
        if (weakReference2 != null && (animatorSet = weakReference2.get()) != null && animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        this.LJII = null;
        LIZLLL();
    }

    public final void LIZIZ() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        WeakReference<ValueAnimator> weakReference = this.LIZLLL;
        if (weakReference != null && (valueAnimator2 = weakReference.get()) != null && valueAnimator2.isRunning()) {
            valueAnimator2.cancel();
        }
        this.LIZLLL = null;
        WeakReference<ValueAnimator> weakReference2 = this.LJ;
        if (weakReference2 != null && (valueAnimator = weakReference2.get()) != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        this.LJ = null;
    }

    public final void LIZJ() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        WeakReference<AnimatorSet> weakReference = this.LIZIZ;
        if (weakReference != null && (animatorSet2 = weakReference.get()) != null && animatorSet2.isRunning()) {
            animatorSet2.cancel();
        }
        this.LIZIZ = null;
        WeakReference<AnimatorSet> weakReference2 = this.LIZJ;
        if (weakReference2 != null && (animatorSet = weakReference2.get()) != null && animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        this.LIZJ = null;
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LJIIIZ.getValue(), null);
    }

    public final void LIZLLL() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        WeakReference<ValueAnimator> weakReference = this.LJFF;
        if (weakReference != null && (valueAnimator2 = weakReference.get()) != null && valueAnimator2.isRunning()) {
            valueAnimator2.cancel();
        }
        this.LJFF = null;
        WeakReference<ValueAnimator> weakReference2 = this.LJI;
        if (weakReference2 != null && (valueAnimator = weakReference2.get()) != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        this.LJI = null;
    }

    public UnLoginCountDownAnimationHandler(UnLoginCountDownBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy((UnLoginCountDownAnimationHandler$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down.UnLoginCountDownAnimationHandler$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "UnLoginCountDownAnimationHandler$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void LJ(final LottieAnimationView lottieAnimationView) {
        LIZLLL();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) lottieAnimationView, 295));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03pE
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

    public final void LJFF(final View view) {
        LIZIZ();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 296));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03cv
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

    public final void LJI(View view, C1034103uK pendantState, CoinPendantConf bubbleConfData, Function1<? super Boolean, Unit> onEnd) {
        int iIntValue;
        boolean z;
        String iconText;
        String strValueOf;
        boolean z2;
        int iIntValue2;
        int iIntValue3;
        String content;
        Integer bubbleShowSeconds;
        Integer rewardAmountType;
        Integer rewardAmountType2;
        CoinPendantConfCenterText subTitle;
        CoinPendantConfCenterText title;
        C1040703vO c1040703vO;
        C1040703vO c1040703vO2;
        Intrinsics.checkNotNullParameter(pendantState, "pendantState");
        Intrinsics.checkNotNullParameter(bubbleConfData, "bubbleConfData");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        LIZJ();
        C04CE c04ce = C04CE.LIZIZ;
        c04ce.extendAnimationHelper().LJFF(view);
        boolean z3 = view instanceof C1040703vO;
        String content2 = null;
        if (z3 && (c1040703vO2 = (C1040703vO) view) != null) {
            c1040703vO2.LIZ(bubbleConfData);
        }
        CoinPendantConfBubble bubble = bubbleConfData.getBubble();
        if (bubble == null) {
            onEnd.invoke(Boolean.TRUE);
            return;
        }
        Integer showDelayMillisecond = bubble.getShowDelayMillisecond();
        int iIntValue4 = 0;
        if (showDelayMillisecond != null) {
            iIntValue = showDelayMillisecond.intValue();
        } else {
            iIntValue = 0;
        }
        if (pendantState.LIZ == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z3 && (c1040703vO = (C1040703vO) view) != null) {
            c1040703vO.LIZIZ(bubbleConfData, z);
        }
        CoinPendantCenterText centerText = bubbleConfData.getCenterText();
        if (centerText != null && (title = centerText.getTitle()) != null) {
            iconText = title.getText();
        } else {
            iconText = null;
        }
        CoinPendantCenterText centerText2 = bubbleConfData.getCenterText();
        if (centerText2 != null && (subTitle = centerText2.getSubTitle()) != null) {
            strValueOf = subTitle.getText();
        } else {
            strValueOf = null;
        }
        CoinPendantConfAmount amount = bubbleConfData.getAmount();
        if (amount != null && (rewardAmountType2 = amount.getRewardAmountType()) != null && rewardAmountType2.intValue() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 || (amount != null && (rewardAmountType = amount.getRewardAmountType()) != null && rewardAmountType.intValue() == 2)) {
            iconText = amount.getIconText();
            Integer currentCount = amount.getCurrentCount();
            if (currentCount != null) {
                iIntValue2 = currentCount.intValue();
            } else {
                iIntValue2 = 0;
            }
            Integer increaseCount = amount.getIncreaseCount();
            if (increaseCount != null) {
                iIntValue3 = increaseCount.intValue();
            } else {
                iIntValue3 = 0;
            }
            int i = iIntValue2 + iIntValue3;
            Integer rewardAmountType3 = amount.getRewardAmountType();
            if (rewardAmountType3 != null && rewardAmountType3.intValue() == 1) {
                strValueOf = String.valueOf(i);
            } else {
                strValueOf = String.valueOf(i / 100.0f);
            }
        }
        InterfaceC1028803tT interfaceC1028803tTEventHelper = c04ce.eventHelper();
        StringBuilder sb = new StringBuilder();
        sb.append(iconText);
        sb.append(';');
        sb.append(strValueOf);
        sb.append(';');
        CoinPendantConfText bubbleTitle = bubble.getBubbleTitle();
        if (bubbleTitle != null) {
            content = bubbleTitle.getContent();
        } else {
            content = null;
        }
        sb.append(content);
        sb.append(';');
        CoinPendantConfText bubbleSubTitle = bubble.getBubbleSubTitle();
        if (bubbleSubTitle != null) {
            content2 = bubbleSubTitle.getContent();
        }
        sb.append(content2);
        interfaceC1028803tTEventHelper.LJIIIZ(sb.toString(), bubbleConfData.getLogExtra());
        CoinPendantConfBubble bubble2 = bubbleConfData.getBubble();
        if (bubble2 != null && (bubbleShowSeconds = bubble2.getBubbleShowSeconds()) != null) {
            iIntValue4 = bubbleShowSeconds.intValue();
        }
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iIntValue4, 2);
        if (view != null) {
            InterfaceC1021603sJ interfaceC1021603sJExtendAnimationHelper = c04ce.extendAnimationHelper();
            this.LIZ.getClass();
            this.LIZIZ = new WeakReference<>(interfaceC1021603sJExtendAnimationHelper.LJ(view, z, 99992, iIntValue, new ALambdaS1S0311000_1(iCoerceAtLeast, (int) this, (UnLoginCountDownAnimationHandler) onEnd, (Function1<? super Boolean, Unit>) view, (View) z, true)));
        }
    }
}
