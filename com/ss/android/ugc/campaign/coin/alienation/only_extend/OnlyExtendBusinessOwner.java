package com.ss.android.ugc.campaign.coin.alienation.only_extend;

import X.C04CE;
import X.C04CL;
import X.C1020003s3;
import X.InterfaceC1033303uC;
import X.InterfaceC1034303uM;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class OnlyExtendBusinessOwner implements InterfaceC1033303uC {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 509));
    public volatile CoinPendantConf LIZJ;

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "only_extend";
    }

    @Override // X.InterfaceC1033303uC
    public final int LJ() {
        return 3;
    }

    @Override // X.InterfaceC1033303uC
    public final CoinPendantConf LJFF() {
        return null;
    }

    @Override // X.InterfaceC1033303uC
    public final int priority() {
        return 750000;
    }

    @Override // X.InterfaceC1033303uC
    public final InterfaceC1034303uM LIZLLL() {
        return (OnlyExtendUICreator) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final C04CL LJIIIIZZ() {
        return (OnlyExtendUIHandler) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final boolean LJI() {
        Integer animationType;
        CoinPendantConf coinPendantConf = this.LIZJ;
        if (Intrinsics.areEqual(C04CE.LIZIZ.getPendantFoldState(), "0") && coinPendantConf != null && (animationType = coinPendantConf.getAnimationType()) != null && animationType.intValue() == 3) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1033303uC
    public final void LJIIJ(CoinPendantConf coinResponseOrigin, boolean z) {
        Intrinsics.checkNotNullParameter(coinResponseOrigin, "coinResponseOrigin");
        Integer animationType = coinResponseOrigin.getAnimationType();
        if (C1020003s3.LIZIZ(coinResponseOrigin.getGuideType()) && animationType != null && animationType.intValue() == 3) {
            this.LIZJ = coinResponseOrigin;
            ((OnlyExtendUIHandler) this.LIZIZ.getValue()).LIZJ = true;
            C04CE.LIZIZ.eventHelper().LJIIIIZZ();
        }
    }
}
