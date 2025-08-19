package com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("nearby_sub_page_prefetch_schema")
/* loaded from: classes17.dex */
public final class NearbySubpagePrefetchSchema {

    @Group(isDefault = true)
    public static final SchemaConfig LIZ = new SchemaConfig(CollectionsKt__CollectionsJVMKt.listOf("//poi/detail"), CollectionsKt__CollectionsJVMKt.listOf("//poi/goodsdetail"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(89));
}
