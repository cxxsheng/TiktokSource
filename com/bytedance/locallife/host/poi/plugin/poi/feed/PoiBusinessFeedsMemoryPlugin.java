package com.bytedance.locallife.host.poi.plugin.poi.feed;

import X.C1906380zbF;
import X.C207624166h;
import X.C861403Ib;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiBusinessFeedsMemoryPlugin extends PoiDetailBizContainerPlugin {
    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C207624166h.LIZIZ(LJI());
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJ().LJJJJZI(1, "MEMORY_UGC_TAG").observe(LJI().a, new C861403Ib(new ALambdaS926S0100000_42(this, 124)));
    }
}
