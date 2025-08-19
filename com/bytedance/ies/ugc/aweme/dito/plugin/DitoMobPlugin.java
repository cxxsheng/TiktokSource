package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.C03IP;
import com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin;
import kotlin.jvm.internal.ALambdaS921S0100000_37;

/* loaded from: classes32.dex */
public final class DitoMobPlugin extends AbsDitoPlugin {
    public boolean d;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin, X.InterfaceC1911420zjN
    public final String getName() {
        return "DitoMobPlugin";
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        LJ().g.LJJIJIIJI().observeForever(new C03IP(new ALambdaS921S0100000_37(this, 188)));
    }
}
