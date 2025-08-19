package com.ss.android.ugc.campaign.coin.alienation.node_remind;

import X.C04CE;
import X.C04CL;
import X.C0LZ6;
import X.C1024103si;
import X.C1028103tM;
import X.InterfaceC1033303uC;
import X.InterfaceC1034303uM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfNextAction;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NodeAnimationRemindBusinessOwner implements InterfaceC1033303uC {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 499));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 498));
    public volatile CoinPendantConf LIZJ;

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "node_animation_remind";
    }

    @Override // X.InterfaceC1033303uC
    public final int LJ() {
        return 2;
    }

    @Override // X.InterfaceC1033303uC
    public final CoinPendantConf LJFF() {
        return null;
    }

    @Override // X.InterfaceC1033303uC
    public final int priority() {
        return 1000000;
    }

    @Override // X.InterfaceC1033303uC
    public final InterfaceC1034303uM LIZLLL() {
        return (NodeAnimationRemindUICreator) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final C04CL LJIIIIZZ() {
        return (NodeAnimationRemindUIHandler) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final boolean LJI() {
        Integer animationType;
        CoinPendantConf coinPendantConf = this.LIZJ;
        if (coinPendantConf != null && (animationType = coinPendantConf.getAnimationType()) != null && animationType.intValue() == 2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1033303uC
    public final void LJIIJ(CoinPendantConf coinResponseOrigin, boolean z) {
        Intrinsics.checkNotNullParameter(coinResponseOrigin, "coinResponseOrigin");
        Integer animationType = coinResponseOrigin.getAnimationType();
        if (animationType != null && animationType.intValue() == 2 && C1024103si.LIZ(coinResponseOrigin)) {
            this.LIZJ = coinResponseOrigin;
            ((NodeAnimationRemindUIHandler) this.LIZIZ.getValue()).LIZIZ = true;
            C04CE.LIZIZ.eventHelper().LJIIIIZZ();
        }
    }

    public final void LIZIZ(boolean z, boolean z2) {
        boolean z3;
        CoinPendantConfNextAction nextAction;
        Integer actionType;
        String dialogSchema;
        InterfaceC1033303uC interfaceC1033303uCLIZ;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishOwner currentCoinTaskResponse is null = ");
        if (this.LIZJ == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        sb.append(z3);
        sb.append(" endSuccess:");
        sb.append(z);
        sb.append(" endFailByEdge:");
        sb.append(z2);
        campaignLogger.i("NodeAnimationRemindBusinessOwner", StringBuilderCache.release(sb));
        if (this.LIZJ != null) {
            CoinPendantConf coinPendantConf = this.LIZJ;
            if (coinPendantConf != null && (nextAction = coinPendantConf.getNextAction()) != null && (actionType = nextAction.getActionType()) != null) {
                if (actionType.intValue() == 1) {
                    if (z && (interfaceC1033303uCLIZ = C1028103tM.LIZ(750000)) != null) {
                        interfaceC1033303uCLIZ.LJIIJ(new CoinPendantConf(3, null, null, nextAction.getBubble(), null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, false, ""), false);
                    }
                } else if (actionType.intValue() == 2 && ((z || z2) && (dialogSchema = nextAction.getDialogSchema()) != null)) {
                    C0LZ6.LIZ(dialogSchema);
                }
            }
            this.LIZJ = null;
            C1028103tM.LIZIZ(this);
        }
    }
}
