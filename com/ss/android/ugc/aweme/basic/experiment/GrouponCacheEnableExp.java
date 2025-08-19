package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("groupon_cache_ability_enable_exp")
/* loaded from: classes13.dex */
public final class GrouponCacheEnableExp {

    @Group(isDefault = true)
    public static final GrouponCacheEnableConfig LIZ = new GrouponCacheEnableConfig(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("page_type_opt", "lite_page")), CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(376));
}
