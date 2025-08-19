package com.ss.android.ugc.campaign.coin.alienation.first_cycle;

import X.C04CL;
import X.C1033403uD;
import X.C537801wT;
import X.InterfaceC1032503u4;
import X.InterfaceC1033303uC;
import X.InterfaceC1034303uM;
import Y.ACallableS389S0100000_1;
import bolts.Task;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FirstCycleVideoExperienceBusinessOwner implements InterfaceC1033303uC, InterfaceC1032503u4 {
    public volatile CoinPendantConf LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 470));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 469));

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "first_cycle_watch_video_experience";
    }

    @Override // X.InterfaceC1033303uC
    public final int LJ() {
        return 99991;
    }

    @Override // X.InterfaceC1033303uC
    public final CoinPendantConf LJFF() {
        return null;
    }

    @Override // X.InterfaceC1033303uC
    public final void LJIIJ(CoinPendantConf coinPendantConf, boolean z) {
        Intrinsics.checkNotNullParameter(coinPendantConf, "coinPendantConf");
    }

    @Override // X.InterfaceC1033303uC
    public final int priority() {
        return 95000;
    }

    @Override // X.InterfaceC1033303uC
    public final boolean LJI() {
        if (this.LIZ != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1033303uC
    public final C04CL LJIIIIZZ() {
        return LIZIZ();
    }

    public final FirstCycleVideoExperienceUIHandler LIZIZ() {
        return (FirstCycleVideoExperienceUIHandler) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final InterfaceC1034303uM LIZLLL() {
        return (FirstCycleVideoExperienceUICreator) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC1032503u4
    public final void LJIIIZ(C1033403uD coinTaskResponse) {
        int iHashCode;
        long jLongValue;
        Intrinsics.checkNotNullParameter(coinTaskResponse, "coinTaskResponse");
        CoinPendantConf coinPendantConfLIZIZ = coinTaskResponse.LIZ().LIZIZ();
        if (coinPendantConfLIZIZ != null) {
            String guideType = coinPendantConfLIZIZ.getGuideType();
            boolean z = true;
            if (guideType != null && ((iHashCode = guideType.hashCode()) == -1706659348 ? guideType.equals("expected_construction_first_circle_task_capsule") : iHashCode == 586801078 ? guideType.equals("expected_construction_first_circle_task_end_refresh") : !(iHashCode != 1232163982 || !guideType.equals("expected_construction_first_circle_task_count")))) {
                this.LIZ = coinPendantConfLIZIZ;
                final FirstCycleVideoExperienceUIHandler firstCycleVideoExperienceUIHandlerLIZIZ = LIZIZ();
                Long lLJFF = coinTaskResponse.LIZ().LJFF();
                if (lLJFF != null) {
                    jLongValue = lLJFF.longValue();
                } else {
                    jLongValue = 0;
                }
                firstCycleVideoExperienceUIHandlerLIZIZ.LIZIZ = coinPendantConfLIZIZ;
                if (coinPendantConfLIZIZ == null || coinPendantConfLIZIZ.getBubble() == null) {
                    z = false;
                }
                firstCycleVideoExperienceUIHandlerLIZIZ.LIZLLL = z;
                firstCycleVideoExperienceUIHandlerLIZIZ.LIZJ = jLongValue;
                C537801wT.LIZIZ(new Runnable() { // from class: X.03sv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        firstCycleVideoExperienceUIHandlerLIZIZ.LJII().LIZIZ = 0.0f;
                    }
                });
                if (firstCycleVideoExperienceUIHandlerLIZIZ.LJ) {
                    Task.callInBackground(new ACallableS389S0100000_1(firstCycleVideoExperienceUIHandlerLIZIZ, 30));
                    return;
                }
                return;
            }
        }
        this.LIZ = null;
        CampaignLogger.INSTANCE.i("FirstCycleVideoExperienceBusinessOwner", "currentCoinTaskResponse set null");
    }
}
