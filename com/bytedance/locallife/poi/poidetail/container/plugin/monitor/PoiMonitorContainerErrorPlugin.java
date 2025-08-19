package com.bytedance.locallife.poi.poidetail.container.plugin.monitor;

import Y.AObserverS267S0100000_37;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;

/* loaded from: classes32.dex */
public final class PoiMonitorContainerErrorPlugin extends PoiDetailBizContainerPlugin {
    public boolean d;

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin, com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        LJ().LJJIJIIJI().observeForever(new AObserverS267S0100000_37(this, 156));
        LJI().g.LJJIFFI().observeForever(new AObserverS267S0100000_37(this, 157));
    }
}
