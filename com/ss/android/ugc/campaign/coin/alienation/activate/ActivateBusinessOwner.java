package com.ss.android.ugc.campaign.coin.alienation.activate;

import X.C04CL;
import X.C1024103si;
import X.C1028103tM;
import X.C1029003tV;
import X.C1033403uD;
import X.C537801wT;
import X.InterfaceC1032503u4;
import X.InterfaceC1033303uC;
import X.InterfaceC1034303uM;
import Y.ACallableS389S0100000_1;
import bolts.Task;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.pendant.CoinTempStateManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ActivateBusinessOwner implements InterfaceC1033303uC, InterfaceC1032503u4 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 446));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(906));
    public CoinPendantConf LIZJ;

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "not_activate";
    }

    @Override // X.InterfaceC1033303uC
    public final int LJ() {
        return 99997;
    }

    @Override // X.InterfaceC1033303uC
    public final CoinPendantConf LJFF() {
        return null;
    }

    @Override // X.InterfaceC1033303uC
    public final void LJIIJ(CoinPendantConf coinResponseOrigin, boolean z) {
        Intrinsics.checkNotNullParameter(coinResponseOrigin, "coinResponseOrigin");
    }

    @Override // X.InterfaceC1033303uC
    public final int priority() {
        return 999;
    }

    @Override // X.InterfaceC1033303uC
    public final InterfaceC1034303uM LIZLLL() {
        return (C1029003tV) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final boolean LJI() {
        CoinPendantConf coinPendantConf = this.LIZJ;
        if (coinPendantConf != null && coinPendantConf.getPendantCapsule() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1033303uC
    public final C04CL LJIIIIZZ() {
        return (ActivateUIHandler) this.LIZ.getValue();
    }

    public final void LIZIZ(boolean z) {
        if (this.LIZJ != null) {
            this.LIZJ = null;
            C1028103tM.LIZIZ(this);
        } else if (z) {
            C1028103tM.LIZIZ(this);
        }
        CoinTempStateManager.LIZ = false;
    }

    @Override // X.InterfaceC1032503u4
    public final void LJIIIZ(C1033403uD coinResponse) {
        Intrinsics.checkNotNullParameter(coinResponse, "coinResponse");
        if (!C1024103si.LIZ(coinResponse.LIZ().LIZIZ())) {
            return;
        }
        ALambdaS526S0200000_1 aLambdaS526S0200000_1 = new ALambdaS526S0200000_1(this, coinResponse, 49);
        if (C537801wT.LIZ()) {
            Task.callInBackground(new ACallableS389S0100000_1(aLambdaS526S0200000_1, 27));
        } else {
            aLambdaS526S0200000_1.invoke();
        }
    }
}
