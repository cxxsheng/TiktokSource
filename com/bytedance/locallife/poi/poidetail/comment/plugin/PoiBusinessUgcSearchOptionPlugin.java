package com.bytedance.locallife.poi.poidetail.comment.plugin;

import X.C1906380zbF;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchOption;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchOptionType;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchSortBy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiBusinessUgcSearchOptionPlugin extends PoiDetailBizContainerPlugin {
    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJI().A.put("current_search_option", new PoiUgcSearchOption(PoiUgcSearchOptionType.SORT_BY.getValue(), PoiUgcSearchSortBy.SERVER_DEFAULT.getValue(), 0, 0L));
    }
}
