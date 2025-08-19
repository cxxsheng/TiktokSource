package com.bytedance.locallife.host.poi.plugin.poi;

import X.C03IZ;
import X.C1906380zbF;
import com.bytedance.locallife.host.poi.plugin.poi.preload.PoiPreloadManager;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiPerfSmartPredictionPlugin extends PoiDetailBizContainerPlugin {
    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJ().LJJIII().observeForever(new C03IZ(new ALambdaS921S0100000_37(this, 251)));
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        PoiPreloadManager.LJIIJJI().LJI(LJIJJLI());
    }
}
