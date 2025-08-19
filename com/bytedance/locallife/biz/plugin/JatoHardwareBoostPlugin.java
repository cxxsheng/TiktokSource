package com.bytedance.locallife.biz.plugin;

import Y.AObserverS267S0100000_37;
import com.bytedance.locallife.dito.core.AbsDitoPlugin;

/* loaded from: classes32.dex */
public final class JatoHardwareBoostPlugin extends AbsDitoPlugin {
    @Override // com.bytedance.locallife.dito.core.AbsDitoPlugin, X.InterfaceC1911430zjO
    public final String getName() {
        return "jato_hardware_boost_plugin";
    }

    @Override // com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        LJI().g.LJJLIIIIJ().observeForever(new AObserverS267S0100000_37(this, 7));
        LJI().g.LJJIJIIJI().observeForever(new AObserverS267S0100000_37(this, 8));
    }
}
