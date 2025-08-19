package com.ss.android.ugc.aweme.search.abtest.settings;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@SettingsKey("enable_rank_from_server_first")
/* loaded from: classes15.dex */
public final class SearchLynxCardPreferWhichRank {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(451));

    @JvmStatic
    public static final boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 0) {
            return true;
        }
        return false;
    }
}
