package com.ss.android.ugc.campaign.coin.alienation.normal_coin;

import X.C04CE;
import X.C04CL;
import X.C1028103tM;
import X.C1030803tn;
import X.C1034103uK;
import X.C1034203uL;
import X.C1040703vO;
import X.C963503iw;
import X.InterfaceC1021603sJ;
import X.InterfaceC1028803tT;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.view.View;
import androidx.core.view.animation.PathInterpolatorCompat;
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
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfText;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class OldUserBackUIHandler implements C04CL {
    public final OldUserBackBusinessOwner LIZ;
    public volatile boolean LIZIZ;
    public boolean LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public WeakReference<AnimatorSet> LJFF;
    public WeakReference<AnimatorSet> LJI;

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

    public final void LJFF() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        WeakReference<AnimatorSet> weakReference = this.LJFF;
        if (weakReference != null && (animatorSet2 = weakReference.get()) != null && animatorSet2.isRunning()) {
            animatorSet2.cancel();
        }
        this.LJFF = null;
        WeakReference<AnimatorSet> weakReference2 = this.LJI;
        if (weakReference2 != null && (animatorSet = weakReference2.get()) != null && animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        this.LJI = null;
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LJ.getValue(), null);
    }

    public OldUserBackUIHandler(OldUserBackBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(927));
        this.LJ = LazyKt__LazyJVMKt.lazy((OldUserBackUIHandler$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.alienation.normal_coin.OldUserBackUIHandler$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "OldUserBackUIHandler$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void LJ(View view, View view2) {
        CampaignLogger.INSTANCE.i("OldUserBackUIHandler", "clearAllShowAndFinishThis");
        ((C963503iw) this.LIZLLL.getValue()).LIZ(view, view2);
        LJFF();
        UIUtils.setViewVisibility(view, 8);
        UIUtils.setViewVisibility(view2, 8);
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LJ.getValue(), null);
        OldUserBackBusinessOwner oldUserBackBusinessOwner = this.LIZ;
        if (oldUserBackBusinessOwner.LIZJ != null) {
            oldUserBackBusinessOwner.LIZJ = null;
            C1028103tM.LIZIZ(oldUserBackBusinessOwner);
        }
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
        sb.append(" centerUI:");
        sb.append(view);
        sb.append(" extendUI:");
        sb.append(view3);
        sb.append(' ');
        sb.append(reason);
        campaignLogger.i("OldUserBackUIHandler", StringBuilderCache.release(sb));
        if (this.LIZJ) {
            LJ(view, view3);
            return;
        }
        UIUtils.setViewVisibility(view, 8);
        UIUtils.setViewVisibility(view3, 8);
        LJFF();
    }

    @Override // X.C04CL
    public final void LIZ(final View view, View view2, final View view3, C1030803tn reason, C1034103uK pendantState) {
        boolean z;
        String content;
        String content2;
        int iIntValue;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LottieAnimationView lottieAnimationView;
        Integer bubbleShowSeconds;
        C1040703vO c1040703vO;
        CoinPendantConfText bubbleSubTitle;
        CoinPendantConfText bubbleTitle;
        C1040703vO c1040703vO2;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(pendantState, "pendantState");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowBusiness centerUI:");
        sb.append(view);
        sb.append(" extendUI:");
        sb.append(view3);
        sb.append(' ');
        sb.append(reason);
        campaignLogger.i("OldUserBackUIHandler", StringBuilderCache.release(sb));
        CoinPendantConf coinPendantConf = this.LIZ.LIZJ;
        final LottieAnimationView lottieAnimationView2 = null;
        if (coinPendantConf == null) {
            OldUserBackBusinessOwner oldUserBackBusinessOwner = this.LIZ;
            if (oldUserBackBusinessOwner.LIZJ != null) {
                oldUserBackBusinessOwner.LIZJ = null;
                C1028103tM.LIZIZ(oldUserBackBusinessOwner);
                return;
            }
            return;
        }
        if (!C1034203uL.LIZIZ(pendantState)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onShowBusiness pendantState not expand,state is ");
            sb2.append(pendantState);
            campaignLogger.i("OldUserBackUIHandler", StringBuilderCache.release(sb2));
            OldUserBackBusinessOwner oldUserBackBusinessOwner2 = this.LIZ;
            if (oldUserBackBusinessOwner2.LIZJ != null) {
                oldUserBackBusinessOwner2.LIZJ = null;
                C1028103tM.LIZIZ(oldUserBackBusinessOwner2);
                return;
            }
            return;
        }
        if (reason.LIZJ() && !C1034203uL.LIZIZ(pendantState)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onShowBusiness pendantState not true reason,state is ");
            sb3.append(pendantState);
            campaignLogger.i("OldUserBackUIHandler", StringBuilderCache.release(sb3));
            LJ(view, view3);
            return;
        }
        if (reason.LJ()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("onShowBusiness pendantState not true reason,state is ");
            sb4.append(pendantState);
            campaignLogger.i("OldUserBackUIHandler", StringBuilderCache.release(sb4));
            return;
        }
        if (this.LIZIZ) {
            if (this.LIZJ) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("onShowBusinessInner hadShowNodeAnimation:");
                sb5.append(this.LIZJ);
                sb5.append(",this need check");
                campaignLogger.w("OldUserBackUIHandler", StringBuilderCache.release(sb5));
            }
            LJFF();
            if (pendantState.LIZ == 1) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = view3 instanceof C1040703vO;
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
            if (z2 && (c1040703vO = (C1040703vO) view3) != null) {
                c1040703vO.LIZIZ(coinPendantConf, z);
            }
            UIUtils.setViewVisibility(view, 0);
            QmiHandler.removeCallbacksAndMessages2((Handler) this.LJ.getValue(), null);
            CoinPendantConfBubble bubble2 = coinPendantConf.getBubble();
            if (bubble2 != null && (bubbleShowSeconds = bubble2.getBubbleShowSeconds()) != null) {
                iIntValue = bubbleShowSeconds.intValue();
            } else {
                iIntValue = 0;
            }
            final int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iIntValue, 2);
            c04ce.extendAnimationHelper().LJFF(view3);
            if (view3 != null) {
                InterfaceC1021603sJ interfaceC1021603sJExtendAnimationHelper = c04ce.extendAnimationHelper();
                this.LIZ.getClass();
                this.LJFF = new WeakReference<>(interfaceC1021603sJExtendAnimationHelper.LJ(view3, z, 1, 0, AFLambdaS353S0000000_1.get$arr$(462)));
            }
            C963503iw c963503iw = (C963503iw) this.LIZLLL.getValue();
            final boolean z3 = z;
            final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.campaign.coin.alienation.normal_coin.OldUserBackUIHandler$onShowBusinessInner$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Handler handler = (Handler) this.this$0.LJ.getValue();
                    final View view4 = view3;
                    final OldUserBackUIHandler oldUserBackUIHandler = this.this$0;
                    final View view5 = view;
                    final boolean z4 = z3;
                    handler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.campaign.coin.alienation.normal_coin.OldUserBackUIHandler$onShowBusinessInner$2.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                            LottieAnimationView lottieAnimationView3;
                            View view6 = view4;
                            if (view6 != null) {
                                boolean z5 = z4;
                                OldUserBackUIHandler oldUserBackUIHandler2 = oldUserBackUIHandler;
                                oldUserBackUIHandler2.LJI = new WeakReference<>(C04CE.LIZIZ.extendAnimationHelper().LIZ(view6, new ALambdaS885S0100000_1(oldUserBackUIHandler2, 318), z5));
                            }
                            C963503iw c963503iw2 = (C963503iw) oldUserBackUIHandler.LIZLLL.getValue();
                            View view7 = view5;
                            final LottieAnimationView lottieAnimationView4 = null;
                            c963503iw2.LIZ(view7, null);
                            if (view7 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.d30);
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                            }
                            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof LottieAnimationView) && (lottieAnimationView3 = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) != null) {
                                lottieAnimationView3.cancelAnimation();
                                lottieAnimationView4 = lottieAnimationView3;
                            }
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) lottieAnimationView4, 290));
                            valueAnimatorOfFloat.setDuration(133L);
                            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.5f);
                            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1((Object) lottieAnimationView4, 291));
                            valueAnimatorOfFloat2.setDuration(167L);
                            valueAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(1.0f, 0.0f, 0.83f, 0.83f));
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03Zm
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    LottieAnimationView lottieAnimationView5 = lottieAnimationView4;
                                    if (lottieAnimationView5 != null) {
                                        lottieAnimationView5.clearAnimation();
                                    }
                                }
                            });
                            animatorSet.start();
                            c963503iw2.LIZIZ = new WeakReference<>(animatorSet);
                        }
                    }, iCoerceAtLeast * 1000);
                    return Unit.INSTANCE;
                }
            };
            c963503iw.getClass();
            c963503iw.LIZ(view, null);
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d30);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof LottieAnimationView) && (lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                lottieAnimationView.cancelAnimation();
                lottieAnimationView2 = lottieAnimationView;
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("center_coin");
                sb7.append("/images/");
                lottieAnimationView2.setImageAssetsFolder(StringBuilderCache.release(sb7));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("center_coin");
                sb8.append("/jinbi.json");
                lottieAnimationView2.setAnimation(StringBuilderCache.release(sb8));
                lottieAnimationView2.playAnimation();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) lottieAnimationView2, 292));
            valueAnimatorOfFloat.setDuration(167L);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.01f);
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1((Object) lottieAnimationView2, 293));
            valueAnimatorOfFloat2.setDuration(167L);
            valueAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.17f, 0.17f, 0.2f, 1.0f));
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.01f, 1.0f);
            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS189S0100000_1((Object) lottieAnimationView2, 294));
            valueAnimatorOfFloat3.setDuration(167L);
            valueAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.8f, 0.0f, 0.67f, 1.0f));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(valueAnimatorOfFloat2, valueAnimatorOfFloat3);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(valueAnimatorOfFloat, animatorSet);
            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: com.ss.android.ugc.campaign.coin.alienation.normal_coin.OldUserCenterAnimationHandler$showCenterAnimation$showPlayer$1$1
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(function0, (Function0<String>) 506));
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(function0, (Function0<String>) 507));
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ThreadUtilsKt.runOnMainThread(new ALambdaS526S0200000_1(lottieAnimationView2, view, 58));
                }
            });
            animatorSet2.start();
            c963503iw.LIZ = new WeakReference<>(animatorSet2);
            this.LIZJ = true;
            this.LIZIZ = false;
            return;
        }
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("onShowBusiness pendantState but data had use ,dateTimeValidity:");
        sb9.append(this.LIZIZ);
        sb9.append(' ');
        campaignLogger.i("OldUserBackUIHandler", StringBuilderCache.release(sb9));
    }
}
