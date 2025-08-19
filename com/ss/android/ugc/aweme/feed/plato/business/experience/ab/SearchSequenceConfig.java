package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("search_sequence_feature_config")
/* loaded from: classes12.dex */
public final class SearchSequenceConfig {

    @Group(isDefault = true)
    public static final SearchSequenceConfigData LIZ = new SearchSequenceConfigData(false, "zc_search_feature_sequence", 12, MapsKt__MapsKt.mapOf(TuplesKt.to("tab", new String[]{"general_search", "search_result", "search_experience"}), TuplesKt.to("enter", new String[0])), new String[]{"search", "channel"}, new String[]{"v_t", "user_act", "tuji_act", "type", "score_infos", "aid", "mid", "biz", "social_status", "comment_num", "comment_staytime", "tag_level2_id", "play_count", "digg_count", "challenge_id", "comment_list", "tuji_st"}, new String[0], 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(413));
}
