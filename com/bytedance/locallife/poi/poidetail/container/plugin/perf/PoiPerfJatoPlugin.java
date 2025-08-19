package com.bytedance.locallife.poi.poidetail.container.plugin.perf;

import X.C1906380zbF;
import X.C1908520zeh;
import X.InterfaceC1908010zds;
import androidx.lifecycle.Observer;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiPerfJatoPlugin extends PoiDetailBizContainerPlugin {
    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin, com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        LJI().g.LJJJJZI(1, "poi_detail_fmp_complete").observeForever(new Observer() { // from class: X.0zdr
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HostServiceUtilsKt.LJJIII().LIZLLL("GCBLOCK_POIDETAIL_TAG");
            }
        });
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin
    public final void LJJIII(C1908520zeh data) {
        Intrinsics.checkNotNullParameter(data, "data");
        HostServiceUtilsKt.LJJIII().LIZJ(2000L);
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        InterfaceC1908010zds interfaceC1908010zdsLJJIII = HostServiceUtilsKt.LJJIII();
        interfaceC1908010zdsLJJIII.LJI();
        interfaceC1908010zdsLJJIII.LJFF();
        interfaceC1908010zdsLJJIII.LIZLLL("GCBLOCK_POIDETAIL_TAG");
    }
}
