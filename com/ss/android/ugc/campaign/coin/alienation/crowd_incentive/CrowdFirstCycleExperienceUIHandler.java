package com.ss.android.ugc.campaign.coin.alienation.crowd_incentive;

import X.C04CE;
import X.C04CL;
import X.C1030803tn;
import X.C1034103uK;
import X.C1127350fKk;
import X.C1132900fTh;
import X.C1135130fXI;
import X.InterfaceC1032403u3;
import android.animation.AnimatorSet;
import android.os.Handler;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.campaign.api.coin.alienation.BusinessUICreatorConstants$BusinessCloseType;
import com.ss.android.ugc.campaign.api.coin.alienation.BusinessUICreatorConstants$CenterBackType;
import com.ss.android.ugc.campaign.api.coin.alienation.BusinessUICreatorConstants$ExtendBackType;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantBackground;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantCapsule;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantCenterText;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterText;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.service.CrowdIncentiveService;
import com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchExperienceView;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CrowdFirstCycleExperienceUIHandler implements C04CL {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final CrowdFirstCycleExperienceOwner LIZ;
    public WeakReference<AnimatorSet> LIZIZ;
    public WeakReference<AnimatorSet> LIZJ;
    public final Lazy LIZLLL;
    public boolean LJ;
    public int LJFF;
    public WeakReference<View> LJI;
    public WeakReference<View> LJII;

    @Override // X.C04CL
    public final void LIZJ(float f, View view, View view2) {
    }

    @Override // X.C04CL
    public final boolean interceptPendantClick(View view) {
        return false;
    }

    public final void LJ() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZLLL.getValue(), null);
        WeakReference<AnimatorSet> weakReference = this.LIZIZ;
        this.LIZIZ = null;
        if (weakReference != null && (animatorSet2 = weakReference.get()) != null && animatorSet2.isRunning()) {
            animatorSet2.cancel();
        }
        WeakReference<AnimatorSet> weakReference2 = this.LIZJ;
        this.LIZJ = null;
        if (weakReference2 != null && (animatorSet = weakReference2.get()) != null && animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        this.LIZJ = null;
    }

    @Override // X.C04CL
    public final boolean interceptCloseClick(View view) {
        CrowdIncentiveService.LIZLLL("watch_close_click");
        return true;
    }

    public CrowdFirstCycleExperienceUIHandler(CrowdFirstCycleExperienceOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy((CrowdFirstCycleExperienceUIHandler$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdFirstCycleExperienceUIHandler$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "CrowdFirstCycleExperienceUIHandler$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public static void LJI(View view, CoinPendantConf coinPendantConf) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        WatchExperienceView watchExperienceView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        WatchExperienceView watchExperienceView2;
        String text;
        CoinPendantConfCenterText subTitle;
        String text2;
        CoinPendantConfCenterText title;
        CoinPendantConfCenterText title2;
        CoinPendantConfCenterText subTitle2 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3b);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof WatchExperienceView) {
            watchExperienceView = (WatchExperienceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            watchExperienceView = null;
        }
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d2__res_0x7f0a1e6e);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof WatchExperienceView) {
            watchExperienceView2 = (WatchExperienceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        } else {
            watchExperienceView2 = null;
        }
        if (watchExperienceView != null) {
            CoinPendantCenterText centerText = coinPendantConf.getCenterText();
            if (centerText != null && (title2 = centerText.getTitle()) != null) {
                text2 = title2.getText();
            } else {
                text2 = null;
            }
            CoinPendantCenterText centerText2 = coinPendantConf.getCenterText();
            if (centerText2 != null) {
                title = centerText2.getTitle();
            } else {
                title = null;
            }
            watchExperienceView.LIZIZ(text2, title);
        }
        if (watchExperienceView2 != null) {
            CoinPendantCenterText centerText3 = coinPendantConf.getCenterText();
            if (centerText3 != null && (subTitle = centerText3.getSubTitle()) != null) {
                text = subTitle.getText();
            } else {
                text = null;
            }
            CoinPendantCenterText centerText4 = coinPendantConf.getCenterText();
            if (centerText4 != null) {
                subTitle2 = centerText4.getSubTitle();
            }
            watchExperienceView2.LIZIZ(text, subTitle2);
        }
    }

    public final void LJFF(View view, CoinPendantConf coinPendantConf, boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        PendantCapsuleView pendantCapsuleView;
        String color;
        Float fValueOf = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d29);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof PendantCapsuleView) {
            pendantCapsuleView = (PendantCapsuleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            pendantCapsuleView = null;
        }
        CoinPendantCapsule pendantCommonCapsule = coinPendantConf.getPendantCommonCapsule();
        if (pendantCommonCapsule != null && !z) {
            if (pendantCapsuleView != null) {
                CoinPendantBackground background = pendantCommonCapsule.getBackground();
                if (background != null) {
                    color = background.getColor();
                } else {
                    color = null;
                }
                CoinPendantBackground background2 = pendantCommonCapsule.getBackground();
                if (background2 != null) {
                    fValueOf = Float.valueOf(background2.getAlpha());
                }
                pendantCapsuleView.showCapsule(new C1127350fKk(new C1135130fXI(color, fValueOf, "#FFFFFF", Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(100.0f)), new C1132900fTh(pendantCommonCapsule.getTextList(), null, null, null, null, false, null, 32, 94), null, null, 0, 0, 0, 0.0f, 0.0f, 0.0f, 60, null, null, 14332), false);
                UIUtils.setViewVisibility(pendantCapsuleView, 0);
                return;
            }
            return;
        }
        if (pendantCapsuleView == null) {
            return;
        }
        UIUtils.setViewVisibility(pendantCapsuleView, 8);
    }

    @Override // X.C04CL
    public final void LIZLLL(int i, View view, View view2, View view3) {
        if (i != 0) {
            if (i == 1) {
                this.LJFF = 1;
                return;
            }
            return;
        }
        if (this.LJFF == 1 && this.LJ) {
            LJ();
            C04CE c04ce = C04CE.LIZIZ;
            c04ce.extendAnimationHelper().LJFF(view3);
            UIUtils.setViewVisibility(view3, 8);
            InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper = c04ce.pendantUIHelper();
            if (interfaceC1032403u3PendantUIHelper != null) {
                interfaceC1032403u3PendantUIHelper.LIZLLL(view, BusinessUICreatorConstants$CenterBackType.BLACK_WITH_STROKE);
            }
            InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper2 = c04ce.pendantUIHelper();
            if (interfaceC1032403u3PendantUIHelper2 != null) {
                interfaceC1032403u3PendantUIHelper2.LIZIZ(view, BusinessUICreatorConstants$ExtendBackType.BLACK_WITH_STROKE);
            }
            c04ce.extendAnimationHelper().LIZJ(view, true);
            this.LJ = false;
            CoinPendantConf coinPendantConf = this.LIZ.LIZ;
            if (coinPendantConf != null) {
                LJFF(view, coinPendantConf, false);
            }
        }
        this.LJFF = 0;
    }

    @Override // X.C04CL
    public final void LIZIZ(View view, View view2, View view3, C1030803tn reason, C1034103uK pendantState) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(pendantState, "pendantState");
        this.LJI = null;
        this.LJII = null;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHideBusiness reason:");
        sb.append(reason);
        sb.append(" centerUI:");
        sb.append(view);
        sb.append(" extendUI:");
        sb.append(view3);
        sb.append(" pendantState:");
        sb.append(pendantState);
        campaignLogger.i("CrowdFirstCycleExperienceUIHandler", StringBuilderCache.release(sb));
        int i = reason.LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4 && i != 5) {
                        return;
                    }
                    LJ();
                    C04CE.LIZIZ.extendAnimationHelper().LJFF(view3);
                    UIUtils.setViewVisibility(view3, 8);
                    return;
                }
                campaignLogger.e("CrowdFirstCycleExperienceUIHandler", "onHideBusiness REASON_COIN_CHANGE_BY_EXPAND_OR_EDGE maybe some wrong");
                return;
            }
            LJ();
            C04CE c04ce = C04CE.LIZIZ;
            c04ce.extendAnimationHelper().LJFF(view3);
            c04ce.extendAnimationHelper().LIZJ(view, true);
            InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper = c04ce.pendantUIHelper();
            if (interfaceC1032403u3PendantUIHelper != null) {
                interfaceC1032403u3PendantUIHelper.LIZLLL(view, BusinessUICreatorConstants$CenterBackType.BLACK_WITH_STROKE);
            }
            InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper2 = c04ce.pendantUIHelper();
            if (interfaceC1032403u3PendantUIHelper2 != null) {
                interfaceC1032403u3PendantUIHelper2.LIZIZ(view, BusinessUICreatorConstants$ExtendBackType.BLACK_WITH_STROKE);
            }
            CoinPendantConf coinPendantConf = this.LIZ.LIZ;
            if (coinPendantConf == null) {
                return;
            }
            LJFF(view, coinPendantConf, false);
            return;
        }
        LJ();
        UIUtils.setViewVisibility(view, 8);
        UIUtils.setViewVisibility(view3, 8);
        C04CE c04ce2 = C04CE.LIZIZ;
        InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper3 = c04ce2.pendantUIHelper();
        if (interfaceC1032403u3PendantUIHelper3 != null) {
            interfaceC1032403u3PendantUIHelper3.LIZJ(view, BusinessUICreatorConstants$BusinessCloseType.BLACK_WITH_STROKE);
        }
        InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper4 = c04ce2.pendantUIHelper();
        if (interfaceC1032403u3PendantUIHelper4 != null) {
            interfaceC1032403u3PendantUIHelper4.LIZLLL(view, BusinessUICreatorConstants$CenterBackType.BLACK_WITH_STROKE);
        }
        InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper5 = c04ce2.pendantUIHelper();
        if (interfaceC1032403u3PendantUIHelper5 != null) {
            interfaceC1032403u3PendantUIHelper5.LIZIZ(view, BusinessUICreatorConstants$ExtendBackType.BLACK_WITH_STROKE);
        }
        c04ce2.extendAnimationHelper().LIZJ(view, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x020e A[PHI: r5
      0x020e: PHI (r5v7 java.lang.String) = (r5v5 java.lang.String), (r5v8 java.lang.String) binds: [B:93:0x020c, B:91:0x0209] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C04CL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r22, android.view.View r23, android.view.View r24, X.C1030803tn r25, X.C1034103uK r26) {
        /*
            Method dump skipped, instructions count: 716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.CrowdFirstCycleExperienceUIHandler.LIZ(android.view.View, android.view.View, android.view.View, X.03tn, X.03uK):void");
    }
}
