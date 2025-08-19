package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.feature.statistic;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("fanta_feed_statistic_config")
/* loaded from: classes12.dex */
public final class StatisticConfig {

    @Group(isDefault = true, value = "default")
    public static final StatisticConfigData LIZ = new StatisticConfigData(30000, 86400, SetsKt__SetsKt.setOf((Object[]) new String[]{"homepage_hot", "others_homepage", "general_search"}), 6, MapsKt__MapsKt.mapOf(TuplesKt.to("like", "like"), TuplesKt.to("dislike", "dislike"), TuplesKt.to("post_comment", UGCMonitor.EVENT_COMMENT), TuplesKt.to("click_comment_button", "click_comment"), TuplesKt.to("video_play_finish", "finish"), TuplesKt.to("enter_personal_detail", "head"), TuplesKt.to("share_video", "share")));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(474));
}
