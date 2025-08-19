package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C887303Sa;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("nearby_feed_sequence_feature_upload_channel")
/* loaded from: classes12.dex */
public final class NearbyFeedSequenceUploadConfig {

    @Group(isDefault = true)
    public static final C887303Sa LIZ = new C887303Sa(0, "nearby_feed_feature_sequence", 0, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab", new String[]{"homepage_hot", "homepage_fresh"})), new String[]{"live_preview_time_sum", "live_first_inner_time_sum", "live_inner_time_sum", "live_dislike", "live_user_report", "live_follow", "live_gift_diamond", "live_draw_to_next"}, new String[]{"distance", "poi_act", "v_t", "user_act", "type", "score_infos", "aid", "mid", "biz", "poi_id", "poi_type_code"}, new String[0], 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(403));
}
