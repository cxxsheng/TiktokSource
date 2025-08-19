package com.ss.android.ugc.campaign.coin.alienation.coin_animation_remind;

import X.C04CE;
import X.C04CL;
import X.C0LZ6;
import X.C1024103si;
import X.C1028103tM;
import X.InterfaceC1032303u2;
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
public final class CoinAnimationBusinessOwner implements InterfaceC1033303uC, InterfaceC1032303u2 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 450));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 449));
    public volatile CoinPendantConf LIZJ;
    public volatile boolean LIZLLL;

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "coin_animation_remind";
    }

    @Override // X.InterfaceC1033303uC
    public final int LJ() {
        return 5;
    }

    @Override // X.InterfaceC1033303uC
    public final CoinPendantConf LJFF() {
        return null;
    }

    @Override // X.InterfaceC1033303uC
    public final int priority() {
        return 800000;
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
        return (CoinAnimationRemindUICreator) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final C04CL LJIIIIZZ() {
        return (CoinAnimationRemindUIHandler) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final boolean LJI() {
        Integer animationType;
        CoinPendantConf coinPendantConf = this.LIZJ;
        if (coinPendantConf != null && (animationType = coinPendantConf.getAnimationType()) != null && animationType.intValue() == 5) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1033303uC
    public final void LJIIJ(CoinPendantConf coinResponse, boolean z) {
        boolean z2;
        Integer animationType;
        Intrinsics.checkNotNullParameter(coinResponse, "coinResponse");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("taskResponse coinResponse:");
        sb.append(coinResponse);
        campaignLogger.i("CoinAnimationBusinessOwner", StringBuilderCache.release(sb));
        if (!C1024103si.LIZ(coinResponse)) {
            return;
        }
        CoinPendantConf coinPendantConf = this.LIZJ;
        boolean z3 = false;
        if (coinPendantConf != null && (animationType = coinPendantConf.getAnimationType()) != null && animationType.intValue() == 5) {
            z2 = true;
        } else {
            z2 = false;
        }
        Integer animationType2 = coinResponse.getAnimationType();
        if (animationType2 != null && animationType2.intValue() == 5) {
            z3 = true;
            C04CE.LIZIZ.eventHelper().LJIIIIZZ();
        }
        if (z2 && !z3 && this.LIZLLL) {
            campaignLogger.i("CoinAnimationBusinessOwner", "now data is use by force, return");
            return;
        }
        this.LIZJ = coinResponse;
        ((CoinAnimationRemindUIHandler) this.LIZIZ.getValue()).LIZIZ = true;
        this.LIZLLL = z;
    }

    public final void LIZJ(boolean z, boolean z2) {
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
        campaignLogger.i("CoinAnimationBusinessOwner", StringBuilderCache.release(sb));
        this.LIZLLL = false;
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
