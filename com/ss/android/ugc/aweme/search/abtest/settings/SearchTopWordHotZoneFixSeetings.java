package com.ss.android.ugc.aweme.search.abtest.settings;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("search_topword_hotzone_fix")
/* loaded from: classes20.dex */
public final class SearchTopWordHotZoneFixSeetings {
    public static final SearchTopWordHotZoneFixSeetings INSTANCE = new SearchTopWordHotZoneFixSeetings();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(597));

    public final boolean notHit() {
        return !((Boolean) LIZ.getValue()).booleanValue();
    }
}
