package com.ss.android.ugc.aweme.search.abtest.settings;

import X.C2335141GMb;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;

@SettingsKey("search_common_fallback_settings")
/* loaded from: classes48.dex */
public final class SearchCommonFallbackSettings {

    @Group(isDefault = true, value = "默认")
    public static final C2335141GMb LIZ = new Object() { // from class: X.1GMb

        @SerializedName("widget_config_weak_reference")
        public final boolean LIZ = true;
    };
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(221));
}
