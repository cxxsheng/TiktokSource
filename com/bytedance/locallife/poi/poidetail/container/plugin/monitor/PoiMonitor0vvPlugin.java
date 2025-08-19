package com.bytedance.locallife.poi.poidetail.container.plugin.monitor;

import X.C1906380zbF;
import X.C1914790zoo;
import X.C412040Fyx;
import X.InterfaceC1913920znP;
import Y.AObserverS267S0100000_37;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.ss.android.ugc.aweme.poi.perf.PoiRenderTaskConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiMonitor0vvPlugin extends PoiDetailBizContainerPlugin {
    public C1914790zoo d;

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin, com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        LJI().g.LJJJJZI(1, "poi_detail_fmp_complete").observeForever(new AObserverS267S0100000_37(this, 153));
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C1914790zoo c1914790zoo = this.d;
        if (c1914790zoo != null && !c1914790zoo.LJ) {
            c1914790zoo.LIZ();
            c1914790zoo.LJ = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        C412040Fyx c412040FyxLIZLLL;
        Pair<String, PoiRenderTaskConfig> pairLIZ;
        PoiRenderTaskConfig second;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        InterfaceC1913920znP interfaceC1913920znPLJIJI = LJIJI();
        if (interfaceC1913920znPLJIJI != null && (c412040FyxLIZLLL = interfaceC1913920znPLJIJI.LIZLLL()) != null && (second = (pairLIZ = c412040FyxLIZLLL.LIZ()).getSecond()) != null) {
            String eventName = pairLIZ.getFirst();
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            C1914790zoo c1914790zoo = new C1914790zoo();
            c1914790zoo.LIZ = eventName;
            List<String> listLIZJ = second.LIZJ();
            if (listLIZJ != null) {
                Iterator<T> it = listLIZJ.iterator();
                while (it.hasNext()) {
                    c1914790zoo.LIZJ.put(it.next(), "lv3");
                }
            }
            List<String> listLIZIZ = second.LIZIZ();
            if (listLIZIZ != null) {
                Iterator<T> it2 = listLIZIZ.iterator();
                while (it2.hasNext()) {
                    c1914790zoo.LIZJ.put(it2.next(), "lv2");
                }
            }
            List<String> listLIZ = second.LIZ();
            if (listLIZ != null) {
                Iterator<T> it3 = listLIZ.iterator();
                while (it3.hasNext()) {
                    c1914790zoo.LIZJ.put(it3.next(), "lv1");
                }
            }
            LJI().A.put("render_task_manager", c1914790zoo);
            this.d = c1914790zoo;
        }
    }
}
