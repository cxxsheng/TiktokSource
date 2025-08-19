package com.ss.android.ugc.aweme.settings;

import X.C0UQ0;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("request_tag_auto_callers")
/* loaded from: classes13.dex */
public final class RequestTagAutoCallersSettings {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf("/common", "/location/bytelocation/v1/settings", "/api/plugin/config/v2/", "/api/plugin/config/v3/", "/api/ad/v1/scheme/report/", "/api/ad/v1/scheme/query/", "/model/api/arithmetics", "/effect/api/v3/effect/preload", "/aweme/ughun/static_settings/", "/aweme/ughun/dynamic_settings/", "/aweme/v2/material/continue/", "/aweme/v1/efficiency_portrait/", "/aweme/v1/poi/feed/bar/", "/passport/general/login_guiding_strategy/", "/aweme/v1/poi/feed/bar/", "/common_config/v1/info", "/service/settings/v2/");

    @Group("默认")
    public static final C0UQ0 LIZIZ = new C0UQ0(false, null, 3, null);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(934));
}
