package com.ss.android.ugc.aweme.search.abtest.settings;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("search_filter_extra_search_fixed")
/* loaded from: classes20.dex */
public final class SearchFilterExtraSearchFixedSettings {
    public static final SearchFilterExtraSearchFixedSettings INSTANCE = new SearchFilterExtraSearchFixedSettings();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(586));

    public final boolean getEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
