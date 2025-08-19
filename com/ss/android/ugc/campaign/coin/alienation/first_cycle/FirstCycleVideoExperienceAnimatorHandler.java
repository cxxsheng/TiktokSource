package com.ss.android.ugc.campaign.coin.alienation.first_cycle;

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
import android.graphics.Typeface;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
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
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class FirstCycleVideoExperienceAnimatorHandler {
    public final FirstCycleVideoExperienceBusinessOwner LIZ;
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
        this.LJIIIIZZ = null;
        if (weakReference != null && (function1 = weakReference.get()) != null) {
            function1.invoke(Boolean.FALSE);
        }
        LIZIZ();
        WeakReference<AnimatorSet> weakReference2 = this.LJII;
        this.LJII = null;
        if (weakReference2 != null && (animatorSet = weakReference2.get()) != null && animatorSet.isRunning()) {
            animatorSet.cancel();
        }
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

    public FirstCycleVideoExperienceAnimatorHandler(FirstCycleVideoExperienceBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy((FirstCycleVideoExperienceAnimatorHandler$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.alienation.first_cycle.FirstCycleVideoExperienceAnimatorHandler$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "FirstCycleVideoExperienceAnimatorHandler$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void LJ(final LottieAnimationView lottieAnimationView) {
        LIZLLL();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) lottieAnimationView, 273));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03pD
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
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 274));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03cs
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

    public static void LJII(CoinPendantConf coinPendantConf, View view, String str, long j) {
        String guideType;
        C1040703vO c1040703vO;
        if (coinPendantConf != null) {
            guideType = coinPendantConf.getGuideType();
        } else {
            guideType = null;
        }
        if (Intrinsics.areEqual(guideType, "expected_construction_first_circle_task_count") && str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "ss", false, 2, (Object) null)) {
            String strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "ss", String.valueOf(j), false, 4, (Object) null);
            if ((view instanceof C1040703vO) && (c1040703vO = (C1040703vO) view) != null) {
                if (strReplace$default == null) {
                    strReplace$default = "";
                }
                c1040703vO.setSubContent(strReplace$default);
            }
        }
    }

    public final void LJI(String str, View view, C1034103uK pendantState, CoinPendantConf bubbleConfData, long j, Function1<? super Boolean, Unit> onEnd) {
        String content;
        C1040703vO c1040703vO;
        int iIntValue;
        boolean z;
        String strReplace$default;
        Integer bubbleShowSeconds;
        C1040703vO c1040703vO2;
        C1040703vO c1040703vO3;
        Typeface typeface;
        CoinPendantConfText bubbleSubTitle;
        boolean zAreEqual;
        CoinPendantConfText bubbleTitle;
        CoinPendantConfText bubbleSubTitle2;
        C1040703vO c1040703vO4;
        Intrinsics.checkNotNullParameter(pendantState, "pendantState");
        Intrinsics.checkNotNullParameter(bubbleConfData, "bubbleConfData");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        LIZJ();
        C04CE c04ce = C04CE.LIZIZ;
        c04ce.extendAnimationHelper().LJFF(view);
        boolean z2 = view instanceof C1040703vO;
        String content2 = null;
        if (z2 && (c1040703vO4 = (C1040703vO) view) != null) {
            c1040703vO4.LIZ(bubbleConfData);
        }
        CoinPendantConfBubble bubble = bubbleConfData.getBubble();
        if (bubble != null && (bubbleSubTitle2 = bubble.getBubbleSubTitle()) != null) {
            content = bubbleSubTitle2.getContent();
        } else {
            content = null;
        }
        LJII(bubbleConfData, view, content, j);
        if (z2) {
            c1040703vO = (C1040703vO) view;
        } else {
            c1040703vO = null;
        }
        int iIntValue2 = 0;
        if (c1040703vO != null) {
            CoinPendantConfBubble bubble2 = bubbleConfData.getBubble();
            if (bubble2 != null && (bubbleTitle = bubble2.getBubbleTitle()) != null) {
                zAreEqual = Intrinsics.areEqual(bubbleTitle.getNeedBold(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            c1040703vO.setMainTitleBold(zAreEqual);
        }
        if (z2 && (c1040703vO3 = (C1040703vO) view) != null) {
            CoinPendantConfBubble bubble3 = bubbleConfData.getBubble();
            if (bubble3 != null && (bubbleSubTitle = bubble3.getBubbleSubTitle()) != null && Intrinsics.areEqual(bubbleSubTitle.getNeedBold(), Boolean.TRUE)) {
                typeface = Typeface.DEFAULT_BOLD;
            } else {
                typeface = Typeface.DEFAULT;
            }
            c1040703vO3.setSubBold(typeface);
        }
        CoinPendantConfBubble bubble4 = bubbleConfData.getBubble();
        if (bubble4 == null) {
            onEnd.invoke(Boolean.TRUE);
            return;
        }
        Integer showDelayMillisecond = bubble4.getShowDelayMillisecond();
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
        if (z2 && (c1040703vO2 = (C1040703vO) view) != null) {
            c1040703vO2.LIZIZ(bubbleConfData, z);
        }
        CoinPendantConfText bubbleSubTitle3 = bubble4.getBubbleSubTitle();
        if (bubbleSubTitle3 != null) {
            strReplace$default = bubbleSubTitle3.getContent();
        } else {
            strReplace$default = null;
        }
        if (Intrinsics.areEqual(bubbleConfData.getGuideType(), "expected_construction_first_circle_task_count") && strReplace$default != null && StringsKt__StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) "ss", false, 2, (Object) null)) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, "ss", String.valueOf(j), false, 4, (Object) null);
        }
        if (TextUtils.isEmpty(str)) {
            InterfaceC1028803tT interfaceC1028803tTEventHelper = c04ce.eventHelper();
            StringBuilder sb = StringBuilderCache.get();
            CoinPendantConfText bubbleTitle2 = bubble4.getBubbleTitle();
            if (bubbleTitle2 != null) {
                content2 = bubbleTitle2.getContent();
            }
            sb.append(content2);
            sb.append(';');
            sb.append(strReplace$default);
            interfaceC1028803tTEventHelper.LJIIIZ(StringBuilderCache.release(sb), bubbleConfData.getLogExtra());
        } else {
            InterfaceC1028803tT interfaceC1028803tTEventHelper2 = c04ce.eventHelper();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(';');
            CoinPendantConfText bubbleTitle3 = bubble4.getBubbleTitle();
            if (bubbleTitle3 != null) {
                content2 = bubbleTitle3.getContent();
            }
            sb2.append(content2);
            sb2.append(';');
            sb2.append(strReplace$default);
            interfaceC1028803tTEventHelper2.LJIIIZ(StringBuilderCache.release(sb2), bubbleConfData.getLogExtra());
        }
        CoinPendantConfBubble bubble5 = bubbleConfData.getBubble();
        if (bubble5 != null && (bubbleShowSeconds = bubble5.getBubbleShowSeconds()) != null) {
            iIntValue2 = bubbleShowSeconds.intValue();
        }
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iIntValue2, 2);
        if (view != null) {
            InterfaceC1021603sJ interfaceC1021603sJExtendAnimationHelper = c04ce.extendAnimationHelper();
            this.LIZ.getClass();
            this.LIZIZ = new WeakReference<>(interfaceC1021603sJExtendAnimationHelper.LJ(view, z, 99991, iIntValue, new ALambdaS1S0311000_1(iCoerceAtLeast, (int) this, (FirstCycleVideoExperienceAnimatorHandler) onEnd, (Function1<? super Boolean, Unit>) view, (View) z, false)));
        }
    }
}
