package com.bytedance.locallife.pdp.mob;

import X.C16MI;
import X.C1906380zbF;
import X.InterfaceC20812516Po;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class GoodsDetailStayTimePlugin extends AbsDitoLifeCyclePlugin {
    public final C16MI d;

    public GoodsDetailStayTimePlugin(InterfaceC20812516Po trackManagerProvider) {
        Intrinsics.checkNotNullParameter(trackManagerProvider, "trackManagerProvider");
        this.d = new C16MI(trackManagerProvider);
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILJJIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C16MI c16mi = this.d;
        if (c16mi.b != -1) {
            c16mi.c += System.currentTimeMillis() - c16mi.b;
        }
        c16mi.b = -1L;
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C16MI c16mi = this.d;
        c16mi.getClass();
        c16mi.b = System.currentTimeMillis();
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C16MI c16mi = this.d;
        HashMap<String, String> mapLIZ = c16mi.a.LIZ();
        if (HostServiceUtilsKt.LJJIJL().P6(mapLIZ)) {
            String str = mapLIZ.get("city_info");
            if (str == null) {
                str = "";
            }
            c16mi.a.LIZIZ("product_detail_stay_time", MapsKt__MapsKt.mapOf(TuplesKt.to("stay_time", String.valueOf(c16mi.c)), TuplesKt.to("poi_city", str), TuplesKt.to("life_fresh_action_type", HostServiceUtilsKt.LJJIJL().T6(mapLIZ))));
        }
    }
}
