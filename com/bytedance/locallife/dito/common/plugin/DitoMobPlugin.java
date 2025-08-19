package com.bytedance.locallife.dito.common.plugin;

import Y.AObserverS267S0100000_37;
import com.bytedance.locallife.dito.core.AbsDitoPlugin;

/* loaded from: classes32.dex */
public final class DitoMobPlugin extends AbsDitoPlugin {
    public boolean d;

    @Override // com.bytedance.locallife.dito.core.AbsDitoPlugin, X.InterfaceC1911430zjO
    public final String getName() {
        return "DitoMobPlugin";
    }

    @Override // com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        LJI().g.LJJIJIIJI().observeForever(new AObserverS267S0100000_37(this, 23));
        if (LJI().h.LJIIIZ) {
            LJI().g.LJJLIIIIJ().observeForever(new AObserverS267S0100000_37(this, 24));
        }
    }
}
