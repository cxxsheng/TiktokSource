package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.C506380Jmj;
import com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS921S0100000_37;

/* loaded from: classes32.dex */
public final class DitoEventPlugin extends AbsDitoPlugin {
    public boolean d;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin, X.InterfaceC1911420zjN
    public final String getName() {
        return "DitoEventPlugin";
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        LIZ().LJII().observeForever(new C506380Jmj(new ALambdaS921S0100000_37(this, 177)));
        LIZ().LJIILL().observeForever(new C506380Jmj(new ALambdaS921S0100000_37(this, 178)));
        LIZ().LJIIIZ().observeForever(new C506380Jmj(new ALambdaS921S0100000_37(this, 179)));
        LIZ().LJJIJ().observeForever(new C506380Jmj(new ALambdaS921S0100000_37(this, 180)));
        LIZ().LJJLI().observeForever(new C506380Jmj(new ALambdaS921S0100000_37(this, 181)));
        LIZ().LJJIJIIJI().observeForever(new C506380Jmj(new ALambdaS921S0100000_37(this, 182)));
        LIZ().LJJLIIIJILLIZJL().observeForever(new C506380Jmj(new ALambdaS896S0100000_12((Function0) new ALambdaS868S0100000_37(this, 104), (Function0<Unit>) 64)));
    }
}
