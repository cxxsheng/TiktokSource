package com.bytedance.locallife.dito.plugin;

import Y.AObserverS267S0100000_37;
import com.bytedance.locallife.dito.core.AbsDitoPlugin;

/* loaded from: classes32.dex */
public class DitoExceptionPlugin extends AbsDitoPlugin {
    public boolean d;

    @Override // com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        LJ().LJJIJIIJI().observeForever(new AObserverS267S0100000_37(this, 82));
        LJI().g.LJJIFFI().observeForever(new AObserverS267S0100000_37(this, 83));
    }
}
