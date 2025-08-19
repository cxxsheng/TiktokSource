package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.C866603Kb;
import com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin;
import kotlin.jvm.internal.ALambdaS921S0100000_37;

/* loaded from: classes32.dex */
public class DitoExceptionPlugin extends AbsDitoPlugin {
    public boolean d;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        LIZ().LJJIJIIJI().observeForever(new C866603Kb(new ALambdaS921S0100000_37(this, 183)));
        LJ().g.LJJIFFI().observeForever(new C866603Kb(new ALambdaS921S0100000_37(this, 184)));
    }
}
