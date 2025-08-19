package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("graphics_feed_sequence_config")
/* loaded from: classes12.dex */
public final class GraphicsFeedSequenceConfig {

    @Group(isDefault = true)
    public static final GraphicsFeedSequenceConfigData LIZ = new GraphicsFeedSequenceConfigData(false, "tuji_feed_feature_sequence", 15, MapsKt__MapsKt.mapOf(TuplesKt.to("tab", new String[]{"homepage_hot"}), TuplesKt.to("aweme_type", new String[]{"68", "122", "137"})), new String[]{"live_preview_time_sum", "live_first_inner_time_sum", "live_inner_time_sum", "live_dislike", "live_user_report", "live_follow", "live_gift_diamond", "live_draw_to_next", "comment_act_for_item"}, new String[]{"v_t", "user_act", "tuji_act", "type", "score_infos", "aid", "mid", "biz", "social_status", "comment_num", "comment_staytime", "tag_level2_id", "play_count", "digg_count", "challenge_id", "comment_list", "tuji_st"}, new String[0], 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(391));
}
