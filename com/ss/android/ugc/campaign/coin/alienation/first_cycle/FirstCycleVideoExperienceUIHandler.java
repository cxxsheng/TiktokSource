package com.ss.android.ugc.campaign.coin.alienation.first_cycle;

import X.C04CE;
import X.C04CL;
import X.C1024803sp;
import X.C1030803tn;
import X.C1034103uK;
import X.C1127350fKk;
import X.C1132900fTh;
import X.C1132940fTl;
import X.C1135130fXI;
import X.C537801wT;
import X.InterfaceC1028803tT;
import Y.ACallableS389S0100000_1;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lottie.LottieFileManager;
import com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView;
import com.ss.android.ugc.aweme.ug_common.flip.FlipNumberNormalView;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantCenterText;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfAmount;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBottomArea;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterLottie;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterText;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfSeparateText;
import com.ss.android.ugc.campaign.coin.alienation.first_cycle.FirstCycleVideoExperienceAnimatorHandler;
import com.ss.android.ugc.campaign.coin.alienation.first_cycle.FirstCycleVideoExperienceUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchCircleProgressView;
import com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchExperienceView;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class FirstCycleVideoExperienceUIHandler implements C04CL {
    public final FirstCycleVideoExperienceBusinessOwner LIZ;
    public CoinPendantConf LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public int LJFF;
    public int LJI;
    public boolean LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public final Lazy LJIIJ;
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

    public final FirstCycleVideoExperienceAnimatorHandler LJI() {
        return (FirstCycleVideoExperienceAnimatorHandler) this.LJIIJ.getValue();
    }

    public final C1024803sp LJII() {
        return (C1024803sp) this.LJIIJJI.getValue();
    }

    public final void LJ() {
        String guideType;
        CoinPendantConf coinPendantConf = this.LIZIZ;
        if (coinPendantConf != null) {
            guideType = coinPendantConf.getGuideType();
        } else {
            guideType = null;
        }
        if (Intrinsics.areEqual(guideType, "expected_construction_first_circle_task_end_refresh")) {
            ICoinGlobalManager iCoinGlobalManagerLIZ = CoinGlobalManager.LIZ();
            if (iCoinGlobalManagerLIZ != null) {
                iCoinGlobalManagerLIZ.cancelTimer(false);
            }
            iCoinGlobalManagerLIZ.restartCoinTask(0L, true);
            FirstCycleVideoExperienceBusinessOwner firstCycleVideoExperienceBusinessOwner = this.LIZ;
            firstCycleVideoExperienceBusinessOwner.LIZ = null;
            firstCycleVideoExperienceBusinessOwner.LIZIZ().LIZIZ = null;
            Task.callInBackground(new ACallableS389S0100000_1(firstCycleVideoExperienceBusinessOwner, 29));
        }
    }

    public final String LJIIIIZZ() {
        String strRelease;
        String strRelease2;
        float f = LJII().LIZIZ;
        if (f >= 0.0f && f <= 1.0f) {
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(((1.0f - f) * this.LIZJ) + 0.49f);
            int i = iRoundToInt / 60;
            int i2 = iRoundToInt % 60;
            StringBuilder sb = StringBuilderCache.get();
            if (i >= 10) {
                strRelease = String.valueOf(i);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('0');
                sb2.append(i);
                strRelease = StringBuilderCache.release(sb2);
            }
            sb.append(strRelease);
            sb.append(':');
            if (i2 >= 10) {
                strRelease2 = String.valueOf(i2);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append('0');
                sb3.append(i2);
                strRelease2 = StringBuilderCache.release(sb3);
            }
            sb.append(strRelease2);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public final void LJFF() {
        String guideType;
        CoinPendantConf coinPendantConf;
        String guideType2;
        Map<String, Object> logExtra;
        CoinPendantConf coinPendantConf2 = this.LIZIZ;
        if (coinPendantConf2 != null) {
            guideType = coinPendantConf2.getGuideType();
        } else {
            guideType = null;
        }
        if (Intrinsics.areEqual(guideType, "expected_construction_first_circle_task_capsule") && (coinPendantConf = this.LIZIZ) != null && coinPendantConf.getBottomArea() != null) {
            CoinPendantConf coinPendantConf3 = this.LIZIZ;
            if (coinPendantConf3 != null) {
                guideType2 = coinPendantConf3.getGuideType();
                logExtra = coinPendantConf3.getLogExtra();
            } else {
                guideType2 = null;
                logExtra = null;
            }
            this.LIZIZ = new CoinPendantConf(null, null, null, null, null, null, new CoinPendantCenterText(new CoinPendantConfCenterText("看视频", 12, "#FFF3DB", Boolean.FALSE), new CoinPendantConfCenterText("赚钱", 12, "#FFF3DB", Boolean.FALSE), null, null, 0), null, null, null, null, null, null, false, null, null, logExtra, guideType2, null, null, null, false, "");
            this.LJIIIIZZ = null;
        }
    }

    public FirstCycleVideoExperienceUIHandler(FirstCycleVideoExperienceBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
        this.LJFF = -1;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 471));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(918));
        this.LJIIL = LazyKt__LazyJVMKt.lazy((FirstCycleVideoExperienceUIHandler$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.alienation.first_cycle.FirstCycleVideoExperienceUIHandler$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "FirstCycleVideoExperienceUIHandler$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(917));
    }

    public final void LJIIJ(View view, View view2) {
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        CoinPendantConf coinPendantConf = this.LIZIZ;
        if (coinPendantConf == null) {
            return;
        }
        LJI().LIZ();
        C04CE.LIZIZ.extendAnimationHelper().LJFF(view2);
        PendantCapsuleView pendantCapsuleView = null;
        if (view != null) {
            callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3h);
        } else {
            callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof PendantCapsuleView) {
            pendantCapsuleView = (PendantCapsuleView) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        LJIIIZ(pendantCapsuleView, LJIIJJI(view, coinPendantConf, true, false).getFirst().booleanValue(), coinPendantConf);
    }

    public static void LJIILIIL(View view, CoinPendantConf coinPendantConf) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view2 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3o);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof WatchExperienceView)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3k);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof WatchExperienceView)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3j);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof FlipNumberNormalView)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3i);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 instanceof TextView) {
            view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        }
        if (Intrinsics.areEqual(coinPendantConf.getGuideType(), "expected_construction_first_circle_task_count")) {
            if (view2 != null) {
                UIUtils.setViewVisibility(view2, 0);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 8);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 8);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 8);
                return;
            }
            return;
        }
        if (view2 != null) {
            UIUtils.setViewVisibility(view2, 8);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return;
        }
        UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0);
    }

    @Override // X.C04CL
    public final void LIZJ(final float f, final View view, final View view2) {
        C537801wT.LIZIZ(new Runnable() { // from class: X.03so
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String guideType;
                long jRoundToLong;
                TextView textView;
                WatchCircleProgressView watchCircleProgressView;
                this.a.LJII().LIZIZ = f;
                View view3 = view;
                if (view3 != null && (watchCircleProgressView = (WatchCircleProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.d3q)) != null) {
                    watchCircleProgressView.setProgress(f);
                }
                CoinPendantConf coinPendantConf = this.a.LIZIZ;
                if (coinPendantConf != null) {
                    guideType = coinPendantConf.getGuideType();
                } else {
                    guideType = null;
                }
                if (Intrinsics.areEqual(guideType, "expected_construction_first_circle_task_count")) {
                    String strLJIIIIZZ = this.a.LJIIIIZZ();
                    View view4 = view;
                    if (view4 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.d3i)) != null) {
                        textView.setText(strLJIIIIZZ);
                    }
                    FirstCycleVideoExperienceUIHandler firstCycleVideoExperienceUIHandler = this.a;
                    if (firstCycleVideoExperienceUIHandler.LJII) {
                        FirstCycleVideoExperienceAnimatorHandler firstCycleVideoExperienceAnimatorHandlerLJI = firstCycleVideoExperienceUIHandler.LJI();
                        FirstCycleVideoExperienceUIHandler firstCycleVideoExperienceUIHandler2 = this.a;
                        CoinPendantConf coinPendantConf2 = firstCycleVideoExperienceUIHandler2.LIZIZ;
                        View view5 = view2;
                        String str = firstCycleVideoExperienceUIHandler2.LJIIIZ;
                        float f2 = firstCycleVideoExperienceUIHandler2.LJII().LIZIZ;
                        if (f2 >= 0.0f && f2 <= 1.0f) {
                            jRoundToLong = MathKt__MathJVMKt.roundToLong(((1.0f - f2) * firstCycleVideoExperienceUIHandler2.LIZJ) + 0.49f);
                        } else {
                            jRoundToLong = firstCycleVideoExperienceUIHandler2.LIZJ;
                        }
                        firstCycleVideoExperienceAnimatorHandlerLJI.getClass();
                        FirstCycleVideoExperienceAnimatorHandler.LJII(coinPendantConf2, view5, str, jRoundToLong);
                    }
                }
            }
        });
    }

    public final void LJIIIZ(PendantCapsuleView pendantCapsuleView, boolean z, CoinPendantConf coinPendantConf) {
        CoinPendantConfBottomArea bottomArea;
        CoinPendantConfSeparateText bubbleTitle;
        float fIntValue;
        String iconText;
        String strValueOf;
        CoinPendantConfSeparateText bubbleTitle2;
        CoinPendantConfSeparateText bubbleTitle3;
        Integer rewardAmountType;
        Integer rewardAmountType2;
        int iIntValue;
        int iIntValue2;
        CoinPendantConfCenterText permanentSubTitle;
        CoinPendantConfCenterText permanentTitle;
        this.LJII = false;
        if (!Intrinsics.areEqual(coinPendantConf.getGuideType(), "expected_construction_first_circle_task_end_refresh")) {
            CoinPendantCenterText centerText = coinPendantConf.getCenterText();
            if (centerText != null && (permanentTitle = centerText.getPermanentTitle()) != null) {
                iconText = permanentTitle.getText();
            } else {
                iconText = null;
            }
            CoinPendantCenterText centerText2 = coinPendantConf.getCenterText();
            if (centerText2 != null && (permanentSubTitle = centerText2.getPermanentSubTitle()) != null) {
                strValueOf = permanentSubTitle.getText();
            } else {
                strValueOf = null;
            }
            CoinPendantConfAmount amount = coinPendantConf.getAmount();
            if (amount != null && (((rewardAmountType = amount.getRewardAmountType()) != null && rewardAmountType.intValue() == 1) || ((rewardAmountType2 = amount.getRewardAmountType()) != null && rewardAmountType2.intValue() == 2))) {
                iconText = amount.getIconText();
                Integer currentCount = amount.getCurrentCount();
                if (currentCount != null) {
                    iIntValue = currentCount.intValue();
                } else {
                    iIntValue = 0;
                }
                Integer increaseCount = amount.getIncreaseCount();
                if (increaseCount != null) {
                    iIntValue2 = increaseCount.intValue();
                } else {
                    iIntValue2 = 0;
                }
                int i = iIntValue + iIntValue2;
                Integer rewardAmountType3 = amount.getRewardAmountType();
                if (rewardAmountType3 != null && rewardAmountType3.intValue() == 1) {
                    strValueOf = String.valueOf(i);
                } else {
                    strValueOf = String.valueOf(i / 100.0f);
                }
            }
            HashMap map = new HashMap();
            try {
                Map<String, Object> logExtra = coinPendantConf.getLogExtra();
                if (logExtra != null) {
                    for (Map.Entry<String, Object> entry : logExtra.entrySet()) {
                        if (entry.getValue() instanceof String) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                            map.put(key, (String) value);
                        } else {
                            map.put(entry.getKey(), String.valueOf(entry.getValue()));
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.ali1.first_cycle.FirstCycleVideoExperienceUIHandler", "suitNoExtendEventContent", "java/lang/Throwable", ProfileManager.VERSION);
                CampaignLogger.INSTANCE.e("FirstCycleVideoExperienceUIHandler", "build map event e:" + th);
            }
            String guideType = coinPendantConf.getGuideType();
            if (Intrinsics.areEqual(guideType, "expected_construction_first_circle_task_count")) {
                map.put("bar_type", "allnew");
                map.put("content_type", "number_count_down");
                C04CE.LIZIZ.eventHelper().LJIIIZ(LJIIIIZZ(), map);
            } else if (Intrinsics.areEqual(guideType, "expected_construction_first_circle_task_capsule")) {
                map.put("bar_type", "allnew_capsule");
                map.put("content_type", "withdraw_one_yuan");
                CoinPendantConfBottomArea bottomArea2 = coinPendantConf.getBottomArea();
                if (bottomArea2 != null && (bubbleTitle3 = bottomArea2.getBubbleTitle()) != null) {
                    C04CE.LIZIZ.eventHelper().LJIIIZ(iconText + ';' + strValueOf + ';' + bubbleTitle3.getContentPrefix() + bubbleTitle3.getContentSuffix(), map);
                } else {
                    C04CE.LIZIZ.eventHelper().LJIIIZ(iconText + ';' + strValueOf, map);
                }
            } else {
                map.put("bar_type", "allnew");
                CoinPendantConfBottomArea bottomArea3 = coinPendantConf.getBottomArea();
                if (bottomArea3 != null && (bubbleTitle2 = bottomArea3.getBubbleTitle()) != null) {
                    C04CE.LIZIZ.eventHelper().LJIIIZ(iconText + ';' + strValueOf + ';' + bubbleTitle2.getContentPrefix() + bubbleTitle2.getContentSuffix(), map);
                } else {
                    C04CE.LIZIZ.eventHelper().LJIIIZ(iconText + ';' + strValueOf, map);
                }
            }
            if (z) {
                InterfaceC1028803tT interfaceC1028803tTEventHelper = C04CE.LIZIZ.eventHelper();
                this.LIZ.getClass();
                interfaceC1028803tTEventHelper.LJ(99991);
            }
        }
        CoinPendantConf coinPendantConf2 = this.LIZIZ;
        if (coinPendantConf2 != null && (bottomArea = coinPendantConf2.getBottomArea()) != null && (bubbleTitle = bottomArea.getBubbleTitle()) != null) {
            if (pendantCapsuleView != null) {
                C1135130fXI c1135130fXI = new C1135130fXI("#FFE3AE", Float.valueOf(1.0f), "#FFFFFF", Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(100.0f));
                ArrayList arrayList = new ArrayList();
                String contentPrefix = bubbleTitle.getContentPrefix();
                String str = "";
                if (contentPrefix == null) {
                    contentPrefix = "";
                }
                String textColor = bubbleTitle.getTextColor();
                Integer textSize = bubbleTitle.getTextSize();
                float fIntValue2 = 11.0f;
                if (textSize != null) {
                    fIntValue = textSize.intValue();
                } else {
                    fIntValue = 11.0f;
                }
                arrayList.add(new C1132940fTl(contentPrefix, textColor, true, null, fIntValue, null));
                String contentSuffix = bubbleTitle.getContentSuffix();
                if (contentSuffix != null) {
                    str = contentSuffix;
                }
                String textColor2 = bubbleTitle.getTextColor();
                Integer textSize2 = bubbleTitle.getTextSize();
                if (textSize2 != null) {
                    fIntValue2 = textSize2.intValue();
                }
                arrayList.add(new C1132940fTl(str, textColor2, true, null, fIntValue2, null));
                pendantCapsuleView.showCapsule(new C1127350fKk(c1135130fXI, new C1132900fTh(arrayList, null, null, null, null, false, null, null, 222), null, null, 40, 0, 0, 0.0f, 0.0f, 0.0f, 60, null, null, 14316), false);
                return;
            }
            return;
        }
        if (pendantCapsuleView == null) {
            return;
        }
        pendantCapsuleView.hideCapsule(null, false);
    }

    @Override // X.C04CL
    public final void LIZLLL(int i, View view, View view2, View view3) {
        Function1<Boolean, Unit> function1;
        if (i == 1 && this.LJ) {
            FirstCycleVideoExperienceAnimatorHandler firstCycleVideoExperienceAnimatorHandlerLJI = LJI();
            firstCycleVideoExperienceAnimatorHandlerLJI.LIZJ();
            WeakReference<Function1<Boolean, Unit>> weakReference = firstCycleVideoExperienceAnimatorHandlerLJI.LJIIIIZZ;
            firstCycleVideoExperienceAnimatorHandlerLJI.LJIIIIZZ = null;
            if (weakReference != null && (function1 = weakReference.get()) != null) {
                function1.invoke(Boolean.FALSE);
            }
            C04CE.LIZIZ.extendAnimationHelper().LJFF(view3);
            UIUtils.setViewVisibility(view3, 8);
        }
    }

    public static void LJIIL(WatchExperienceView watchExperienceView, WatchExperienceView watchExperienceView2, CoinPendantCenterText coinPendantCenterText, CoinPendantConf coinPendantConf) {
        Integer rewardAmountType;
        String iconText;
        String text;
        if (coinPendantCenterText == null) {
            return;
        }
        String text2 = null;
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
        if (amount != null && (rewardAmountType = amount.getRewardAmountType()) != null && rewardAmountType.intValue() > 0) {
            CoinPendantConfCenterText title2 = coinPendantCenterText.getTitle();
            if (watchExperienceView != null) {
                if (amount == null || (iconText = amount.getIconText()) == null) {
                    iconText = "";
                }
                watchExperienceView.LIZIZ(iconText, title2);
            }
        }
        if (watchExperienceView2 != null) {
            CoinPendantConfCenterText subTitle = coinPendantCenterText.getSubTitle();
            if (subTitle != null) {
                text2 = subTitle.getText();
            }
            watchExperienceView2.LIZIZ(text2, coinPendantCenterText.getSubTitle());
        }
    }

    public final Pair<Boolean, Boolean> LJIIJJI(final View view, final CoinPendantConf coinPendantConf, final boolean z, final boolean z2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LottieAnimationView lottieAnimationView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        LinearLayout linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        WatchExperienceView watchExperienceView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        WatchExperienceView watchExperienceView2;
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FlipNumberNormalView flipNumberNormalView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        boolean z3;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        String zipUrl;
        boolean z4;
        int i;
        int i2;
        String zipMd5;
        Integer rewardAmountType;
        Integer increaseCount;
        Integer currentCount;
        int i3;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3p);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof LottieAnimationView) {
            lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            lottieAnimationView = null;
        }
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3m);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof LinearLayout) {
            linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        } else {
            linearLayout = null;
        }
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3o);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof WatchExperienceView) {
            watchExperienceView = (WatchExperienceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        } else {
            watchExperienceView = null;
        }
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3k);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 instanceof WatchExperienceView) {
            watchExperienceView2 = (WatchExperienceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        } else {
            watchExperienceView2 = null;
        }
        if (view != null) {
            callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3j);
        } else {
            callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof FlipNumberNormalView) {
            flipNumberNormalView = (FlipNumberNormalView) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            flipNumberNormalView = null;
        }
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3r);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 instanceof TextView) {
            textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        } else {
            textView = null;
        }
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3n);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = null;
        }
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 instanceof View)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = null;
        }
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3q);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = null;
        }
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 instanceof WatchCircleProgressView)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = null;
        }
        String guideType = coinPendantConf.getGuideType();
        if (!Intrinsics.areEqual(guideType, "expected_construction_first_circle_task_count") && !Intrinsics.areEqual(guideType, "expected_construction_first_circle_task_end_refresh")) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
            if (z3) {
                i3 = 8;
            } else {
                i3 = 0;
            }
            UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, i3);
        }
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LJIIL.getValue(), null);
        String str = "";
        if (textView != null) {
            textView.setText("");
        }
        LJII().LIZ = coinPendantConf.getCenterText();
        LJII().LIZJ = coinPendantConf.getAmount();
        CoinPendantConfAmount coinPendantConfAmount = LJII().LIZJ;
        if (coinPendantConfAmount != null && (currentCount = coinPendantConfAmount.getCurrentCount()) != null) {
            iIntValue = currentCount.intValue();
        } else {
            iIntValue = 0;
        }
        CoinPendantConfAmount coinPendantConfAmount2 = LJII().LIZJ;
        if (coinPendantConfAmount2 != null && (increaseCount = coinPendantConfAmount2.getIncreaseCount()) != null) {
            iIntValue2 = increaseCount.intValue();
        } else {
            iIntValue2 = 0;
        }
        int i4 = iIntValue + iIntValue2;
        CoinPendantConfAmount coinPendantConfAmount3 = LJII().LIZJ;
        if (coinPendantConfAmount3 != null && (rewardAmountType = coinPendantConfAmount3.getRewardAmountType()) != null) {
            iIntValue3 = rewardAmountType.intValue();
        } else {
            iIntValue3 = 0;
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
            z4 = true;
        } else {
            z4 = false;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showCenterOnly hasLottie:");
        sb.append(z4);
        sb.append(" needResult:");
        sb.append(i4);
        sb.append(" showResultCount:");
        sb.append(this.LJFF);
        campaignLogger.i("FirstCycleVideoExperienceUIHandler", StringBuilderCache.release(sb));
        int i5 = this.LJFF;
        if (i5 == -1 && !z4) {
            if (lottieAnimationView != null) {
                i2 = 8;
                UIUtils.setViewVisibility(lottieAnimationView, 8);
            } else {
                i2 = 8;
            }
            if (textView != null) {
                UIUtils.setViewVisibility(textView, i2);
            }
            LJIIL(watchExperienceView, watchExperienceView2, coinPendantConf.getCenterText(), coinPendantConf);
            if (linearLayout != null) {
                UIUtils.setViewVisibility(linearLayout, 0);
                linearLayout.setAlpha(1.0f);
            }
            Integer animationType = coinPendantConf.getAnimationType();
            if (animationType == null || animationType.intValue() != -1) {
                LJI().getClass();
                if (linearLayout != null) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.05f);
                    valueAnimatorOfFloat.setDuration(80L);
                    valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((View) linearLayout, 275));
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.05f, 1.0f);
                    valueAnimatorOfFloat2.setDuration(80L);
                    valueAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
                    valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1((View) linearLayout, 276));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.03sx
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }
                    });
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                    animatorSet.start();
                }
            }
            LJIILJJIL(false, coinPendantConf, flipNumberNormalView, watchExperienceView, watchExperienceView2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
            if (!z2) {
                LJIILIIL(view, coinPendantConf);
            }
            if (z) {
                LJ();
            }
            return new Pair<>(Boolean.TRUE, Boolean.FALSE);
        }
        if (i5 == i4 && this.LJI == iIntValue3) {
            if (lottieAnimationView != null) {
                i = 8;
                UIUtils.setViewVisibility(lottieAnimationView, 8);
            } else {
                i = 8;
            }
            if (textView != null) {
                UIUtils.setViewVisibility(textView, i);
            }
            LJIIL(watchExperienceView, watchExperienceView2, coinPendantConf.getCenterText(), coinPendantConf);
            if (linearLayout != null) {
                UIUtils.setViewVisibility(linearLayout, 0);
                linearLayout.setAlpha(1.0f);
            }
            LJIILJJIL(false, coinPendantConf, flipNumberNormalView, watchExperienceView, watchExperienceView2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
            if (!z2) {
                LJIILIIL(view, coinPendantConf);
            }
            if (z) {
                LJ();
            }
            Boolean bool = Boolean.FALSE;
            return new Pair<>(bool, bool);
        }
        if (textView != null) {
            UIUtils.setViewVisibility(textView, 0);
        }
        if (z4) {
            final boolean zAreEqual = Intrinsics.areEqual(coinPendantConf.getGuideType(), "expected_construction_first_circle_task_capsule");
            if (zAreEqual) {
                LJIIL(watchExperienceView, watchExperienceView2, new CoinPendantCenterText(new CoinPendantConfCenterText("看视频", 12, "#FFF3DB", Boolean.FALSE), new CoinPendantConfCenterText("赚钱", 12, "#FFF3DB", Boolean.FALSE), null, null, 0), new CoinPendantConf(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, false, ""));
                if (linearLayout != null) {
                    UIUtils.setViewVisibility(linearLayout, 0);
                    linearLayout.setAlpha(1.0f);
                }
                if (textView != null) {
                    UIUtils.setViewVisibility(textView, 8);
                }
                if (watchExperienceView != null) {
                    UIUtils.setViewVisibility(watchExperienceView, 0);
                }
                if (watchExperienceView2 != null) {
                    UIUtils.setViewVisibility(watchExperienceView2, 0);
                }
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            LottieFileManager lottieFileManager = new LottieFileManager("watch_experience_center_lottie", zipUrl, str);
            final WatchExperienceView watchExperienceView3 = watchExperienceView;
            final WatchExperienceView watchExperienceView4 = watchExperienceView2;
            final View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
            final TextView textView2 = textView;
            final LinearLayout linearLayout2 = linearLayout;
            final FlipNumberNormalView flipNumberNormalView2 = flipNumberNormalView;
            final Function2<Boolean, LottieAnimationView, Unit> function2 = new Function2<Boolean, LottieAnimationView, Unit>() { // from class: com.ss.android.ugc.campaign.coin.alienation.first_cycle.FirstCycleVideoExperienceUIHandler$showCenterOnly$loadEndThing$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool2, LottieAnimationView lottieAnimationView2) {
                    boolean z5;
                    boolean zBooleanValue = bool2.booleanValue();
                    final LottieAnimationView lottieAnimationView3 = lottieAnimationView2;
                    Intrinsics.checkNotNullParameter(lottieAnimationView3, "lottieAnimationView");
                    if (z2 && !this.LJII) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (zBooleanValue && z5) {
                        lottieAnimationView3.setVisibility(0);
                        lottieAnimationView3.setAlpha(0.0f);
                        lottieAnimationView3.removeAllAnimatorListeners();
                        final FirstCycleVideoExperienceUIHandler firstCycleVideoExperienceUIHandler = this;
                        final TextView textView3 = textView2;
                        final CoinPendantConf coinPendantConf2 = coinPendantConf;
                        final LinearLayout linearLayout3 = linearLayout2;
                        final FlipNumberNormalView flipNumberNormalView3 = flipNumberNormalView2;
                        final WatchExperienceView watchExperienceView5 = watchExperienceView3;
                        final WatchExperienceView watchExperienceView6 = watchExperienceView4;
                        final View view3 = view2;
                        final boolean z6 = z2;
                        final View view4 = view;
                        final boolean z7 = z;
                        lottieAnimationView3.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.03in
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                LinearLayout linearLayout4 = linearLayout3;
                                if (linearLayout4 != null) {
                                    UIUtils.setViewVisibility(linearLayout4, 0);
                                }
                                firstCycleVideoExperienceUIHandler.LJIILJJIL(true, coinPendantConf2, flipNumberNormalView3, watchExperienceView5, watchExperienceView6, view3);
                                if (!z6) {
                                    FirstCycleVideoExperienceUIHandler firstCycleVideoExperienceUIHandler2 = firstCycleVideoExperienceUIHandler;
                                    CoinPendantConf coinPendantConf3 = coinPendantConf2;
                                    View view5 = view4;
                                    firstCycleVideoExperienceUIHandler2.getClass();
                                    FirstCycleVideoExperienceUIHandler.LJIILIIL(view5, coinPendantConf3);
                                }
                                firstCycleVideoExperienceUIHandler.LJI().LJ(lottieAnimationView3);
                                FirstCycleVideoExperienceUIHandler firstCycleVideoExperienceUIHandler3 = firstCycleVideoExperienceUIHandler;
                                WatchExperienceView watchExperienceView7 = watchExperienceView5;
                                WatchExperienceView watchExperienceView8 = watchExperienceView6;
                                CoinPendantCenterText centerText = coinPendantConf2.getCenterText();
                                CoinPendantConf coinPendantConf4 = coinPendantConf2;
                                firstCycleVideoExperienceUIHandler3.getClass();
                                FirstCycleVideoExperienceUIHandler.LJIIL(watchExperienceView7, watchExperienceView8, centerText, coinPendantConf4);
                                firstCycleVideoExperienceUIHandler.LJI().LJFF(linearLayout3);
                                if (z7) {
                                    firstCycleVideoExperienceUIHandler.LJ();
                                }
                            }

                            /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
                            /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
                            /* JADX WARN: Removed duplicated region for block: B:42:0x00eb  */
                            /* JADX WARN: Removed duplicated region for block: B:50:0x01f1  */
                            /* JADX WARN: Removed duplicated region for block: B:52:0x01fc  */
                            /* JADX WARN: Removed duplicated region for block: B:53:0x01fe  */
                            /* JADX WARN: Removed duplicated region for block: B:58:0x020d A[PHI: r1
                              0x020d: PHI (r1v2 boolean) = (r1v1 boolean), (r1v18 boolean), (r1v18 boolean) binds: [B:56:0x0209, B:10:0x0037, B:12:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
                            @Override // android.animation.Animator.AnimatorListener
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onAnimationStart(android.animation.Animator r18) {
                                /*
                                    Method dump skipped, instructions count: 576
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C962603in.onAnimationStart(android.animation.Animator):void");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation, boolean z8) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                LinearLayout linearLayout4 = linearLayout3;
                                if (linearLayout4 != null) {
                                    UIUtils.setViewVisibility(linearLayout4, 0);
                                }
                                firstCycleVideoExperienceUIHandler.LJIILJJIL(true, coinPendantConf2, flipNumberNormalView3, watchExperienceView5, watchExperienceView6, view3);
                                if (!z6) {
                                    FirstCycleVideoExperienceUIHandler firstCycleVideoExperienceUIHandler2 = firstCycleVideoExperienceUIHandler;
                                    CoinPendantConf coinPendantConf3 = coinPendantConf2;
                                    View view5 = view4;
                                    firstCycleVideoExperienceUIHandler2.getClass();
                                    FirstCycleVideoExperienceUIHandler.LJIILIIL(view5, coinPendantConf3);
                                }
                                firstCycleVideoExperienceUIHandler.LJI().LJ(lottieAnimationView3);
                                FirstCycleVideoExperienceUIHandler firstCycleVideoExperienceUIHandler3 = firstCycleVideoExperienceUIHandler;
                                WatchExperienceView watchExperienceView7 = watchExperienceView5;
                                WatchExperienceView watchExperienceView8 = watchExperienceView6;
                                CoinPendantCenterText centerText = coinPendantConf2.getCenterText();
                                CoinPendantConf coinPendantConf4 = coinPendantConf2;
                                firstCycleVideoExperienceUIHandler3.getClass();
                                FirstCycleVideoExperienceUIHandler.LJIIL(watchExperienceView7, watchExperienceView8, centerText, coinPendantConf4);
                                firstCycleVideoExperienceUIHandler.LJI().LJFF(linearLayout3);
                                if (z7) {
                                    firstCycleVideoExperienceUIHandler.LJ();
                                }
                            }
                        });
                        lottieAnimationView3.playAnimation();
                    } else {
                        UIUtils.setViewVisibility(lottieAnimationView3, 8);
                    }
                    return Unit.INSTANCE;
                }
            };
            if (lottieAnimationView != null) {
                lottieAnimationView.setRepeatCount(0);
                Context context = lottieAnimationView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                final LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                lottieFileManager.LIZIZ(context, lottieAnimationView, "data.json", str, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.campaign.coin.alienation.first_cycle.FirstCycleVideoExperienceUIHandler$showCenterOnly$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool2) {
                        final boolean zBooleanValue = bool2.booleanValue();
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        if (zAreEqual && jCurrentTimeMillis2 < 2000) {
                            Handler handler = (Handler) this.LJIIL.getValue();
                            final Function2<Boolean, LottieAnimationView, Unit> function22 = function2;
                            final LottieAnimationView lottieAnimationView3 = lottieAnimationView2;
                            handler.postDelayed(new Runnable() { // from class: X.03ss
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    function22.invoke(Boolean.valueOf(zBooleanValue), lottieAnimationView3);
                                }
                            }, 2000 - jCurrentTimeMillis2);
                        } else {
                            function2.invoke(Boolean.valueOf(zBooleanValue), lottieAnimationView2);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        } else {
            if (lottieAnimationView != null) {
                UIUtils.setViewVisibility(lottieAnimationView, 8);
            }
            LJIIL(watchExperienceView, watchExperienceView2, coinPendantConf.getCenterText(), coinPendantConf);
            if (linearLayout != null) {
                UIUtils.setViewVisibility(linearLayout, 0);
                linearLayout.setAlpha(1.0f);
            }
            LJIILJJIL(true, coinPendantConf, flipNumberNormalView, watchExperienceView, watchExperienceView2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
            if (!z2) {
                LJIILIIL(view, coinPendantConf);
            }
            if (z) {
                LJ();
            }
        }
        Boolean bool2 = Boolean.TRUE;
        return new Pair<>(bool2, bool2);
    }

    @Override // X.C04CL
    public final void LIZIZ(View view, View view2, View view3, C1030803tn reason, C1034103uK pendantState) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(pendantState, "pendantState");
        int i = reason.LIZ;
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 4) {
                    if (i == 5) {
                        LJI().LIZ();
                        if (view != null) {
                            UIUtils.setViewVisibility(view, 8);
                        }
                        if (view3 != null) {
                            UIUtils.setViewVisibility(view3, 8);
                        }
                    }
                } else {
                    LJI().LIZ();
                    if (view3 != null) {
                        UIUtils.setViewVisibility(view3, 8);
                    }
                }
            } else {
                LJI().LIZ();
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
            LJI().LIZ();
        }
        this.LJ = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    @Override // X.C04CL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r22, android.view.View r23, android.view.View r24, X.C1030803tn r25, X.C1034103uK r26) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.first_cycle.FirstCycleVideoExperienceUIHandler.LIZ(android.view.View, android.view.View, android.view.View, X.03tn, X.03uK):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(boolean r9, com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r10, com.ss.android.ugc.aweme.ug_common.flip.FlipNumberNormalView r11, com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchExperienceView r12, com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchExperienceView r13, android.view.View r14) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.first_cycle.FirstCycleVideoExperienceUIHandler.LJIILJJIL(boolean, com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf, com.ss.android.ugc.aweme.ug_common.flip.FlipNumberNormalView, com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchExperienceView, com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchExperienceView, android.view.View):void");
    }
}
