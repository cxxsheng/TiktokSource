package com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down;

import X.C04CE;
import X.C04CL;
import X.C1024803sp;
import X.C1030803tn;
import X.C1034103uK;
import X.C537801wT;
import Y.ACallableS389S0100000_1;
import android.animation.Animator;
import android.content.Context;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.TextView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lottie.LottieFileManager;
import com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView;
import com.ss.android.ugc.aweme.ug_common.flip.FlipNumberNormalView;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantCenterText;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfAmount;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterLottie;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterText;
import com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down.UnLoginCountDownUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchExperienceView;
import com.ss.android.ugc.campaign.coin.ui.CircleProgressView;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class UnLoginCountDownUIHandler implements C04CL {
    public final UnLoginCountDownBusinessOwner LIZ;
    public CoinPendantConf LIZIZ;
    public CoinPendantConf LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public int LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;

    @Override // X.C04CL
    public final boolean interceptCloseClick(View view) {
        return false;
    }

    @Override // X.C04CL
    public final boolean interceptPendantClick(View view) {
        return false;
    }

    public final UnLoginCountDownAnimationHandler LJFF() {
        return (UnLoginCountDownAnimationHandler) this.LJIIJJI.getValue();
    }

    public final C1024803sp LJI() {
        return (C1024803sp) this.LJIIL.getValue();
    }

    public UnLoginCountDownUIHandler(UnLoginCountDownBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
        this.LJII = -1;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 517));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(929));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy((UnLoginCountDownUIHandler$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down.UnLoginCountDownUIHandler$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "UnLoginCountDownUIHandler$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void LJIIIIZZ(View view, View view2) {
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        CoinPendantConf coinPendantConf = this.LIZIZ;
        if (coinPendantConf == null) {
            return;
        }
        LJFF().LIZ();
        C04CE.LIZIZ.extendAnimationHelper().LJFF(view2);
        PendantCapsuleView pendantCapsuleView = null;
        if (view != null) {
            callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d4s);
        } else {
            callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof PendantCapsuleView) {
            pendantCapsuleView = (PendantCapsuleView) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        LJII(pendantCapsuleView, LJIIIZ(view, coinPendantConf, true), coinPendantConf);
    }

    @Override // X.C04CL
    public final void LIZJ(final float f, final View view, View view2) {
        C537801wT.LIZIZ(new Runnable() { // from class: X.03sw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CircleProgressView circleProgressView;
                View view3 = view;
                if (view3 != null && (circleProgressView = (CircleProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.d40)) != null) {
                    circleProgressView.setProgress(f);
                }
            }
        });
        LJI().LIZIZ = f;
    }

    public final void LJ(CoinPendantConf coinTaskResponse, boolean z, boolean z2) {
        boolean z3;
        Intrinsics.checkNotNullParameter(coinTaskResponse, "coinTaskResponse");
        this.LIZIZ = coinTaskResponse;
        if (coinTaskResponse.getBubble() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.LIZLLL = z3;
        this.LIZJ = coinTaskResponse;
        this.LJI = true;
        Task.callInBackground(new ACallableS389S0100000_1(this, 32));
    }

    public static void LJIIJ(LinearLayout linearLayout, CoinPendantCenterText coinPendantCenterText, CoinPendantConf coinPendantConf) {
        WatchExperienceView watchExperienceView;
        WatchExperienceView watchExperienceView2;
        Integer rewardAmountType;
        String iconText;
        String text;
        if (linearLayout == null || coinPendantCenterText == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.d4y);
        String text2 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof WatchExperienceView) {
            watchExperienceView = (WatchExperienceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            watchExperienceView = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.d4u);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof WatchExperienceView) {
            watchExperienceView2 = (WatchExperienceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        } else {
            watchExperienceView2 = null;
        }
        if (watchExperienceView != null) {
            CoinPendantConfCenterText title = coinPendantCenterText.getTitle();
            if (title != null) {
                text = title.getText();
            } else {
                text = null;
            }
            watchExperienceView.LIZIZ(text, coinPendantCenterText.getTitle());
        }
        CoinPendantConfAmount amount = coinPendantConf.getAmount();
        if (amount != null && (rewardAmountType = amount.getRewardAmountType()) != null && rewardAmountType.intValue() > 0 && watchExperienceView != null) {
            if (amount == null || (iconText = amount.getIconText()) == null) {
                iconText = "";
            }
            watchExperienceView.LIZIZ(iconText, coinPendantCenterText.getTitle());
        }
        if (watchExperienceView2 != null) {
            CoinPendantConfCenterText subTitle = coinPendantCenterText.getSubTitle();
            if (subTitle != null) {
                text2 = subTitle.getText();
            }
            watchExperienceView2.LIZIZ(text2, coinPendantCenterText.getSubTitle());
        }
    }

    public final boolean LJIIIZ(View view, final CoinPendantConf coinPendantConf, final boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        final LottieAnimationView lottieAnimationView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        final LinearLayout linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        final WatchExperienceView watchExperienceView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        final FlipNumberNormalView flipNumberNormalView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        final TextView textView;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        String zipUrl;
        String zipMd5;
        Integer rewardAmountType;
        Integer increaseCount;
        Integer currentCount;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d4z);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof LottieAnimationView) {
            lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            lottieAnimationView = null;
        }
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d4w);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof LinearLayout) {
            linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        } else {
            linearLayout = null;
        }
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d4u);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof WatchExperienceView) {
            watchExperienceView = (WatchExperienceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        } else {
            watchExperienceView = null;
        }
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d4t);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 instanceof FlipNumberNormalView) {
            flipNumberNormalView = (FlipNumberNormalView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        } else {
            flipNumberNormalView = null;
        }
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d41);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 instanceof TextView) {
            textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        } else {
            textView = null;
        }
        String str = "";
        if (textView != null) {
            textView.setText("");
        }
        LJI().LIZ = coinPendantConf.getCenterText();
        LJI().LIZJ = coinPendantConf.getAmount();
        CoinPendantConfAmount coinPendantConfAmount = LJI().LIZJ;
        if (coinPendantConfAmount != null && (currentCount = coinPendantConfAmount.getCurrentCount()) != null) {
            iIntValue = currentCount.intValue();
        } else {
            iIntValue = 0;
        }
        CoinPendantConfAmount coinPendantConfAmount2 = LJI().LIZJ;
        if (coinPendantConfAmount2 != null && (increaseCount = coinPendantConfAmount2.getIncreaseCount()) != null) {
            iIntValue2 = increaseCount.intValue();
        } else {
            iIntValue2 = 0;
        }
        int i = iIntValue + iIntValue2;
        CoinPendantConfAmount coinPendantConfAmount3 = LJI().LIZJ;
        if (coinPendantConfAmount3 != null && (rewardAmountType = coinPendantConfAmount3.getRewardAmountType()) != null) {
            iIntValue3 = rewardAmountType.intValue();
        } else {
            iIntValue3 = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("12showCenterOnly needResult:");
        sb.append(i);
        sb.append(" showResultCount:");
        sb.append(this.LJII);
        ALog.e("UnLoginCountDownUIHandler", StringBuilderCache.release(sb));
        int i2 = this.LJII;
        if (i2 == -1 && i == 0) {
            if (lottieAnimationView != null) {
                UIUtils.setViewVisibility(lottieAnimationView, 8);
            }
            if (textView != null) {
                UIUtils.setViewVisibility(textView, 8);
            }
            LJIIJ(linearLayout, coinPendantConf.getCenterText(), coinPendantConf);
            if (linearLayout != null) {
                UIUtils.setViewVisibility(linearLayout, 0);
                linearLayout.setAlpha(1.0f);
            }
            LJIIJJI(false, coinPendantConf, flipNumberNormalView, watchExperienceView);
            return true;
        }
        if (i2 == i && this.LJIIIIZZ == iIntValue3) {
            if (lottieAnimationView != null) {
                UIUtils.setViewVisibility(lottieAnimationView, 8);
            }
            if (textView != null) {
                UIUtils.setViewVisibility(textView, 8);
            }
            LJIIJ(linearLayout, coinPendantConf.getCenterText(), coinPendantConf);
            if (linearLayout != null) {
                UIUtils.setViewVisibility(linearLayout, 0);
                linearLayout.setAlpha(1.0f);
            }
            LJIIJJI(false, coinPendantConf, flipNumberNormalView, watchExperienceView);
            return false;
        }
        if (textView != null) {
            UIUtils.setViewVisibility(textView, 0);
        }
        CoinPendantConfCenterLottie centerLottie = coinPendantConf.getCenterLottie();
        if (centerLottie == null || (zipUrl = centerLottie.getZipUrl()) == null) {
            zipUrl = "";
        }
        CoinPendantConfCenterLottie centerLottie2 = coinPendantConf.getCenterLottie();
        if (centerLottie2 != null && (zipMd5 = centerLottie2.getZipMd5()) != null) {
            str = zipMd5;
        }
        if (StringExtKt.isNotNullOrEmpty(str) && StringExtKt.isNotNullOrEmpty(str)) {
            this.LJIIJ = true;
            LottieFileManager lottieFileManager = new LottieFileManager("watch_experience_center_lottie", zipUrl, str);
            if (lottieAnimationView != null) {
                lottieAnimationView.setRepeatCount(0);
                Context context = lottieAnimationView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                lottieFileManager.LIZIZ(context, lottieAnimationView, "data.json", str, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down.UnLoginCountDownUIHandler$showCenterOnly$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        boolean zBooleanValue = bool.booleanValue();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("lottie actual load res=");
                        sb2.append(zBooleanValue);
                        ALog.i("UnLoginCountDownUIHandler", StringBuilderCache.release(sb2));
                        if (zBooleanValue) {
                            lottieAnimationView.setVisibility(0);
                            lottieAnimationView.setAlpha(0.0f);
                            lottieAnimationView.removeAllAnimatorListeners();
                            final LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                            final UnLoginCountDownUIHandler unLoginCountDownUIHandler = this;
                            final TextView textView2 = textView;
                            final CoinPendantConf coinPendantConf2 = coinPendantConf;
                            final LinearLayout linearLayout2 = linearLayout;
                            final FlipNumberNormalView flipNumberNormalView2 = flipNumberNormalView;
                            final WatchExperienceView watchExperienceView2 = watchExperienceView;
                            final boolean z2 = z;
                            lottieAnimationView2.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.03im
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    ALog.e("UnLoginCountDownUIHandler", "onAnimationRepeat");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    ALog.e("UnLoginCountDownUIHandler", "onAnimationCancel");
                                    unLoginCountDownUIHandler.LJIIJ = false;
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    ALog.e("UnLoginCountDownUIHandler", "onAnimationEnd");
                                    LinearLayout linearLayout3 = linearLayout2;
                                    if (linearLayout3 != null) {
                                        UIUtils.setViewVisibility(linearLayout3, 0);
                                    }
                                    unLoginCountDownUIHandler.LJIIJJI(true, coinPendantConf2, flipNumberNormalView2, watchExperienceView2);
                                    unLoginCountDownUIHandler.LJFF().LJ(lottieAnimationView2);
                                    UnLoginCountDownUIHandler unLoginCountDownUIHandler2 = unLoginCountDownUIHandler;
                                    LinearLayout linearLayout4 = linearLayout2;
                                    CoinPendantCenterText centerText = coinPendantConf2.getCenterText();
                                    CoinPendantConf coinPendantConf3 = coinPendantConf2;
                                    unLoginCountDownUIHandler2.getClass();
                                    UnLoginCountDownUIHandler.LJIIJ(linearLayout4, centerText, coinPendantConf3);
                                    unLoginCountDownUIHandler.LJFF().LJFF(linearLayout2);
                                    if (z2) {
                                        unLoginCountDownUIHandler.getClass();
                                    }
                                }

                                /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
                                /* JADX WARN: Removed duplicated region for block: B:35:0x0073  */
                                /* JADX WARN: Removed duplicated region for block: B:42:0x00e8  */
                                /* JADX WARN: Removed duplicated region for block: B:50:0x01c2  */
                                /* JADX WARN: Removed duplicated region for block: B:52:0x01cd  */
                                /* JADX WARN: Removed duplicated region for block: B:53:0x01cf  */
                                /* JADX WARN: Removed duplicated region for block: B:58:0x01de A[PHI: r1
                                  0x01de: PHI (r1v3 boolean) = (r1v2 boolean), (r1v15 boolean), (r1v15 boolean) binds: [B:56:0x01da, B:10:0x0034, B:12:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
                                @Override // android.animation.Animator.AnimatorListener
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void onAnimationStart(android.animation.Animator r16) {
                                    /*
                                        Method dump skipped, instructions count: 530
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C962503im.onAnimationStart(android.animation.Animator):void");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation, boolean z3) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("onAnimationEnd isReverse:");
                                    sb3.append(z3);
                                    ALog.e("UnLoginCountDownUIHandler", StringBuilderCache.release(sb3));
                                    LinearLayout linearLayout3 = linearLayout2;
                                    if (linearLayout3 != null) {
                                        UIUtils.setViewVisibility(linearLayout3, 0);
                                    }
                                    unLoginCountDownUIHandler.LJIIJJI(true, coinPendantConf2, flipNumberNormalView2, watchExperienceView2);
                                    unLoginCountDownUIHandler.LJFF().LJ(lottieAnimationView2);
                                    UnLoginCountDownUIHandler unLoginCountDownUIHandler2 = unLoginCountDownUIHandler;
                                    LinearLayout linearLayout4 = linearLayout2;
                                    CoinPendantCenterText centerText = coinPendantConf2.getCenterText();
                                    CoinPendantConf coinPendantConf3 = coinPendantConf2;
                                    unLoginCountDownUIHandler2.getClass();
                                    UnLoginCountDownUIHandler.LJIIJ(linearLayout4, centerText, coinPendantConf3);
                                    unLoginCountDownUIHandler.LJFF().LJFF(linearLayout2);
                                    if (z2) {
                                        unLoginCountDownUIHandler.getClass();
                                    }
                                }
                            });
                            lottieAnimationView.playAnimation();
                        } else {
                            UIUtils.setViewVisibility(lottieAnimationView, 8);
                        }
                        return Unit.INSTANCE;
                    }
                });
                return true;
            }
            return true;
        }
        if (lottieAnimationView != null) {
            UIUtils.setViewVisibility(lottieAnimationView, 8);
        }
        LJIIJ(linearLayout, coinPendantConf.getCenterText(), coinPendantConf);
        if (linearLayout != null) {
            UIUtils.setViewVisibility(linearLayout, 0);
            linearLayout.setAlpha(1.0f);
        }
        LJIIJJI(true, coinPendantConf, flipNumberNormalView, watchExperienceView);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x0209  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView r28, boolean r29, com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r30) {
        /*
            Method dump skipped, instructions count: 531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down.UnLoginCountDownUIHandler.LJII(com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView, boolean, com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf):void");
    }

    @Override // X.C04CL
    public final void LIZLLL(int i, View view, View view2, View view3) {
        Function1<Boolean, Unit> function1;
        if (i == 1 && this.LJ) {
            UnLoginCountDownAnimationHandler unLoginCountDownAnimationHandlerLJFF = LJFF();
            unLoginCountDownAnimationHandlerLJFF.LIZJ();
            WeakReference<Function1<Boolean, Unit>> weakReference = unLoginCountDownAnimationHandlerLJFF.LJIIIIZZ;
            if (weakReference != null && (function1 = weakReference.get()) != null) {
                function1.invoke(Boolean.FALSE);
            }
            unLoginCountDownAnimationHandlerLJFF.LJIIIIZZ = null;
            C04CE.LIZIZ.extendAnimationHelper().LJFF(view3);
            UIUtils.setViewVisibility(view3, 8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(boolean r10, com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r11, com.ss.android.ugc.aweme.ug_common.flip.FlipNumberNormalView r12, com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchExperienceView r13) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down.UnLoginCountDownUIHandler.LJIIJJI(boolean, com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf, com.ss.android.ugc.aweme.ug_common.flip.FlipNumberNormalView, com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchExperienceView):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    @Override // X.C04CL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r11, android.view.View r12, final android.view.View r13, X.C1030803tn r14, final X.C1034103uK r15) {
        /*
            r10 = this;
            java.lang.String r0 = "reason"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "pendantState"
            r7 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onShowBusiness:"
            r1.append(r0)
            r1.append(r14)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "UnLoginCountDownUIHandler"
            com.ss.android.agilelogger.ALog.e(r0, r1)
            int r3 = r14.LIZ
            r1 = 3
            r2 = 1
            r9 = 0
            r6 = r13
            r5 = r10
            if (r3 == r2) goto L49
            r0 = 2
            if (r3 == r0) goto L49
            if (r3 == r1) goto L49
            r0 = 4
            if (r3 == r0) goto L37
            r0 = 6
            if (r3 == r0) goto L49
        L34:
            r5.LJ = r2
            return
        L37:
            if (r11 == 0) goto L3c
            com.bytedance.common.utility.UIUtils.setViewVisibility(r11, r9)
        L3c:
            r5.LJIIIIZZ(r11, r6)
            X.03sp r0 = r5.LJI()
            float r0 = r0.LIZIZ
            r5.LIZJ(r0, r11, r6)
            goto L34
        L49:
            if (r11 == 0) goto L4e
            com.bytedance.common.utility.UIUtils.setViewVisibility(r11, r9)
        L4e:
            boolean r0 = r5.LIZLLL
            if (r0 == 0) goto L91
            r5.LIZLLL = r9
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r4 = r5.LIZIZ
            if (r4 == 0) goto L34
            com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down.UnLoginCountDownAnimationHandler r0 = r5.LJFF()
            r0.LIZ()
            r5.LJIIIZ(r11, r4, r9)
            r1 = 0
            if (r11 == 0) goto L8f
            r0 = 2131369715(0x7f0a1ef3, float:1.8359416E38)
            android.view.View r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r11, r0)
        L6c:
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView
            if (r0 == 0) goto L8d
            com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView r8 = (com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView) r8
        L72:
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble r0 = r4.getBubble()
            if (r0 == 0) goto L7e
            if (r8 == 0) goto L7e
            r0 = 0
            r8.hideCapsule(r0, r9)
        L7e:
            r5.LJIIIZ = r2
            com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down.UnLoginCountDownAnimationHandler r0 = r5.LJFF()
            com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down.UnLoginCountDownUIHandler$showBubbleAndCenter$1 r3 = new com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down.UnLoginCountDownUIHandler$showBubbleAndCenter$1
            r3.<init>()
            r0.LJI(r6, r7, r4, r3)
            goto L34
        L8d:
            r8 = r1
            goto L72
        L8f:
            r8 = r1
            goto L6c
        L91:
            r5.LJIIIIZZ(r11, r6)
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down.UnLoginCountDownUIHandler.LIZ(android.view.View, android.view.View, android.view.View, X.03tn, X.03uK):void");
    }

    @Override // X.C04CL
    public final void LIZIZ(View view, View view2, View view3, C1030803tn reason, C1034103uK pendantState) {
        ViewParent parent;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewParent parent2;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(pendantState, "pendantState");
        View view4 = null;
        if (view != null && (parent2 = view.getParent()) != null) {
            parent = parent2.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof View) {
            view4 = (View) parent;
        }
        if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.d31)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHideBusiness reason:");
        sb.append(reason);
        ALog.e("UnLoginCountDownUIHandler", StringBuilderCache.release(sb));
        int i = reason.LIZ;
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 4) {
                    if (i == 5) {
                        LJFF().LIZ();
                        if (view != null) {
                            UIUtils.setViewVisibility(view, 8);
                        }
                        if (view3 != null) {
                            UIUtils.setViewVisibility(view3, 8);
                        }
                    }
                } else {
                    LJFF().LIZ();
                    if (view3 != null) {
                        UIUtils.setViewVisibility(view3, 8);
                    }
                }
            } else {
                LJFF().LIZ();
                if (view3 != null) {
                    UIUtils.setViewVisibility(view3, 8);
                }
            }
        } else {
            if (view != null) {
                UIUtils.setViewVisibility(view, 8);
            }
            if (view3 != null) {
                UIUtils.setViewVisibility(view3, 8);
            }
            LJFF().LIZ();
        }
        this.LJ = false;
    }
}
