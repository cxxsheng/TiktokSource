package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.C1906380zbF;
import X.C305480BrT;
import Y.AObjectS174S0100000_37;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiBusinessInteractPlugin extends PoiDetailBizContainerPlugin {
    public final int d = C305480BrT.LIZJ() / 2;
    public final AObjectS174S0100000_37 e = new AObjectS174S0100000_37(this, 43);

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJ().LJJ().observeForever(this.e);
    }
}
