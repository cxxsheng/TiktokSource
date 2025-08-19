package com.ss.android.ugc.campaign.coin.alienation.normal_coin;

import X.C04CE;
import X.C04CL;
import X.C1024103si;
import X.InterfaceC1033303uC;
import X.InterfaceC1034303uM;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.vivo.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class OldUserBackBusinessOwner implements InterfaceC1033303uC {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 505));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, BuildConfig.VERSION_CODE));
    public volatile CoinPendantConf LIZJ;

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "old_user_back";
    }

    @Override // X.InterfaceC1033303uC
    public final int LJ() {
        return 1;
    }

    @Override // X.InterfaceC1033303uC
    public final CoinPendantConf LJFF() {
        return null;
    }

    @Override // X.InterfaceC1033303uC
    public final int priority() {
        return 500000;
    }

    @Override // X.InterfaceC1033303uC
    public final InterfaceC1034303uM LIZLLL() {
        return (OldUserBackUICreator) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final C04CL LJIIIIZZ() {
        return (OldUserBackUIHandler) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final boolean LJI() {
        Integer animationType;
        CoinPendantConf coinPendantConf = this.LIZJ;
        if (Intrinsics.areEqual(C04CE.LIZIZ.getPendantFoldState(), "0") && coinPendantConf != null && (animationType = coinPendantConf.getAnimationType()) != null && animationType.intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1033303uC
    public final void LJIIJ(CoinPendantConf coinResponseOrigin, boolean z) {
        Intrinsics.checkNotNullParameter(coinResponseOrigin, "coinResponseOrigin");
        Integer animationType = coinResponseOrigin.getAnimationType();
        if (animationType != null && 1 == animationType.intValue() && C1024103si.LIZ(coinResponseOrigin)) {
            this.LIZJ = coinResponseOrigin;
            ((OldUserBackUIHandler) this.LIZIZ.getValue()).LIZIZ = true;
            C04CE.LIZIZ.eventHelper().LJIIIIZZ();
        }
    }
}
