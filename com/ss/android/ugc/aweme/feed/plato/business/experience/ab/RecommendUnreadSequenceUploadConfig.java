package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import X.C887603Sd;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("unconsume_feed_feature_sequence_channel")
/* loaded from: classes12.dex */
public final class RecommendUnreadSequenceUploadConfig {

    @Group(isDefault = true)
    public static final C887603Sd LIZ = new C887603Sd(0, "unconsume_feed_feature_sequence", 30, "unread", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab", new String[]{"homepage_hot"})), new String[0], new String[]{"v_t", "type", "score_infos", "aid", "mid", "biz", "predict_stay_time", "predict_skip", "predict_playcomplete", "predict_finish", "predict_pure_like", "predict_dislike", "predict_head", "predict_head_play_cnt", "predict_head_playtime", "is_commerce_unconsumed"}, new String[0], 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(409));
}
