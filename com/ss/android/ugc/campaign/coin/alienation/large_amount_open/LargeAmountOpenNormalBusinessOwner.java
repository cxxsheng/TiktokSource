package com.ss.android.ugc.campaign.coin.alienation.large_amount_open;

import X.C04CL;
import X.C1028103tM;
import X.InterfaceC1030103tg;
import X.InterfaceC1033303uC;
import X.InterfaceC1034303uM;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LargeAmountOpenNormalBusinessOwner implements InterfaceC1033303uC, InterfaceC1030103tg {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 483));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 482));
    public volatile CoinPendantConf LIZJ;

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "large_amount_open_task_normal";
    }

    @Override // X.InterfaceC1033303uC
    public final int LJ() {
        return 99983;
    }

    @Override // X.InterfaceC1033303uC
    public final void LJIIJ(CoinPendantConf coinPendantConf, boolean z) {
        Intrinsics.checkNotNullParameter(coinPendantConf, "coinPendantConf");
    }

    @Override // X.InterfaceC1033303uC
    public final int priority() {
        return 9940000;
    }

    @Override // X.InterfaceC1033303uC
    public final CoinPendantConf LJFF() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1033303uC
    public final InterfaceC1034303uM LIZLLL() {
        return (LargeAmountOpenNormalUICreator) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final C04CL LJIIIIZZ() {
        return (LargeAmountOpenNormalUIHandler) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final boolean LJI() {
        if ((this.LIZJ != null && !LargeAmountOpenFilter.LIZ()) || this.LIZJ == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1030103tg
    public final void LJII(CoinPendantConf coinPendantConf) {
        Intrinsics.checkNotNullParameter(coinPendantConf, "coinPendantConf");
        if (!Intrinsics.areEqual(coinPendantConf.getGuideType(), "large_amount_open_task_normal")) {
            return;
        }
        this.LIZJ = coinPendantConf;
        ((LargeAmountOpenNormalUIHandler) this.LIZ.getValue()).LIZJ = true;
        C1028103tM.LIZIZ(this);
    }
}
