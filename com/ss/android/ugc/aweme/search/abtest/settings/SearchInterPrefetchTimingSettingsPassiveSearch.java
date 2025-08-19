package com.ss.android.ugc.aweme.search.abtest.settings;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("search_inter_prefetch_timing_passive_search")
/* loaded from: classes20.dex */
public final class SearchInterPrefetchTimingSettingsPassiveSearch {
    public static final SearchInterPrefetchTimingSettingsPassiveSearch INSTANCE = new SearchInterPrefetchTimingSettingsPassiveSearch();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(588));

    public final boolean getEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
