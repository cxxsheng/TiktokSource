package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("recommend_feed_api_sequence_upload_list")
/* loaded from: classes12.dex */
public final class RecommendFeedApiSequenceConfig {

    @Group(isDefault = true)
    public static final String[] LIZ = {"live_feed_feature_sequence", "long_feed_feature_sequence", "head_specific_feed_feature_sequence", "finish_specific_feed_feature_sequence", "skip_specific_feed_feature_sequence", "unconsume_feed_feature_sequence", "recent_skip_live_info_sequence", "click_comment_specific_feed_feature_sequence", "tuji_feed_feature_sequence"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(408));
}
