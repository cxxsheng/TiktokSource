package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.discover.lynx.abtest.ItemPreloadConfig;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_commodity_lynx_preload_config")
/* loaded from: classes20.dex */
public final class SearchCommodityPreloadConfigSettings {
    public static final CommodityPreloadConfig LIZ;

    @Group(isDefault = true, value = "实验配置")
    public static final CommodityPreloadConfig LIZIZ;
    public static final Lazy LIZJ;

    static {
        CommodityPreloadConfig commodityPreloadConfig = new CommodityPreloadConfig();
        TabPreloadConfig tabPreloadConfig = new TabPreloadConfig();
        tabPreloadConfig.setEnable(true);
        tabPreloadConfig.setEnableRepeatSearch(false);
        ItemPreloadConfig itemPreloadConfig = new ItemPreloadConfig();
        itemPreloadConfig.setNumber(6);
        SearchDynamicPatch searchDynamicPatch = new SearchDynamicPatch();
        searchDynamicPatch.setSchema("aweme://lynxview/?channel=morphling_normal&bundle=ecom_columns_goods%2Fcommodity_item%2Ftemplate.js&group=morphling_normal&dynamic=1&surl=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fsearch%2Ffe%2Fdouyin%2Fmorphling_normal%2Fecom_columns_goods%2Fcommodity_item%2Ftemplate.js");
        searchDynamicPatch.setRawData("{}");
        itemPreloadConfig.setDynamicPatch(searchDynamicPatch);
        tabPreloadConfig.setConfig(itemPreloadConfig);
        commodityPreloadConfig.setPhoto(tabPreloadConfig);
        TabPreloadConfig tabPreloadConfig2 = new TabPreloadConfig();
        tabPreloadConfig2.setEnable(true);
        tabPreloadConfig2.setEnableRepeatSearch(false);
        ItemPreloadConfig itemPreloadConfig2 = new ItemPreloadConfig();
        itemPreloadConfig2.setNumber(6);
        SearchDynamicPatch searchDynamicPatch2 = new SearchDynamicPatch();
        searchDynamicPatch2.setSchema("aweme://lynxview/?group=morphling_high&bundle=ecom_live_tab%2Findex%2Ftemplate.js&channel=morphling_high&dynamic=1&surl=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fsearch%2Ffe%2Fdouyin%2Fmorphling_high%2Fecom_live_tab%2Findex%2Ftemplate.js");
        searchDynamicPatch2.setRawData("{}");
        itemPreloadConfig2.setDynamicPatch(searchDynamicPatch2);
        tabPreloadConfig2.setConfig(itemPreloadConfig2);
        commodityPreloadConfig.setEcomLive(tabPreloadConfig2);
        TabPreloadConfig tabPreloadConfig3 = new TabPreloadConfig();
        tabPreloadConfig3.setEnable(true);
        tabPreloadConfig3.setEnableRepeatSearch(false);
        ItemPreloadConfig itemPreloadConfig3 = new ItemPreloadConfig();
        itemPreloadConfig3.setNumber(6);
        SearchDynamicPatch searchDynamicPatch3 = new SearchDynamicPatch();
        searchDynamicPatch3.setSchema("aweme://lynxview/?channel=morphling_normal&bundle=ecom_dynamic_region_card%2Fdynamic_video_double_card%2Ftemplate.js&group=morphling_normal&dynamic=1&model_name=mode_double&thread_strategy=2&surl=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fsearch%2Ffe%2Fdouyin%2Fmorphling_normal%2Fecom_dynamic_region_card%2Fdynamic_video_double_card%2Ftemplate.js");
        searchDynamicPatch3.setRawData("{}");
        itemPreloadConfig3.setDynamicPatch(searchDynamicPatch3);
        tabPreloadConfig3.setConfig(itemPreloadConfig3);
        commodityPreloadConfig.setGoodsDouble(tabPreloadConfig3);
        TabPreloadConfig tabPreloadConfig4 = new TabPreloadConfig();
        tabPreloadConfig4.setEnable(true);
        tabPreloadConfig4.setEnableRepeatSearch(false);
        ItemPreloadConfig itemPreloadConfig4 = new ItemPreloadConfig();
        itemPreloadConfig4.setNumber(2);
        SearchDynamicPatch searchDynamicPatch4 = new SearchDynamicPatch();
        searchDynamicPatch4.setSchema("aweme://lynxview/?channel=morphling_normal&bundle=ecom_dynamic_region_card%2Fdynamic_video_hori_card%2Ftemplate.js&group=morphling_normal&dynamic=1&model_name=mode_single&thread_strategy=2&surl=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fsearch%2Ffe%2Fdouyin%2Fmorphling_normal%2Fecom_dynamic_region_card%2Fdynamic_video_hori_card%2Ftemplate.js");
        searchDynamicPatch4.setRawData("{}");
        itemPreloadConfig4.setDynamicPatch(searchDynamicPatch4);
        tabPreloadConfig4.setConfig(itemPreloadConfig4);
        commodityPreloadConfig.setGoodsSingle(tabPreloadConfig4);
        TabPreloadConfig tabPreloadConfig5 = new TabPreloadConfig();
        tabPreloadConfig5.setEnable(true);
        tabPreloadConfig5.setEnableRepeatSearch(false);
        ItemPreloadConfig itemPreloadConfig5 = new ItemPreloadConfig();
        itemPreloadConfig5.setNumber(6);
        SearchDynamicPatch searchDynamicPatch5 = new SearchDynamicPatch();
        searchDynamicPatch5.setSchema("aweme://lynxview/?channel=morphling_normal&bundle=ecom_dynamic_region_card%2Fdynamic_on_sale_product_card%2Ftemplate.js&group=morphling_normal&dynamic=1&dr_waterfall=1");
        searchDynamicPatch5.setRawData("{}");
        itemPreloadConfig5.setDynamicPatch(searchDynamicPatch5);
        tabPreloadConfig5.setConfig(itemPreloadConfig5);
        commodityPreloadConfig.setOnSaleDouble(tabPreloadConfig5);
        TabPreloadConfig tabPreloadConfig6 = new TabPreloadConfig();
        tabPreloadConfig6.setEnable(true);
        tabPreloadConfig6.setEnableRepeatSearch(false);
        ItemPreloadConfig itemPreloadConfig6 = new ItemPreloadConfig();
        itemPreloadConfig6.setNumber(2);
        SearchDynamicPatch searchDynamicPatch6 = new SearchDynamicPatch();
        searchDynamicPatch6.setSchema("aweme://lynxview/?channel=morphling_normal&bundle=ecom_dynamic_region_card%2Fdynamic_on_sale_product_card%2Ftemplate.js&group=morphling_normal&dynamic=1");
        searchDynamicPatch6.setRawData("{}");
        itemPreloadConfig6.setDynamicPatch(searchDynamicPatch6);
        tabPreloadConfig6.setConfig(itemPreloadConfig6);
        commodityPreloadConfig.setOnSaleSingle(tabPreloadConfig6);
        TabPreloadConfig tabPreloadConfig7 = new TabPreloadConfig();
        tabPreloadConfig7.setEnable(true);
        tabPreloadConfig7.setEnableRepeatSearch(false);
        ItemPreloadConfig itemPreloadConfig7 = new ItemPreloadConfig();
        itemPreloadConfig7.setNumber(6);
        SearchDynamicPatch searchDynamicPatch7 = new SearchDynamicPatch();
        searchDynamicPatch7.setSchema("aweme://lynxview/?channel=morphling_ecom_v1&bundle=ecom_dynamic_region_card%2Fdynamic_content_card%2Ftemplate.js&group=morphling_ecom_v1&dynamic=1&fe_enable_preserve_data=1&layout_type=double&surl=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2F1325%2Fgecko%2Fresource%2Fmorphling_ecom_v1%2Fecom_dynamic_region_card%2Fdynamic_content_card%2Ftemplate.js");
        searchDynamicPatch7.setRawData("{}");
        itemPreloadConfig7.setDynamicPatch(searchDynamicPatch7);
        tabPreloadConfig7.setConfig(itemPreloadConfig7);
        commodityPreloadConfig.setContentDouble(tabPreloadConfig7);
        TabPreloadConfig tabPreloadConfig8 = new TabPreloadConfig();
        tabPreloadConfig8.setEnable(true);
        tabPreloadConfig8.setEnableRepeatSearch(false);
        ItemPreloadConfig itemPreloadConfig8 = new ItemPreloadConfig();
        itemPreloadConfig8.setNumber(6);
        SearchDynamicPatch searchDynamicPatch8 = new SearchDynamicPatch();
        searchDynamicPatch8.setSchema("aweme://lynxview/?channel=morphling_ecom_v1&bundle=ecom_dynamic_region_card%2Fdynamic_ecom_compare_price_card%2Ftemplate.js&group=morphling_normal&dynamic=1&layout_type=single&surl=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2F1325%2Fgecko%2Fresource%2Fmorphling_ecom_v1%2Fecom_dynamic_region_card%2Fdynamic_ecom_compare_price_card%2Ftemplate.js");
        searchDynamicPatch8.setRawData("{}");
        itemPreloadConfig8.setDynamicPatch(searchDynamicPatch8);
        tabPreloadConfig8.setConfig(itemPreloadConfig8);
        commodityPreloadConfig.setPhotoSingle(tabPreloadConfig8);
        LIZ = commodityPreloadConfig;
        LIZIZ = commodityPreloadConfig;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(987));
    }
}
