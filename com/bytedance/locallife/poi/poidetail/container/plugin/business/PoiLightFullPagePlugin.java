package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.C1906380zbF;
import com.bytedance.locallife.poi.newdetail.PoiDetailNewPageManager;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PoiLightFullPagePlugin extends PoiDetailBizContainerPlugin {
    public boolean d;

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        if (!this.d) {
            PoiDetailNewPageManager.LIZIZ = false;
            PoiDetailNewPageManager.LIZJ = false;
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        boolean z = PoiDetailNewPageManager.LIZIZ;
        this.d = z;
        if (!z) {
            PoiDetailNewPageManager.LIZIZ = true;
            PoiDetailNewPageManager.LIZJ = true;
        }
    }
}
