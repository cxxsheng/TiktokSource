package com.ss.android.ugc.campaign.api.coin.fusion;

import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FusionNewCoinServiceDowngradeImpl implements IFusionNewCoinServiceApi {
    @Override // com.ss.android.ugc.campaign.api.coin.fusion.IFusionNewCoinServiceApi
    public void updatePendant(CoinPendantConf coinPendantConf, String scene) {
        Intrinsics.checkNotNullParameter(coinPendantConf, "coinPendantConf");
        Intrinsics.checkNotNullParameter(scene, "scene");
    }
}
