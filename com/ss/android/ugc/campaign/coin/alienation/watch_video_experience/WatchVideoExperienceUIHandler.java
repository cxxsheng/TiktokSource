package com.ss.android.ugc.campaign.coin.alienation.watch_video_experience;

import X.C04CE;
import X.C04CL;
import X.C1024803sp;
import X.C1026203t3;
import X.C1030803tn;
import X.C1034103uK;
import X.C1040503vM;
import X.C537801wT;
import X.RunnableC1026103t2;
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
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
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
import com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchCircleProgressView;
import com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchVideoExperienceUIHandler;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class WatchVideoExperienceUIHandler implements C04CL {
    public final WatchVideoExperienceBusinessOwner LIZ;
    public CoinPendantConf LIZIZ;
    public CoinPendantConf LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public int LJFF;
    public int LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public boolean LJIIJJI;
    public String LJIIL;
    public boolean LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;

    @Override // X.C04CL
    public final boolean interceptCloseClick(View view) {
        return false;
    }

    @Override // X.C04CL
    public final boolean interceptPendantClick(View view) {
        return false;
    }

    public final WatchExperienceAnimationHandler LJII() {
        return (WatchExperienceAnimationHandler) this.LJIILJJIL.getValue();
    }

    public final C1024803sp LJIIIIZZ() {
        return (C1024803sp) this.LJIILL.getValue();
    }

    public final void LJIILJJIL() {
        WatchVideoExperienceBusinessOwner watchVideoExperienceBusinessOwner = this.LIZ;
        boolean z = watchVideoExperienceBusinessOwner.LIZIZ;
        if (this.LJFF <= 0 && !z) {
            watchVideoExperienceBusinessOwner.LIZ = null;
            WatchVideoExperienceUIHandler watchVideoExperienceUIHandlerLJII = watchVideoExperienceBusinessOwner.LJII();
            watchVideoExperienceUIHandlerLJII.LIZIZ = null;
            watchVideoExperienceUIHandlerLJII.LIZJ = null;
            Task.callInBackground(new ACallableS389S0100000_1(watchVideoExperienceBusinessOwner, 39));
        }
    }

    public final void LJ(boolean z) {
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LJIILLIIL.getValue(), null);
        if (!z) {
            ((Handler) this.LJIILLIIL.getValue()).postDelayed(new Runnable() { // from class: X.03sz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIILJJIL();
                }
            }, 2000L);
        } else {
            ((Handler) this.LJIILLIIL.getValue()).post(new Runnable() { // from class: X.03t0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIILJJIL();
                }
            });
        }
    }

    public WatchVideoExperienceUIHandler(WatchVideoExperienceBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
        this.LJIIIZ = -1;
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 524));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(932));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy((WatchVideoExperienceUIHandler$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchVideoExperienceUIHandler$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "WatchVideoExperienceUIHandler$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy((WatchVideoExperienceUIHandler$toPermanentHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchVideoExperienceUIHandler$toPermanentHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "WatchVideoExperienceUIHandler$toPermanentHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(931));
    }

    public final void LJIIL(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        LinearLayout linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        FlipNumberNormalView flipNumberNormalView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        String text;
        Pair pair;
        float f;
        int i;
        TextView textView;
        LJII().LIZIZ();
        LJII().LIZLLL();
        LJII().LJ();
        CoinPendantCenterText coinPendantCenterText = LJIIIIZZ().LIZ;
        if (coinPendantCenterText == null) {
            return;
        }
        String text2 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d4z);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof LottieAnimationView)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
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
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof WatchExperienceView)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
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
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 instanceof TextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5) != null) {
            textView.setText("");
        }
        LJIILIIL(linearLayout, true);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 8);
        }
        if (linearLayout != null) {
            UIUtils.setViewVisibility(linearLayout, 0);
            linearLayout.setAlpha(1.0f);
        }
        Object value = this.LJIJ.getValue();
        CoinPendantConfCenterText permanentSubTitle = coinPendantCenterText.getPermanentSubTitle();
        if (permanentSubTitle != null) {
            text = permanentSubTitle.getText();
        } else {
            text = null;
        }
        value.getClass();
        if (text != null && text.length() != 0) {
            char[] charArray = text.toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
            boolean z = true;
            boolean z2 = false;
            for (char c : charArray) {
                if (!C1026203t3.LIZ.contains(Character.valueOf(c))) {
                    z = false;
                }
                if (c == '.') {
                    z2 = true;
                }
            }
            pair = new Pair(Boolean.valueOf(z), Boolean.valueOf(z2));
        } else {
            Boolean bool = Boolean.FALSE;
            pair = new Pair(bool, bool);
        }
        if (((Boolean) pair.getFirst()).booleanValue()) {
            Object value2 = this.LJIJ.getValue();
            CoinPendantConfCenterText permanentSubTitle2 = coinPendantCenterText.getPermanentSubTitle();
            if (permanentSubTitle2 != null) {
                text2 = permanentSubTitle2.getText();
            }
            boolean zBooleanValue = ((Boolean) pair.getSecond()).booleanValue();
            value2.getClass();
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.ali1.watch_video_experience.AmountHelper", "getNumberAmount", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (zBooleanValue) {
                if (text2 != null) {
                    f = Float.parseFloat(text2);
                }
                f = 0.0f;
            } else {
                if (text2 != null) {
                    f = Integer.parseInt(text2);
                }
                f = 0.0f;
            }
            if (((Boolean) pair.getSecond()).booleanValue()) {
                i = 2;
            } else {
                i = 0;
            }
            C1040503vM.LIZLLL(coinPendantCenterText.getPermanentSubTitle(), flipNumberNormalView);
            if (flipNumberNormalView != null) {
                C537801wT.LIZIZ(new RunnableC1026103t2(flipNumberNormalView, f, i));
                UIUtils.setViewVisibility(flipNumberNormalView, 0);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 8);
                return;
            }
            return;
        }
        if (flipNumberNormalView != null) {
            UIUtils.setViewVisibility(flipNumberNormalView, 8);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 0);
        }
    }

    public final void LJFF(final View view, final CoinPendantConf coinPendantConf) {
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LJIIZILJ.getValue(), null);
        ((Handler) this.LJIIZILJ.getValue()).postDelayed(new Runnable(view, coinPendantConf) { // from class: X.03p8
            public CallbackRunnable _d_p;
            public final /* synthetic */ View b;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIL(this.b);
            }
        }, 2000L);
    }

    public final void LJIIJ(View view, View view2) {
        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        CoinPendantConf coinPendantConf = this.LIZIZ;
        if (coinPendantConf == null) {
            return;
        }
        LJII().LIZ();
        PendantCapsuleView pendantCapsuleView = null;
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LJIILLIIL.getValue(), null);
        C04CE.LIZIZ.extendAnimationHelper().LJFF(view2);
        if (view != null) {
            callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d4s);
        } else {
            callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof PendantCapsuleView) {
            pendantCapsuleView = (PendantCapsuleView) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        Pair<Boolean, Boolean> pairLJIIJJI = LJIIJJI(view, coinPendantConf, true, false);
        LJIIIZ(pendantCapsuleView, pairLJIIJJI.getFirst().booleanValue(), coinPendantConf);
        if (!pairLJIIJJI.getSecond().booleanValue()) {
            LJIIL(view);
        }
    }

    public final void LJIILIIL(LinearLayout linearLayout, boolean z) {
        CoinPendantCenterText coinPendantCenterText;
        WatchExperienceView watchExperienceView;
        WatchExperienceView watchExperienceView2;
        Integer rewardAmountType;
        String iconText;
        String text;
        Integer textSize;
        Integer textSize2;
        String text2;
        Integer textSize3;
        Integer textSize4;
        if (linearLayout == null || (coinPendantCenterText = LJIIIIZZ().LIZ) == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.d4y);
        String text3 = null;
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
        Lazy lazy = UtilsKt.LIZ;
        UnitUtils.dp2px(2);
        if (z) {
            CoinPendantConfCenterText permanentTitle = coinPendantCenterText.getPermanentTitle();
            if (permanentTitle != null && (textSize4 = permanentTitle.getTextSize()) != null) {
                textSize4.intValue();
            }
            CoinPendantConfCenterText permanentSubTitle = coinPendantCenterText.getPermanentSubTitle();
            if (permanentSubTitle != null && (textSize3 = permanentSubTitle.getTextSize()) != null) {
                textSize3.intValue();
            }
            if (watchExperienceView != null) {
                CoinPendantConfCenterText permanentTitle2 = coinPendantCenterText.getPermanentTitle();
                if (permanentTitle2 != null) {
                    text2 = permanentTitle2.getText();
                } else {
                    text2 = null;
                }
                watchExperienceView.LIZIZ(text2, coinPendantCenterText.getPermanentTitle());
            }
            if (watchExperienceView2 != null) {
                CoinPendantConfCenterText permanentSubTitle2 = coinPendantCenterText.getPermanentSubTitle();
                if (permanentSubTitle2 != null) {
                    text3 = permanentSubTitle2.getText();
                }
                watchExperienceView2.LIZIZ(text3, coinPendantCenterText.getPermanentSubTitle());
                return;
            }
            return;
        }
        CoinPendantConfCenterText title = coinPendantCenterText.getTitle();
        if (title != null && (textSize2 = title.getTextSize()) != null) {
            textSize2.intValue();
        }
        CoinPendantConfCenterText subTitle = coinPendantCenterText.getSubTitle();
        if (subTitle != null && (textSize = subTitle.getTextSize()) != null) {
            textSize.intValue();
        }
        if (watchExperienceView != null) {
            CoinPendantConfCenterText title2 = coinPendantCenterText.getTitle();
            if (title2 != null) {
                text = title2.getText();
            } else {
                text = null;
            }
            watchExperienceView.LIZIZ(text, coinPendantCenterText.getTitle());
        }
        CoinPendantConfAmount coinPendantConfAmount = LJIIIIZZ().LIZJ;
        if (coinPendantConfAmount != null && (rewardAmountType = coinPendantConfAmount.getRewardAmountType()) != null && rewardAmountType.intValue() > 0) {
            CoinPendantConfCenterText title3 = coinPendantCenterText.getTitle();
            if (watchExperienceView != null) {
                if (coinPendantConfAmount == null || (iconText = coinPendantConfAmount.getIconText()) == null) {
                    iconText = "";
                }
                watchExperienceView.LIZIZ(iconText, title3);
            }
        }
        if (watchExperienceView2 == null) {
            return;
        }
        CoinPendantConfCenterText subTitle2 = coinPendantCenterText.getSubTitle();
        if (subTitle2 != null) {
            text3 = subTitle2.getText();
        }
        watchExperienceView2.LIZIZ(text3, coinPendantCenterText.getSubTitle());
    }

    @Override // X.C04CL
    public final void LIZJ(final float f, final View view, View view2) {
        C537801wT.LIZIZ(new Runnable() { // from class: X.03su
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                WatchCircleProgressView watchCircleProgressView;
                View view3 = view;
                if (view3 != null && (watchCircleProgressView = (WatchCircleProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.d40)) != null) {
                    watchCircleProgressView.setProgress(f);
                }
            }
        });
        LJIIIIZZ().LIZIZ = f;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r4, boolean r5, boolean r6) {
        /*
            r3 = this;
            java.lang.String r0 = "coinTaskResponse"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r3.LIZIZ = r4
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble r0 = r4.getBubble()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto Lb1
            r0 = 1
        L10:
            r3.LIZLLL = r0
            if (r6 == 0) goto L75
            r3.LIZJ = r4
            r3.LJIIIIZZ = r5
            com.ss.android.ugc.campaign.api.coin.bean.CoinCountVideoTask r0 = r4.getCountVideoTask()
            if (r0 == 0) goto L70
            java.lang.String r0 = r0.getNextToken()
            if (r0 == 0) goto L70
            int r0 = r0.length()
            if (r0 == 0) goto L70
            int r0 = r3.LJI
            if (r0 <= r1) goto L57
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r0 = r3.LIZIZ
            if (r0 == 0) goto L57
            com.ss.android.ugc.campaign.api.coin.bean.CoinCountVideoTask r0 = r0.getCountVideoTask()
            if (r0 == 0) goto L57
            int r1 = r3.LJFF
            java.lang.Integer r0 = r0.getNextCycleCnt()
            if (r0 == 0) goto L57
            int r0 = r0.intValue()
            if (r1 != r0) goto L57
        L46:
            boolean r0 = r3.LJ
            if (r0 != 0) goto L4c
            if (r6 == 0) goto L56
        L4c:
            Y.ACallableS389S0100000_1 r1 = new Y.ACallableS389S0100000_1
            r0 = 36
            r1.<init>(r3, r0)
            bolts.Task.callInBackground(r1)
        L56:
            return
        L57:
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r0 = r3.LIZIZ
            if (r0 == 0) goto L6b
            com.ss.android.ugc.campaign.api.coin.bean.CoinCountVideoTask r0 = r0.getCountVideoTask()
            if (r0 == 0) goto L6b
            java.lang.Integer r0 = r0.getNextCycleCnt()
            if (r0 == 0) goto L6b
            int r2 = r0.intValue()
        L6b:
            r3.LJFF = r2
            r3.LJI = r2
            goto L46
        L70:
            r3.LJFF = r2
            r3.LJI = r2
            goto L46
        L75:
            if (r5 == 0) goto L46
            r3.LJIIIIZZ = r1
            r3.LIZJ = r4
            int r0 = r3.LJI
            if (r0 <= r1) goto L98
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r0 = r3.LIZIZ
            if (r0 == 0) goto L98
            com.ss.android.ugc.campaign.api.coin.bean.CoinCountVideoTask r0 = r0.getCountVideoTask()
            if (r0 == 0) goto L98
            int r1 = r3.LJFF
            java.lang.Integer r0 = r0.getNextCycleCnt()
            if (r0 == 0) goto L98
            int r0 = r0.intValue()
            if (r1 != r0) goto L98
            goto L46
        L98:
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r0 = r3.LIZIZ
            if (r0 == 0) goto Lac
            com.ss.android.ugc.campaign.api.coin.bean.CoinCountVideoTask r0 = r0.getCountVideoTask()
            if (r0 == 0) goto Lac
            java.lang.Integer r0 = r0.getNextCycleCnt()
            if (r0 == 0) goto Lac
            int r2 = r0.intValue()
        Lac:
            r3.LJFF = r2
            r3.LJI = r2
            goto L46
        Lb1:
            r0 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchVideoExperienceUIHandler.LJI(com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf, boolean, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x02f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView r30, boolean r31, com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r32) {
        /*
            Method dump skipped, instructions count: 781
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchVideoExperienceUIHandler.LJIIIZ(com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView, boolean, com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf):void");
    }

    @Override // X.C04CL
    public final void LIZLLL(int i, View view, View view2, View view3) {
        Function1<Boolean, Unit> function1;
        if (i == 1 && this.LJ) {
            WatchExperienceAnimationHandler watchExperienceAnimationHandlerLJII = LJII();
            watchExperienceAnimationHandlerLJII.LIZJ();
            WeakReference<Function1<Boolean, Unit>> weakReference = watchExperienceAnimationHandlerLJII.LJIIIIZZ;
            watchExperienceAnimationHandlerLJII.LJIIIIZZ = null;
            if (weakReference != null && (function1 = weakReference.get()) != null) {
                function1.invoke(Boolean.FALSE);
            }
            C04CE.LIZIZ.extendAnimationHelper().LJFF(view3);
            UIUtils.setViewVisibility(view3, 8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(boolean r10, com.ss.android.ugc.aweme.ug_common.flip.FlipNumberNormalView r11, com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchExperienceView r12, android.view.View r13) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchVideoExperienceUIHandler.LJIILL(boolean, com.ss.android.ugc.aweme.ug_common.flip.FlipNumberNormalView, com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchExperienceView, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public final Pair<Boolean, Boolean> LJIIJJI(final View view, final CoinPendantConf coinPendantConf, final boolean z, final boolean z2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LottieAnimationView lottieAnimationView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        LinearLayout linearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        WatchExperienceView watchExperienceView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        FlipNumberNormalView flipNumberNormalView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        String zipUrl;
        String zipMd5;
        boolean z3;
        final boolean z4;
        ?? r11;
        ?? r1;
        int i;
        boolean z5;
        Integer rewardAmountType;
        Integer increaseCount;
        Integer currentCount;
        if (Intrinsics.areEqual(coinPendantConf.getGuideType(), "expected_construction_task")) {
            QmiHandler.removeCallbacksAndMessages2((Handler) this.LJIIZILJ.getValue(), null);
        }
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d4z);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof LottieAnimationView) {
            lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            lottieAnimationView = 0;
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
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d4x);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = null;
        }
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 instanceof View)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = null;
        }
        if (textView != null) {
            textView.setText("");
        }
        CoinPendantCenterText centerText = coinPendantConf.getCenterText();
        if (Intrinsics.areEqual(coinPendantConf.getGuideType(), "expected_construction_task")) {
            LJIIIIZZ().LIZ = centerText;
            LJIIIIZZ().LIZJ = coinPendantConf.getAmount();
        }
        CoinPendantConfAmount coinPendantConfAmount = LJIIIIZZ().LIZJ;
        if (coinPendantConfAmount != null && (currentCount = coinPendantConfAmount.getCurrentCount()) != null) {
            iIntValue = currentCount.intValue();
        } else {
            iIntValue = 0;
        }
        CoinPendantConfAmount coinPendantConfAmount2 = LJIIIIZZ().LIZJ;
        if (coinPendantConfAmount2 != null && (increaseCount = coinPendantConfAmount2.getIncreaseCount()) != null) {
            iIntValue2 = increaseCount.intValue();
        } else {
            iIntValue2 = 0;
        }
        int i2 = iIntValue + iIntValue2;
        CoinPendantConfAmount coinPendantConfAmount3 = LJIIIIZZ().LIZJ;
        if (coinPendantConfAmount3 != null && (rewardAmountType = coinPendantConfAmount3.getRewardAmountType()) != null) {
            iIntValue3 = rewardAmountType.intValue();
        } else {
            iIntValue3 = 0;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showCenterOnly needResult:");
        sb.append(i2);
        sb.append(" showResultCount:");
        sb.append(this.LJIIIZ);
        campaignLogger.i("WatchVideoExperienceUIHandler", StringBuilderCache.release(sb));
        if (this.LJIIIZ == -1) {
            if (lottieAnimationView != 0) {
                UIUtils.setViewVisibility(lottieAnimationView, 8);
            }
            if (textView != null) {
                UIUtils.setViewVisibility(textView, 8);
            }
            coinPendantConf.getCenterText();
            LJIILIIL(linearLayout, false);
            if (linearLayout != null) {
                UIUtils.setViewVisibility(linearLayout, 0);
                linearLayout.setAlpha(1.0f);
            }
            LJII().getClass();
            if (linearLayout == null) {
                z5 = false;
            } else {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.05f);
                valueAnimatorOfFloat.setDuration(160L);
                valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((View) linearLayout, 305));
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.05f, 1.0f);
                valueAnimatorOfFloat2.setDuration(160L);
                valueAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
                valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1((View) linearLayout, 306));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.03sy
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }
                });
                AnimatorSet animatorSet = new AnimatorSet();
                z5 = false;
                animatorSet.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                animatorSet.start();
            }
            LJIILL(z5, flipNumberNormalView, watchExperienceView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
            if (z) {
                LJ(z5);
            }
            return new Pair<>(Boolean.TRUE, Boolean.FALSE);
        }
        CoinPendantConfCenterLottie centerLottie = coinPendantConf.getCenterLottie();
        if (centerLottie == null || (zipUrl = centerLottie.getZipUrl()) == null) {
            zipUrl = "";
        }
        CoinPendantConfCenterLottie centerLottie2 = coinPendantConf.getCenterLottie();
        if (centerLottie2 == null || (zipMd5 = centerLottie2.getZipMd5()) == null) {
            zipMd5 = "";
        }
        if (StringExtKt.isNotNullOrEmpty(zipMd5) && StringExtKt.isNotNullOrEmpty(zipMd5)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!Intrinsics.areEqual(coinPendantConf.getGuideType(), "expected_construction_task") && z3 && z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (this.LJIIIZ == i2 && this.LJIIJ == iIntValue3 && !z4) {
            if (lottieAnimationView != 0) {
                i = 8;
                UIUtils.setViewVisibility(lottieAnimationView, 8);
            } else {
                i = 8;
            }
            if (textView != null) {
                UIUtils.setViewVisibility(textView, i);
            }
            coinPendantConf.getCenterText();
            LJIILIIL(linearLayout, false);
            if (linearLayout != null) {
                UIUtils.setViewVisibility(linearLayout, 0);
                linearLayout.setAlpha(1.0f);
            }
            LJIILL(false, flipNumberNormalView, watchExperienceView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
            if (z) {
                LJ(false);
            }
            Boolean bool = Boolean.FALSE;
            return new Pair<>(bool, bool);
        }
        if (textView != null) {
            r11 = 0;
            UIUtils.setViewVisibility(textView, 0);
        } else {
            r11 = 0;
        }
        if (z3) {
            LottieFileManager lottieFileManager = new LottieFileManager("watch_experience_center_lottie", zipUrl, zipMd5);
            if (lottieAnimationView != 0) {
                lottieAnimationView.setRepeatCount(r11);
                Context context = lottieAnimationView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                final FlipNumberNormalView flipNumberNormalView2 = flipNumberNormalView;
                final WatchExperienceView watchExperienceView2 = watchExperienceView;
                final View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                final LinearLayout linearLayout2 = linearLayout;
                final LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                final TextView textView2 = textView;
                lottieFileManager.LIZIZ(context, lottieAnimationView, "data.json", zipMd5, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchVideoExperienceUIHandler$showCenterOnly$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool2) {
                        boolean z6;
                        boolean zBooleanValue = bool2.booleanValue();
                        if (z2 && !this.LJIIJJI) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        if (zBooleanValue && z6) {
                            lottieAnimationView2.setVisibility(0);
                            lottieAnimationView2.setAlpha(0.0f);
                            lottieAnimationView2.removeAllAnimatorListeners();
                            final LottieAnimationView lottieAnimationView3 = lottieAnimationView2;
                            final WatchVideoExperienceUIHandler watchVideoExperienceUIHandler = this;
                            final TextView textView3 = textView2;
                            final CoinPendantConf coinPendantConf2 = coinPendantConf;
                            final LinearLayout linearLayout3 = linearLayout2;
                            final boolean z7 = z2;
                            final boolean z8 = z4;
                            final boolean z9 = z;
                            final FlipNumberNormalView flipNumberNormalView3 = flipNumberNormalView2;
                            final WatchExperienceView watchExperienceView3 = watchExperienceView2;
                            final View view3 = view2;
                            final View view4 = view;
                            lottieAnimationView3.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.03io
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
                                    watchVideoExperienceUIHandler.LJII().LJFF(lottieAnimationView3);
                                    if ((z7 && !watchVideoExperienceUIHandler.LJIIJJI) || z8) {
                                        WatchVideoExperienceUIHandler watchVideoExperienceUIHandler2 = watchVideoExperienceUIHandler;
                                        LinearLayout linearLayout5 = linearLayout3;
                                        coinPendantConf2.getCenterText();
                                        watchVideoExperienceUIHandler2.LJIILIIL(linearLayout5, true);
                                    } else {
                                        WatchVideoExperienceUIHandler watchVideoExperienceUIHandler3 = watchVideoExperienceUIHandler;
                                        LinearLayout linearLayout6 = linearLayout3;
                                        coinPendantConf2.getCenterText();
                                        watchVideoExperienceUIHandler3.LJIILIIL(linearLayout6, false);
                                    }
                                    watchVideoExperienceUIHandler.LJII().LJI(linearLayout3);
                                    if (z9) {
                                        watchVideoExperienceUIHandler.LJ(false);
                                    }
                                    if (!z8) {
                                        watchVideoExperienceUIHandler.LJIILL(true, flipNumberNormalView3, watchExperienceView3, view3);
                                        if (!z7) {
                                            watchVideoExperienceUIHandler.LJFF(view4, coinPendantConf2);
                                            return;
                                        }
                                        return;
                                    }
                                    watchVideoExperienceUIHandler.LJIIL(view4);
                                }

                                /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
                                /* JADX WARN: Removed duplicated region for block: B:35:0x00cc  */
                                /* JADX WARN: Removed duplicated region for block: B:43:0x01a6  */
                                /* JADX WARN: Removed duplicated region for block: B:45:0x01b1  */
                                /* JADX WARN: Removed duplicated region for block: B:46:0x01b3  */
                                /* JADX WARN: Removed duplicated region for block: B:51:0x01c2 A[PHI: r1
                                  0x01c2: PHI (r1v2 boolean) = (r1v1 boolean), (r1v12 boolean), (r1v12 boolean) binds: [B:49:0x01be, B:10:0x002d, B:12:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
                                @Override // android.animation.Animator.AnimatorListener
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void onAnimationStart(android.animation.Animator r16) {
                                    /*
                                        Method dump skipped, instructions count: 502
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C962703io.onAnimationStart(android.animation.Animator):void");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation, boolean z10) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    LinearLayout linearLayout4 = linearLayout3;
                                    if (linearLayout4 != null) {
                                        UIUtils.setViewVisibility(linearLayout4, 0);
                                    }
                                    watchVideoExperienceUIHandler.LJII().LJFF(lottieAnimationView3);
                                    if ((z7 && !watchVideoExperienceUIHandler.LJIIJJI) || z8) {
                                        WatchVideoExperienceUIHandler watchVideoExperienceUIHandler2 = watchVideoExperienceUIHandler;
                                        LinearLayout linearLayout5 = linearLayout3;
                                        coinPendantConf2.getCenterText();
                                        watchVideoExperienceUIHandler2.LJIILIIL(linearLayout5, true);
                                    } else {
                                        WatchVideoExperienceUIHandler watchVideoExperienceUIHandler3 = watchVideoExperienceUIHandler;
                                        LinearLayout linearLayout6 = linearLayout3;
                                        coinPendantConf2.getCenterText();
                                        watchVideoExperienceUIHandler3.LJIILIIL(linearLayout6, false);
                                    }
                                    watchVideoExperienceUIHandler.LJII().LJI(linearLayout3);
                                    if (z9) {
                                        watchVideoExperienceUIHandler.LJ(false);
                                    }
                                    if (!z8) {
                                        watchVideoExperienceUIHandler.LJIILL(true, flipNumberNormalView3, watchExperienceView3, view3);
                                        if (!z7) {
                                            watchVideoExperienceUIHandler.LJFF(view4, coinPendantConf2);
                                            return;
                                        }
                                        return;
                                    }
                                    watchVideoExperienceUIHandler.LJIIL(view4);
                                }
                            });
                            lottieAnimationView2.playAnimation();
                        } else {
                            UIUtils.setViewVisibility(lottieAnimationView2, 8);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        } else {
            if (lottieAnimationView != 0) {
                UIUtils.setViewVisibility(lottieAnimationView, 8);
            }
            if ((z2 && !this.LJIIJJI) || z4) {
                r1 = 0;
                coinPendantConf.getCenterText();
                LJIILIIL(linearLayout, true);
            } else {
                coinPendantConf.getCenterText();
                r1 = 0;
                LJIILIIL(linearLayout, r11);
            }
            if (linearLayout != null) {
                UIUtils.setViewVisibility(linearLayout, r1);
                linearLayout.setAlpha(1.0f);
            }
            LJIILL(true, flipNumberNormalView, watchExperienceView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
            if (z) {
                LJ(r1);
            }
            if (!z2) {
                LJFF(view, coinPendantConf);
            }
        }
        Boolean bool2 = Boolean.TRUE;
        return new Pair<>(bool2, bool2);
    }

    @Override // X.C04CL
    public final void LIZIZ(View view, View view2, View view3, C1030803tn reason, C1034103uK pendantState) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(pendantState, "pendantState");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHideBusiness reason:");
        sb.append(reason);
        sb.append(" centerUI:");
        sb.append(view);
        campaignLogger.i("WatchVideoExperienceUIHandler", StringBuilderCache.release(sb));
        int i = reason.LIZ;
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 4) {
                    if (i == 5) {
                        LJII().LIZ();
                        if (view != null) {
                            UIUtils.setViewVisibility(view, 8);
                        }
                        if (view3 != null) {
                            UIUtils.setViewVisibility(view3, 8);
                        }
                    }
                } else {
                    LJII().LIZ();
                    if (view3 != null) {
                        UIUtils.setViewVisibility(view3, 8);
                    }
                }
            } else {
                LJII().LIZ();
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
            LJII().LIZ();
        }
        this.LJ = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    @Override // X.C04CL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r13, android.view.View r14, android.view.View r15, X.C1030803tn r16, X.C1034103uK r17) {
        /*
            r12 = this;
            java.lang.String r0 = "reason"
            r3 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "pendantState"
            r7 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onShowBusiness:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "WatchVideoExperienceUIHandler"
            r2.i(r0, r1)
            int r4 = r3.LIZ
            r2 = 3
            r1 = 1
            r3 = 0
            r6 = r15
            r10 = r13
            r5 = r12
            if (r4 == r1) goto L4f
            r0 = 2
            if (r4 == r0) goto L4f
            if (r4 == r2) goto L4f
            r0 = 4
            if (r4 == r0) goto L3d
            r0 = 6
            if (r4 == r0) goto L4f
        L3a:
            r5.LJ = r1
            return
        L3d:
            if (r10 == 0) goto L42
            com.bytedance.common.utility.UIUtils.setViewVisibility(r10, r3)
        L42:
            r5.LJIIJ(r10, r6)
            X.03sp r0 = r5.LJIIIIZZ()
            float r0 = r0.LIZIZ
            r5.LIZJ(r0, r10, r6)
            goto L3a
        L4f:
            if (r10 == 0) goto L54
            com.bytedance.common.utility.UIUtils.setViewVisibility(r10, r3)
        L54:
            X.03sp r0 = r5.LJIIIIZZ()
            float r0 = r0.LIZIZ
            r5.LIZJ(r0, r10, r6)
            boolean r0 = r5.LIZLLL
            if (r0 == 0) goto Lca
            r5.LIZLLL = r3
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r4 = r5.LIZIZ
            if (r4 == 0) goto L3a
            com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchExperienceAnimationHandler r0 = r5.LJII()
            r0.LIZ()
            kotlin.Pair r0 = r5.LJIIJJI(r10, r4, r3, r1)
            java.lang.Object r0 = r0.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r9 = r0.booleanValue()
            r2 = 0
            if (r10 == 0) goto Lc8
            r0 = 2131369715(0x7f0a1ef3, float:1.8359416E38)
            android.view.View r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r10, r0)
        L86:
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView
            if (r0 == 0) goto Lc6
            com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView r8 = (com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView) r8
        L8c:
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble r0 = r4.getBubble()
            if (r0 == 0) goto L9a
            if (r8 == 0) goto L98
            r0 = 0
            r8.hideCapsule(r0, r3)
        L98:
            r5.LJIILIIL = r3
        L9a:
            kotlin.Lazy r0 = r5.LJIILLIIL
            java.lang.Object r0 = r0.getValue()
            android.os.Handler r0 = (android.os.Handler) r0
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacksAndMessages2(r0, r2)
            r5.LJIIJJI = r1
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r0 = r5.LIZIZ
            if (r0 == 0) goto Lb5
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble r0 = r0.getBubble()
            if (r0 == 0) goto Lb5
            java.lang.String r2 = r0.getBubbleUrl()
        Lb5:
            r5.LJIIL = r2
            com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchExperienceAnimationHandler r0 = r5.LJII()
            kotlin.jvm.internal.ALambdaS0S0610000_1 r3 = new kotlin.jvm.internal.ALambdaS0S0610000_1
            r11 = 1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r0.LJII(r6, r7, r4, r3)
            goto L3a
        Lc6:
            r8 = r2
            goto L8c
        Lc8:
            r8 = r2
            goto L86
        Lca:
            r5.LJIIJ(r10, r6)
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchVideoExperienceUIHandler.LIZ(android.view.View, android.view.View, android.view.View, X.03tn, X.03uK):void");
    }
}
