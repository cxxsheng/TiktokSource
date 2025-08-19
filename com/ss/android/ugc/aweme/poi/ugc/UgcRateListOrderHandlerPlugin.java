package com.ss.android.ugc.aweme.poi.ugc;

import X.C864103Jc;
import com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin;
import kotlin.jvm.internal.ALambdaS921S0100000_37;

/* loaded from: classes26.dex */
public final class UgcRateListOrderHandlerPlugin extends AbsDitoLifeCyclePlugin {
    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        LJ().g.LJJIJIIJI().observeForever(new C864103Jc(new ALambdaS921S0100000_37(this, 433)));
    }
}
