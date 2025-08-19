package com.bytedance.locallife.poi.poidetail.comment.plugin;

import Y.AObserverS267S0100000_37;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;

/* loaded from: classes32.dex */
public final class PoiBusinessUgcSameUserRequestErrorHandlerPlugin extends PoiDetailBizContainerPlugin {
    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin, com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        LJI().g.LJJIJIIJI().observeForever(new AObserverS267S0100000_37(this, 129));
    }
}
