package com.ss.android.ugc.campaign.coin.alienation.net_animation_remind;

import X.C04CE;
import X.C04CL;
import X.C0LZ6;
import X.C1022303sQ;
import X.C1024103si;
import X.C1028103tM;
import X.InterfaceC1028803tT;
import X.InterfaceC1032303u2;
import X.InterfaceC1033303uC;
import X.InterfaceC1034303uM;
import X.InterfaceC964103j2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfNextAction;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class NetAnimationBusinessOwner implements InterfaceC1033303uC, InterfaceC964103j2, InterfaceC1032303u2 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 485));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 484));
    public volatile CoinPendantConf LIZJ;
    public volatile boolean LIZLLL;

    @Override // X.InterfaceC1033303uC
    public String LIZ() {
        return "net_animation_remind";
    }

    @Override // X.InterfaceC964103j2
    public boolean LIZJ() {
        return this instanceof C1022303sQ;
    }

    @Override // X.InterfaceC1033303uC
    public int LJ() {
        return 9;
    }

    @Override // X.InterfaceC1033303uC
    public final CoinPendantConf LJFF() {
        return null;
    }

    public long LJIIL() {
        return 1350L;
    }

    @Override // X.InterfaceC1033303uC
    public int priority() {
        return 790000;
    }

    public CoinPendantConf LJIIJJI() {
        return this.LIZJ;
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
        return (NetAnimationRemindUICreator) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final C04CL LJIIIIZZ() {
        return (NetAnimationRemindUIHandler) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public boolean LJI() {
        Integer animationType;
        CoinPendantConf coinPendantConfLJIIJJI = LJIIJJI();
        if (coinPendantConfLJIIJJI != null && (animationType = coinPendantConfLJIIJJI.getAnimationType()) != null && animationType.intValue() == 9) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1033303uC
    public void LJIIJ(CoinPendantConf coinResponseOrigin, boolean z) {
        boolean z2;
        Integer animationType;
        Intrinsics.checkNotNullParameter(coinResponseOrigin, "coinResponseOrigin");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("taskResponse coinResponse:");
        sb.append(coinResponseOrigin);
        campaignLogger.i("NetAnimationBusinessOwner", StringBuilderCache.release(sb));
        if (!C1024103si.LIZ(coinResponseOrigin)) {
            return;
        }
        CoinPendantConf coinPendantConfLJIIJJI = LJIIJJI();
        boolean z3 = false;
        if (coinPendantConfLJIIJJI != null && (animationType = coinPendantConfLJIIJJI.getAnimationType()) != null && animationType.intValue() == 9) {
            z2 = true;
        } else {
            z2 = false;
        }
        Integer animationType2 = coinResponseOrigin.getAnimationType();
        if (animationType2 != null && animationType2.intValue() == 9) {
            z3 = true;
            InterfaceC1028803tT interfaceC1028803tTEventHelper = C04CE.LIZIZ.eventHelper();
            LJ();
            interfaceC1028803tTEventHelper.LJIIIIZZ();
        }
        if (z2 && !z3 && this.LIZLLL) {
            campaignLogger.i("NetAnimationBusinessOwner", "now data is use by force, return");
            return;
        }
        this.LIZJ = coinResponseOrigin;
        ((NetAnimationRemindUIHandler) this.LIZIZ.getValue()).LIZIZ = true;
        this.LIZLLL = z;
    }

    public void LJIIIZ(boolean z, boolean z2) {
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
        campaignLogger.i("NetAnimationBusinessOwner", StringBuilderCache.release(sb));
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
