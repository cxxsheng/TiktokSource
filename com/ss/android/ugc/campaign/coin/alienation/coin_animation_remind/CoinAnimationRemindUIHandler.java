package com.ss.android.ugc.campaign.coin.alienation.coin_animation_remind;

import X.C04CE;
import X.C04CL;
import X.C1030803tn;
import X.C1034103uK;
import X.C1034203uL;
import X.C1040703vO;
import X.InterfaceC1028803tT;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfAmount;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfText;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS0S0411000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class CoinAnimationRemindUIHandler implements C04CL {
    public final CoinAnimationBusinessOwner LIZ;
    public volatile boolean LIZIZ;
    public boolean LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    @Override // X.C04CL
    public final void LIZJ(float f, View view, View view2) {
    }

    @Override // X.C04CL
    public final void LIZLLL(int i, View view, View view2, View view3) {
    }

    @Override // X.C04CL
    public final boolean interceptCloseClick(View view) {
        return false;
    }

    @Override // X.C04CL
    public final boolean interceptPendantClick(View view) {
        return false;
    }

    public CoinAnimationRemindUIHandler(CoinAnimationBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(907));
        this.LJ = LazyKt__LazyJVMKt.lazy((CoinAnimationRemindUIHandler$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.alienation.coin_animation_remind.CoinAnimationRemindUIHandler$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "CoinAnimationRemindUIHandler$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void LJ(View view, View view2, boolean z) {
        CampaignLogger.INSTANCE.i("CoinAnimationRemindUIHandler", "clearAllShowAndFinishThis");
        ((CoinAnimationHandler) this.LIZLLL.getValue()).LIZ(view, view2);
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LJ.getValue(), null);
        UIUtils.setViewVisibility(view, 8);
        UIUtils.setViewVisibility(view2, 8);
        this.LIZ.LIZJ(false, z);
        this.LIZJ = false;
    }

    @Override // X.C04CL
    public final void LIZIZ(View view, View view2, View view3, C1030803tn reason, C1034103uK pendantState) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(pendantState, "pendantState");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHideBusiness hadShowNodeAnimation:");
        sb.append(this.LIZJ);
        sb.append(" reason:");
        sb.append(reason);
        sb.append(" centerUI:");
        sb.append(view);
        sb.append(" extendUI:");
        sb.append(view3);
        campaignLogger.i("CoinAnimationRemindUIHandler", StringBuilderCache.release(sb));
        if (this.LIZJ) {
            LJ(view, view3, false);
            return;
        }
        UIUtils.setViewVisibility(view, 8);
        UIUtils.setViewVisibility(view3, 8);
        ((CoinAnimationHandler) this.LIZLLL.getValue()).LIZ(view, view3);
    }

    @Override // X.C04CL
    public final void LIZ(View view, View view2, final View view3, C1030803tn reason, C1034103uK pendantState) {
        String content;
        String content2;
        TextView textView;
        TextView textView2;
        final boolean z;
        ConstraintLayout constraintLayout;
        int iIntValue;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        final LottieAnimationView lottieAnimationView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Integer bubbleShowSeconds;
        C1040703vO c1040703vO;
        int i;
        String iconText;
        int iIntValue2;
        Integer increaseCount;
        CoinPendantConfText bubbleSubTitle;
        CoinPendantConfText bubbleTitle;
        C1040703vO c1040703vO2;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(pendantState, "pendantState");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowBusiness reason:");
        sb.append(reason);
        sb.append(" centerUI:");
        sb.append(view);
        sb.append(" extendUI:");
        sb.append(view3);
        sb.append(" pendantState:");
        sb.append(pendantState);
        campaignLogger.i("CoinAnimationRemindUIHandler", StringBuilderCache.release(sb));
        CoinPendantConf coinPendantConf = this.LIZ.LIZJ;
        if (coinPendantConf == null) {
            LJ(view, view3, false);
            return;
        }
        int i2 = 1;
        if (!C1034203uL.LIZIZ(pendantState)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onShowBusiness pendantState not expand,state is ");
            sb2.append(pendantState);
            campaignLogger.i("CoinAnimationRemindUIHandler", StringBuilderCache.release(sb2));
            LJ(view, view3, true);
            return;
        }
        if (reason.LIZJ() && !C1034203uL.LIZIZ(pendantState)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onShowBusiness pendantState not true reason,state is ");
            sb3.append(pendantState);
            campaignLogger.i("CoinAnimationRemindUIHandler", StringBuilderCache.release(sb3));
            LJ(view, view3, false);
            return;
        }
        if (reason.LJ()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("onShowBusiness pendantState not true reason,state is ");
            sb4.append(pendantState);
            campaignLogger.i("CoinAnimationRemindUIHandler", StringBuilderCache.release(sb4));
            return;
        }
        if (this.LIZIZ) {
            if (this.LIZJ) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("onShowBusinessInner hadShowNodeAnimation:");
                sb5.append(this.LIZJ);
                sb5.append(",this need check");
                campaignLogger.w("CoinAnimationRemindUIHandler", StringBuilderCache.release(sb5));
            }
            boolean z2 = view3 instanceof C1040703vO;
            final View view4 = null;
            if (z2 && (c1040703vO2 = (C1040703vO) view3) != null) {
                c1040703vO2.LIZ(coinPendantConf);
            }
            CoinPendantConfBubble bubble = coinPendantConf.getBubble();
            C04CE c04ce = C04CE.LIZIZ;
            InterfaceC1028803tT interfaceC1028803tTEventHelper = c04ce.eventHelper();
            StringBuilder sb6 = StringBuilderCache.get();
            if (bubble != null && (bubbleTitle = bubble.getBubbleTitle()) != null) {
                content = bubbleTitle.getContent();
            } else {
                content = null;
            }
            sb6.append(content);
            sb6.append(';');
            if (bubble != null && (bubbleSubTitle = bubble.getBubbleSubTitle()) != null) {
                content2 = bubbleSubTitle.getContent();
            } else {
                content2 = null;
            }
            sb6.append(content2);
            interfaceC1028803tTEventHelper.LJIIIZ(StringBuilderCache.release(sb6), coinPendantConf.getLogExtra());
            if (view != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d2c);
            } else {
                textView = null;
            }
            if ((textView instanceof TextView) && textView != null) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append('+');
                CoinPendantConfAmount amount = coinPendantConf.getAmount();
                if (amount != null && (increaseCount = amount.getIncreaseCount()) != null) {
                    iIntValue2 = increaseCount.intValue();
                } else {
                    iIntValue2 = 0;
                }
                sb7.append(iIntValue2);
                textView.setText(StringBuilderCache.release(sb7));
            }
            if (view != null) {
                textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d1__res_0x7f0a1e47);
            } else {
                textView2 = null;
            }
            if ((textView2 instanceof TextView) && textView2 != null) {
                CoinPendantConfAmount amount2 = coinPendantConf.getAmount();
                if (amount2 == null || (iconText = amount2.getIconText()) == null) {
                    iconText = "";
                }
                textView2.setText(iconText);
            }
            UIUtils.setViewVisibility(view, 0);
            if (pendantState.LIZ == 1) {
                z = true;
            } else {
                z = false;
            }
            if (view instanceof ConstraintLayout) {
                constraintLayout = (ConstraintLayout) view;
            } else {
                constraintLayout = null;
            }
            if (constraintLayout != null) {
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                if (z) {
                    i = 2;
                } else {
                    i = 1;
                    i2 = 2;
                }
                constraintSet.clear(R.id.d2a, i);
                constraintSet.clear(R.id.d2b, i);
                constraintSet.connect(R.id.d2a, i2, R.id.d1__res_0x7f0a1e46, i2);
                constraintSet.connect(R.id.d2b, i2, R.id.d1__res_0x7f0a1e46, i2);
                constraintSet.applyTo(constraintLayout);
            }
            if (z2 && (c1040703vO = (C1040703vO) view3) != null) {
                c1040703vO.LIZIZ(coinPendantConf, z);
            }
            QmiHandler.removeCallbacksAndMessages2((Handler) this.LJ.getValue(), null);
            CoinPendantConfBubble bubble2 = coinPendantConf.getBubble();
            if (bubble2 != null && (bubbleShowSeconds = bubble2.getBubbleShowSeconds()) != null) {
                iIntValue = bubbleShowSeconds.intValue();
            } else {
                iIntValue = 0;
            }
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iIntValue, 2);
            final CoinAnimationHandler coinAnimationHandler = (CoinAnimationHandler) this.LIZLLL.getValue();
            final ALambdaS0S0411000_1 aLambdaS0S0411000_1 = new ALambdaS0S0411000_1(iCoerceAtLeast, reason, view, view3, this, z, 0);
            coinAnimationHandler.getClass();
            coinAnimationHandler.LIZIZ();
            QmiHandler.removeCallbacksAndMessages2((Handler) coinAnimationHandler.LIZ.getValue(), null);
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d2a);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof LottieAnimationView) {
                lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            } else {
                lottieAnimationView = null;
            }
            if (lottieAnimationView != null) {
                UIUtils.setViewVisibility(lottieAnimationView, 8);
                lottieAnimationView.setAlpha(1.0f);
                lottieAnimationView.setScaleX(1.0f);
                lottieAnimationView.setScaleY(1.0f);
                lottieAnimationView.cancelAnimation();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("node_center_coin");
                sb8.append("/images/");
                lottieAnimationView.setImageAssetsFolder(StringBuilderCache.release(sb8));
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("node_center_coin");
                sb9.append("/data.json");
                lottieAnimationView.setAnimation(StringBuilderCache.release(sb9));
                ((Handler) coinAnimationHandler.LIZ.getValue()).postDelayed(new Runnable() { // from class: X.03pJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        UIUtils.setViewVisibility(lottieAnimationView, 0);
                        lottieAnimationView.playAnimation();
                    }
                }, 167L);
            }
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d2b)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.clearAnimation();
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(1.0f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setScaleX(1.0f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setScaleY(1.0f);
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 8);
                view4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view4, 270));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03cp
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    UIUtils.setViewVisibility(view4, 0);
                }
            });
            valueAnimatorOfFloat.setStartDelay(1350L);
            valueAnimatorOfFloat.setDuration(150L);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            c04ce.extendAnimationHelper().LJFF(view3);
            if (view3 != null) {
                ((Handler) coinAnimationHandler.LIZ.getValue()).postDelayed(new Runnable() { // from class: com.ss.android.ugc.campaign.coin.alienation.coin_animation_remind.CoinAnimationHandler$showAnimation$2$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnimatorSet animatorSetLJ = C04CE.LIZIZ.extendAnimationHelper().LJ(view3, z, 5, 0, AFLambdaS353S0000000_1.get$arr$(454));
                        coinAnimationHandler.LIZIZ = new WeakReference<>(animatorSetLJ);
                    }
                }, 1350L);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: com.ss.android.ugc.campaign.coin.alienation.coin_animation_remind.CoinAnimationHandler$showAnimation$showPlayer$1$1
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(aLambdaS0S0411000_1, (Function1<? super Boolean, Unit>) 452));
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(aLambdaS0S0411000_1, (Function1<? super Boolean, Unit>) 453));
                }
            });
            animatorSet.start();
            coinAnimationHandler.LIZLLL = new WeakReference<>(animatorSet);
            this.LIZJ = true;
            this.LIZIZ = false;
            return;
        }
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("onShowBusiness pendantState but data had use ,dateTimeValidity:");
        sb10.append(this.LIZIZ);
        sb10.append(' ');
        campaignLogger.i("CoinAnimationRemindUIHandler", StringBuilderCache.release(sb10));
    }
}
