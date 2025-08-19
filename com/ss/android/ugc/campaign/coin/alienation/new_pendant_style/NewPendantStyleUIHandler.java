package com.ss.android.ugc.campaign.coin.alienation.new_pendant_style;

import X.C04CE;
import X.C04CL;
import X.C1010003qR;
import X.C1028103tM;
import X.C1030803tn;
import X.C1031903ty;
import X.C1034103uK;
import X.C1040703vO;
import X.C1127350fKk;
import X.C1132900fTh;
import X.C1135130fXI;
import X.InterfaceC1021603sJ;
import X.InterfaceC1028803tT;
import X.InterfaceC1039503vC;
import android.animation.Animator;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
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
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantBackground;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantCapsule;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantCenterText;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterLottie;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterPicture;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfNextAction;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfText;
import com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantStyleUIHandler;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS0S0611000_1;
import kotlin.jvm.internal.ALambdaS474S0200000_1;
import kotlin.jvm.internal.ALambdaS4S0600000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class NewPendantStyleUIHandler implements C04CL {
    public final NewPendantUIBusinessOwner LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public View LJFF;
    public View LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public View LJIIJ;
    public View LJIIJJI;
    public C1034103uK LJIIL;
    public boolean LJIILIIL;
    public final Lazy LJIILJJIL;

    @Override // X.C04CL
    public final void LIZJ(float f, View view, View view2) {
    }

    @Override // X.C04CL
    public final boolean interceptCloseClick(View view) {
        return false;
    }

    public final Handler LJFF() {
        return (Handler) this.LJIILJJIL.getValue();
    }

    public final void LJII() {
        Integer animationType;
        View view;
        CoinPendantConf coinPendantConf = this.LIZ.LIZ;
        if (coinPendantConf != null && (animationType = coinPendantConf.getAnimationType()) != null && animationType.intValue() == 21 && (view = this.LJFF) != null) {
            view.setBackgroundResource(0);
        }
    }

    public NewPendantStyleUIHandler(NewPendantUIBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
        this.LIZJ = true;
        this.LIZLLL = true;
        this.LJIIIZ = true;
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy((NewPendantStyleUIHandler$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantStyleUIHandler$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "NewPendantStyleUIHandler$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r19) {
        /*
            r18 = this;
            com.ss.android.ugc.campaign.log.CampaignLogger r4 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.String r1 = "CommonPendantUIHandler"
            java.lang.String r0 = "notifyCoinSlideFinish"
            r4.i(r1, r0)
            if (r19 == 0) goto L17
            com.ss.android.ugc.campaign.api.coin.bean.CoinCountVideoTask r0 = r19.getCountVideoTask()
            if (r0 == 0) goto L17
            java.lang.String r3 = r0.getNextToken()
            if (r3 != 0) goto L19
        L17:
            java.lang.String r3 = ""
        L19:
            X.04CE r0 = X.C04CE.LIZIZ
            java.lang.String r2 = r0.getPendantFoldState()
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L2d
            java.lang.String r0 = "is edge return 12"
            r4.e(r1, r0)
            return
        L2d:
            r8 = r18
            boolean r0 = r8.LJIILIIL
            if (r0 == 0) goto L39
            java.lang.String r0 = "isRequesting.. return"
            r4.e(r1, r0)
            return
        L39:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto L45
            java.lang.String r0 = "1211token is null"
            r4.e(r1, r0)
            return
        L45:
            boolean r0 = r8.LJIIIIZZ
            r4 = 0
            r5 = 1
            if (r0 == 0) goto Lb1
            if (r19 == 0) goto Lc1
            boolean r0 = r19.getNotShowPreloading()
            if (r0 != r5) goto Lc1
        L53:
            boolean r0 = r19.getNotShowPreloading()
            if (r0 != r5) goto Lb4
        L59:
            com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
            r2.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r2.getHasMatched()
            if (r0 != 0) goto L6f
            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
            java.lang.String r0 = "/aweme/ughun/incentive/count_task_done/"
            r1.value = r0
        L6f:
            com.ss.aweme.paas.CallResult r0 = r2.getCallResult()
            T r10 = r0.value
            java.lang.String r10 = (java.lang.String) r10
            long r6 = java.lang.System.currentTimeMillis()
            java.lang.String r9 = "网络异常，请稍后再试"
            r8.LJIILIIL = r5
            boolean r0 = r8.LJIIIZ
            if (r0 == 0) goto Lae
            r8.LJIIIZ = r4
            java.lang.String r0 = "coldstart_first"
        L87:
            io.reactivex.Observable r3 = com.ss.android.ugc.campaign.coin.manager.CoinRemoteServer.LIZIZ(r3, r0)
            kotlin.jvm.internal.ALambdaS2S2100100_1 r5 = new kotlin.jvm.internal.ALambdaS2S2100100_1
            r11 = 1
            r5.<init>(r6, r8, r9, r10, r11)
            Y.AConsumerS89S0100000_1 r2 = new Y.AConsumerS89S0100000_1
            r0 = 34
            r2.<init>(r5, r0)
            kotlin.jvm.internal.ALambdaS2S2100100_1 r11 = new kotlin.jvm.internal.ALambdaS2S2100100_1
            r17 = 2
            r12 = r8
            r13 = r9
            r14 = r10
            r15 = r6
            r11.<init>(r12, r13, r14, r15, r17)
            Y.AConsumerS89S0100000_1 r1 = new Y.AConsumerS89S0100000_1
            r0 = 34
            r1.<init>(r11, r0)
            r3.subscribe(r2, r1)
            return
        Lae:
            java.lang.String r0 = "normal"
            goto L87
        Lb1:
            if (r19 == 0) goto Lb4
            goto L53
        Lb4:
            android.view.View r2 = r8.LJIIJJI
            kotlin.jvm.internal.ALambdaS885S0100000_1 r1 = new kotlin.jvm.internal.ALambdaS885S0100000_1
            r0 = 313(0x139, float:4.39E-43)
            r1.<init>(r8, r0)
            r8.LJI(r2, r1, r5)
            goto L59
        Lc1:
            java.lang.String r0 = "bubble is Showing"
            com.ss.android.agilelogger.ALog.i(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantStyleUIHandler.LJIIIIZZ(com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf):void");
    }

    @Override // X.C04CL
    public final boolean interceptPendantClick(View view) {
        boolean z;
        Context context;
        CoinPendantConfBubble bubble;
        CoinPendantConfBubble bubble2;
        int iLJIIJ;
        CoinPendantConfBubble bubble3;
        CoinPendantConfBubble bubble4;
        String bubbleUrl;
        if (this.LJIIIIZZ) {
            CoinPendantConf coinPendantConf = this.LIZ.LIZ;
            if (coinPendantConf != null && (bubble4 = coinPendantConf.getBubble()) != null && (bubbleUrl = bubble4.getBubbleUrl()) != null && bubbleUrl.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            String bubbleUrl2 = null;
            if (z) {
                if (this.LIZIZ) {
                    CampaignLogger.INSTANCE.i("CommonPendantUIHandler", "has deal click event");
                    return true;
                }
                CoinPendantConf coinPendantConf2 = this.LIZ.LIZ;
                if (coinPendantConf2 != null && (bubble2 = coinPendantConf2.getBubble()) != null && Intrinsics.areEqual(bubble2.getNeedRequestWhenDismiss(), Boolean.TRUE)) {
                    View view2 = this.LJFF;
                    if (view2 != null) {
                        Intrinsics.checkNotNull(view2);
                        iLJIIJ = C1010003qR.LJIIJ(view2);
                    } else {
                        iLJIIJ = 0;
                    }
                    this.LJ = iLJIIJ;
                    CoinPendantConf coinPendantConf3 = this.LIZ.LIZ;
                    if (coinPendantConf3 != null && (bubble3 = coinPendantConf3.getBubble()) != null) {
                        bubble3.setNeedRequestWhenDismiss(Boolean.FALSE);
                    }
                    QmiHandler.removeCallbacksAndMessages2(LJFF(), null);
                    this.LIZIZ = true;
                }
            }
            if (view != null && (context = view.getContext()) != null) {
                CoinPendantConf coinPendantConf4 = this.LIZ.LIZ;
                if (coinPendantConf4 != null && (bubble = coinPendantConf4.getBubble()) != null) {
                    bubbleUrl2 = bubble.getBubbleUrl();
                }
                if (!TextUtils.isEmpty(bubbleUrl2)) {
                    C04CE c04ce = C04CE.LIZIZ;
                    InterfaceC1039503vC interfaceC1039503vCRouter = c04ce.router();
                    if (interfaceC1039503vCRouter == null) {
                        CampaignLogger.INSTANCE.e("CommonPendantUIHandler", "router is null");
                        return false;
                    }
                    CampaignLogger.INSTANCE.i("CommonPendantUIHandler", "1report new pendant data");
                    InterfaceC1028803tT interfaceC1028803tTEventHelper = c04ce.eventHelper();
                    this.LIZ.getClass();
                    interfaceC1028803tTEventHelper.LJFF(16, false, false);
                    Intrinsics.checkNotNull(bubbleUrl2);
                    interfaceC1039503vCRouter.LIZ(context, bubbleUrl2, "coin_pendant_view", null, null);
                    return true;
                }
            } else {
                CampaignLogger.INSTANCE.e("CommonPendantUIHandler", "interceptPendantClick context null");
                return false;
            }
        }
        return false;
    }

    public final void LJIIL(View view, CoinPendantCapsule coinPendantCapsule) {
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

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(android.view.View r6, com.ss.android.ugc.campaign.api.coin.bean.CoinPendantCenterText r7) {
        /*
            r5 = this;
            com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantUIBusinessOwner r0 = r5.LIZ
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r0 = r0.LIZ
            if (r0 == 0) goto Lf
            java.lang.Integer r0 = r0.getAnimationType()
            if (r0 == 0) goto Lf
            r0.intValue()
        Lf:
            r4 = 0
            r3 = 4
            r2 = 2131408163(0x7f0ab523, float:1.8437398E38)
            if (r7 == 0) goto L30
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterText r1 = r7.getTitle()
            if (r1 == 0) goto L30
            if (r6 == 0) goto L3b
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r2)
            com.bytedance.dux.text.DuxTextView r0 = (com.bytedance.dux.text.DuxTextView) r0
            if (r0 == 0) goto L32
            r0.setVisibility(r4)
            X.C1040503vM.LIZJ(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L3b
        L30:
            if (r6 == 0) goto L3b
        L32:
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r2)
            if (r0 == 0) goto L3b
            r0.setVisibility(r3)
        L3b:
            r2 = 2131408157(0x7f0ab51d, float:1.8437386E38)
            if (r7 == 0) goto L5a
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterText r1 = r7.getSubTitle()
            if (r1 == 0) goto L5a
            if (r6 == 0) goto L65
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r2)
            com.bytedance.dux.text.DuxTextView r0 = (com.bytedance.dux.text.DuxTextView) r0
            if (r0 == 0) goto L5c
            r0.setVisibility(r4)
            X.C1040503vM.LIZJ(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L65
        L5a:
            if (r6 == 0) goto L65
        L5c:
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r2)
            if (r0 == 0) goto L65
            r0.setVisibility(r3)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantStyleUIHandler.LJIILJJIL(android.view.View, com.ss.android.ugc.campaign.api.coin.bean.CoinPendantCenterText):void");
    }

    public static void LJIILIIL(View view, CoinPendantConfCenterPicture coinPendantConfCenterPicture) {
        ImageView imageView;
        int defaultImageRes;
        int iIntValue;
        if (coinPendantConfCenterPicture != null) {
            String url = coinPendantConfCenterPicture.getUrl();
            if (url != null && view != null) {
                ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p_8_res_0x7f0a6be7);
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
                ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mpb);
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("1show picture: ");
                    sb.append(coinPendantConfCenterPicture);
                    campaignLogger.e("CommonPendantUIHandler", StringBuilderCache.release(sb));
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(url);
                    lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                    Integer width = coinPendantConfCenterPicture.getWidth();
                    int iIntValue2 = 32;
                    if (width != null) {
                        iIntValue = width.intValue();
                    } else {
                        iIntValue = 32;
                    }
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    Integer height = coinPendantConfCenterPicture.getHeight();
                    if (height != null) {
                        iIntValue2 = height.intValue();
                    }
                    int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    lightenImageRequestBuilderLoad.LJIILIIL = iRoundToInt;
                    lightenImageRequestBuilderLoad.LJIILJJIL = iRoundToInt2;
                    lightenImageRequestBuilderLoad.intoImageView(imageView3);
                    lightenImageRequestBuilderLoad.display();
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
            }
            if (coinPendantConfCenterPicture.getDefaultImageRes() != 0) {
                if (view != null) {
                    ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p_8_res_0x7f0a6be7);
                    if (imageView4 != null) {
                        imageView4.setVisibility(8);
                    }
                    ImageView imageView5 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mpb);
                    if (imageView5 != null) {
                        imageView5.setVisibility(0);
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("123show picture: ");
                        sb2.append(coinPendantConfCenterPicture);
                        campaignLogger2.e("CommonPendantUIHandler", StringBuilderCache.release(sb2));
                        imageView5.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        if (coinPendantConfCenterPicture != null) {
                            defaultImageRes = coinPendantConfCenterPicture.getDefaultImageRes();
                        } else {
                            defaultImageRes = R.drawable.__res_0x7f085227;
                        }
                        imageView5.setImageResource(defaultImageRes);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1vg_res_0x7f0ab523);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1va_res_0x7f0ab51d);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
        if (view == null || (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mpb)) == null) {
            return;
        }
        imageView.setVisibility(8);
    }

    public final void LJIILL(View view, boolean z) {
        boolean z2;
        Integer animationType;
        View view2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewParent parent;
        C04CE c04ce = C04CE.LIZIZ;
        boolean zAreEqual = Intrinsics.areEqual(c04ce.getPendantFoldState(), "0");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("123 updateCloseViewVisibility : visible:");
        sb.append(z);
        sb.append(" curExtendOpen:");
        sb.append(zAreEqual);
        sb.append(", extendView:");
        sb.append(view);
        campaignLogger.i("CommonPendantUIHandler", StringBuilderCache.release(sb));
        View view3 = this.LJIIJ;
        Object parent2 = null;
        if (view3 != null && (parent = view3.getParent()) != null) {
            parent2 = parent.getParent();
        }
        if ((parent2 instanceof View) && (view2 = (View) parent2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.d2y)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        InterfaceC1021603sJ interfaceC1021603sJExtendAnimationHelper = c04ce.extendAnimationHelper();
        if (z && zAreEqual) {
            z2 = true;
        } else {
            z2 = false;
        }
        interfaceC1021603sJExtendAnimationHelper.LIZJ(view, z2);
        if (z) {
            CoinPendantConf coinPendantConf = this.LIZ.LIZ;
            if (coinPendantConf != null && (animationType = coinPendantConf.getAnimationType()) != null && animationType.intValue() == 21) {
                C1034103uK c1034103uK = this.LJIIL;
                if (c1034103uK != null && c1034103uK.LIZ == 2) {
                    c04ce.extendAnimationHelper().LJI(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view);
                    return;
                } else {
                    c04ce.extendAnimationHelper().LJI(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view);
                    return;
                }
            }
            c04ce.extendAnimationHelper().LJI(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view);
        }
    }

    public final void LJIIJJI(View view, View view2) {
        CoinPendantConfCenterPicture centerPicture;
        CoinPendantCenterText centerText;
        View view3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewParent parent;
        View view4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewParent parent2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        ImageView imageView;
        Object parent3 = null;
        QmiHandler.removeCallbacksAndMessages2(LJFF(), null);
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resultFinalStatus preCenterUI:");
        sb.append(view);
        sb.append(" extendUI:");
        sb.append(view2);
        sb.append(' ');
        campaignLogger.e("CommonPendantUIHandler", StringBuilderCache.release(sb));
        C04CE.LIZIZ.extendAnimationHelper().LJFF(view2);
        UIUtils.setViewVisibility(view2, 8);
        LJII();
        LJIILL(view2, true);
        if (view != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p_8_res_0x7f0a6be7)) != null) {
            imageView.setVisibility(8);
        }
        this.LJIIIIZZ = false;
        CoinPendantConf coinPendantConf = this.LIZ.LIZ;
        if (coinPendantConf != null) {
            if (this.LIZ.LJI() && coinPendantConf.getCountVideoTask() == null) {
                View view5 = this.LJFF;
                if (view5 != null) {
                    view5.setBackgroundResource(R.drawable.__res_0x7f081074);
                }
                View view6 = this.LJFF;
                if (view6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.d4f)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                }
                NewPendantUIBusinessOwner newPendantUIBusinessOwner = this.LIZ;
                newPendantUIBusinessOwner.LIZ = null;
                C1028103tM.LIZIZ(newPendantUIBusinessOwner);
            } else {
                CoinPendantConfNextAction nextAction = coinPendantConf.getNextAction();
                if (nextAction == null || (centerPicture = nextAction.getCenterPicture()) == null) {
                    centerPicture = coinPendantConf.getCenterPicture();
                }
                LJIILIIL(view, centerPicture);
                CoinPendantConfNextAction nextAction2 = coinPendantConf.getNextAction();
                if (nextAction2 == null || (centerText = nextAction2.getCenterText()) == null) {
                    centerText = coinPendantConf.getCenterText();
                }
                LJIILJJIL(view, centerText);
                Integer animationType = coinPendantConf.getAnimationType();
                if (animationType != null && animationType.intValue() == 21) {
                    if (view != null && (parent2 = view.getParent()) != null) {
                        parent3 = parent2.getParent();
                    }
                    if ((parent3 instanceof View) && (view4 = (View) parent3) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.progress_view)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                    }
                } else {
                    if (view != null && (parent = view.getParent()) != null) {
                        parent3 = parent.getParent();
                    }
                    if ((parent3 instanceof View) && (view3 = (View) parent3) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.progress_view)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    }
                }
            }
            CoinPendantConfBubble bubble = coinPendantConf.getBubble();
            if (bubble != null && Intrinsics.areEqual(bubble.getNeedRequestWhenDismiss(), Boolean.TRUE)) {
                CoinPendantConfBubble bubble2 = coinPendantConf.getBubble();
                if (bubble2 != null) {
                    bubble2.setNeedRequestWhenDismiss(Boolean.FALSE);
                }
                LJIIIIZZ(this.LIZ.LIZ);
            }
        }
    }

    public final void LJI(View view, Function1 onEnd, boolean z) {
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        boolean z2 = false;
        this.LJ = 0;
        if (this.LJIIIIZZ && view != null) {
            this.LJIIIIZZ = false;
            QmiHandler.removeCallbacksAndMessages2(LJFF(), null);
            LJIILL(view, true);
            if (z) {
                InterfaceC1021603sJ interfaceC1021603sJExtendAnimationHelper = C04CE.LIZIZ.extendAnimationHelper();
                C1034103uK c1034103uK = this.LJIIL;
                if (c1034103uK != null && c1034103uK.LIZ == 1) {
                    z2 = true;
                }
                interfaceC1021603sJExtendAnimationHelper.LIZ(view, new ALambdaS474S0200000_1(this, (NewPendantStyleUIHandler) onEnd, (Function1<? super Boolean, Unit>) 40), z2);
                return;
            }
            C04CE.LIZIZ.extendAnimationHelper().LJFF(view);
            LJII();
            return;
        }
        onEnd.invoke(Boolean.FALSE);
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
        sb.append(this.LJIIIIZZ);
        campaignLogger.e("CommonPendantUIHandler", StringBuilderCache.release(sb));
        this.LJII = i;
        if (i != 0 && this.LJIIIIZZ) {
            if (view == null) {
                view = view2;
            }
            LJIIJJI(view, view3);
        }
    }

    public final void LJIIIZ(View view, View view2, C1030803tn c1030803tn, C1034103uK c1034103uK, CoinPendantConf coinPendantConf) {
        CampaignLogger.INSTANCE.i("CommonPendantUIHandler", "123onResourceReady");
        if (view != null) {
            view.setVisibility(0);
        }
        UIUtils.setViewVisibility(view2, 8);
        LJ(view, view2, c1030803tn, c1034103uK, coinPendantConf, new ALambdaS4S0600000_1(coinPendantConf, this, view, view2, c1030803tn, c1034103uK, 2));
    }

    @Override // X.C04CL
    public final void LIZIZ(View view, View view2, View view3, C1030803tn reason, C1034103uK pendantState) {
        View view4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(pendantState, "pendantState");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("1231 onHideBusiness centerUI:");
        sb.append(view);
        sb.append(" extendUI:");
        sb.append(view3);
        sb.append(' ');
        sb.append(reason);
        sb.append(" hadShowNodeAnimation1231");
        campaignLogger.e("CommonPendantUIHandler", StringBuilderCache.release(sb));
        if (view == null) {
            view = view2;
        }
        LJIILL(view3, false);
        C04CE.LIZIZ.extendAnimationHelper().LJFF(view3);
        UIUtils.setViewVisibility(view3, 8);
        LJII();
        this.LJIIIIZZ = false;
        Object parent = null;
        QmiHandler.removeCallbacksAndMessages2(LJFF(), null);
        if (reason.LIZIZ()) {
            if (view != null) {
                view.setVisibility(8);
                ViewParent parent2 = view.getParent();
                if (parent2 != null) {
                    parent = parent2.getParent();
                }
            }
            if ((parent instanceof View) && (view4 = (View) parent) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.d31)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            View view5 = this.LJFF;
            if (view5 != null) {
                view5.setBackgroundResource(R.drawable.__res_0x7f081074);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x0257  */
    @Override // X.C04CL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r18, android.view.View r19, android.view.View r20, X.C1030803tn r21, X.C1034103uK r22) {
        /*
            Method dump skipped, instructions count: 679
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantStyleUIHandler.LIZ(android.view.View, android.view.View, android.view.View, X.03tn, X.03uK):void");
    }

    public final void LJIIJ(LottieAnimationView lottieAnimationView, String str, String str2, boolean z, C1030803tn c1030803tn, C1031903ty c1031903ty) {
        if (lottieAnimationView != null && str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            CampaignLogger.INSTANCE.e("CommonPendantUIHandler", "playLottieAnimation");
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.removeAllAnimatorListeners();
            lottieAnimationView.removeAllUpdateListeners();
            lottieAnimationView.cancelAnimation();
            lottieAnimationView.clearAnimation();
            lottieAnimationView.addAnimatorListener(c1031903ty);
            if (z) {
                lottieAnimationView.setImageAssetsFolder(str);
                lottieAnimationView.setAnimation(str2);
                if (c1030803tn.LIZIZ() || c1030803tn.LIZLLL()) {
                    lottieAnimationView.playAnimation();
                    return;
                }
                return;
            }
            this.LIZ.getClass();
            LottieFileManager lottieFileManager = new LottieFileManager("new_pendant_style", str, str2);
            Context context = lottieAnimationView.getContext();
            if (context == null) {
                context = AppContextManager.INSTANCE.getApplicationContext();
            }
            lottieFileManager.LIZIZ(context, lottieAnimationView, "data.json", str2, new ALambdaS474S0200000_1(c1030803tn, lottieAnimationView, 41));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v8 */
    public final void LJ(View view, View view2, C1030803tn c1030803tn, C1034103uK c1034103uK, final CoinPendantConf coinPendantConf, Function0 function0) {
        LottieAnimationView lottieAnimationView;
        ImageView imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        boolean z;
        Object parent;
        View view3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewParent parent2;
        ?? r9;
        CoinPendantConfCenterPicture centerPicture;
        CoinPendantCenterText centerText;
        CoinPendantConfBubble bubble;
        boolean z2;
        String content;
        String content2;
        int iIntValue;
        Integer bubbleShowSeconds;
        C1040703vO c1040703vO;
        CoinPendantConfText bubbleSubTitle;
        CoinPendantConfText bubbleTitle;
        C1040703vO c1040703vO2;
        View view4;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        CoinPendantConfCenterLottie centerLottie;
        CoinPendantCenterText centerText2;
        ImageView imageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        Object parent3;
        View view5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        ViewParent parent4;
        Integer animationType;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("12onShowBusiness precenterUI:");
        sb.append(view);
        sb.append(" extendUI:");
        sb.append(view2);
        sb.append(' ');
        C1030803tn c1030803tn2 = c1030803tn;
        sb.append(c1030803tn2);
        campaignLogger.e("CommonPendantUIHandler", StringBuilderCache.release(sb));
        this.LJIIL = c1034103uK;
        View view6 = this.LJIIJ;
        if (view6 != null) {
            lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.p_8_res_0x7f0a6be7);
        } else {
            lottieAnimationView = null;
        }
        View view7 = this.LJIIJ;
        if (view7 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.mpb);
        } else {
            imageView = null;
        }
        View view8 = this.LJIIJ;
        if (view8 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.i3f);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        } else {
            layoutParams2 = null;
        }
        if (coinPendantConf != null && (animationType = coinPendantConf.getAnimationType()) != null && animationType.intValue() == 20) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            View view9 = this.LJIIJ;
            if (view9 != null && (parent4 = view9.getParent()) != null) {
                parent3 = parent4.getParent();
            } else {
                parent3 = null;
            }
            if ((parent3 instanceof View) && (view5 = (View) parent3) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.progress_view)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(0);
            }
            if (layoutParams2 != null) {
                float f = 32;
                if (layoutParams2.width != MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                    layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams2.gravity = 17;
                    View view10 = this.LJI;
                    if (view10 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view10, layoutParams2);
                    }
                }
            }
        } else {
            View view11 = this.LJIIJ;
            if (view11 != null && (parent2 = view11.getParent()) != null) {
                parent = parent2.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof View) && (view3 = (View) parent) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.progress_view)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            if (layoutParams2 != null) {
                float f2 = 46;
                if (layoutParams2.width != MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) || ((c1034103uK.LIZ == 1 && layoutParams2.getMarginStart() != MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) || (c1034103uK.LIZ != 1 && layoutParams2.getMarginEnd() != MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))))) {
                    layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    if (c1034103uK.LIZ == 1) {
                        layoutParams2.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        layoutParams2.setMarginEnd(0);
                    } else {
                        layoutParams2.setMarginStart(0);
                        layoutParams2.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    layoutParams2.gravity = 17;
                    View view12 = this.LJI;
                    if (view12 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view12, layoutParams2);
                    }
                }
            }
        }
        if (coinPendantConf != null && (centerLottie = coinPendantConf.getCenterLottie()) != null && ((c1030803tn2.LIZIZ() || c1030803tn2.LIZLLL()) && (this.LIZLLL || c1030803tn2.LIZLLL()))) {
            campaignLogger.e("CommonPendantUIHandler", "1play lottie");
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            View view13 = this.LJIIJ;
            if (view13 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view13, R.id._1vg_res_0x7f0ab523)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(8);
            }
            View view14 = this.LJIIJ;
            if (view14 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view14, R.id._1va_res_0x7f0ab51d)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
            }
            View view15 = this.LJIIJ;
            if (view15 != null && (imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view15, R.id.p_9_res_0x7f0a6be8)) != null) {
                imageView2.setVisibility(8);
            }
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            this.LIZLLL = false;
            CoinPendantCenterText centerText3 = coinPendantConf.getCenterText();
            if (centerText3 != null && centerText3.getSubTitle() != null && (((centerText2 = coinPendantConf.getCenterText()) == null || centerText2.getTitle() == null) && lottieAnimationView != null)) {
                TimonTransmit.android_view_View_postDelayed(lottieAnimationView, new Runnable() { // from class: X.03tx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        booleanRef.element = true;
                        CampaignLogger.INSTANCE.i("CommonPendantUIHandler", "update sub title animation");
                        NewPendantStyleUIHandler newPendantStyleUIHandler = this;
                        newPendantStyleUIHandler.LJIILJJIL(newPendantStyleUIHandler.LJIIJ, coinPendantConf.getCenterText());
                    }
                }, 200L);
            }
            r9 = 0;
            c1030803tn2 = c1030803tn2;
            LJIIJ(lottieAnimationView, centerLottie.getZipUrl(), centerLottie.getZipMd5(), false, c1030803tn2, new C1031903ty() { // from class: X.03tw
                public DelegateAnimatorListener _d_p;

                @Override // X.C1031903ty
                public final void LIZ(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.getClass();
                    NewPendantStyleUIHandler.LJIILIIL(this.LJIIJ, coinPendantConf.getCenterPicture());
                    if (!booleanRef.element) {
                        NewPendantStyleUIHandler newPendantStyleUIHandler = this;
                        newPendantStyleUIHandler.LJIILJJIL(newPendantStyleUIHandler.LJIIJ, coinPendantConf.getCenterText());
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            });
        } else {
            r9 = 0;
            View view16 = this.LJIIJ;
            if (coinPendantConf != null) {
                centerPicture = coinPendantConf.getCenterPicture();
            } else {
                centerPicture = null;
            }
            LJIILIIL(view16, centerPicture);
            View view17 = this.LJIIJ;
            if (coinPendantConf != null) {
                centerText = coinPendantConf.getCenterText();
            } else {
                centerText = null;
            }
            LJIILJJIL(view17, centerText);
        }
        LJI(view2, AFLambdaS353S0000000_1.get$arr$(459), r9);
        if (coinPendantConf != null) {
            bubble = coinPendantConf.getBubble();
        } else {
            bubble = null;
        }
        if (bubble != null && ((c1030803tn2.LIZIZ() || c1030803tn2.LIZLLL()) && this.LJII == 0 && this.LIZJ)) {
            View view18 = this.LJIIJ;
            if (view18 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view18, R.id.ekh)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
            }
            View view19 = this.LJIIJ;
            campaignLogger.i("CommonPendantUIHandler", "1onShowBusinessInner hadShowNodeAnimation:");
            if (c1034103uK.LIZ == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Integer animationType2 = coinPendantConf.getAnimationType();
            if (animationType2 != null && animationType2.intValue() == 21 && (view4 = this.LJFF) != null) {
                if (z2) {
                    i = R.drawable.__res_0x7f081075;
                } else {
                    i = R.drawable.__res_0x7f081076;
                }
                view4.setBackgroundResource(i);
                ViewGroup.LayoutParams layoutParams3 = view4.getLayoutParams();
                if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != 0) {
                    if (z2) {
                        marginLayoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        marginLayoutParams.setMarginEnd(r9);
                    } else {
                        marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        marginLayoutParams.setMarginStart(r9);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams);
                }
            }
            boolean z3 = view2 instanceof C1040703vO;
            if (z3 && (c1040703vO2 = (C1040703vO) view2) != null) {
                c1040703vO2.LIZ(coinPendantConf);
            }
            CoinPendantConfBubble bubble2 = coinPendantConf.getBubble();
            C04CE c04ce = C04CE.LIZIZ;
            InterfaceC1028803tT interfaceC1028803tTEventHelper = c04ce.eventHelper();
            StringBuilder sb2 = StringBuilderCache.get();
            if (bubble2 != null && (bubbleTitle = bubble2.getBubbleTitle()) != null) {
                content = bubbleTitle.getContent();
            } else {
                content = null;
            }
            sb2.append(content);
            sb2.append(';');
            if (bubble2 != null && (bubbleSubTitle = bubble2.getBubbleSubTitle()) != null) {
                content2 = bubbleSubTitle.getContent();
            } else {
                content2 = null;
            }
            sb2.append(content2);
            interfaceC1028803tTEventHelper.LJIIIZ(StringBuilderCache.release(sb2), coinPendantConf.getLogExtra());
            if (z3 && (c1040703vO = (C1040703vO) view2) != null) {
                c1040703vO.LIZIZ(coinPendantConf, z2);
            }
            CoinPendantConfBubble bubble3 = coinPendantConf.getBubble();
            if (bubble3 != null && (bubbleShowSeconds = bubble3.getBubbleShowSeconds()) != null) {
                iIntValue = bubbleShowSeconds.intValue();
            } else {
                iIntValue = 0;
            }
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iIntValue, 2);
            if (view2 != null) {
                this.LJIIIIZZ = true;
                c04ce.extendAnimationHelper().LJFF(view2);
                LJIILL(view2, r9);
                CoinPendantConfBubble bubble4 = coinPendantConf.getBubble();
                if (bubble4 == null || !Intrinsics.areEqual(bubble4.getNeedRequestWhenDismiss(), Boolean.TRUE)) {
                    this.LIZJ = r9;
                }
                InterfaceC1021603sJ interfaceC1021603sJExtendAnimationHelper = c04ce.extendAnimationHelper();
                this.LIZ.getClass();
                interfaceC1021603sJExtendAnimationHelper.LJ(view2, z2, 16, 0, new ALambdaS0S0611000_1(c1030803tn2, (C1030803tn) view19, view2, (View) this, (NewPendantStyleUIHandler) iCoerceAtLeast, (int) z2, (boolean) coinPendantConf, (CoinPendantConf) function0, (Function0<Unit>) 1));
            }
        } else {
            function0.invoke();
        }
        if (c1030803tn2.LIZ == 2) {
            LJIIJJI(this.LJIIJ, view2);
        }
    }
}
