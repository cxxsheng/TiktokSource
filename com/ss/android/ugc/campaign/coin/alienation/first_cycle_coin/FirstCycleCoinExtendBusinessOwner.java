package com.ss.android.ugc.campaign.coin.alienation.first_cycle_coin;

import X.AbstractC1019903s2;
import X.C04CE;
import X.C04CL;
import X.C1028103tM;
import X.C1033403uD;
import X.InterfaceC1032503u4;
import X.InterfaceC1034303uM;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUICreator;
import com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUIHandler;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FirstCycleCoinExtendBusinessOwner extends AbstractC1019903s2 implements InterfaceC1032503u4 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 475));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 474));
    public volatile CoinPendantConf LIZJ;

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "first_cycle_watch_video_only_extend";
    }

    @Override // X.InterfaceC1033303uC
    public final int LJ() {
        return 99988;
    }

    @Override // X.InterfaceC1033303uC
    public final void LJIIJ(CoinPendantConf coinResponseOrigin, boolean z) {
        Intrinsics.checkNotNullParameter(coinResponseOrigin, "coinResponseOrigin");
    }

    @Override // X.InterfaceC1033303uC
    public final int priority() {
        return 93001;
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

    @Override // X.AbstractC1019903s2
    public final void LJIIJJI(boolean z) {
        CampaignLogger.INSTANCE.i("FirstCycleCoinExtendBusinessOwner", "finishOwner");
        this.LIZJ = null;
        C1028103tM.LIZIZ(this);
    }

    @Override // X.InterfaceC1032503u4
    public final void LJIIIZ(C1033403uD coinTaskResponse) {
        String guideType;
        Intrinsics.checkNotNullParameter(coinTaskResponse, "coinTaskResponse");
        CoinPendantConf coinPendantConfLIZIZ = coinTaskResponse.LIZ().LIZIZ();
        if (coinPendantConfLIZIZ != null) {
            guideType = coinPendantConfLIZIZ.getGuideType();
        } else {
            guideType = null;
        }
        if (Intrinsics.areEqual(guideType, "expected_construction_first_circle_task_normal_coin")) {
            this.LIZJ = coinPendantConfLIZIZ;
            ((AbsCommonExtendUIHandler) this.LIZIZ.getValue()).LIZJ = true;
            C04CE.LIZIZ.eventHelper().LJIIIIZZ();
            return;
        }
        this.LIZJ = null;
    }
}
