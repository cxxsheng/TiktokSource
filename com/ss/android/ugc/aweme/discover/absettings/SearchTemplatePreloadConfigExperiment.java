package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_preload_schema_config")
/* loaded from: classes15.dex */
public final class SearchTemplatePreloadConfigExperiment {

    @Group(isDefault = true, value = "空配置")
    public static final SearchTemplatePreloadConfig LIZ = new SearchTemplatePreloadConfig();
    public static final Lazy LIZIZ;

    @JvmStatic
    public static final SearchTemplatePreloadConfig LIZ() {
        return (SearchTemplatePreloadConfig) LIZIZ.getValue();
    }

    static {
        SearchTemplatePreloadConfig searchTemplatePreloadConfig = new SearchTemplatePreloadConfig();
        SearchTemplateConfig searchTemplateConfig = new SearchTemplateConfig();
        searchTemplateConfig.setSchema("aweme://lynxview/?channel=fe_lynx_main_search_transfer_v2&bundle=template.js");
        searchTemplatePreloadConfig.setIntermediate(CollectionsKt__CollectionsJVMKt.listOf(searchTemplateConfig));
        SearchTemplateConfig searchTemplateConfig2 = new SearchTemplateConfig();
        searchTemplateConfig2.setSchema("aweme://lynxview/?channel=fe_lynx_main_search_card_v2&bundle=horizontal-user-subcard%2Ftemplate.js");
        SearchTemplateConfig searchTemplateConfig3 = new SearchTemplateConfig();
        searchTemplateConfig3.setSchema("aweme://lynxview/?channel=fe_lynx_main_search&bundle=related-search%2Ftemplate.js");
        SearchTemplateConfig searchTemplateConfig4 = new SearchTemplateConfig();
        searchTemplateConfig4.setSchema("aweme://lynxview/?channel=fe_lynx_main_search_card_v1&bundle=user-card-gs%2Fstar-user%2Ftemplate.js");
        SearchTemplateConfig searchTemplateConfig5 = new SearchTemplateConfig();
        searchTemplateConfig5.setSchema("aweme://lynxview/?channel=fe_lynx_main_search_card_v2&bundle=search-video-mix%2Ftemplate.js");
        SearchTemplateConfig searchTemplateConfig6 = new SearchTemplateConfig();
        searchTemplateConfig6.setSchema("aweme://lynxview/?channel=fe_lynx_main_search_card_v1&bundle=user-card-gs%2Fcommon-user%2Ftemplate.js");
        SearchTemplateConfig searchTemplateConfig7 = new SearchTemplateConfig();
        searchTemplateConfig7.setSchema("aweme://lynxview/?channel=fe_lynx_main_v2_normal&bundle=blank-card%2Ftemplate.js");
        SearchTemplateConfig searchTemplateConfig8 = new SearchTemplateConfig();
        searchTemplateConfig8.setSchema("aweme://lynxview/?channel=fe_lynx_main_search_card_v1&bundle=movie-mix-card%2Fmix-cover%2Ftemplate.js");
        SearchTemplateConfig searchTemplateConfig9 = new SearchTemplateConfig();
        searchTemplateConfig9.setSchema("aweme://lynxview/?channel=fe_lynx_main_search_card_v2&bundle=douyin-hotspot-related-background-v2%2Ftemplate.js");
        SearchTemplateConfig searchTemplateConfig10 = new SearchTemplateConfig();
        searchTemplateConfig10.setSchema("aweme://lynxview/?channel=fe_lynx_main_search_card_v1&bundle=gamebox-lightgame-lightapp%2Fgamebox%2Ftemplate.js");
        SearchTemplateConfig searchTemplateConfig11 = new SearchTemplateConfig();
        searchTemplateConfig11.setSchema("aweme://lynxview/?channel=fe_lynx_main_search_card_v2&bundle=game_card_v2%2Ftemplate.js");
        SearchTemplateConfig searchTemplateConfig12 = new SearchTemplateConfig();
        searchTemplateConfig12.setSchema("aweme://lynxview/?channel=fe_lynx_main_v2_normal&bundle=search-video-playlet%2Ftemplate.js");
        SearchTemplateConfig searchTemplateConfig13 = new SearchTemplateConfig();
        searchTemplateConfig13.setSchema("aweme://lynxview/?channel=fe_lynx_main_v2_normal&bundle=activity-topic-card%2Ftopic-card%2Ftemplate.js");
        SearchTemplateConfig searchTemplateConfig14 = new SearchTemplateConfig();
        searchTemplateConfig14.setSchema("aweme://lynxview/?channel=fe_lynx_main_search_card_v1&bundle=selected-topic-card%2Ftemplate.js");
        SearchTemplateConfig searchTemplateConfig15 = new SearchTemplateConfig();
        searchTemplateConfig15.setSchema("aweme://lynxview/?channel=fe_lynx_main_search_card_v2&bundle=poi%2Fsearch-video-food%2Ftemplate.js");
        searchTemplatePreloadConfig.setGeneralSearch(CollectionsKt__CollectionsKt.listOf((Object[]) new SearchTemplateConfig[]{searchTemplateConfig2, searchTemplateConfig3, searchTemplateConfig4, searchTemplateConfig5, searchTemplateConfig6, searchTemplateConfig7, searchTemplateConfig8, searchTemplateConfig9, searchTemplateConfig10, searchTemplateConfig11, searchTemplateConfig12, searchTemplateConfig13, searchTemplateConfig14, searchTemplateConfig15}));
        SearchTemplateConfig searchTemplateConfig16 = new SearchTemplateConfig();
        searchTemplateConfig16.setSchema("aweme://lynxview/?channel=user_card_vertical&bundle=template.js");
        searchTemplatePreloadConfig.setUserSearch(CollectionsKt__CollectionsJVMKt.listOf(searchTemplateConfig16));
        SearchTemplateConfig searchTemplateConfig17 = new SearchTemplateConfig();
        searchTemplateConfig17.setSchema("aweme://lynxview/?channel=fe_lynx_main_v2_high&bundle=poi-vertical%2Ftemplate.js");
        searchTemplatePreloadConfig.setPoiSearch(CollectionsKt__CollectionsJVMKt.listOf(searchTemplateConfig17));
        SearchTemplateConfig searchTemplateConfig18 = new SearchTemplateConfig();
        searchTemplateConfig18.setSchema("aweme://lynxview/?channel=fe_lynx_main_search_card_v1&bundle=music-card-vertical%2Ftemplate.js");
        searchTemplatePreloadConfig.setMusicSearch(CollectionsKt__CollectionsJVMKt.listOf(searchTemplateConfig18));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(156));
    }
}
