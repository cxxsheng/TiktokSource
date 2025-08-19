package com.ss.android.ugc.campaign.coin.alienation.activate;

import X.C04CE;
import X.C1036003ud;
import X.C1107940epR;
import X.InterfaceC1028803tT;
import Y.AConsumerS89S0100000_1;
import android.view.View;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUIHandler;
import com.ss.android.ugc.campaign.coin.manager.CoinRemoteServer;
import kotlin.jvm.internal.ALambdaS10S0000100_1;
import kotlin.jvm.internal.ALambdaS30S0100100_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ActivateExtendUIHandler extends AbsCommonExtendUIHandler {
    public final ActivateExtendBusinessOwner LJII;

    @Override // com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUIHandler
    public final void LJI() {
        C1107940epR.LIZIZ.notifyShowGuideConf(this.LJII.LIZJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivateExtendUIHandler(ActivateExtendBusinessOwner owner) {
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LJII = owner;
    }

    @Override // com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUIHandler, X.C04CL
    public final boolean interceptPendantClick(View view) {
        String extra;
        if (this.LJ) {
            InterfaceC1028803tT interfaceC1028803tTEventHelper = C04CE.LIZIZ.eventHelper();
            this.LJII.getClass();
            interfaceC1028803tTEventHelper.LJFF(99998, false, false);
            long jCurrentTimeMillis = System.currentTimeMillis();
            CoinRemoteServer.LIZ("pendant").subscribe(new AConsumerS89S0100000_1(new ALambdaS30S0100100_1(this, jCurrentTimeMillis, 5), 30), new AConsumerS89S0100000_1(new ALambdaS10S0000100_1(jCurrentTimeMillis, 10), 30));
            CoinPendantConf coinPendantConf = this.LJII.LIZJ;
            if (coinPendantConf != null) {
                extra = coinPendantConf.getExtra();
            } else {
                extra = null;
            }
            C1036003ud.LIZ(extra);
            return true;
        }
        return false;
    }
}
