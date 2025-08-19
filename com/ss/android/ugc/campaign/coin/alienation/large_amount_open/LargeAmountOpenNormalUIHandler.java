package com.ss.android.ugc.campaign.coin.alienation.large_amount_open;

import X.C04CE;
import X.C04CL;
import X.C1028103tM;
import X.C1030803tn;
import X.C1034103uK;
import X.C1127350fKk;
import X.C1132900fTh;
import X.C1135130fXI;
import X.InterfaceC1032403u3;
import android.animation.AnimatorSet;
import android.os.Handler;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.campaign.api.coin.alienation.BusinessUICreatorConstants$CenterBackType;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantBackground;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantCapsule;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LargeAmountOpenNormalUIHandler implements C04CL {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final LargeAmountOpenNormalBusinessOwner LIZ;
    public boolean LIZIZ;
    public volatile boolean LIZJ;
    public int LIZLLL;
    public WeakReference<View> LJ;
    public WeakReference<View> LJFF;
    public WeakReference<AnimatorSet> LJI;
    public WeakReference<AnimatorSet> LJII;
    public final Lazy LJIIIIZZ;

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
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LJIIIIZZ.getValue(), null);
        WeakReference<AnimatorSet> weakReference = this.LJI;
        this.LJI = null;
        if (weakReference != null && (animatorSet2 = weakReference.get()) != null && animatorSet2.isRunning()) {
            animatorSet2.cancel();
        }
        WeakReference<AnimatorSet> weakReference2 = this.LJII;
        this.LJII = null;
        if (weakReference2 != null && (animatorSet = weakReference2.get()) != null && animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        this.LJII = null;
    }

    public LargeAmountOpenNormalUIHandler(LargeAmountOpenNormalBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy((LargeAmountOpenNormalUIHandler$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenNormalUIHandler$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LargeAmountOpenNormalUIHandler$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    @Override // X.C04CL
    public final boolean interceptCloseClick(View view) {
        Object parent;
        View view2;
        ViewParent parent2;
        CoinPendantView coinPendantView;
        ImageView businessClose;
        if (view != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof View) {
            view2 = (View) parent;
        } else {
            view2 = null;
        }
        if (view2 != null && view2.getId() == R.id.gp_) {
            ViewParent parent3 = view.getParent();
            if (parent3 != null) {
                parent2 = parent3.getParent();
            } else {
                parent2 = null;
            }
            if ((parent2 instanceof CoinPendantView) && (coinPendantView = (CoinPendantView) parent2) != null && (businessClose = coinPendantView.getBusinessClose()) != null) {
                UIUtils.setViewVisibility(businessClose, 8);
            }
        }
        LargeAmountOpenNormalBusinessOwner largeAmountOpenNormalBusinessOwner = this.LIZ;
        largeAmountOpenNormalBusinessOwner.LIZJ = null;
        C1028103tM.LIZIZ(largeAmountOpenNormalBusinessOwner);
        return false;
    }

    public final void LJFF(View view, CoinPendantConf coinPendantConf, boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        PendantCapsuleView pendantCapsuleView;
        String color;
        Float fValueOf = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3z);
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
                this.LIZLLL = 1;
                return;
            }
            return;
        }
        if (this.LIZLLL == 1 && this.LIZIZ) {
            LJ();
            C04CE.LIZIZ.extendAnimationHelper().LJFF(view3);
            UIUtils.setViewVisibility(view3, 8);
            this.LIZIZ = false;
            CoinPendantConf coinPendantConf = this.LIZ.LIZJ;
            if (coinPendantConf != null) {
                LJFF(view2, coinPendantConf, false);
            }
        }
        this.LIZLLL = 0;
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
        sb.append(" extendUI:");
        sb.append(view3);
        sb.append(" pendantState:");
        sb.append(pendantState);
        campaignLogger.i("LargeAmountOpenUIHandler", StringBuilderCache.release(sb));
        this.LJ = null;
        this.LJFF = null;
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
                campaignLogger.e("LargeAmountOpenUIHandler", "onHideBusiness REASON_COIN_CHANGE_BY_EXPAND_OR_EDGE maybe some wrong");
                LJ();
                UIUtils.setViewVisibility(view2, 8);
                UIUtils.setViewVisibility(view3, 8);
                C04CE.LIZIZ.extendAnimationHelper().LIZJ(view3, false);
                return;
            }
            LJ();
            C04CE c04ce = C04CE.LIZIZ;
            c04ce.extendAnimationHelper().LJFF(view3);
            c04ce.extendAnimationHelper().LIZJ(view3, true);
            CoinPendantConf coinPendantConf = this.LIZ.LIZJ;
            if (coinPendantConf == null) {
                return;
            }
            LJFF(view2, coinPendantConf, false);
            return;
        }
        LJ();
        UIUtils.setViewVisibility(view2, 8);
        UIUtils.setViewVisibility(view3, 8);
        C04CE c04ce2 = C04CE.LIZIZ;
        c04ce2.extendAnimationHelper().LIZJ(view3, false);
        InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper = c04ce2.pendantUIHelper();
        if (interfaceC1032403u3PendantUIHelper != null) {
            interfaceC1032403u3PendantUIHelper.LIZLLL(view3, BusinessUICreatorConstants$CenterBackType.BLACK_WITH_STROKE);
        }
        InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper2 = c04ce2.pendantUIHelper();
        if (interfaceC1032403u3PendantUIHelper2 == null) {
            return;
        }
        interfaceC1032403u3PendantUIHelper2.LIZ(view3, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00ea A[PHI: r6
      0x00ea: PHI (r6v4 java.lang.String) = (r6v0 java.lang.String), (r6v5 java.lang.String) binds: [B:51:0x00e8, B:49:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C04CL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r18, android.view.View r19, android.view.View r20, X.C1030803tn r21, X.C1034103uK r22) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenNormalUIHandler.LIZ(android.view.View, android.view.View, android.view.View, X.03tn, X.03uK):void");
    }
}
