package com.bytedance.ies.ugc.aweme.hangout.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("HangoutRealtimeSequenceKey")
/* loaded from: classes12.dex */
public final class HangoutRealtimeSequenceKey {

    @Group(isDefault = true, value = "默认配置")
    public static final String[] LIZ = {"zc_feed_feature_sequence", "zc_search_keyword_sequence", "zc_search_feature_sequence"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(51));
}
