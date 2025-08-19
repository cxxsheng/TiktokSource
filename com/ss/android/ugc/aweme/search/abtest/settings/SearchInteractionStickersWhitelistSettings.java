package com.ss.android.ugc.aweme.search.abtest.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@SettingsKey("search_interaction_stickers_whitelist_v3_settings")
/* loaded from: classes15.dex */
public final class SearchInteractionStickersWhitelistSettings {

    @Group(isDefault = true, value = "")
    public static final String[] LIZ = new String[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(450));

    public static boolean LIZ(Integer num) {
        if (num != null) {
            num.intValue();
            return ((List) LIZIZ.getValue()).contains(num.toString());
        }
        return false;
    }
}
