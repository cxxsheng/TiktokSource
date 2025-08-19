package com.ss.android.ugc.campaign.coin.alienation.activate;

import X.C04CL;
import X.C1030803tn;
import X.C1034103uK;
import X.C1127350fKk;
import X.C1132900fTh;
import X.C1135130fXI;
import Y.ACallableS44S0300000_1;
import android.view.View;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantBackground;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantCapsule;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ActivateUIHandler implements C04CL {
    public final ActivateBusinessOwner LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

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

    public ActivateUIHandler(ActivateBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    @Override // X.C04CL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean interceptPendantClick(android.view.View r11) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.activate.ActivateUIHandler.interceptPendantClick(android.view.View):boolean");
    }

    @Override // X.C04CL
    public final void LIZIZ(View view, View view2, View view3, C1030803tn reason, C1034103uK pendantState) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(pendantState, "pendantState");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHideBusiness reason:");
        sb.append(reason);
        sb.append(" preCenterUI:");
        sb.append(view2);
        sb.append(" reason:");
        sb.append(reason);
        campaignLogger.i("ActivateUIHandler", StringBuilderCache.release(sb));
        int i = reason.LIZ;
        if (i == 1 || i == 4) {
            UIUtils.setViewVisibility(view2, 8);
        }
        this.LIZIZ = false;
    }

    @Override // X.C04CL
    public final void LIZ(View view, View view2, View view3, C1030803tn reason, C1034103uK pendantState) {
        CoinPendantCapsule pendantCapsule;
        Object obj;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        boolean z;
        PendantCapsuleView pendantCapsuleView;
        String color;
        int i;
        Map<String, Object> logExtra;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(pendantState, "pendantState");
        CoinPendantConf coinPendantConf = this.LIZ.LIZJ;
        Float fValueOf = null;
        if (coinPendantConf != null) {
            pendantCapsule = coinPendantConf.getPendantCapsule();
        } else {
            pendantCapsule = null;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowBusiness reason:");
        sb.append(reason);
        sb.append(" preCenterUI:");
        sb.append(view2);
        sb.append(" reason:");
        sb.append(reason);
        campaignLogger.i("ActivateUIHandler", StringBuilderCache.release(sb));
        if (pendantCapsule == null) {
            this.LIZ.LIZIZ(true);
            return;
        }
        UIUtils.setViewVisibility(view2, 0);
        CoinPendantConf coinPendantConf2 = this.LIZ.LIZJ;
        if (coinPendantConf2 != null && (logExtra = coinPendantConf2.getLogExtra()) != null) {
            obj = logExtra.get("task_id");
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            obj = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(obj, "f_plan_life_first_stop_round_remind");
        if (view2 != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.d1__res_0x7f0a1e44);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                if (zAreEqual) {
                    i = 8;
                } else {
                    i = 0;
                }
                UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, i);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.d1_);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof PendantCapsuleView) && (pendantCapsuleView = (PendantCapsuleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            CoinPendantBackground background = pendantCapsule.getBackground();
            if (background != null) {
                color = background.getColor();
            } else {
                color = null;
            }
            CoinPendantBackground background2 = pendantCapsule.getBackground();
            if (background2 != null) {
                fValueOf = Float.valueOf(background2.getAlpha());
            }
            pendantCapsuleView.showCapsule(new C1127350fKk(new C1135130fXI(color, fValueOf, "#FFFFFF", Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(100.0f)), new C1132900fTh(pendantCapsule.getTextList(), null, null, null, null, false, null, null, 222), null, null, 0, 0, 0, 0.0f, 0.0f, 0.0f, 60, null, null, 14332), false);
        }
        CoinPendantConf coinPendantConf3 = this.LIZ.LIZJ;
        if (!this.LIZJ) {
            z = true;
            this.LIZJ = true;
            Task.callInBackground(new ACallableS44S0300000_1(pendantCapsule, coinPendantConf3, this, 0));
        } else {
            z = true;
        }
        this.LIZIZ = z;
    }
}
