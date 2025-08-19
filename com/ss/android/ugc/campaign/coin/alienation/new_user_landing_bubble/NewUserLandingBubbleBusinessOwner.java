package com.ss.android.ugc.campaign.coin.alienation.new_user_landing_bubble;

import X.C04CE;
import X.C04CL;
import X.C1024103si;
import X.InterfaceC1028803tT;
import X.InterfaceC1033303uC;
import X.InterfaceC1034303uM;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NewUserLandingBubbleBusinessOwner implements InterfaceC1033303uC {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 496));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 497));
    public volatile CoinPendantConf LIZJ;

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "new_user_landing_bubble";
    }

    @Override // X.InterfaceC1033303uC
    public final int LJ() {
        return 12;
    }

    @Override // X.InterfaceC1033303uC
    public final CoinPendantConf LJFF() {
        return null;
    }

    @Override // X.InterfaceC1033303uC
    public final int priority() {
        return 1200000;
    }

    @Override // X.InterfaceC1033303uC
    public final InterfaceC1034303uM LIZLLL() {
        return (NewUserLandingBubbleUICreator) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final C04CL LJIIIIZZ() {
        return (NewUserLandingBubbleUIHandler) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final boolean LJI() {
        Integer animationType;
        CoinPendantConf coinPendantConf = this.LIZJ;
        if (Intrinsics.areEqual(C04CE.LIZIZ.getPendantFoldState(), "0") && coinPendantConf != null && (animationType = coinPendantConf.getAnimationType()) != null && animationType.intValue() == 12) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1033303uC
    public final void LJIIJ(CoinPendantConf coinResponseOrigin, boolean z) {
        Intrinsics.checkNotNullParameter(coinResponseOrigin, "coinResponseOrigin");
        Integer animationType = coinResponseOrigin.getAnimationType();
        if (animationType != null && animationType.intValue() == 12 && C1024103si.LIZ(coinResponseOrigin)) {
            this.LIZJ = coinResponseOrigin;
            ((NewUserLandingBubbleUIHandler) this.LIZIZ.getValue()).LIZJ = true;
            InterfaceC1028803tT interfaceC1028803tTEventHelper = C04CE.LIZIZ.eventHelper();
            animationType.intValue();
            interfaceC1028803tTEventHelper.LJIIIIZZ();
        }
    }
}
