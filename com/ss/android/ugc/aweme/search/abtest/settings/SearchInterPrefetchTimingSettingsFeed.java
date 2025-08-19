package com.ss.android.ugc.aweme.search.abtest.settings;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("search_inter_prefetch_timing_feed")
/* loaded from: classes20.dex */
public final class SearchInterPrefetchTimingSettingsFeed {
    public static final SearchInterPrefetchTimingSettingsFeed INSTANCE = new SearchInterPrefetchTimingSettingsFeed();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(587));

    public final boolean getEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
