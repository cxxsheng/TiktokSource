package com.ss.android.ugc.aweme.discover.commodity.absettings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@SettingsKey("search_ecom_advantage_point")
/* loaded from: classes45.dex */
public final class SearchHintIconControlSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final SearchHintIconControlConfig LIZ = new SearchHintIconControlConfig(true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(259));

    @JvmStatic
    public static final boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }
}
