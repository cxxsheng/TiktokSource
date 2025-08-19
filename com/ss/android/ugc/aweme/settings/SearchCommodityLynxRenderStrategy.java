package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_commodity_lynx_render_strategy")
/* loaded from: classes15.dex */
public final class SearchCommodityLynxRenderStrategy {
    public static final SearchCommodityLynxRenderStrategy LIZ = new SearchCommodityLynxRenderStrategy();

    @Group(isDefault = true, value = "默认值配置")
    public static final SearchCommodityLynxRenderConfig LIZIZ;
    public static final Lazy LIZJ;

    static {
        SearchCommodityLynxRenderConfig searchCommodityLynxRenderConfig = new SearchCommodityLynxRenderConfig();
        searchCommodityLynxRenderConfig.setOpen(false);
        searchCommodityLynxRenderConfig.setCardRenderList(new LinkedHashMap());
        LIZIZ = searchCommodityLynxRenderConfig;
        SearchCommodityLynxRenderConfig searchCommodityLynxRenderConfig2 = new SearchCommodityLynxRenderConfig();
        searchCommodityLynxRenderConfig2.setOpen(true);
        searchCommodityLynxRenderConfig2.setCardRenderList(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ecom_commodity_card_goods", 1), TuplesKt.to("ecom_commodity_card_video", 1), TuplesKt.to("ecom_commodity_card_live", 1)));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(572));
    }
}
