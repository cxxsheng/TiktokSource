package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("search_log_id_listen_interceptor_config")
/* loaded from: classes20.dex */
public final class SearchLogIdListenInterceptorConfig {

    @Group(isDefault = true, value = "默认值")
    public static final Map<String, String> LIZ;
    public static final Lazy LIZIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("/aweme/v1/general/search/stream/", "general");
        linkedHashMap.put("/aweme/v1/general/search/single/", "general");
        linkedHashMap.put("/aweme/v2/search/general/stream/", "general");
        linkedHashMap.put("/aweme/v2/search/general/single/", "general");
        linkedHashMap.put("/aweme/v1/search/item/", UGCMonitor.TYPE_VIDEO);
        linkedHashMap.put("/aweme/v2/shop/search/aggregate/shopping/stream/", "goods");
        linkedHashMap.put("/aweme/v2/shop/search/aggregate/shopping/", "goods");
        linkedHashMap.put("/aweme/v2/search/live/", "live");
        linkedHashMap.put("/aweme/v1/search/experience/", "experience");
        linkedHashMap.put("/aweme/v1/discover/search/", "user");
        linkedHashMap.put("/aweme/v1/music/search/", "music");
        linkedHashMap.put("/aweme/v1/search/poi/vertical/stream/", "poi");
        linkedHashMap.put("/aweme/v1/search/poi/vertical/", "poi");
        linkedHashMap.put("/aweme/v2/search/challenge/", "hashtag");
        linkedHashMap.put("/aweme/v2/search/ai", "ai");
        linkedHashMap.put("/aweme/v2/search/ai/stream/", "ai_chat");
        linkedHashMap.put("/aweme/v1/home/search/item", "home");
        LIZ = linkedHashMap;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(107));
    }
}
