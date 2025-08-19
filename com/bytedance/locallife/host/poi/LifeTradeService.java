package com.bytedance.locallife.host.poi;

import X.C1494390osk;
import X.C16KB;
import X.C1906260zb3;
import X.C20807216Nn;
import X.C966570b9Q;
import com.bytedance.locallife.dito.core.AbsDitoPlugin;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
import com.bytedance.locallife.host.domino.plugin.DominoTracePlugin;
import com.bytedance.locallife.host.perf.optimization.WholeProcessOptimizationPlugin;
import com.bytedance.locallife.host.poi.plugin.pdp.delivery.GoodsDetailPrefetchDataPlugin;
import com.bytedance.locallife.host.poi.plugin.pdp.nearby.PdpBusinessNearbyPlugin;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessMobScreenshotPlugin;
import com.ss.android.ugc.aweme.poi.bean.PoiBizCode;
import com.ss.android.ugc.aweme.poi.common.optimization.PageEnum;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS436S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LifeTradeService implements C16KB {
    public static final LifeTradeService LIZ = new LifeTradeService();

    @Override // X.C16KB
    public final Map<String, C1906260zb3> LIZIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("life_mall_feeds_card", new C1906260zb3(AFLambdaS436S0000000_23.get$arr$(12), AFLambdaS436S0000000_23.get$arr$(13)));
        return linkedHashMap;
    }

    @Override // X.C16KB
    public final List<AbsDitoPlugin> LIZ(Boolean bool, PoiBizCode poiBizCode) {
        String str;
        if (poiBizCode != null && poiBizCode != PoiBizCode.DEFAULT) {
            if (C1494390osk.LIZ[poiBizCode.ordinal()] == 1) {
                ArrayList arrayList = new ArrayList();
                if (C20807216Nn.LIZ()) {
                    arrayList.add(new GoodsDetailPrefetchDataPlugin());
                }
                return arrayList;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        AbsDitoLifeCyclePlugin[] absDitoLifeCyclePluginArr = new AbsDitoLifeCyclePlugin[3];
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str = "goods_detail_page";
        } else {
            str = "goods_detail_popup";
        }
        absDitoLifeCyclePluginArr[0] = new PoiBusinessMobScreenshotPlugin(str);
        absDitoLifeCyclePluginArr[1] = new WholeProcessOptimizationPlugin(PageEnum.GOODS_DETAIL);
        absDitoLifeCyclePluginArr[2] = new PdpBusinessNearbyPlugin();
        List<AbsDitoPlugin> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(absDitoLifeCyclePluginArr);
        if (C966570b9Q.LIZ()) {
            listMutableListOf.add(new DominoTracePlugin());
        }
        return listMutableListOf;
    }
}
