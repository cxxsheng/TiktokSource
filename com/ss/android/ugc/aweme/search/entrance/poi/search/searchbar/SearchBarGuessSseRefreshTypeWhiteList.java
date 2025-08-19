package com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("poi_search_bar_guess_sse_refresh_type_white_list")
/* loaded from: classes20.dex */
public final class SearchBarGuessSseRefreshTypeWhiteList {

    @Group(isDefault = true, value = "默认白名单")
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf("enter_nearby");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(744));
}
