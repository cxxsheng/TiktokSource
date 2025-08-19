package com.ss.android.ugc.campaign.coin.alienation.new_pendant_style;

import X.AbstractC1019903s2;
import X.C04CL;
import X.C1028103tM;
import X.C1033403uD;
import X.InterfaceC1032203u1;
import X.InterfaceC1032303u2;
import X.InterfaceC1032503u4;
import X.InterfaceC1034303uM;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NewPendantUIBusinessOwner extends AbstractC1019903s2 implements InterfaceC1032203u1, InterfaceC1032503u4, InterfaceC1032303u2 {
    public volatile CoinPendantConf LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 495));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 494));

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "new_pendant_style";
    }

    @Override // X.InterfaceC1033303uC
    public final int LJ() {
        return 16;
    }

    @Override // X.InterfaceC1033303uC
    public final int priority() {
        return 180000;
    }

    @Override // X.AbstractC1019903s2
    public final CoinPendantConf LJIIL() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1032303u2
    public final boolean LIZIZ() {
        return LJI();
    }

    @Override // X.InterfaceC1033303uC
    public final InterfaceC1034303uM LIZLLL() {
        return (NewPendantStyleUICreator) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final C04CL LJIIIIZZ() {
        return (NewPendantStyleUIHandler) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1032203u1
    public final void LIZJ() {
        if (LJI()) {
            ((NewPendantStyleUIHandler) this.LIZIZ.getValue()).LJIIIIZZ(this.LIZ);
        }
    }

    @Override // X.InterfaceC1033303uC
    public final boolean LJI() {
        Integer animationType;
        Integer animationType2;
        CoinPendantConf coinPendantConf = this.LIZ;
        if (coinPendantConf != null && (animationType2 = coinPendantConf.getAnimationType()) != null && animationType2.intValue() == 20) {
            return true;
        }
        CoinPendantConf coinPendantConf2 = this.LIZ;
        if (coinPendantConf2 != null && (animationType = coinPendantConf2.getAnimationType()) != null && animationType.intValue() == 21) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1019903s2
    public final void LJIIJJI(boolean z) {
        C1028103tM.LIZIZ(this);
    }

    @Override // X.InterfaceC1032503u4
    public final void LJIIIZ(C1033403uD coinTaskResponse) {
        CoinPendantConf coinPendantConfLIZIZ;
        Integer animationType;
        Integer numLIZJ;
        Intrinsics.checkNotNullParameter(coinTaskResponse, "coinTaskResponse");
        if (LJI() && (coinPendantConfLIZIZ = coinTaskResponse.LIZ().LIZIZ()) != null && (animationType = coinPendantConfLIZIZ.getAnimationType()) != null && animationType.intValue() == 0 && (numLIZJ = coinTaskResponse.LIZ().LIZJ()) != null && numLIZJ.intValue() > 0) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS526S0200000_1(this, coinTaskResponse, 56));
        }
    }

    @Override // X.InterfaceC1033303uC
    public final void LJIIJ(CoinPendantConf coinPendantConf, boolean z) {
        Integer animationType;
        Intrinsics.checkNotNullParameter(coinPendantConf, "coinPendantConf");
        Integer animationType2 = coinPendantConf.getAnimationType();
        if ((animationType2 != null && animationType2.intValue() == 20) || ((animationType = coinPendantConf.getAnimationType()) != null && animationType.intValue() == 21)) {
            this.LIZ = coinPendantConf;
        } else {
            if (!z) {
                return;
            }
            this.LIZ = null;
        }
    }
}
