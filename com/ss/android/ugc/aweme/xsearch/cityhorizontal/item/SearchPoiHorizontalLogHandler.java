package com.ss.android.ugc.aweme.xsearch.cityhorizontal.item;

import com.ss.android.ugc.aweme.search.ParamsBundle;
import com.ss.android.ugc.aweme.search.components.monitor.ChannelLogHandler;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchPoiHorizontalLogHandler implements ChannelLogHandler {
    public final Map<String, String> map;

    public SearchPoiHorizontalLogHandler(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.map = map;
    }

    @Override // com.ss.android.ugc.aweme.search.components.monitor.ChannelLogHandler
    public Map<String, String> handleLogData(String eventName, ParamsBundle paramsBundle) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_params", GsonUtil.toJson(this.map)));
    }
}
