package com.ss.android.ugc.aweme.search.abtest.settings;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@SettingsKey("search_inter_prefetch_timing_non_feed")
/* loaded from: classes15.dex */
public final class SearchInterPrefetchTimingSettingsNonFeed {
    public static final SearchInterPrefetchTimingSettingsNonFeed INSTANCE = new SearchInterPrefetchTimingSettingsNonFeed();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(449));

    public final boolean getEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
