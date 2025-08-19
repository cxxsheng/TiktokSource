package com.ss.android.ugc.campaign.coin.alienation.common_capsule;

import X.C04CL;
import X.C1024103si;
import X.C1029203tX;
import X.C1029303tY;
import X.C1033403uD;
import X.InterfaceC1032503u4;
import X.InterfaceC1033303uC;
import X.InterfaceC1034303uM;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantCapsule;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommonCapsuleBusinessOwner implements InterfaceC1033303uC, InterfaceC1032503u4 {
    public CoinPendantCapsule LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 455));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(908));

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "common_capsule";
    }

    @Override // X.InterfaceC1033303uC
    public final CoinPendantConf LJFF() {
        return null;
    }

    @Override // X.InterfaceC1033303uC
    public final void LJIIJ(CoinPendantConf coinPendantConf, boolean z) {
        Intrinsics.checkNotNullParameter(coinPendantConf, "coinPendantConf");
    }

    @Override // X.InterfaceC1033303uC
    public final int priority() {
        return 150000;
    }

    @Override // X.InterfaceC1033303uC
    public final InterfaceC1034303uM LIZLLL() {
        return (C1029303tY) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final boolean LJI() {
        CoinPendantCapsule coinPendantCapsule = this.LIZ;
        if (coinPendantCapsule == null || !coinPendantCapsule.isValid()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1033303uC
    public final C04CL LJIIIIZZ() {
        return (C1029203tX) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1032503u4
    public final void LJIIIZ(C1033403uD coinTaskResponse) {
        CoinPendantCapsule pendantCommonCapsule;
        Intrinsics.checkNotNullParameter(coinTaskResponse, "coinTaskResponse");
        if (!C1024103si.LIZ(coinTaskResponse.LIZ().LIZIZ())) {
            return;
        }
        CoinPendantConf coinPendantConfLIZIZ = coinTaskResponse.LIZ().LIZIZ();
        if (coinPendantConfLIZIZ != null) {
            pendantCommonCapsule = coinPendantConfLIZIZ.getPendantCommonCapsule();
        } else {
            pendantCommonCapsule = null;
        }
        this.LIZ = pendantCommonCapsule;
        coinTaskResponse.LIZ().getClass();
    }
}
