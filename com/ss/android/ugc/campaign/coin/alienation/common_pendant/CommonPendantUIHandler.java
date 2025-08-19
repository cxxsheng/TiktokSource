package com.ss.android.ugc.campaign.coin.alienation.common_pendant;

import X.C04CE;
import X.C04CL;
import X.C1030803tn;
import X.C1034103uK;
import X.C1040703vO;
import X.C1064603zF;
import X.C10K4;
import X.C1127350fKk;
import X.C1132900fTh;
import X.C1135130fXI;
import X.InterfaceC1021603sJ;
import X.InterfaceC1028803tT;
import X.InterfaceC1039503vC;
import X.InterpolatorC300840Bjz;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lottie.LottieFileManager;
import com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantBackground;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantCapsule;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfAmount;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterLottie;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterPicture;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfNextAction;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfText;
import com.ss.android.ugc.campaign.coin.ui.StrokeTextView;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS0S0511000_1;
import kotlin.jvm.internal.ALambdaS20S0600000_1;
import kotlin.jvm.internal.ALambdaS474S0200000_1;
import kotlin.jvm.internal.ALambdaS4S0600000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class CommonPendantUIHandler implements C04CL {
    public final CommonPendantUIBusinessOwner LIZ;
    public int LIZIZ;
    public AnimatorSet LIZJ;
    public boolean LIZLLL;
    public volatile boolean LJ;
    public boolean LJFF;
    public View LJI;
    public View LJII;
    public C1030803tn LJIIIIZZ;
    public final Lazy LJIIIZ;

    @Override // X.C04CL
    public final void LIZJ(float f, View view, View view2) {
    }

    @Override // X.C04CL
    public final boolean interceptCloseClick(View view) {
        return false;
    }

    public CommonPendantUIHandler(CommonPendantUIBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
        this.LIZLLL = true;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy((CommonPendantUIHandler$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.alienation.common_pendant.CommonPendantUIHandler$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "CommonPendantUIHandler$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    @Override // X.C04CL
    public final boolean interceptPendantClick(View view) {
        Context context;
        CoinPendantConfBubble bubble;
        if (this.LJFF) {
            String bubbleUrl = null;
            if (view != null) {
                context = view.getContext();
            } else {
                context = null;
            }
            if (context == null) {
                CampaignLogger.INSTANCE.e("CommonPendantUIHandler", "interceptPendantClick context null");
                return false;
            }
            CoinPendantConf coinPendantConf = this.LIZ.LIZ;
            if (coinPendantConf != null && (bubble = coinPendantConf.getBubble()) != null) {
                bubbleUrl = bubble.getBubbleUrl();
            }
            if (!TextUtils.isEmpty(bubbleUrl)) {
                C04CE c04ce = C04CE.LIZIZ;
                InterfaceC1039503vC interfaceC1039503vCRouter = c04ce.router();
                if (interfaceC1039503vCRouter == null) {
                    CampaignLogger.INSTANCE.e("CommonPendantUIHandler", "router is null");
                    return false;
                }
                InterfaceC1028803tT interfaceC1028803tTEventHelper = c04ce.eventHelper();
                this.LIZ.getClass();
                interfaceC1028803tTEventHelper.LJFF(15, false, false);
                Intrinsics.checkNotNull(bubbleUrl);
                interfaceC1039503vCRouter.LIZ(context, bubbleUrl, "coin_pendant_view", null, null);
                return true;
            }
        }
        return false;
    }

    public final void LJIIIIZZ(View view, CoinPendantCapsule coinPendantCapsule) {
        PendantCapsuleView pendantCapsuleView;
        String color;
        Float fValueOf;
        if (coinPendantCapsule != null && coinPendantCapsule.isValid() && view != null && (pendantCapsuleView = (PendantCapsuleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ekh)) != null) {
            pendantCapsuleView.setVisibility(0);
            CoinPendantBackground background = coinPendantCapsule.getBackground();
            if (background != null) {
                color = background.getColor();
            } else {
                color = null;
            }
            CoinPendantBackground background2 = coinPendantCapsule.getBackground();
            if (background2 != null) {
                fValueOf = Float.valueOf(background2.getAlpha());
            } else {
                fValueOf = null;
            }
            pendantCapsuleView.showCapsule(new C1127350fKk(new C1135130fXI(color, fValueOf, "#FFFFFF", Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(100.0f)), new C1132900fTh(coinPendantCapsule.getTextList(), null, null, null, null, false, null, null, 222), null, null, 0, 0, 0, 0.0f, 0.0f, 0.0f, 60, null, null, 14332), false);
        }
    }

    public final void LJII(View view, View view2) {
        View view3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewParent parent;
        LottieAnimationView lottieAnimationView;
        ImageView imageView;
        CoinPendantConfCenterLottie centerLottie;
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2 = this.LIZJ;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.LIZJ) != null) {
            animatorSet.cancel();
        }
        Object parent2 = null;
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LJIIIZ.getValue(), null);
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.e("CommonPendantUIHandler", "1resultFinalStatus");
        CoinPendantConf coinPendantConf = this.LIZ.LIZ;
        if (coinPendantConf != null) {
            CoinPendantCapsule pendantCommonCapsule = coinPendantConf.getPendantCommonCapsule();
            if (pendantCommonCapsule != null) {
                LJIIIIZZ(view, pendantCommonCapsule);
            }
            if (view != null) {
                lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p_8_res_0x7f0a6be7);
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mpb);
            } else {
                lottieAnimationView = null;
                imageView = null;
            }
            CoinPendantConfNextAction nextAction = coinPendantConf.getNextAction();
            if (nextAction != null && (centerLottie = nextAction.getCenterLottie()) != null && (!this.LIZLLL)) {
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                campaignLogger.e("CommonPendantUIHandler", "trigger animation end");
                this.LIZLLL = true;
                String zipUrl = centerLottie.getZipUrl();
                String zipMd5 = centerLottie.getZipMd5();
                C1030803tn c1030803tn = this.LJIIIIZZ;
                if (c1030803tn == null) {
                    c1030803tn = new C1030803tn(1);
                }
                LJI(lottieAnimationView, zipUrl, zipMd5, c1030803tn);
            }
        }
        C04CE.LIZIZ.extendAnimationHelper().LJFF(view2);
        UIUtils.setViewVisibility(view2, 8);
        if (view != null && (parent = view.getParent()) != null) {
            parent2 = parent.getParent();
        }
        if ((parent2 instanceof View) && (view3 = (View) parent2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.d2y)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        this.LJFF = false;
    }

    @Override // X.C04CL
    public final void LIZLLL(int i, View view, View view2, View view3) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDragChange centerUI:");
        sb.append(view);
        sb.append(" extendUI:");
        sb.append(view3);
        sb.append(" dragState:");
        sb.append(i);
        sb.append(", showExtendNow");
        sb.append(this.LJFF);
        campaignLogger.e("CommonPendantUIHandler", StringBuilderCache.release(sb));
        this.LIZIZ = i;
        if (i != 0 && this.LJFF) {
            LJII(view2, view3);
        }
    }

    public final void LJI(LottieAnimationView lottieAnimationView, String str, String str2, C1030803tn c1030803tn) {
        if (lottieAnimationView != null && str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.cancelAnimation();
            lottieAnimationView.removeAllAnimatorListeners();
            lottieAnimationView.removeAllUpdateListeners();
            this.LIZ.getClass();
            LottieFileManager lottieFileManager = new LottieFileManager("long_time_pendant", str, str2);
            Context context = lottieAnimationView.getContext();
            if (context == null) {
                context = AppContextManager.INSTANCE.getApplicationContext();
            }
            lottieFileManager.LIZIZ(context, lottieAnimationView, "data.json", str2, new ALambdaS474S0200000_1(c1030803tn, lottieAnimationView, 38));
        }
    }

    public final void LJFF(View view, View view2, C1030803tn c1030803tn, C1034103uK c1034103uK, CoinPendantConf coinPendantConf) {
        this.LIZLLL = false;
        this.LJ = false;
        CampaignLogger.INSTANCE.i("CommonPendantUIHandler", "onResourceReady");
        UIUtils.setViewVisibility(view2, 8);
        LJ(view, view2, c1030803tn, c1034103uK, coinPendantConf, new ALambdaS4S0600000_1(coinPendantConf, this, view, view2, c1030803tn, c1034103uK, 1));
    }

    @Override // X.C04CL
    public final void LIZIZ(View view, View view2, View view3, C1030803tn reason, C1034103uK pendantState) {
        View view4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewParent parent;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(pendantState, "pendantState");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHideBusiness centerUI:");
        sb.append(view);
        sb.append(" extendUI:");
        sb.append(view3);
        sb.append(' ');
        sb.append(reason);
        sb.append(" hadShowNodeAnimation1231");
        campaignLogger.e("CommonPendantUIHandler", StringBuilderCache.release(sb));
        Object parent2 = null;
        if (view2 != null && (parent = view2.getParent()) != null) {
            parent2 = parent.getParent();
        }
        if ((parent2 instanceof View) && (view4 = (View) parent2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.d31)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        LJII(view2, view3);
    }

    @Override // X.C04CL
    public final void LIZ(View view, View view2, View view3, C1030803tn reason, C1034103uK pendantState) {
        Object parent;
        CoinPendantConfNextAction nextAction;
        CoinPendantConfCenterLottie centerLottie;
        View view4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(pendantState, "pendantState");
        CoinPendantConf coinPendantConf = this.LIZ.LIZ;
        if (view2 != null && view3 != null) {
            ViewParent parent2 = view2.getParent();
            Context context = null;
            if (parent2 != null) {
                parent = parent2.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof View) && (view4 = (View) parent) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.d31)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.p_8_res_0x7f0a6be7);
            if (lottieAnimationView != null) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("12lottieAnimationView current frame ");
                sb.append(lottieAnimationView.getFrame());
                sb.append(", maxFrame:");
                sb.append(lottieAnimationView.getMaxFrame());
                sb.append(", it.visibility ");
                sb.append(lottieAnimationView.getVisibility());
                sb.append(", it.isAnimating");
                sb.append(lottieAnimationView.isAnimating());
                campaignLogger.i("CommonPendantUIHandler", StringBuilderCache.release(sb));
                if (lottieAnimationView.getVisibility() == 0 && lottieAnimationView.getFrame() != lottieAnimationView.getMaxFrame() && lottieAnimationView.getMaxFrame() != 0.0f) {
                    campaignLogger.i("CommonPendantUIHandler", "1lottieAnimationView has not arrive max frame:");
                    lottieAnimationView.setFrame((int) lottieAnimationView.getMaxFrame());
                }
            }
            if (!reason.LIZIZ() && !reason.LIZLLL()) {
                Context context2 = view2.getContext();
                View view5 = this.LJI;
                if (view5 != null) {
                    context = view5.getContext();
                }
                if (Intrinsics.areEqual(context2, context)) {
                    return;
                }
            }
            if (this.LJ) {
                CampaignLogger.INSTANCE.i("CommonPendantUIHandler", "lottie resource is loading ");
                return;
            }
            if ((reason.LIZIZ() || reason.LIZLLL()) && coinPendantConf != null && (nextAction = coinPendantConf.getNextAction()) != null && nextAction.getCenterLottie() != null) {
                CoinPendantConfNextAction nextAction2 = coinPendantConf.getNextAction();
                if (nextAction2 == null || (centerLottie = nextAction2.getCenterLottie()) == null) {
                    return;
                }
                this.LIZ.getClass();
                String zipUrl = centerLottie.getZipUrl();
                String str = "";
                if (zipUrl == null) {
                    zipUrl = "";
                }
                String zipMd5 = centerLottie.getZipMd5();
                if (zipMd5 != null) {
                    str = zipMd5;
                }
                LottieFileManager lottieFileManager = new LottieFileManager("long_time_pendant", zipUrl, str);
                this.LJ = true;
                Context context3 = view2.getContext();
                if (context3 == null) {
                    context3 = AppContextManager.INSTANCE.getApplicationContext();
                }
                lottieFileManager.LJIIJ(context3, new ALambdaS20S0600000_1(this, view2, view3, reason, pendantState, coinPendantConf, 0));
                return;
            }
            LJFF(view2, view3, reason, pendantState, coinPendantConf);
        }
    }

    public final void LJ(View view, View view2, C1030803tn c1030803tn, C1034103uK c1034103uK, CoinPendantConf coinPendantConf, Function0<Unit> function0) {
        LottieAnimationView lottieAnimationView;
        ImageView imageView;
        boolean z;
        String content;
        String content2;
        int iIntValue;
        Object parent;
        View view3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewParent parent2;
        Integer bubbleShowSeconds;
        C1040703vO c1040703vO;
        CoinPendantConfText bubbleSubTitle;
        CoinPendantConfText bubbleTitle;
        C1040703vO c1040703vO2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        String iconText;
        final StrokeTextView strokeTextView;
        Object obj;
        String str;
        FrameLayout.LayoutParams layoutParams;
        int iRoundToInt;
        String url;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("21123onShowBusiness precenterUI:");
        sb.append(view);
        sb.append(" extendUI:");
        sb.append(view2);
        sb.append(' ');
        sb.append(c1030803tn);
        campaignLogger.e("CommonPendantUIHandler", StringBuilderCache.release(sb));
        this.LJI = view;
        this.LJII = view2;
        this.LJIIIIZZ = c1030803tn;
        if (view != null) {
            lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p_8_res_0x7f0a6be7);
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mpb);
        } else {
            lottieAnimationView = null;
            imageView = null;
        }
        if (coinPendantConf != null) {
            CoinPendantConfCenterLottie centerLottie = coinPendantConf.getCenterLottie();
            if (centerLottie != null) {
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                LJI(lottieAnimationView, centerLottie.getZipUrl(), centerLottie.getZipMd5(), c1030803tn);
            }
            if (coinPendantConf != null) {
                CoinPendantConfCenterPicture centerPicture = coinPendantConf.getCenterPicture();
                if (centerPicture != null && (url = centerPicture.getUrl()) != null) {
                    if (lottieAnimationView != null) {
                        lottieAnimationView.setVisibility(8);
                    }
                    if (imageView != null) {
                        imageView.setVisibility(0);
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(url);
                        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
                        lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(101));
                        lightenImageRequestBuilderLoad.intoImageView(imageView);
                        lightenImageRequestBuilderLoad.display();
                    }
                }
                if (coinPendantConf != null) {
                    CoinPendantConfAmount amount = coinPendantConf.getAmount();
                    if (amount != null && (iconText = amount.getIconText()) != null && ((c1030803tn.LIZIZ() || c1030803tn.LIZLLL()) && view != null && (strokeTextView = (StrokeTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1vg_res_0x7f0ab523)) != null)) {
                        strokeTextView.setText(iconText);
                        strokeTextView.setTypeface(C1064603zF.LIZ(strokeTextView.getContext()));
                        strokeTextView.clearAnimation();
                        Map<String, Object> logExtra = coinPendantConf.getLogExtra();
                        if (logExtra != null) {
                            obj = logExtra.get("pendant_type");
                        } else {
                            obj = null;
                        }
                        boolean zAreEqual = Intrinsics.areEqual(obj, "piggy_bank");
                        if (zAreEqual) {
                            strokeTextView.setTextSize(1, 16.0f);
                            strokeTextView.b = 2.0f;
                            strokeTextView.c = -1;
                            strokeTextView.init();
                            str = "#FE3355";
                        } else {
                            strokeTextView.setTextSize(1, 13.0f);
                            strokeTextView.b = 0.0f;
                            strokeTextView.c = 0;
                            strokeTextView.init();
                            str = "#FFE9B8";
                        }
                        strokeTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                        ViewGroup.LayoutParams layoutParams2 = strokeTextView.getLayoutParams();
                        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                            if (zAreEqual) {
                                iRoundToInt = 0;
                            } else {
                                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            }
                            layoutParams.bottomMargin = iRoundToInt;
                            layoutParams.gravity = 81;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(strokeTextView, layoutParams);
                        }
                        AnimatorSet animatorSet = new AnimatorSet();
                        if (zAreEqual) {
                            animatorSet.setStartDelay(800L);
                            ObjectAnimator duration = ObjectAnimator.ofFloat(strokeTextView, "translationY", 0.0f, -69.0f).setDuration(1170L);
                            duration.setInterpolator(new InterpolatorC300840Bjz(0.0f, 0.0f, 0.0f, 1.0f));
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            ObjectAnimator duration2 = ObjectAnimator.ofFloat(strokeTextView, "scaleX", 0.0f, 1.0f).setDuration(100L);
                            duration2.setInterpolator(new InterpolatorC300840Bjz(0.33f, 0.0f, 0.67f, 1.0f));
                            ObjectAnimator duration3 = ObjectAnimator.ofFloat(strokeTextView, "scaleY", 0.0f, 1.0f).setDuration(100L);
                            duration3.setInterpolator(new InterpolatorC300840Bjz(0.33f, 0.0f, 0.67f, 1.0f));
                            animatorSet3.playTogether(duration2, duration3);
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            ObjectAnimator duration4 = ObjectAnimator.ofFloat(strokeTextView, "scaleX", 1.0f, 1.0f).setDuration(870L);
                            duration4.setInterpolator(new InterpolatorC300840Bjz(0.33f, 0.0f, 0.67f, 1.0f));
                            ObjectAnimator duration5 = ObjectAnimator.ofFloat(strokeTextView, "scaleY", 1.0f, 1.0f).setDuration(870L);
                            duration5.setInterpolator(new InterpolatorC300840Bjz(0.33f, 0.0f, 0.67f, 1.0f));
                            animatorSet4.playTogether(duration4, duration5);
                            AnimatorSet animatorSet5 = new AnimatorSet();
                            ObjectAnimator duration6 = ObjectAnimator.ofFloat(strokeTextView, "scaleX", 1.0f, 0.0f).setDuration(200L);
                            duration6.setInterpolator(new InterpolatorC300840Bjz(0.33f, 0.0f, 0.67f, 1.0f));
                            ObjectAnimator duration7 = ObjectAnimator.ofFloat(strokeTextView, "scaleY", 1.0f, 0.0f).setDuration(200L);
                            duration7.setInterpolator(new InterpolatorC300840Bjz(0.33f, 0.0f, 0.67f, 1.0f));
                            animatorSet5.playTogether(duration6, duration7);
                            animatorSet2.playSequentially(animatorSet3, animatorSet4, animatorSet5);
                            animatorSet.playTogether(duration, animatorSet2);
                        } else {
                            AnimatorSet animatorSet6 = new AnimatorSet();
                            AnimatorSet animatorSet7 = new AnimatorSet();
                            ObjectAnimator duration8 = ObjectAnimator.ofFloat(strokeTextView, "scaleX", 1.0f, 1.3f).setDuration(200L);
                            duration8.setInterpolator(new InterpolatorC300840Bjz(0.33f, 0.0f, 0.67f, 1.0f));
                            ObjectAnimator duration9 = ObjectAnimator.ofFloat(strokeTextView, "scaleY", 1.0f, 1.3f).setDuration(200L);
                            duration9.setInterpolator(new InterpolatorC300840Bjz(0.33f, 0.0f, 0.67f, 1.0f));
                            animatorSet7.playTogether(duration8, duration9);
                            AnimatorSet animatorSet8 = new AnimatorSet();
                            ObjectAnimator duration10 = ObjectAnimator.ofFloat(strokeTextView, "scaleX", 1.3f, 1.0f).setDuration(100L);
                            duration10.setInterpolator(new InterpolatorC300840Bjz(0.33f, 0.0f, 0.67f, 1.0f));
                            ObjectAnimator duration11 = ObjectAnimator.ofFloat(strokeTextView, "scaleY", 1.3f, 1.0f).setDuration(100L);
                            duration11.setInterpolator(new InterpolatorC300840Bjz(0.33f, 0.0f, 0.67f, 1.0f));
                            animatorSet8.playTogether(duration10, duration11);
                            AnimatorSet animatorSet9 = new AnimatorSet();
                            ObjectAnimator duration12 = ObjectAnimator.ofFloat(strokeTextView, "scaleX", 1.0f, 1.0f).setDuration(2000L);
                            duration12.setInterpolator(new InterpolatorC300840Bjz(0.33f, 0.0f, 0.67f, 1.0f));
                            ObjectAnimator duration13 = ObjectAnimator.ofFloat(strokeTextView, "scaleY", 1.0f, 1.0f).setDuration(1700L);
                            duration13.setInterpolator(new InterpolatorC300840Bjz(0.33f, 0.0f, 0.67f, 1.0f));
                            animatorSet9.playTogether(duration12, duration13);
                            animatorSet6.playSequentially(animatorSet7, animatorSet8, animatorSet9);
                            animatorSet.play(animatorSet6);
                        }
                        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.03to
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                strokeTextView.setVisibility(8);
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                strokeTextView.setVisibility(8);
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                strokeTextView.setVisibility(0);
                            }
                        });
                        animatorSet.start();
                    } else if (coinPendantConf != null) {
                    }
                    if (coinPendantConf.getBubble() != null && ((c1030803tn.LIZIZ() || c1030803tn.LIZLLL()) && this.LIZIZ == 0)) {
                        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ekh)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                        }
                        campaignLogger.i("CommonPendantUIHandler", "12onShowBusinessInner hadShowNodeAnimation:");
                        if (c1034103uK.LIZ == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        boolean z2 = view2 instanceof C1040703vO;
                        if (z2 && (c1040703vO2 = (C1040703vO) view2) != null) {
                            c1040703vO2.LIZ(coinPendantConf);
                        }
                        CoinPendantConfBubble bubble = coinPendantConf.getBubble();
                        C04CE c04ce = C04CE.LIZIZ;
                        InterfaceC1028803tT interfaceC1028803tTEventHelper = c04ce.eventHelper();
                        StringBuilder sb2 = StringBuilderCache.get();
                        if (bubble != null && (bubbleTitle = bubble.getBubbleTitle()) != null) {
                            content = bubbleTitle.getContent();
                        } else {
                            content = null;
                        }
                        sb2.append(content);
                        sb2.append(';');
                        if (bubble != null && (bubbleSubTitle = bubble.getBubbleSubTitle()) != null) {
                            content2 = bubbleSubTitle.getContent();
                        } else {
                            content2 = null;
                        }
                        sb2.append(content2);
                        interfaceC1028803tTEventHelper.LJIIIZ(StringBuilderCache.release(sb2), coinPendantConf.getLogExtra());
                        if (z2 && (c1040703vO = (C1040703vO) view2) != null) {
                            c1040703vO.LIZIZ(coinPendantConf, z);
                        }
                        CoinPendantConfBubble bubble2 = coinPendantConf.getBubble();
                        if (bubble2 != null && (bubbleShowSeconds = bubble2.getBubbleShowSeconds()) != null) {
                            iIntValue = bubbleShowSeconds.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iIntValue, 2);
                        if (view2 != null) {
                            this.LJFF = true;
                            c04ce.extendAnimationHelper().LJFF(view2);
                            if (view != null && (parent2 = view.getParent()) != null) {
                                parent = parent2.getParent();
                            } else {
                                parent = null;
                            }
                            if ((parent instanceof View) && (view3 = (View) parent) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.d2y)) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                            }
                            InterfaceC1021603sJ interfaceC1021603sJExtendAnimationHelper = c04ce.extendAnimationHelper();
                            this.LIZ.getClass();
                            this.LIZJ = interfaceC1021603sJExtendAnimationHelper.LJ(view2, z, 15, 0, new ALambdaS0S0511000_1(c1030803tn, (C1030803tn) view, view2, (View) this, (CommonPendantUIHandler) iCoerceAtLeast, (int) z, (boolean) function0, (Function0<Unit>) 0));
                            return;
                        }
                        return;
                    }
                    if (coinPendantConf != null && coinPendantConf.getPendantCommonCapsule() != null) {
                        LJIIIIZZ(view, coinPendantConf.getPendantCommonCapsule());
                        function0.invoke();
                        return;
                    }
                }
            }
        }
        function0.invoke();
    }
}
