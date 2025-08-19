package com.bytedance.locallife.poi.poidetail.container.plugin.perf;

import X.C1906380zbF;
import Y.AObserverS261S0100000_31;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PoiPerfGoodsDetailPredecodePlugin extends PoiDetailBizContainerPlugin {
    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJ().LJJJJZI(1, "poi_detail_fmp_complete").observeForever(new AObserverS261S0100000_31(this, 20));
    }
}
