package com.ss.android.ugc.campaign.coin.alienation.net_animation_remind;

import X.C04CE;
import X.C04CL;
import X.C04CX;
import X.C1030803tn;
import X.C1034103uK;
import X.C1034203uL;
import X.C1040703vO;
import X.InterfaceC1028803tT;
import Y.ACallableS101S0200000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.view.View;
import android.view.animation.LinearInterpolator;
import bolts.Task;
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
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterLottie;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfText;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS0S0511000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class NetAnimationRemindUIHandler implements C04CL {
    public final NetAnimationBusinessOwner LIZ;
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

    public NetAnimationRemindUIHandler(NetAnimationBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 492));
        this.LJ = LazyKt__LazyJVMKt.lazy((NetAnimationRemindUIHandler$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationRemindUIHandler$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "NetAnimationRemindUIHandler$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void LJ(View view, View view2, boolean z) {
        CampaignLogger.INSTANCE.i("NetAnimationRemindUIHandler", "clearAllShowAndFinishThis");
        ((C04CX) this.LIZLLL.getValue()).LIZIZ(view, view2);
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LJ.getValue(), null);
        UIUtils.setViewVisibility(view, 8);
        UIUtils.setViewVisibility(view2, 8);
        this.LIZ.LJIIIZ(false, z);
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
        campaignLogger.i("NetAnimationRemindUIHandler", StringBuilderCache.release(sb));
        if (this.LIZJ) {
            LJ(view, view3, false);
            return;
        }
        UIUtils.setViewVisibility(view, 8);
        UIUtils.setViewVisibility(view3, 8);
        ((C04CX) this.LIZLLL.getValue()).LIZIZ(view, view3);
    }

    @Override // X.C04CL
    public final void LIZ(View view, View view2, final View view3, C1030803tn reason, C1034103uK pendantState) {
        String content;
        String content2;
        final boolean z;
        int iIntValue;
        final LottieAnimationView lottieAnimationView;
        Integer bubbleShowSeconds;
        C1040703vO c1040703vO;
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
        campaignLogger.i("NetAnimationRemindUIHandler", StringBuilderCache.release(sb));
        final CoinPendantConf coinPendantConfLJIIJJI = this.LIZ.LJIIJJI();
        if (coinPendantConfLJIIJJI == null) {
            LJ(view, view3, false);
            return;
        }
        if (!C1034203uL.LIZIZ(pendantState)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onShowBusiness pendantState not expand,state is ");
            sb2.append(pendantState);
            campaignLogger.i("NetAnimationRemindUIHandler", StringBuilderCache.release(sb2));
            LJ(view, view3, true);
            return;
        }
        if (reason.LIZJ() && !C1034203uL.LIZIZ(pendantState)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onShowBusiness pendantState not true reason,state is ");
            sb3.append(pendantState);
            campaignLogger.i("NetAnimationRemindUIHandler", StringBuilderCache.release(sb3));
            LJ(view, view3, false);
            return;
        }
        if (reason.LJ()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("onShowBusiness pendantState not true reason,state is ");
            sb4.append(pendantState);
            campaignLogger.i("NetAnimationRemindUIHandler", StringBuilderCache.release(sb4));
            return;
        }
        if (this.LIZIZ) {
            if (this.LIZJ) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("onShowBusinessInner hadShowNodeAnimation:");
                sb5.append(this.LIZJ);
                sb5.append(",this need check");
                campaignLogger.w("NetAnimationRemindUIHandler", StringBuilderCache.release(sb5));
            }
            boolean z2 = view3 instanceof C1040703vO;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            if (z2 && (c1040703vO2 = (C1040703vO) view3) != null) {
                c1040703vO2.LIZ(coinPendantConfLJIIJJI);
            }
            CoinPendantConfBubble bubble = coinPendantConfLJIIJJI.getBubble();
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
            interfaceC1028803tTEventHelper.LJIIIZ(StringBuilderCache.release(sb6), coinPendantConfLJIIJJI.getLogExtra());
            UIUtils.setViewVisibility(view, 0);
            if (pendantState.LIZ == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z2 && (c1040703vO = (C1040703vO) view3) != null) {
                c1040703vO.LIZIZ(coinPendantConfLJIIJJI, z);
            }
            QmiHandler.removeCallbacksAndMessages2((Handler) this.LJ.getValue(), null);
            CoinPendantConfBubble bubble2 = coinPendantConfLJIIJJI.getBubble();
            if (bubble2 != null && (bubbleShowSeconds = bubble2.getBubbleShowSeconds()) != null) {
                iIntValue = bubbleShowSeconds.intValue();
            } else {
                iIntValue = 0;
            }
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iIntValue, 2);
            final C04CX c04cx = (C04CX) this.LIZLLL.getValue();
            long jLJIIL = this.LIZ.LJIIL();
            final ALambdaS0S0511000_1 aLambdaS0S0511000_1 = new ALambdaS0S0511000_1(iCoerceAtLeast, reason, view, view3, this, coinPendantConfLJIIJJI, z, 4);
            c04cx.getClass();
            c04cx.LIZJ();
            QmiHandler.removeCallbacksAndMessages2((Handler) c04cx.LIZJ.getValue(), null);
            Task.callInBackground(new ACallableS101S0200000_1(c04cx, coinPendantConfLJIIJJI, 5));
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d35);
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof LottieAnimationView) && (lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                UIUtils.setViewVisibility(lottieAnimationView, 8);
                c04cx.LJII = new WeakReference<>(lottieAnimationView);
                lottieAnimationView.setAlpha(1.0f);
                lottieAnimationView.setScaleX(1.0f);
                lottieAnimationView.setScaleY(1.0f);
                lottieAnimationView.cancelAnimation();
                ((Handler) c04cx.LIZJ.getValue()).postDelayed(new Runnable() { // from class: X.03sU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String zipUrl;
                        CoinPendantConfCenterLottie centerLottie = coinPendantConfLJIIJJI.getCenterLottie();
                        if (centerLottie == null || (zipUrl = centerLottie.getZipUrl()) == null) {
                            zipUrl = "";
                        }
                        if (C1020003s3.LIZIZ(zipUrl)) {
                            UIUtils.setViewVisibility(lottieAnimationView, 8);
                        } else {
                            UIUtils.setViewVisibility(lottieAnimationView, 0);
                        }
                        c04cx.LJIIL = true;
                        c04cx.LIZ(zipUrl, "delay 167");
                    }
                }, 167L);
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setStartDelay(jLJIIL);
            valueAnimatorOfFloat.setDuration(150L);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            c04ce.extendAnimationHelper().LJFF(view3);
            if (view3 != null) {
                ((Handler) c04cx.LIZJ.getValue()).postDelayed(new Runnable() { // from class: com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationHandler$showAnimation$3$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnimatorSet animatorSetLJ = C04CE.LIZIZ.extendAnimationHelper().LJ(view3, z, c04cx.LIZ, 0, AFLambdaS353S0000000_1.get$arr$(458));
                        c04cx.LIZLLL = new WeakReference<>(animatorSetLJ);
                    }
                }, jLJIIL);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationHandler$showAnimation$showPlayer$1$1
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(aLambdaS0S0511000_1, (Function1<? super Boolean, Unit>) 490));
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(aLambdaS0S0511000_1, (Function1<? super Boolean, Unit>) 491));
                }
            });
            animatorSet.start();
            c04cx.LJFF = new WeakReference<>(animatorSet);
            this.LIZJ = true;
            this.LIZIZ = false;
            return;
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("onShowBusiness pendantState but data had use ,dateTimeValidity:");
        sb7.append(this.LIZIZ);
        sb7.append(' ');
        campaignLogger.i("NetAnimationRemindUIHandler", StringBuilderCache.release(sb7));
    }
}
