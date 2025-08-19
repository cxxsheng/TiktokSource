package com.ss.android.ugc.aweme.discover;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("search_keyword_change_trans_event_white_list")
/* loaded from: classes20.dex */
public final class SearchTransEventWhiteListConfig {

    @Group(isDefault = true, value = "默认")
    public static final String[] LIZ = {"click_poi_guide"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(53));

    public static String[] LIZ() {
        return (String[]) LIZIZ.getValue();
    }
}
