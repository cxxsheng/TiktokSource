package kotlin.jvm.internal;

import X.C04CE;
import X.C04CX;
import X.C1030803tn;
import X.C1107940epR;
import X.InterfaceC1032403u3;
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
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.api.coin.alienation.BusinessUICreatorConstants$CenterBackType;
import com.ss.android.ugc.campaign.api.coin.alienation.BusinessUICreatorConstants$ExtendBackType;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.alienation.common_pendant.CommonPendantUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdFirstCycleExperienceUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdIncentiveLotteryUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationRemindUIHandler;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS224S0300000_1;
import kotlin.jvm.internal.ALambdaS474S0200000_1;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public class ALambdaS0S0511000_1 extends Lambda implements Function1 {
    public final int $t;
    public int i6;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public boolean z5;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0511000_1 aLambdaS0S0511000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("1onShowBusinessInner show animation result:");
        sb.append(zBooleanValue);
        sb.append(" reason:");
        sb.append((C1030803tn) aLambdaS0S0511000_1.l3);
        sb.append(" preCenterUI:");
        sb.append((View) aLambdaS0S0511000_1.l2);
        sb.append(" extendUI:");
        sb.append((View) aLambdaS0S0511000_1.l1);
        campaignLogger.i("CommonPendantUIHandler", StringBuilderCache.release(sb));
        Handler handler = (Handler) ((CommonPendantUIHandler) aLambdaS0S0511000_1.l4).LJIIIZ.getValue();
        final View view = (View) aLambdaS0S0511000_1.l1;
        final boolean z = aLambdaS0S0511000_1.z5;
        final CommonPendantUIHandler commonPendantUIHandler = (CommonPendantUIHandler) aLambdaS0S0511000_1.l4;
        final View view2 = (View) aLambdaS0S0511000_1.l2;
        final Function0 function0 = (Function0) aLambdaS0S0511000_1.l0;
        handler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.campaign.coin.alienation.common_pendant.CommonPendantUIHandler$onShowBusinessInner$1$1$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view3 = view;
                boolean z2 = z;
                CommonPendantUIHandler commonPendantUIHandler2 = commonPendantUIHandler;
                View view4 = view2;
                final Function0<Unit> function02 = function0;
                C04CE.LIZIZ.extendAnimationHelper().LIZ(view3, new ALambdaS474S0200000_1(commonPendantUIHandler2, view4, 37), z2);
                ((Handler) commonPendantUIHandler2.LJIIIZ.getValue()).postDelayed(new Runnable() { // from class: X.03tp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Function0<Unit> function03 = function02;
                        if (function03 != null) {
                            function03.invoke();
                        }
                    }
                }, 300L);
            }
        }, aLambdaS0S0511000_1.i6 * 1000);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0511000_1 aLambdaS0S0511000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowBusinessInner show animation result:");
        sb.append(zBooleanValue);
        sb.append(" reason:");
        sb.append((C1030803tn) aLambdaS0S0511000_1.l2);
        sb.append(" centerUI:");
        sb.append((View) aLambdaS0S0511000_1.l0);
        sb.append(" extendUI:");
        sb.append((View) aLambdaS0S0511000_1.l1);
        campaignLogger.i("CrowdFirstCycleExperienceUIHandler", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            Handler handler = (Handler) ((CrowdFirstCycleExperienceUIHandler) aLambdaS0S0511000_1.l4).LIZLLL.getValue();
            final View view = (View) aLambdaS0S0511000_1.l1;
            final boolean z = aLambdaS0S0511000_1.z5;
            final CrowdFirstCycleExperienceUIHandler crowdFirstCycleExperienceUIHandler = (CrowdFirstCycleExperienceUIHandler) aLambdaS0S0511000_1.l4;
            final View view2 = (View) aLambdaS0S0511000_1.l0;
            final CoinPendantConf coinPendantConf = (CoinPendantConf) aLambdaS0S0511000_1.l3;
            handler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdFirstCycleExperienceUIHandler$showBubbleAndCenter$1$extendPlayer$1$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view3 = view;
                    boolean z2 = z;
                    CrowdFirstCycleExperienceUIHandler crowdFirstCycleExperienceUIHandler2 = crowdFirstCycleExperienceUIHandler;
                    crowdFirstCycleExperienceUIHandler2.LIZJ = new WeakReference<>(C04CE.LIZIZ.extendAnimationHelper().LIZ(view3, new ALambdaS224S0300000_1(view2, crowdFirstCycleExperienceUIHandler2, coinPendantConf, 1), z2));
                }
            }, aLambdaS0S0511000_1.i6 * 1000);
        } else {
            C04CE c04ce = C04CE.LIZIZ;
            c04ce.extendAnimationHelper().LIZJ((View) aLambdaS0S0511000_1.l0, true);
            InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper = c04ce.pendantUIHelper();
            if (interfaceC1032403u3PendantUIHelper != null) {
                interfaceC1032403u3PendantUIHelper.LIZLLL((View) aLambdaS0S0511000_1.l0, BusinessUICreatorConstants$CenterBackType.BLACK_WITH_STROKE);
            }
            InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper2 = c04ce.pendantUIHelper();
            if (interfaceC1032403u3PendantUIHelper2 != null) {
                interfaceC1032403u3PendantUIHelper2.LIZIZ((View) aLambdaS0S0511000_1.l0, BusinessUICreatorConstants$ExtendBackType.BLACK_WITH_STROKE);
            }
            ((CrowdFirstCycleExperienceUIHandler) aLambdaS0S0511000_1.l4).LJFF((View) aLambdaS0S0511000_1.l0, (CoinPendantConf) aLambdaS0S0511000_1.l3, false);
            ((CrowdFirstCycleExperienceUIHandler) aLambdaS0S0511000_1.l4).LJ = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0511000_1 aLambdaS0S0511000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowBusinessInner show animation result:");
        sb.append(zBooleanValue);
        sb.append(" reason:");
        sb.append((C1030803tn) aLambdaS0S0511000_1.l2);
        sb.append(" centerUI:");
        sb.append((View) aLambdaS0S0511000_1.l0);
        sb.append(" extendUI:");
        sb.append((View) aLambdaS0S0511000_1.l1);
        campaignLogger.i("CrowdIncentiveLotteryUIHandler", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            Handler handler = (Handler) ((CrowdIncentiveLotteryUIHandler) aLambdaS0S0511000_1.l4).LIZLLL.getValue();
            final View view = (View) aLambdaS0S0511000_1.l1;
            final boolean z = aLambdaS0S0511000_1.z5;
            final CrowdIncentiveLotteryUIHandler crowdIncentiveLotteryUIHandler = (CrowdIncentiveLotteryUIHandler) aLambdaS0S0511000_1.l4;
            final View view2 = (View) aLambdaS0S0511000_1.l0;
            final CoinPendantConf coinPendantConf = (CoinPendantConf) aLambdaS0S0511000_1.l3;
            handler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdIncentiveLotteryUIHandler$showBubbleAndCenter$1$extendPlayer$1$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view3 = view;
                    boolean z2 = z;
                    CrowdIncentiveLotteryUIHandler crowdIncentiveLotteryUIHandler2 = crowdIncentiveLotteryUIHandler;
                    crowdIncentiveLotteryUIHandler2.LIZJ = new WeakReference<>(C04CE.LIZIZ.extendAnimationHelper().LIZ(view3, new ALambdaS224S0300000_1(view2, crowdIncentiveLotteryUIHandler2, coinPendantConf, 2), z2));
                }
            }, aLambdaS0S0511000_1.i6 * 1000);
        } else {
            C04CE c04ce = C04CE.LIZIZ;
            c04ce.extendAnimationHelper().LIZJ((View) aLambdaS0S0511000_1.l0, true);
            InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper = c04ce.pendantUIHelper();
            if (interfaceC1032403u3PendantUIHelper != null) {
                interfaceC1032403u3PendantUIHelper.LIZLLL((View) aLambdaS0S0511000_1.l0, BusinessUICreatorConstants$CenterBackType.BLACK_WITH_STROKE);
            }
            InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper2 = c04ce.pendantUIHelper();
            if (interfaceC1032403u3PendantUIHelper2 != null) {
                interfaceC1032403u3PendantUIHelper2.LIZIZ((View) aLambdaS0S0511000_1.l0, BusinessUICreatorConstants$ExtendBackType.BLACK_WITH_STROKE);
            }
            ((CrowdIncentiveLotteryUIHandler) aLambdaS0S0511000_1.l4).LJFF((View) aLambdaS0S0511000_1.l0, (CoinPendantConf) aLambdaS0S0511000_1.l3, false);
            ((CrowdIncentiveLotteryUIHandler) aLambdaS0S0511000_1.l4).LJ = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S0511000_1 aLambdaS0S0511000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowBusinessInner show animation result:");
        sb.append(zBooleanValue);
        sb.append(" reason:");
        sb.append((C1030803tn) aLambdaS0S0511000_1.l2);
        sb.append(" centerUI:");
        sb.append((View) aLambdaS0S0511000_1.l0);
        sb.append(" extendUI:");
        sb.append((View) aLambdaS0S0511000_1.l1);
        campaignLogger.i("LargeAmountOpenUIHandler", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            Handler handler = (Handler) ((LargeAmountOpenUIHandler) aLambdaS0S0511000_1.l4).LJIIIIZZ.getValue();
            final View view = (View) aLambdaS0S0511000_1.l1;
            final boolean z = aLambdaS0S0511000_1.z5;
            final LargeAmountOpenUIHandler largeAmountOpenUIHandler = (LargeAmountOpenUIHandler) aLambdaS0S0511000_1.l4;
            final View view2 = (View) aLambdaS0S0511000_1.l0;
            final CoinPendantConf coinPendantConf = (CoinPendantConf) aLambdaS0S0511000_1.l3;
            handler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenUIHandler$showBubbleAndCenter$1$extendPlayer$1$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view3 = view;
                    boolean z2 = z;
                    LargeAmountOpenUIHandler largeAmountOpenUIHandler2 = largeAmountOpenUIHandler;
                    largeAmountOpenUIHandler2.LJII = new WeakReference<>(C04CE.LIZIZ.extendAnimationHelper().LIZ(view3, new ALambdaS224S0300000_1(view2, largeAmountOpenUIHandler2, coinPendantConf, 3), z2));
                }
            }, aLambdaS0S0511000_1.i6 * 1000);
            C1107940epR.LIZIZ.notifyShowGuideConf((CoinPendantConf) aLambdaS0S0511000_1.l3);
        } else {
            C04CE c04ce = C04CE.LIZIZ;
            c04ce.extendAnimationHelper().LIZJ((View) aLambdaS0S0511000_1.l0, true);
            InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper = c04ce.pendantUIHelper();
            if (interfaceC1032403u3PendantUIHelper != null) {
                interfaceC1032403u3PendantUIHelper.LIZLLL((View) aLambdaS0S0511000_1.l0, BusinessUICreatorConstants$CenterBackType.BLACK_WITH_STROKE);
            }
            ((LargeAmountOpenUIHandler) aLambdaS0S0511000_1.l4).LJFF((View) aLambdaS0S0511000_1.l0, (CoinPendantConf) aLambdaS0S0511000_1.l3, false);
            LargeAmountOpenUIHandler largeAmountOpenUIHandler2 = (LargeAmountOpenUIHandler) aLambdaS0S0511000_1.l4;
            View view3 = (View) aLambdaS0S0511000_1.l0;
            largeAmountOpenUIHandler2.getClass();
            LargeAmountOpenUIHandler.LJII(view3);
            ((LargeAmountOpenUIHandler) aLambdaS0S0511000_1.l4).LIZIZ = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS0S0511000_1 aLambdaS0S0511000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowBusinessInner show animation result:");
        sb.append(zBooleanValue);
        sb.append(" actualShowSecond:");
        sb.append(aLambdaS0S0511000_1.i6);
        sb.append(" reason:");
        sb.append((C1030803tn) aLambdaS0S0511000_1.l3);
        sb.append(" centerUI:");
        sb.append((View) aLambdaS0S0511000_1.l1);
        sb.append(" extendUI:");
        sb.append((View) aLambdaS0S0511000_1.l2);
        campaignLogger.i("NetAnimationRemindUIHandler", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            Handler handler = (Handler) ((NetAnimationRemindUIHandler) aLambdaS0S0511000_1.l4).LJ.getValue();
            final NetAnimationRemindUIHandler netAnimationRemindUIHandler = (NetAnimationRemindUIHandler) aLambdaS0S0511000_1.l4;
            final View view = (View) aLambdaS0S0511000_1.l1;
            final View view2 = (View) aLambdaS0S0511000_1.l2;
            final boolean z = aLambdaS0S0511000_1.z5;
            handler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationRemindUIHandler$onShowBusinessInner$1$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    final LottieAnimationView lottieAnimationView;
                    CampaignLogger.INSTANCE.i("NetAnimationRemindUIHandler", "onShowBusinessInner hideCenterAnimation start");
                    C04CX c04cx = (C04CX) netAnimationRemindUIHandler.LIZLLL.getValue();
                    View view3 = view;
                    final ALambdaS832S0100000_1 aLambdaS832S0100000_1 = new ALambdaS832S0100000_1(netAnimationRemindUIHandler, 493);
                    c04cx.getClass();
                    c04cx.LIZJ();
                    final Function1 function1 = null;
                    if (view3 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.d35);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof LottieAnimationView) {
                        lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    } else {
                        lottieAnimationView = null;
                    }
                    if (lottieAnimationView != null) {
                        UIUtils.setViewVisibility(lottieAnimationView, 0);
                        lottieAnimationView.cancelAnimation();
                        lottieAnimationView.setScaleX(1.0f);
                        lottieAnimationView.setScaleY(1.0f);
                    } else {
                        lottieAnimationView = null;
                    }
                    if (c04cx.LIZIZ.LIZJ()) {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) lottieAnimationView, 288));
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationHandler$hideCenterAnimation$hideAnimation$1$2
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(aLambdaS832S0100000_1, (Function0<String>) 489));
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                ThreadUtilsKt.runOnMainThread(new ALambdaS526S0200000_1(lottieAnimationView, (LottieAnimationView) aLambdaS832S0100000_1, (Function0<Unit>) 55));
                            }
                        });
                        valueAnimatorOfFloat.setDuration(200L);
                        valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.17f, 0.0f, 0.83f, 1.0f));
                        valueAnimatorOfFloat.start();
                        c04cx.LJI = new WeakReference<>(valueAnimatorOfFloat);
                    } else {
                        NetAnimationCenterHandler netAnimationCenterHandler = (NetAnimationCenterHandler) c04cx.LJIIIIZZ.getValue();
                        netAnimationCenterHandler.getClass();
                        netAnimationCenterHandler.LIZ(lottieAnimationView);
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1((Object) lottieAnimationView, 286));
                        valueAnimatorOfFloat2.setDuration(133L);
                        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.5f);
                        valueAnimatorOfFloat3.addUpdateListener(new AUListenerS189S0100000_1((Object) lottieAnimationView, 287));
                        valueAnimatorOfFloat3.setDuration(167L);
                        valueAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(1.0f, 0.0f, 0.83f, 0.83f));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(valueAnimatorOfFloat2, valueAnimatorOfFloat3);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03j1
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                                if (lottieAnimationView2 != null) {
                                    lottieAnimationView2.clearAnimation();
                                }
                                aLambdaS832S0100000_1.invoke();
                            }
                        });
                        animatorSet.start();
                        netAnimationCenterHandler.LIZIZ = new WeakReference<>(animatorSet);
                    }
                    C04CX c04cx2 = (C04CX) netAnimationRemindUIHandler.LIZLLL.getValue();
                    View view4 = view2;
                    boolean z2 = z;
                    c04cx2.getClass();
                    if (view4 != null) {
                        c04cx2.LJ = new WeakReference<>(C04CE.LIZIZ.extendAnimationHelper().LIZ(view4, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationHandler$edgeExtendAnimation$1$edgePlayer$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                boolean zBooleanValue2 = bool.booleanValue();
                                Function1<Boolean, Unit> function12 = function1;
                                if (function12 != null) {
                                    function12.invoke(Boolean.valueOf(zBooleanValue2));
                                }
                                return Unit.INSTANCE;
                            }
                        }, z2));
                    }
                }
            }, aLambdaS0S0511000_1.i6 * 1000);
            if (((NetAnimationRemindUIHandler) aLambdaS0S0511000_1.l4).LIZ.LJ() == 99996) {
                C1107940epR.LIZIZ.notifyShowGuideConf((CoinPendantConf) aLambdaS0S0511000_1.l0);
            }
        } else {
            ((NetAnimationRemindUIHandler) aLambdaS0S0511000_1.l4).LIZ.LJIIIZ(false, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0511000_1(C1030803tn c1030803tn, View view, View view2, CrowdFirstCycleExperienceUIHandler crowdFirstCycleExperienceUIHandler, int i, CoinPendantConf coinPendantConf, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = c1030803tn;
        this.l0 = view;
        this.l1 = view2;
        this.l4 = crowdFirstCycleExperienceUIHandler;
        this.i6 = i;
        this.l3 = coinPendantConf;
        this.z5 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0511000_1(C1030803tn c1030803tn, View view, View view2, CrowdIncentiveLotteryUIHandler crowdIncentiveLotteryUIHandler, int i, CoinPendantConf coinPendantConf, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = c1030803tn;
        this.l0 = view;
        this.l1 = view2;
        this.l4 = crowdIncentiveLotteryUIHandler;
        this.i6 = i;
        this.l3 = coinPendantConf;
        this.z5 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S0511000_1(C1030803tn c1030803tn, C1030803tn c1030803tn2, View view, View view2, CommonPendantUIHandler commonPendantUIHandler, int i, boolean z, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l3 = c1030803tn;
        this.l2 = c1030803tn2;
        this.l1 = view;
        this.l4 = view2;
        this.i6 = commonPendantUIHandler;
        this.z5 = i;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0511000_1(C1030803tn c1030803tn, View view, View view2, LargeAmountOpenUIHandler largeAmountOpenUIHandler, int i, CoinPendantConf coinPendantConf, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = c1030803tn;
        this.l0 = view;
        this.l1 = view2;
        this.l4 = largeAmountOpenUIHandler;
        this.i6 = i;
        this.l3 = coinPendantConf;
        this.z5 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0511000_1(int i, C1030803tn c1030803tn, View view, View view2, NetAnimationRemindUIHandler netAnimationRemindUIHandler, CoinPendantConf coinPendantConf, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.i6 = i;
        this.l3 = c1030803tn;
        this.l1 = view;
        this.l2 = view2;
        this.l4 = netAnimationRemindUIHandler;
        this.l0 = coinPendantConf;
        this.z5 = z;
    }
}
