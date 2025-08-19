package com.ss.android.ugc.campaign.coin.alienation.node_remind;

import X.C04CE;
import X.C04CL;
import X.C1003703pQ;
import X.C1030803tn;
import X.C1034103uK;
import X.C1034203uL;
import X.C1040703vO;
import X.InterfaceC1028803tT;
import Y.ACallableS101S0200000_1;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.media.SoundPool;
import android.os.Handler;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import bolts.Task;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.coin_anim.CoinCollectAnimationView;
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
import kotlin.jvm.internal.ALambdaS149S0101000_1;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class NodeAnimationRemindUIHandler implements C04CL {
    public final NodeAnimationRemindBusinessOwner LIZ;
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

    public NodeAnimationRemindUIHandler(NodeAnimationRemindBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(925));
        this.LJ = LazyKt__LazyJVMKt.lazy((NodeAnimationRemindUIHandler$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.alienation.node_remind.NodeAnimationRemindUIHandler$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "NodeAnimationRemindUIHandler$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void LJ(View view, View view2, boolean z) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("NodeAnimationRemindUIHandler", "clearAllShowAndFinishThis");
        ((NodeRemindAnimationHandler) this.LIZLLL.getValue()).LIZ(view, view2);
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LJ.getValue(), null);
        UIUtils.setViewVisibility(view, 8);
        UIUtils.setViewVisibility(view2, 8);
        this.LIZ.LIZIZ(false, z);
        campaignLogger.i("NodeAnimationRemindUIHandler", "hadShowNodeAnimation set false");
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
        campaignLogger.i("NodeAnimationRemindUIHandler", StringBuilderCache.release(sb));
        if (this.LIZJ) {
            LJ(view, view3, false);
            return;
        }
        UIUtils.setViewVisibility(view, 8);
        UIUtils.setViewVisibility(view3, 8);
        ((NodeRemindAnimationHandler) this.LIZLLL.getValue()).LIZ(view, view3);
    }

    @Override // X.C04CL
    public final void LIZ(View view, View view2, final View view3, C1030803tn reason, C1034103uK pendantState) {
        int iIntValue;
        int iIntValue2;
        String content;
        TextView textView;
        TextView textView2;
        final boolean z;
        ConstraintLayout constraintLayout;
        int iIntValue3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        final LottieAnimationView lottieAnimationView;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        final int iIntValue4;
        int iIntValue5;
        Integer increaseCount;
        Integer currentCount;
        final CoinCollectAnimationView coinCollectAnimationView;
        Context context;
        Integer bubbleShowSeconds;
        C1040703vO c1040703vO;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        int i;
        int i2;
        String iconText;
        int iIntValue6;
        Integer increaseCount2;
        CoinPendantConfText bubbleTitle;
        Integer increaseCount3;
        Integer currentCount2;
        C1040703vO c1040703vO2;
        int iIntValue7;
        int iIntValue8;
        Integer increaseCount4;
        Integer currentCount3;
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
        campaignLogger.i("NodeAnimationRemindUIHandler", StringBuilderCache.release(sb));
        CoinPendantConf coinPendantConf = this.LIZ.LIZJ;
        if (coinPendantConf == null) {
            LJ(view, view3, false);
            return;
        }
        if (!C1034203uL.LIZIZ(pendantState)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onShowBusiness pendantState not expand,state is ");
            sb2.append(pendantState);
            campaignLogger.i("NodeAnimationRemindUIHandler", StringBuilderCache.release(sb2));
            LJ(view, view3, true);
            return;
        }
        if (reason.LIZJ() && !C1034203uL.LIZIZ(pendantState)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onShowBusiness pendantState not true reason,state is ");
            sb3.append(pendantState);
            campaignLogger.i("NodeAnimationRemindUIHandler", StringBuilderCache.release(sb3));
            LJ(view, view3, false);
            return;
        }
        if (reason.LJ()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("onShowBusiness pendantState not true reason,state is ");
            sb4.append(pendantState);
            campaignLogger.i("NodeAnimationRemindUIHandler", StringBuilderCache.release(sb4));
            return;
        }
        if (this.LIZIZ) {
            if (this.LIZJ) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("onShowBusinessInner hadShowNodeAnimation:");
                sb5.append(this.LIZJ);
                sb5.append(",this need check");
                campaignLogger.w("NodeAnimationRemindUIHandler", StringBuilderCache.release(sb5));
            }
            boolean z2 = view3 instanceof C1040703vO;
            if (z2 && (c1040703vO2 = (C1040703vO) view3) != null) {
                c1040703vO2.LIZ(coinPendantConf);
                CoinPendantConfAmount amount = coinPendantConf.getAmount();
                if (amount != null && (currentCount3 = amount.getCurrentCount()) != null) {
                    iIntValue7 = currentCount3.intValue();
                } else {
                    iIntValue7 = 0;
                }
                CoinPendantConfAmount amount2 = coinPendantConf.getAmount();
                if (amount2 != null && (increaseCount4 = amount2.getIncreaseCount()) != null) {
                    iIntValue8 = increaseCount4.intValue();
                } else {
                    iIntValue8 = 0;
                }
                c1040703vO2.setSubContent(String.valueOf((iIntValue7 + iIntValue8) * 10));
            }
            CoinPendantConfBubble bubble = coinPendantConf.getBubble();
            CoinPendantConfAmount amount3 = coinPendantConf.getAmount();
            if (amount3 != null && (currentCount2 = amount3.getCurrentCount()) != null) {
                iIntValue = currentCount2.intValue();
            } else {
                iIntValue = 0;
            }
            CoinPendantConfAmount amount4 = coinPendantConf.getAmount();
            if (amount4 != null && (increaseCount3 = amount4.getIncreaseCount()) != null) {
                iIntValue2 = increaseCount3.intValue();
            } else {
                iIntValue2 = 0;
            }
            int i3 = iIntValue + iIntValue2;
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
            sb6.append(i3);
            interfaceC1028803tTEventHelper.LJIIIZ(StringBuilderCache.release(sb6), coinPendantConf.getLogExtra());
            if (view != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3_);
            } else {
                textView = null;
            }
            if ((textView instanceof TextView) && textView != null) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append('+');
                CoinPendantConfAmount amount5 = coinPendantConf.getAmount();
                if (amount5 != null && (increaseCount2 = amount5.getIncreaseCount()) != null) {
                    iIntValue6 = increaseCount2.intValue();
                } else {
                    iIntValue6 = 0;
                }
                sb7.append(iIntValue6);
                textView.setText(StringBuilderCache.release(sb7));
            }
            if (view != null) {
                textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d38);
            } else {
                textView2 = null;
            }
            if ((textView2 instanceof TextView) && textView2 != null) {
                CoinPendantConfAmount amount6 = coinPendantConf.getAmount();
                if (amount6 == null || (iconText = amount6.getIconText()) == null) {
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
                    i2 = 1;
                } else {
                    i = 1;
                    i2 = 2;
                }
                constraintSet.clear(R.id.d39, i);
                constraintSet.clear(R.id.d3__res_0x7f0a1edc, i);
                constraintSet.clear(R.id.d36, i);
                constraintSet.connect(R.id.d39, i2, R.id.d37, i2);
                constraintSet.connect(R.id.d3__res_0x7f0a1edc, i2, R.id.d37, i2);
                constraintSet.connect(R.id.d36, i2, R.id.d37, i2);
                constraintSet.applyTo(constraintLayout);
            }
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d36)) != null) {
                if (z) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setRotationY(0.0f);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setRotationY(180.0f);
                }
            }
            if (z2 && (c1040703vO = (C1040703vO) view3) != null) {
                c1040703vO.LIZIZ(coinPendantConf, z);
            }
            QmiHandler.removeCallbacksAndMessages2((Handler) this.LJ.getValue(), null);
            CoinPendantConfBubble bubble2 = coinPendantConf.getBubble();
            if (bubble2 != null && (bubbleShowSeconds = bubble2.getBubbleShowSeconds()) != null) {
                iIntValue3 = bubbleShowSeconds.intValue();
            } else {
                iIntValue3 = 0;
            }
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iIntValue3, 2);
            final NodeRemindAnimationHandler nodeRemindAnimationHandler = (NodeRemindAnimationHandler) this.LIZLLL.getValue();
            final ALambdaS0S0411000_1 aLambdaS0S0411000_1 = new ALambdaS0S0411000_1(iCoerceAtLeast, reason, view, view3, this, z, 2);
            nodeRemindAnimationHandler.getClass();
            if (view != null && (context = view.getContext()) != null) {
                C1003703pQ c1003703pQ = (C1003703pQ) nodeRemindAnimationHandler.LIZIZ.getValue();
                c1003703pQ.getClass();
                if (!c1003703pQ.LIZJ) {
                    Task.callInBackground(new ACallableS101S0200000_1(c1003703pQ, context, 6));
                }
            }
            nodeRemindAnimationHandler.LIZIZ();
            QmiHandler.removeCallbacksAndMessages2(nodeRemindAnimationHandler.LIZJ(), null);
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d39);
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
                nodeRemindAnimationHandler.LIZJ().postDelayed(new Runnable() { // from class: X.03pK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        UIUtils.setViewVisibility(lottieAnimationView, 0);
                        lottieAnimationView.playAnimation();
                    }
                }, 167L);
            }
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3__res_0x7f0a1edc)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.clearAnimation();
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(1.0f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setScaleX(1.0f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setScaleY(1.0f);
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 8);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            int i4 = 2;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 289));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03cu
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 0);
                }
            });
            valueAnimatorOfFloat.setStartDelay(1350L);
            valueAnimatorOfFloat.setDuration(150L);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d36);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof CoinCollectAnimationView) && (coinCollectAnimationView = (CoinCollectAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3) != null) {
                UIUtils.setViewVisibility(coinCollectAnimationView, 8);
                Animator animator = coinCollectAnimationView.f8941m;
                if (animator != null) {
                    animator.cancel();
                }
                coinCollectAnimationView.f8941m = null;
                coinCollectAnimationView.l = null;
                nodeRemindAnimationHandler.LIZJ().postDelayed(new Runnable() { // from class: X.03pP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1003703pQ c1003703pQ2;
                        int i5;
                        UIUtils.setViewVisibility(coinCollectAnimationView, 0);
                        CoinCollectAnimationView.LIZLLL(coinCollectAnimationView);
                        if (!AppMonitor.INSTANCE.isAppBackground() && (i5 = (c1003703pQ2 = (C1003703pQ) nodeRemindAnimationHandler.LIZIZ.getValue()).LIZIZ) != 0) {
                            try {
                                SoundPool soundPool = c1003703pQ2.LIZ;
                                if (soundPool != null) {
                                    soundPool.play(i5, 1.0f, 1.0f, 1, 0, 1.0f);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ali1.nod2.nod3", "pl", "java/lang/Exception", ProfileManager.VERSION);
                                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                                StringBuilder sb10 = StringBuilderCache.get();
                                sb10.append("SoundPool play music failed.message: ");
                                sb10.append(e.getMessage());
                                sb10.append(' ');
                                campaignLogger2.d("NodeAnimationAudioPlayer", StringBuilderCache.release(sb10));
                            }
                        }
                    }
                }, 1950L);
            }
            CoinPendantConfAmount amount7 = coinPendantConf.getAmount();
            if (amount7 != null && (currentCount = amount7.getCurrentCount()) != null) {
                iIntValue4 = currentCount.intValue();
            } else {
                iIntValue4 = 0;
            }
            CoinPendantConfAmount amount8 = coinPendantConf.getAmount();
            if (amount8 != null && (increaseCount = amount8.getIncreaseCount()) != null) {
                iIntValue5 = increaseCount.intValue();
            } else {
                iIntValue5 = 0;
            }
            final int i5 = iIntValue5 + iIntValue4;
            c04ce.extendAnimationHelper().LJFF(view3);
            if (view3 != null) {
                nodeRemindAnimationHandler.LIZJ().postDelayed(new Runnable() { // from class: com.ss.android.ugc.campaign.coin.alienation.node_remind.NodeRemindAnimationHandler$showAnimation$4$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnimatorSet animatorSetLJ = C04CE.LIZIZ.extendAnimationHelper().LJ(view3, z, 2, 0, AFLambdaS353S0000000_1.get$arr$(461));
                        nodeRemindAnimationHandler.LIZJ = new WeakReference<>(animatorSetLJ);
                    }
                }, 1350L);
                nodeRemindAnimationHandler.LIZJ().postDelayed(new Runnable() { // from class: X.03pL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1040703vO c1040703vO3;
                        View view4 = view3;
                        if ((view4 instanceof C1040703vO) && (c1040703vO3 = (C1040703vO) view4) != null) {
                            c1040703vO3.setSubContent(String.valueOf(iIntValue4));
                        }
                    }
                }, 1400L);
                i4 = 2;
            }
            int[] iArr = new int[i4];
            iArr[0] = iIntValue4;
            iArr[1] = i5;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ss.android.ugc.campaign.coin.alienation.node_remind.NodeRemindAnimationHandler$showAnimation$countIncreaseAnimation$1$1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    ThreadUtilsKt.runOnMainThread(new ALambdaS526S0200000_1(view3, v, 57));
                }
            });
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: com.ss.android.ugc.campaign.coin.alienation.node_remind.NodeRemindAnimationHandler$showAnimation$countIncreaseAnimation$1$2
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation, boolean z3) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation, z3);
                    ThreadUtilsKt.runOnMainThread(new ALambdaS149S0101000_1(view3, i5, 6));
                }
            });
            valueAnimatorOfInt.setStartDelay(2250L);
            valueAnimatorOfInt.setDuration(700L);
            valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfInt);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: com.ss.android.ugc.campaign.coin.alienation.node_remind.NodeRemindAnimationHandler$showAnimation$showPlayer$1$1
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(aLambdaS0S0411000_1, (Function1<? super Boolean, Unit>) 502));
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(aLambdaS0S0411000_1, (Function1<? super Boolean, Unit>) 503));
                }
            });
            animatorSet.start();
            nodeRemindAnimationHandler.LJ = new WeakReference<>(animatorSet);
            campaignLogger.e("NodeAnimationRemindUIHandler", "hadShowNodeAnimation set true");
            this.LIZJ = true;
            this.LIZIZ = false;
            return;
        }
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("onShowBusiness pendantState but data had use ,dateTimeValidity:");
        sb10.append(this.LIZIZ);
        sb10.append(' ');
        campaignLogger.i("NodeAnimationRemindUIHandler", StringBuilderCache.release(sb10));
    }
}
