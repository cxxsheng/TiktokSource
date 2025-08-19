package com.ss.android.ugc.aweme.search.abtest.settings;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@SettingsKey("related_search_enable_style_opt")
/* loaded from: classes15.dex */
public final class RelatedSearchEnableStyleOptSettings {
    public static final RelatedSearchEnableStyleOptSettings INSTANCE = new RelatedSearchEnableStyleOptSettings();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(447));

    public final boolean getEnabled() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
