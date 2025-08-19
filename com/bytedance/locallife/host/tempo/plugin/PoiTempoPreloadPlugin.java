package com.bytedance.locallife.host.tempo.plugin;

import X.C1906380zbF;
import X.C868103Kq;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PoiTempoPreloadPlugin extends PoiDetailBizContainerPlugin {
    public static boolean d;

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJI().g.LJJJJZI(1, "poi_detail_fmp_complete").observeForever(new C868103Kq(AFLambdaS389S0000000_31.get$arr$(42)));
    }
}
