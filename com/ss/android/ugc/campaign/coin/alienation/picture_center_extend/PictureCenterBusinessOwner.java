package com.ss.android.ugc.campaign.coin.alienation.picture_center_extend;

import X.C04CE;
import X.C04CL;
import X.C1024103si;
import X.InterfaceC1032303u2;
import X.InterfaceC1033303uC;
import X.InterfaceC1034303uM;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PictureCenterBusinessOwner implements InterfaceC1033303uC, InterfaceC1032303u2 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
    public volatile CoinPendantConf LIZJ;

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "picture_center_extend";
    }

    @Override // X.InterfaceC1033303uC
    public final int LJ() {
        return 4;
    }

    @Override // X.InterfaceC1033303uC
    public final CoinPendantConf LJFF() {
        return null;
    }

    @Override // X.InterfaceC1033303uC
    public final int priority() {
        return 250000;
    }

    @Override // X.InterfaceC1032303u2
    public final boolean LIZIZ() {
        CoinPendantConf coinPendantConf = this.LIZJ;
        if (coinPendantConf == null || !coinPendantConf.getAndroidSlideConfigBoolean()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1033303uC
    public final InterfaceC1034303uM LIZLLL() {
        return (PictureCenterUICreator) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final C04CL LJIIIIZZ() {
        return (PictureCenterUIHandler) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final boolean LJI() {
        Integer animationType;
        CoinPendantConf coinPendantConf = this.LIZJ;
        if (Intrinsics.areEqual(C04CE.LIZIZ.getPendantFoldState(), "0") && coinPendantConf != null && (animationType = coinPendantConf.getAnimationType()) != null && animationType.intValue() == 4) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1033303uC
    public final void LJIIJ(CoinPendantConf coinResponseOrigin, boolean z) {
        Intrinsics.checkNotNullParameter(coinResponseOrigin, "coinResponseOrigin");
        Integer animationType = coinResponseOrigin.getAnimationType();
        if (animationType != null && animationType.intValue() == 4 && C1024103si.LIZ(coinResponseOrigin)) {
            this.LIZJ = coinResponseOrigin;
            ((PictureCenterUIHandler) this.LIZIZ.getValue()).LIZJ = true;
            C04CE.LIZIZ.eventHelper().LJIIIIZZ();
        }
    }
}
