package com.ss.android.ugc.aweme.newdetail.plugin;

import X.C510400JtD;
import com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin;
import kotlin.jvm.internal.ALambdaS921S0100000_37;

/* loaded from: classes32.dex */
public final class JatoHardwareBoostPlugin extends AbsDitoPlugin {
    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin, X.InterfaceC1911420zjN
    public final String getName() {
        return "jato_hardware_boost_plugin";
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        LJ().g.LJJLI().observeForever(new C510400JtD(new ALambdaS921S0100000_37(this, 411)));
        LJ().g.LJJIJIIJI().observeForever(new C510400JtD(new ALambdaS921S0100000_37(this, 412)));
    }
}
