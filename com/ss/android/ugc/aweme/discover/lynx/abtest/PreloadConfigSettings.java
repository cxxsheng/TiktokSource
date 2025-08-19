package com.ss.android.ugc.aweme.discover.lynx.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_lynx_preload_config")
/* loaded from: classes20.dex */
public final class PreloadConfigSettings {
    public static final Lazy LIZ;

    static {
        PreloadConfig preloadConfig = new PreloadConfig();
        TabPreloadConfig tabPreloadConfig = new TabPreloadConfig();
        tabPreloadConfig.setEnable(true);
        tabPreloadConfig.setEnableRepeatSearch(true);
        ItemPreloadConfig itemPreloadConfig = new ItemPreloadConfig();
        itemPreloadConfig.setNumber(5);
        SearchDynamicPatch searchDynamicPatch = new SearchDynamicPatch();
        searchDynamicPatch.setSchema("aweme://lynxview/?channel=fe_lynx_main_v2_high&bundle=poi-vertical-v2%2Ftemplate.js&group=fe_lynx_main_v2_high&dynamic=1");
        searchDynamicPatch.setRawData("{}");
        itemPreloadConfig.setDynamicPatch(searchDynamicPatch);
        tabPreloadConfig.setConfig(itemPreloadConfig);
        preloadConfig.setPoi(tabPreloadConfig);
        TabPreloadConfig tabPreloadConfig2 = new TabPreloadConfig();
        tabPreloadConfig2.setEnable(true);
        tabPreloadConfig2.setEnableRepeatSearch(true);
        ItemPreloadConfig itemPreloadConfig2 = new ItemPreloadConfig();
        itemPreloadConfig2.setNumber(10);
        SearchDynamicPatch searchDynamicPatch2 = new SearchDynamicPatch();
        searchDynamicPatch2.setSchema("aweme://lynxview/?channel=fe_lynx_main_user_card_vertical&bundle=template.js&group=fe_lynx_main_user_card_vertical&dynamic=0");
        searchDynamicPatch2.setRawData("{}");
        itemPreloadConfig2.setDynamicPatch(searchDynamicPatch2);
        tabPreloadConfig2.setConfig(itemPreloadConfig2);
        preloadConfig.setUser(tabPreloadConfig2);
        TabPreloadConfig tabPreloadConfig3 = new TabPreloadConfig();
        tabPreloadConfig3.setEnable(true);
        tabPreloadConfig3.setEnableRepeatSearch(true);
        ItemPreloadConfig itemPreloadConfig3 = new ItemPreloadConfig();
        itemPreloadConfig3.setNumber(8);
        SearchDynamicPatch searchDynamicPatch3 = new SearchDynamicPatch();
        searchDynamicPatch3.setSchema("aweme://lynxview/?channel=morphling_high&bundle=experience_search_virtual_card%2Findex%2Ftemplate.js&group=morphling_high&dynamic=1&surl=https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/search/fe/douyin/morphling_high/experience_search_virtual_card/index/template.js");
        searchDynamicPatch3.setRawData("{\"__isPreload\":true}");
        itemPreloadConfig3.setDynamicPatch(searchDynamicPatch3);
        tabPreloadConfig3.setConfig(itemPreloadConfig3);
        preloadConfig.setExperience(tabPreloadConfig3);
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(181));
    }
}
