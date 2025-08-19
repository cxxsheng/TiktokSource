package com.ss.android.ugc.aweme.commercialize.setting;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@SettingsKey("search_ad_opt_enable")
/* loaded from: classes15.dex */
public final class SearchAdMonitorSetting {
    public static final SearchAdMonitorSetting INSTANCE = new SearchAdMonitorSetting();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(49));

    public final boolean isOpen() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
