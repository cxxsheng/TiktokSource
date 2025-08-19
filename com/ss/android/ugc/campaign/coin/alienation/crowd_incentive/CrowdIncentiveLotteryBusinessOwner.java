package com.ss.android.ugc.campaign.coin.alienation.crowd_incentive;

import X.C04CE;
import X.C04CL;
import X.C1028103tM;
import X.InterfaceC1033303uC;
import X.InterfaceC1034303uM;
import X.InterfaceC1038403v1;
import Y.ACallableS44S0300000_1;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.service.CrowdIncentiveService;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CrowdIncentiveLotteryBusinessOwner implements InterfaceC1033303uC, InterfaceC1038403v1 {
    public volatile CoinPendantConf LIZ;
    public volatile boolean LIZIZ;
    public volatile boolean LIZJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 468));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 467));

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "crowd_incentive_lottery";
    }

    @Override // X.InterfaceC1033303uC
    public final int LJ() {
        return 99987;
    }

    @Override // X.InterfaceC1033303uC
    public final CoinPendantConf LJFF() {
        return null;
    }

    @Override // X.InterfaceC1033303uC
    public final int priority() {
        return 9990000;
    }

    @Override // X.InterfaceC1033303uC
    public final boolean LJI() {
        if (this.LIZ != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1033303uC
    public final InterfaceC1034303uM LIZLLL() {
        return (CrowdIncentiveLotteryUICreator) this.LJ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final C04CL LJIIIIZZ() {
        return (CrowdIncentiveLotteryUIHandler) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC1038403v1
    public final void LIZJ() {
        if (this.LIZ != null) {
            this.LIZ = null;
            C1028103tM.LIZIZ(this);
            CoinPendantConf coinPendantConf = CrowdIncentiveService.LIZ;
            CrowdIncentiveService.LIZLLL = false;
            if (CrowdIncentiveService.LIZJ > 0) {
                C04CE.LIZIZ.startTimerByBusiness(CrowdIncentiveService.LIZJ);
            }
        }
    }

    @Override // X.InterfaceC1038403v1
    public final void LIZIZ(CoinPendantConf pendantConf) {
        boolean z;
        String bubbleStyle;
        boolean z2;
        Intrinsics.checkNotNullParameter(pendantConf, "pendantConf");
        CoinPendantConf coinPendantConf = CrowdIncentiveService.LIZ;
        if (CrowdIncentiveService.LJFF) {
            return;
        }
        if (this.LIZJ) {
            CampaignLogger.INSTANCE.i("CrowdIncentiveLotteryBusinessOwner", "settingsCrowConf fromCoinTask return");
            return;
        }
        boolean z3 = true;
        if (this.LIZ != null) {
            z = true;
        } else {
            z = false;
        }
        CoinPendantConf coinPendantConf2 = this.LIZ;
        String guideType = pendantConf.getGuideType();
        if (!Intrinsics.areEqual(guideType, "crowd_incentive_lottery") && !Intrinsics.areEqual(guideType, "crowd_incentive_sign_in")) {
            CampaignLogger.INSTANCE.i("CrowdIncentiveLotteryBusinessOwner", "not this owner now, finish");
            LIZJ();
            return;
        }
        this.LIZJ = false;
        this.LIZ = pendantConf;
        CoinPendantConfBubble bubble = pendantConf.getBubble();
        if (bubble != null) {
            bubbleStyle = bubble.getBubbleStyle();
        } else {
            bubbleStyle = null;
        }
        if (!Intrinsics.areEqual(bubbleStyle, "strong") && !Intrinsics.areEqual(bubbleStyle, "middle")) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (this.LIZ == null || !z2) {
            z3 = false;
        }
        this.LIZIZ = z3;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("settingsCrowConf hadOldTask:");
        sb.append(z);
        campaignLogger.i("CrowdIncentiveLotteryBusinessOwner", StringBuilderCache.release(sb));
        if (z) {
            if (Intrinsics.areEqual(String.valueOf(coinPendantConf2), pendantConf.toString())) {
                return;
            }
            C1028103tM.LIZIZ(this);
            return;
        }
        C1028103tM.LIZIZ(this);
    }

    @Override // X.InterfaceC1033303uC
    public final void LJIIJ(CoinPendantConf coinPendantConf, boolean z) {
        boolean z2;
        String bubbleStyle;
        boolean z3;
        Intrinsics.checkNotNullParameter(coinPendantConf, "coinPendantConf");
        CoinPendantConf coinPendantConf2 = CrowdIncentiveService.LIZ;
        if (CrowdIncentiveService.LJFF) {
            return;
        }
        boolean z4 = false;
        if (this.LIZ != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        CoinPendantConf coinPendantConf3 = this.LIZ;
        String guideType = coinPendantConf.getGuideType();
        if (Intrinsics.areEqual(guideType, "crowd_incentive_lottery") || Intrinsics.areEqual(guideType, "crowd_incentive_sign_in")) {
            this.LIZJ = true;
            this.LIZ = coinPendantConf;
            CoinPendantConfBubble bubble = coinPendantConf.getBubble();
            if (bubble != null) {
                bubbleStyle = bubble.getBubbleStyle();
            } else {
                bubbleStyle = null;
            }
            if (!Intrinsics.areEqual(bubbleStyle, "strong") && !Intrinsics.areEqual(bubbleStyle, "middle")) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (this.LIZ != null && z3) {
                z4 = true;
            }
            this.LIZIZ = z4;
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("taskResponse hadOldTask");
            sb.append(z2);
            campaignLogger.i("CrowdIncentiveLotteryBusinessOwner", StringBuilderCache.release(sb));
            if (z2) {
                Task.callInBackground(new ACallableS44S0300000_1(coinPendantConf3, coinPendantConf, this, 2));
            }
        }
    }
}
