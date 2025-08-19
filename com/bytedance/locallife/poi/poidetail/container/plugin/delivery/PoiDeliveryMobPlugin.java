package com.bytedance.locallife.poi.poidetail.container.plugin.delivery;

import Y.AObserverS261S0100000_31;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;

/* loaded from: classes26.dex */
public final class PoiDeliveryMobPlugin extends PoiDetailBizContainerPlugin {
    public boolean d;

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin, com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        LJ().LJJJJZI(1, "session_update").observeForever(new AObserverS261S0100000_31(this, 18));
    }
}
