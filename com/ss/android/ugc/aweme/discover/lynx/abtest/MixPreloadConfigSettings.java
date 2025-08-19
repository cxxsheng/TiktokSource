package com.ss.android.ugc.aweme.discover.lynx.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_mix_lynx_preload_config")
/* loaded from: classes20.dex */
public final class MixPreloadConfigSettings {
    public static final Lazy LIZ;

    static {
        TabPreloadConfig tabPreloadConfig = new TabPreloadConfig();
        tabPreloadConfig.setEnable(true);
        tabPreloadConfig.setEnableRepeatSearch(true);
        ItemPreloadConfig itemPreloadConfig = new ItemPreloadConfig();
        itemPreloadConfig.setNumber(2);
        SearchDynamicPatch searchDynamicPatch = new SearchDynamicPatch();
        searchDynamicPatch.setSchema("aweme://lynxview/?channel=fe_lynx_main_v2_high&bundle=single-video%2Ftemplate.js&group=fe_lynx_main_v2_high&dynamic=1&ab_params=music_settings_search_result_show_duration,recommend_search_style_opt,search_async_bridge,comment_dislike_type,enable_display_music_anchor,mix_permission,is_show_video_mix,article_anchor_bar_abtest,reading_bar_scenes,hot_spot_normalize_mode,yellow_bar_to_search,yellow_bar_display_optimize,search_feed_style,video_full_screen_width,new_anchor_style,show_comment_style,scale_font_size,interaction_content_center,search_microapp_preload&use_recycle=1&next_to_rs=0");
        searchDynamicPatch.setRawData("{\"__isPreload\":true}");
        itemPreloadConfig.setDynamicPatch(searchDynamicPatch);
        tabPreloadConfig.setConfig(itemPreloadConfig);
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(180));
    }
}
