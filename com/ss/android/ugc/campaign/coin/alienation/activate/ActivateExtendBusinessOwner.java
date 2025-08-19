package com.ss.android.ugc.campaign.coin.alienation.activate;

import X.AbstractC1019903s2;
import X.C04CE;
import X.C04CL;
import X.C1028103tM;
import X.InterfaceC1030103tg;
import X.InterfaceC1033303uC;
import X.InterfaceC1034303uM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUICreator;
import com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUIHandler;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ActivateExtendBusinessOwner extends AbstractC1019903s2 implements InterfaceC1030103tg {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 448));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 447));
    public volatile CoinPendantConf LIZJ;

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "not_activate_extend";
    }

    @Override // X.InterfaceC1033303uC
    public final int LJ() {
        return 99998;
    }

    @Override // X.InterfaceC1033303uC
    public final void LJIIJ(CoinPendantConf coinResponseOrigin, boolean z) {
        Intrinsics.checkNotNullParameter(coinResponseOrigin, "coinResponseOrigin");
    }

    @Override // X.InterfaceC1033303uC
    public final int priority() {
        return 1000;
    }

    @Override // X.AbstractC1019903s2
    public final CoinPendantConf LJIIL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1033303uC
    public final boolean LJI() {
        if (this.LIZJ != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1033303uC
    public final InterfaceC1034303uM LIZLLL() {
        return (AbsCommonExtendUICreator) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final C04CL LJIIIIZZ() {
        return (AbsCommonExtendUIHandler) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1030103tg
    public final void LJII(CoinPendantConf coinPendantConf) {
        Intrinsics.checkNotNullParameter(coinPendantConf, "coinPendantConf");
        if (Intrinsics.areEqual(coinPendantConf.getGuideType(), "f_plan_stop_round_remind")) {
            this.LIZJ = coinPendantConf;
            ((AbsCommonExtendUIHandler) this.LIZIZ.getValue()).LIZJ = true;
            C04CE.LIZIZ.eventHelper().LJIIIIZZ();
            C1028103tM.LIZIZ(this);
        }
    }

    @Override // X.AbstractC1019903s2
    public final void LJIIJJI(boolean z) {
        ActivateBusinessOwner activateBusinessOwner;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishOwner hadActivate:");
        sb.append(z);
        campaignLogger.i("ActivateExtendBusinessOwner", StringBuilderCache.release(sb));
        if (this.LIZJ != null) {
            this.LIZJ = null;
            C1028103tM.LIZIZ(this);
        }
        if (z) {
            InterfaceC1033303uC interfaceC1033303uCLIZ = C1028103tM.LIZ(999);
            if ((interfaceC1033303uCLIZ instanceof ActivateBusinessOwner) && (activateBusinessOwner = (ActivateBusinessOwner) interfaceC1033303uCLIZ) != null) {
                activateBusinessOwner.LIZIZ(true);
            }
        }
    }
}
