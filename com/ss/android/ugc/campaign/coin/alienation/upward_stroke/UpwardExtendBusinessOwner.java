package com.ss.android.ugc.campaign.coin.alienation.upward_stroke;

import X.AbstractC1019903s2;
import X.C04CE;
import X.C04CL;
import X.C1024103si;
import X.C1024903sq;
import X.C1028103tM;
import X.InterfaceC1030103tg;
import X.InterfaceC1032303u2;
import X.InterfaceC1033303uC;
import X.InterfaceC1034303uM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterPicture;
import com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUICreator;
import com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUIHandler;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class UpwardExtendBusinessOwner extends AbstractC1019903s2 implements InterfaceC1030103tg, InterfaceC1032303u2 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 519));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 518));
    public volatile CoinPendantConf LIZJ;

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "upward_stroke_extend";
    }

    @Override // X.InterfaceC1033303uC
    public final int LJ() {
        return 99994;
    }

    @Override // X.InterfaceC1030103tg
    public final void LJII(CoinPendantConf coinPendantConf) {
        Intrinsics.checkNotNullParameter(coinPendantConf, "coinPendantConf");
    }

    @Override // X.InterfaceC1033303uC
    public final int priority() {
        return 100001;
    }

    @Override // X.AbstractC1019903s2
    public final CoinPendantConf LJIIL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1032303u2
    public final boolean LIZIZ() {
        if (this.LIZJ != null) {
            return true;
        }
        return false;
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
        CampaignLogger.INSTANCE.i("UpwardExtendBusinessOwner", "finishOwner");
        if (this.LIZJ != null) {
            this.LIZJ = null;
            C1028103tM.LIZIZ(this);
        }
    }

    @Override // X.InterfaceC1033303uC
    public final void LJIIJ(CoinPendantConf coinResponseOrigin, boolean z) {
        Integer animationType;
        CoinPendantConfBubble bubble;
        InterfaceC1033303uC interfaceC1033303uCLIZ;
        Intrinsics.checkNotNullParameter(coinResponseOrigin, "coinResponseOrigin");
        if (C1024903sq.LIZ(coinResponseOrigin) && (animationType = coinResponseOrigin.getAnimationType()) != null) {
            if ((animationType.intValue() == 6 || animationType.intValue() == 7 || animationType.intValue() == 10) && C1024103si.LIZ(coinResponseOrigin) && coinResponseOrigin.getBubble() != null) {
                if (coinResponseOrigin.getCenterPicture() == null) {
                    this.LIZJ = coinResponseOrigin;
                    ((AbsCommonExtendUIHandler) this.LIZIZ.getValue()).LIZJ = true;
                    C04CE.LIZIZ.eventHelper().LJIIIIZZ();
                    return;
                }
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("toShowPictureAnimation coinPendantConf:");
                sb.append(coinResponseOrigin);
                campaignLogger.i("UpwardExtendBusinessOwner", StringBuilderCache.release(sb));
                CoinPendantConfCenterPicture centerPicture = coinResponseOrigin.getCenterPicture();
                if (centerPicture == null || (bubble = coinResponseOrigin.getBubble()) == null || (interfaceC1033303uCLIZ = C1028103tM.LIZ(250000)) == null) {
                    return;
                }
                interfaceC1033303uCLIZ.LJIIJ(new CoinPendantConf(4, centerPicture, null, bubble, coinResponseOrigin.getAmount(), null, null, coinResponseOrigin.getNextAction(), null, null, null, null, null, false, null, null, null, null, null, null, null, true, ""), true);
            }
        }
    }
}
