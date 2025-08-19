package com.ss.android.ugc.campaign.coin.alienation.pendant_satisfaction_collect;

import X.C04CL;
import X.InterfaceC1033303uC;
import X.InterfaceC1034303uM;
import X.RunnableC1021103sE;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.alienation.pendant_satisfaction_collect.PendantSatisfactionCollectBusinessOwner;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PendantSatisfactionCollectBusinessOwner implements InterfaceC1033303uC {
    public volatile CoinPendantConf LIZJ;
    public volatile boolean LIZLLL;
    public volatile int LJFF;
    public volatile boolean LJI;
    public volatile boolean LJII;
    public final TransmitHandler LJIIIZ;
    public final RunnableC1021103sE LJIIJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 512));
    public volatile long LJ = -1;
    public final Keva LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("dy_pendant_satisfaction_collect", 1);

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "pendant_satisfaction_collect_bubble";
    }

    @Override // X.InterfaceC1033303uC
    public final int LJ() {
        return 22;
    }

    @Override // X.InterfaceC1033303uC
    public final CoinPendantConf LJFF() {
        return null;
    }

    @Override // X.InterfaceC1033303uC
    public final int priority() {
        return 199999;
    }

    @Override // X.InterfaceC1033303uC
    public final InterfaceC1034303uM LIZLLL() {
        return (PendantSatisfactionCollectUICreator) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final C04CL LJIIIIZZ() {
        return (PendantSatisfactionCollectUIHandler) this.LIZIZ.getValue();
    }

    public final void LIZIZ() {
        if (this.LJI) {
            CampaignLogger.INSTANCE.i("PendantSatisfactionCollectBusinessOwner", "removeShowBubbleRunnable");
            QmiHandler.removeCallbacks2(this.LJIIIZ, this.LJIIJ);
            this.LJI = false;
        }
    }

    @Override // X.InterfaceC1033303uC
    public final boolean LJI() {
        CoinPendantConf coinPendantConf;
        if (this.LJII && (coinPendantConf = this.LIZJ) != null && coinPendantConf.getQuestionnaire() != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.03sE] */
    public PendantSatisfactionCollectBusinessOwner() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PendantSatisfactionCollectBusinessOwner_<init>_handler");
        this.LJIIIZ = transmitHandler;
        this.LJIIJ = new Runnable() { // from class: X.03sE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJII = true;
                PendantSatisfactionCollectBusinessOwner pendantSatisfactionCollectBusinessOwner = this.a;
                pendantSatisfactionCollectBusinessOwner.getClass();
                C1028103tM.LIZIZ(pendantSatisfactionCollectBusinessOwner);
            }
        };
    }

    @Override // X.InterfaceC1033303uC
    public final void LJIIJ(CoinPendantConf coinPendantConf, boolean z) {
        Intrinsics.checkNotNullParameter(coinPendantConf, "coinPendantConf");
        if (coinPendantConf.getQuestionnaire() != null) {
            ((PendantSatisfactionCollectUIHandler) this.LIZIZ.getValue()).LIZJ = true;
            this.LIZJ = coinPendantConf;
        }
    }
}
