package com.bytedance.locallife.dito.common.plugin;

import Y.AObserverS235S0100000_1;
import Y.AObserverS267S0100000_37;
import com.bytedance.locallife.dito.core.AbsDitoPlugin;
import kotlin.jvm.internal.ALambdaS868S0100000_37;

/* loaded from: classes32.dex */
public final class DitoEventPlugin extends AbsDitoPlugin {
    public boolean d;

    @Override // com.bytedance.locallife.dito.core.AbsDitoPlugin, X.InterfaceC1911430zjO
    public final String getName() {
        return "DitoEventPlugin";
    }

    @Override // com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        LJ().LJII().observeForever(new AObserverS267S0100000_37(this, 14));
        LJ().LJIILL().observeForever(new AObserverS267S0100000_37(this, 15));
        LJ().LJIIIZ().observeForever(new AObserverS267S0100000_37(this, 16));
        LJ().LJJIJ().observeForever(new AObserverS267S0100000_37(this, 17));
        LJ().LJJLIIIIJ().observeForever(new AObserverS267S0100000_37(this, 18));
        LJ().LJJIJIIJI().observeForever(new AObserverS267S0100000_37(this, 19));
        LJ().LJJLIIIJJI().observeForever(new AObserverS235S0100000_1(new ALambdaS868S0100000_37(this, 159), 1));
    }
}
