package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@SettingsKey("search_ab_tab_switch")
/* loaded from: classes45.dex */
public final class SearchABTabSwitchSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final SearchABTabSwitchConfig LIZ = new SearchABTabSwitchConfig(true, CollectionsKt__CollectionsKt.mutableListOf("xtab_homepage__homepage_top_tab.video_search_product_card__mallpage_search"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(896));
}
