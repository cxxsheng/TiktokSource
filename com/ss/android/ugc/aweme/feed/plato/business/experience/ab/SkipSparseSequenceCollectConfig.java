package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C03SZ;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("skip_sparse_feature_sequence_upload_channel")
/* loaded from: classes12.dex */
public final class SkipSparseSequenceCollectConfig {

    @Group(isDefault = true)
    public static final C03SZ LIZ = new C03SZ(0, "skip_specific_feed_feature_sequence", 15, MapsKt__MapsKt.mapOf(TuplesKt.to("tab", new String[]{"homepage_hot"}), TuplesKt.to("no_act", new String[]{"favourite"})), new String[]{"live_preview_time_sum", "live_first_inner_time_sum", "live_inner_time_sum", "live_dislike", "live_user_report", "live_follow", "live_gift_diamond", "live_draw_to_next"}, new String[]{"v_t", "user_act", "type", "score_infos", "aid", "mid", "biz"}, new String[0], 1, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(422));
}
