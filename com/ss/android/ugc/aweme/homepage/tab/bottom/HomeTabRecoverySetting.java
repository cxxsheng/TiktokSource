package com.ss.android.ugc.aweme.homepage.tab.bottom;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;

@SettingsKey("home_tab_visibility_auto_recover")
/* loaded from: classes47.dex */
public final class HomeTabRecoverySetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(342));

    public static boolean LIZ(long j) {
        if ((((Number) LIZ.getValue()).longValue() & j) == j) {
            return true;
        }
        return false;
    }
}
