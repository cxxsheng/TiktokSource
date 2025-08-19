package com.ss.android.ugc.aweme.trade.goods.mob;

import X.C0GCL;
import X.C16MF;
import X.C1906430zbK;
import X.C745460T5x;
import X.InterfaceC20812616Pp;
import com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class GoodsDetailStayTimePlugin extends AbsDitoLifeCyclePlugin {
    public final C16MF d;

    public GoodsDetailStayTimePlugin(InterfaceC20812616Pp trackManagerProvider) {
        Intrinsics.checkNotNullParameter(trackManagerProvider, "trackManagerProvider");
        this.d = new C16MF(trackManagerProvider);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C16MF c16mf = this.d;
        if (c16mf.b != -1) {
            c16mf.c += System.currentTimeMillis() - c16mf.b;
        }
        c16mf.b = -1L;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJJI(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C16MF c16mf = this.d;
        c16mf.getClass();
        c16mf.b = System.currentTimeMillis();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIIZZ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C16MF c16mf = this.d;
        HashMap<String, String> mobParam = c16mf.a.LIZ();
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        if (C0GCL.LIZ(C745460T5x.LIZ("life_homepage_fresh_type", mobParam))) {
            String str = mobParam.get("city_info");
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String strLIZ = C745460T5x.LIZ("life_fresh_action_type", mobParam);
            if (strLIZ != null) {
                str2 = strLIZ;
            }
            c16mf.a.LIZIZ("product_detail_stay_time", MapsKt__MapsKt.mapOf(TuplesKt.to("stay_time", String.valueOf(c16mf.c)), TuplesKt.to("poi_city", str), TuplesKt.to("life_fresh_action_type", str2)));
        }
    }
}
