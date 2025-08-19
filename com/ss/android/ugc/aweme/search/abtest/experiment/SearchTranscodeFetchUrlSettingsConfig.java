package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("search_transcode_fetch_url_settings_config")
/* loaded from: classes13.dex */
public final class SearchTranscodeFetchUrlSettingsConfig {

    @Group(isDefault = true, value = "默认配置")
    public static final Map<String, Object> LIZ;
    public static final Lazy LIZIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("search_transcode_enable_fetch_url", Boolean.TRUE);
        linkedHashMap.put("search_transcode_fetch_url_check_token", "51225718");
        LIZ = linkedHashMap;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(856));
    }
}
