package com.ss.android.ugc.aweme.discover.mob;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@SettingsKey("page_config_user_common")
/* loaded from: classes15.dex */
public final class SearchPageConfigSettings {
    public static final SearchPageConfigSettings INSTANCE = new SearchPageConfigSettings();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(284));

    public final boolean getIS_OPEN() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
