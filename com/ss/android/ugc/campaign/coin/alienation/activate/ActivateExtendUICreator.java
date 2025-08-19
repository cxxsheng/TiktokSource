package com.ss.android.ugc.campaign.coin.alienation.activate;

import X.C1036003ud;
import Y.AConsumerS89S0100000_1;
import android.view.View;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUICreator;
import com.ss.android.ugc.campaign.coin.manager.CoinRemoteServer;
import kotlin.jvm.internal.ALambdaS10S0000100_1;
import kotlin.jvm.internal.ALambdaS30S0100100_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ActivateExtendUICreator extends AbsCommonExtendUICreator {
    public final ActivateExtendBusinessOwner LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivateExtendUICreator(ActivateExtendBusinessOwner owner) {
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZIZ = owner;
    }

    @Override // com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUICreator
    public final void LJIIIIZZ(View view) {
        String extra;
        long jCurrentTimeMillis = System.currentTimeMillis();
        CoinRemoteServer.LIZ("pendant").subscribe(new AConsumerS89S0100000_1(new ALambdaS30S0100100_1(this, jCurrentTimeMillis, 4), 29), new AConsumerS89S0100000_1(new ALambdaS10S0000100_1(jCurrentTimeMillis, 9), 29));
        CoinPendantConf coinPendantConf = this.LIZIZ.LIZJ;
        if (coinPendantConf != null) {
            extra = coinPendantConf.getExtra();
        } else {
            extra = null;
        }
        C1036003ud.LIZ(extra);
    }
}
