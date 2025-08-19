package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.search;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("fanta_search_info_config")
/* loaded from: classes12.dex */
public final class SearchInfoConfig {

    @Group(isDefault = true, value = "default")
    public static final SearchInfoConfigData LIZ = new SearchInfoConfigData(50, SetsKt__SetsKt.setOf((Object[]) new String[]{"trending_page", "search_result", "general_search"}), 50);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(484));
}
