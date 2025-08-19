package com.bytedance.locallife.poi.poidetail.container.plugin.monitor;

import androidx.lifecycle.Observer;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;

/* loaded from: classes26.dex */
public final class PoiMonitorSmallImagePlugin extends PoiDetailBizContainerPlugin {
    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin, com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        LJI().g.LJJJJZI(1, "poi_detail_fmp_complete").observeForever(new Observer() { // from class: X.0omM
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HostServiceUtilsKt.LJJJJ().LJIIL();
            }
        });
    }
}
