package com.bytedance.locallife.poi.poidetail.container.plugin.monitor;

import X.C1906380zbF;
import X.InterfaceC1494380osj;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PoiMonitorNpthPlugin extends PoiDetailBizContainerPlugin {
    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        HostServiceUtilsKt.LJJLIIIJJI().LIZIZ("poi_id");
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        String str;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        InterfaceC1494380osj interfaceC1494380osjLJJLIIIJJI = HostServiceUtilsKt.LJJLIIIJJI();
        PoiBundle poiBundleLJIJJLI = LJIJJLI();
        if (poiBundleLJIJJLI == null || (str = poiBundleLJIJJLI.poiId) == null) {
            str = "";
        }
        interfaceC1494380osjLJJLIIIJJI.LIZ("poi_id", str);
    }
}
