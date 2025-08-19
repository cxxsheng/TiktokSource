package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.C1015280cPz;
import X.C1906380zbF;
import X.C1909230zfq;
import Y.ASListenerS25S0100000_37;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiBusinessCoiMobPlugin extends PoiDetailBizContainerPlugin {
    public int d;
    public boolean e;

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin, com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null) {
            LJI().g.LJJIII().observe(ditoFragmentLJFF, new Observer() { // from class: X.0pAZ
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C1909880zgt it = (C1909880zgt) obj;
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.LJIIJJI.put("coi_mob_set", new HashSet());
                }
            });
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIJ(C1906380zbF lifeData) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null && (recyclerView = ditoFragmentLJFF.l) != null) {
            recyclerView.addOnScrollListener(new ASListenerS25S0100000_37(this, 14));
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        if (this.d > 0) {
            C1909230zfq c1909230zfq = new C1909230zfq();
            c1909230zfq.LJ("enter_from", "poi_page");
            PoiBundle poiBundleLJIJJLI = LJIJJLI();
            String str4 = null;
            if (poiBundleLJIJJLI != null) {
                str = poiBundleLJIJJLI.from;
            } else {
                str = null;
            }
            c1909230zfq.LJ("poi_enter_page", str);
            PoiBundle poiBundleLJIJJLI2 = LJIJJLI();
            if (poiBundleLJIJJLI2 != null) {
                str2 = poiBundleLJIJJLI2.poiId;
            } else {
                str2 = null;
            }
            c1909230zfq.LJ("poi_id", str2);
            PoiBundle poiBundleLJIJJLI3 = LJIJJLI();
            if (poiBundleLJIJJLI3 == null || (str3 = poiBundleLJIJJLI3.backendType) == null) {
                PoiBundle poiBundleLJIJJLI4 = LJIJJLI();
                if (poiBundleLJIJJLI4 != null) {
                    str3 = poiBundleLJIJJLI4.backendType;
                } else {
                    str3 = null;
                }
            }
            c1909230zfq.LJ("page_poi_backend_type", str3);
            PoiBundle poiBundleLJIJJLI5 = LJIJJLI();
            if (poiBundleLJIJJLI5 != null) {
                str4 = poiBundleLJIJJLI5.enterId;
            }
            c1909230zfq.LJ("poi_enter_id", str4);
            c1909230zfq.LIZ(this.d, "cnt");
            if (this.e) {
                c1909230zfq.LIZLLL("coi_style", "single_feed");
            }
            Map<String, String> map = c1909230zfq.LIZ;
            Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
            C1015280cPz.LIZJ("coi_card_show_cnt", map);
        }
    }
}
