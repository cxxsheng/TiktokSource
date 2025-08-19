package com.ss.android.ugc.campaign.coin.alienation.core.origin;

import X.C04CE;
import X.C1030803tn;
import X.C1033803uH;
import X.C1033903uI;
import X.C1034003uJ;
import X.C1034103uK;
import X.C1034203uL;
import X.InterfaceC1033303uC;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class OriginPendantUIHandler {
    public static final /* synthetic */ int LIZJ = 0;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(914));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(915));

    public final C1034003uJ LIZ() {
        return (C1034003uJ) this.LIZ.getValue();
    }

    public final C1033903uI LIZIZ() {
        return (C1033903uI) this.LIZIZ.getValue();
    }

    public final void LIZLLL(CoinPendantView pendantView, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleCurBusinessSyncViewReset forceSlide:");
        sb.append(z);
        sb.append(" forceReset:");
        sb.append(z2);
        sb.append(" centerNeedShow:");
        sb.append(z3);
        sb.append(" pendantView:");
        sb.append(pendantView);
        campaignLogger.i("OriginPendantUIHandler", StringBuilderCache.release(sb));
        pendantView.setCanDrag(true);
        LIZ().LIZ();
        if (z2) {
            LIZIZ().getClass();
            C1033903uI.LIZIZ(pendantView, z, z3);
        }
    }

    public final void LJ(C1030803tn reason, InterfaceC1033303uC interfaceC1033303uC, final CoinPendantView coinPendantView, boolean z) {
        boolean z2;
        View view;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleFromOriginToBusiness visible:");
        sb.append(z);
        sb.append(" toOwner:");
        sb.append(interfaceC1033303uC);
        sb.append(" pendantView:");
        sb.append(coinPendantView);
        sb.append(" reason:");
        sb.append(reason);
        campaignLogger.i("OriginPendantUIHandler", StringBuilderCache.release(sb));
        if (!z) {
        }
        if (interfaceC1033303uC.LIZLLL().LJII()) {
            coinPendantView.setCanDrag(true);
        } else {
            coinPendantView.setCanDrag(false);
        }
        if (C1034203uL.LIZIZ(coinPendantView.LJIL()) && interfaceC1033303uC.LIZLLL().LIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        coinPendantView.setInterceptShowBonus(z2);
        switch (interfaceC1033303uC.priority()) {
            case 500000:
                LIZ().LIZ();
                campaignLogger.i("OriginPendantUIHandler", "toBusinessSuit OLD_USER_BACK");
                LIZIZ().LIZJ(interfaceC1033303uC, coinPendantView, reason);
                break;
            case 750000:
                LIZ().LIZ();
                campaignLogger.i("OriginPendantUIHandler", "toBusinessSuit ONLY_EXTEND");
                LIZIZ().LIZJ(interfaceC1033303uC, coinPendantView, reason);
                break;
            case 790000:
            case 800000:
            case 1000000:
                C1034003uJ c1034003uJLIZ = LIZ();
                c1034003uJLIZ.getClass();
                Intrinsics.checkNotNullParameter(reason, "reason");
                c1034003uJLIZ.LIZ();
                C1034103uK c1034103uKLJIL = coinPendantView.LJIL();
                if (c1034103uKLJIL.LIZIZ == 0 && c1034103uKLJIL.LIZJ == 0) {
                    if (!reason.LIZJ() && !reason.LJ()) {
                        C1033803uH.LIZ = false;
                        UIUtils.setViewVisibility(coinPendantView.getExpandContainer(), 0);
                        UIUtils.setViewVisibility(coinPendantView.getExpandCloseBtn(), 8);
                        Object expandProgressView = coinPendantView.getExpandProgressView();
                        if (expandProgressView instanceof View) {
                            view = (View) expandProgressView;
                        } else {
                            view = null;
                        }
                        UIUtils.setViewVisibility(view, 8);
                        final LottieAnimationView expandLottieView = coinPendantView.getExpandLottieView();
                        if (expandLottieView != null) {
                            expandLottieView.clearAnimation();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("toBusinessAnimation node visible ");
                            sb2.append(coinPendantView);
                            campaignLogger.i("visiblePendantView", StringBuilderCache.release(sb2));
                            UIUtils.setViewVisibility(expandLottieView, 0);
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) expandLottieView, 380));
                            valueAnimatorOfFloat.setDuration(580L);
                            valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.57f, 0.0f, 0.18f, 1.0f));
                            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.3f);
                            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1((Object) expandLottieView, 379));
                            valueAnimatorOfFloat2.setDuration(580L);
                            valueAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.57f, 0.0f, 0.18f, 1.0f));
                            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS189S0100000_1((Object) expandLottieView, 378));
                            valueAnimatorOfFloat3.setDuration(580L);
                            valueAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.57f, 0.0f, 0.18f, 1.0f));
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3);
                            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03uG
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    super.onAnimationCancel(animation);
                                    expandLottieView.setAlpha(1.0f);
                                    expandLottieView.setScaleX(1.0f);
                                    expandLottieView.setScaleY(1.0f);
                                    expandLottieView.setTranslationY(0.0f);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    View view2;
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("toBusinessAnimation node gone 222 onAnimationEnd ");
                                    sb3.append(coinPendantView);
                                    campaignLogger2.i("visiblePendantView", StringBuilderCache.release(sb3));
                                    C1033803uH.LIZ = true;
                                    UIUtils.setViewVisibility(coinPendantView.getExpandContainer(), 8);
                                    UIUtils.setViewVisibility(expandLottieView, 0);
                                    Object expandProgressView2 = coinPendantView.getExpandProgressView();
                                    if (expandProgressView2 instanceof View) {
                                        view2 = (View) expandProgressView2;
                                    } else {
                                        view2 = null;
                                    }
                                    UIUtils.setViewVisibility(view2, 0);
                                    expandLottieView.setAlpha(1.0f);
                                    expandLottieView.setScaleX(1.0f);
                                    expandLottieView.setScaleY(1.0f);
                                    expandLottieView.setTranslationY(0.0f);
                                }
                            });
                            animatorSet.start();
                            c1034003uJLIZ.LIZ = new WeakReference<>(animatorSet);
                            break;
                        }
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("toBusinessAnimation pendantState not true reason,state is ");
                        sb3.append(c1034103uKLJIL);
                        campaignLogger.i("ToNodeAnimationRemindHelper", StringBuilderCache.release(sb3));
                        break;
                    }
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("toBusinessAnimation not need animation currentViewState:");
                    sb4.append(c1034103uKLJIL.LIZIZ);
                    sb4.append(" toViewState:");
                    sb4.append(c1034103uKLJIL.LIZJ);
                    campaignLogger.i("ToNodeAnimationRemindHelper", StringBuilderCache.release(sb4));
                    break;
                }
                break;
            default:
                LIZ().LIZ();
                campaignLogger.i("OriginPendantUIHandler", "toBusinessSuit else");
                LIZIZ().LIZJ(interfaceC1033303uC, coinPendantView, reason);
                break;
        }
    }

    public final void LIZJ(C1030803tn reason, InterfaceC1033303uC fromOwner, InterfaceC1033303uC interfaceC1033303uC, final CoinPendantView pendantView, boolean z) {
        boolean z2;
        boolean z3;
        View view;
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        Intrinsics.checkNotNullParameter(reason, "reason");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleBusinessChange visible:");
        sb.append(z);
        sb.append(" pendantView:");
        sb.append(pendantView);
        sb.append(" preOwner:");
        sb.append(fromOwner);
        sb.append(" nextOwner:");
        sb.append(interfaceC1033303uC);
        sb.append(" reason:");
        sb.append(reason);
        campaignLogger.i("OriginPendantUIHandler", StringBuilderCache.release(sb));
        boolean z4 = true;
        if (fromOwner == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (interfaceC1033303uC == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2) {
            if (z3) {
                pendantView.setCanDrag(true);
                return;
            } else {
                Intrinsics.checkNotNull(interfaceC1033303uC);
                LJ(reason, interfaceC1033303uC, pendantView, z);
                return;
            }
        }
        if (z3) {
            Intrinsics.checkNotNull(fromOwner);
            pendantView.setCanDrag(true);
            pendantView.setInterceptShowBonus(false);
            switch (fromOwner.priority()) {
                case 500000:
                    LIZ().LIZ();
                    LIZIZ().getClass();
                    C1033903uI.LIZ(fromOwner, pendantView);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pendantView, R.id.d4d);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f081077);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.d4f);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(R.drawable.__res_0x7f087361);
                            break;
                        }
                    }
                    break;
                case 750000:
                    LIZ().LIZ();
                    LIZIZ().getClass();
                    C1033903uI.LIZ(fromOwner, pendantView);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pendantView, R.id.d4d);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundResource(R.drawable.__res_0x7f081077);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.d4f);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setBackgroundResource(R.drawable.__res_0x7f087361);
                            break;
                        }
                    }
                    break;
                case 790000:
                case 800000:
                case 1000000:
                    C1034003uJ c1034003uJLIZ = LIZ();
                    c1034003uJLIZ.getClass();
                    c1034003uJLIZ.LIZ();
                    if (C1034203uL.LIZ(pendantView.LJIL())) {
                        C1033803uH.LIZ = false;
                        UIUtils.setViewVisibility(pendantView.getExpandContainer(), 0);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pendantView, R.id.d4d);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setBackgroundResource(R.drawable.__res_0x7f081077);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, R.id.d4f);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setBackgroundResource(R.drawable.__res_0x7f087361);
                        }
                    }
                    UIUtils.setViewVisibility(pendantView.getExpandCloseBtn(), 0);
                    Object expandProgressView = pendantView.getExpandProgressView();
                    LottieAnimationView lottieAnimationView = null;
                    if (expandProgressView instanceof View) {
                        view = (View) expandProgressView;
                    } else {
                        view = null;
                    }
                    UIUtils.setViewVisibility(view, 0);
                    C1034103uK c1034103uKLJIL = pendantView.LJIL();
                    if (c1034103uKLJIL.LIZIZ == 0 && c1034103uKLJIL.LIZJ == 0) {
                        final LottieAnimationView expandLottieView = pendantView.getExpandLottieView();
                        if (expandLottieView != null) {
                            expandLottieView.clearAnimation();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("toOriginAnimation node gone 22 ");
                            sb2.append(pendantView);
                            campaignLogger.i("visiblePendantView", StringBuilderCache.release(sb2));
                            UIUtils.setViewVisibility(expandLottieView, 8);
                            expandLottieView.setScaleX(1.0f);
                            expandLottieView.setScaleY(1.0f);
                            expandLottieView.setTranslationY(0.0f);
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) expandLottieView, 381));
                            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03j7
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("toOriginAnimation node visible onAnimationStart ");
                                    sb3.append(pendantView);
                                    campaignLogger2.i("visiblePendantView", StringBuilderCache.release(sb3));
                                    UIUtils.setViewVisibility(expandLottieView, 0);
                                }
                            });
                            valueAnimatorOfFloat.setDuration(167L);
                            valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f));
                            valueAnimatorOfFloat.start();
                            c1034003uJLIZ.LIZIZ = new WeakReference<>(valueAnimatorOfFloat);
                        }
                        C04CE.LIZIZ.extendAnimationHelper().LJII(pendantView, false);
                        break;
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("toOriginAnimation node visible 11 ");
                        sb3.append(pendantView);
                        campaignLogger.i("visiblePendantView", StringBuilderCache.release(sb3));
                        LottieAnimationView expandLottieView2 = pendantView.getExpandLottieView();
                        if (expandLottieView2 instanceof View) {
                            lottieAnimationView = expandLottieView2;
                        }
                        UIUtils.setViewVisibility(lottieAnimationView, 0);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("toOriginAnimation not need animation currentViewState:");
                        sb4.append(c1034103uKLJIL.LIZIZ);
                        sb4.append(" toViewState:");
                        sb4.append(c1034103uKLJIL.LIZJ);
                        campaignLogger.i("ToNodeAnimationRemindHelper", StringBuilderCache.release(sb4));
                        break;
                    }
                    break;
                default:
                    LIZ().LIZ();
                    LIZIZ().getClass();
                    C1033903uI.LIZ(fromOwner, pendantView);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pendantView, R.id.d4d);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setBackgroundResource(R.drawable.__res_0x7f081077);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, R.id.d4f);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setBackgroundResource(R.drawable.__res_0x7f087361);
                            break;
                        }
                    }
                    break;
            }
            return;
        }
        Intrinsics.checkNotNull(fromOwner);
        Intrinsics.checkNotNull(interfaceC1033303uC);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("handleFromBusinessToBusiness visible:");
        sb5.append(z);
        sb5.append(" fromOwner:");
        sb5.append(fromOwner);
        sb5.append(" toOwner:");
        sb5.append(interfaceC1033303uC);
        sb5.append(" pendantView:");
        sb5.append(pendantView);
        sb5.append(" reason:");
        sb5.append(reason);
        campaignLogger.i("OriginPendantUIHandler", StringBuilderCache.release(sb5));
        if (!z) {
            return;
        }
        if (interfaceC1033303uC.LIZLLL().LJII()) {
            pendantView.setCanDrag(true);
        } else {
            pendantView.setCanDrag(false);
        }
        if (!C1034203uL.LIZIZ(pendantView.LJIL()) || !interfaceC1033303uC.LIZLLL().LIZ()) {
            z4 = false;
        }
        pendantView.setInterceptShowBonus(z4);
        LIZ().LIZ();
        C1033903uI c1033903uILIZIZ = LIZIZ();
        c1033903uILIZIZ.getClass();
        Intrinsics.checkNotNullParameter(fromOwner, "fromOwner");
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("bunisess2BusinessSuit fromOwner:");
        sb6.append(fromOwner);
        sb6.append(" toOwner:");
        sb6.append(interfaceC1033303uC);
        sb6.append(" pendantView:");
        sb6.append(pendantView);
        sb6.append(" reason:");
        sb6.append(reason);
        sb6.append(' ');
        campaignLogger.i("OriginPendantUIHelper", StringBuilderCache.release(sb6));
        if (interfaceC1033303uC.LIZLLL().LIZLLL()) {
            campaignLogger.i("OriginPendantUIHelper", "toBusinessSuit bunisess2BusinessSuit");
            c1033903uILIZIZ.LIZJ(interfaceC1033303uC, pendantView, reason);
            return;
        }
        if (!interfaceC1033303uC.LIZLLL().showCloseBtn()) {
            ImageView expandCloseBtn = pendantView.getExpandCloseBtn();
            if (expandCloseBtn != null) {
                expandCloseBtn.clearAnimation();
            }
            if (C1034203uL.LIZ(pendantView.LJIL())) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("fromOwner View.VISIBLE ");
                sb7.append(pendantView);
                campaignLogger.i("visiblePendantView", StringBuilderCache.release(sb7));
                C1033803uH.LIZ = false;
                UIUtils.setViewVisibility(pendantView.getExpandContainer(), 0);
            }
            UIUtils.setViewVisibility(pendantView.getExpandCloseBtn(), 8);
            return;
        }
        C1033903uI.LIZ(fromOwner, pendantView);
    }
}
