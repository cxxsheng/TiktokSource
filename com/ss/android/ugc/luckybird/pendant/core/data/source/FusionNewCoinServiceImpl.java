package com.ss.android.ugc.luckybird.pendant.core.data.source;

import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.fusion.IFusionNewCoinServiceApi;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.luckybird.pendant.core.data.parser.FusionCoinExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FusionNewCoinServiceImpl implements IFusionNewCoinServiceApi {
    public static volatile FusionNewCoinServiceImpl LIZ;

    public static FusionNewCoinServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (FusionNewCoinServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FusionNewCoinServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionNewCoinServiceApi
    public final void updatePendant(CoinPendantConf coinPendantConf, String str) {
        Intrinsics.checkNotNullParameter(coinPendantConf, "coinPendantConf");
        LuckyBirdServiceImpl.LIZ().LJIIZILJ("douyin_assistant", FusionCoinExtensionsKt.LIZJ(coinPendantConf, 0, 0L), null);
    }
}
