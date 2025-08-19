package com.ss.android.ugc.aweme.search.utils.channellog.handler;

import com.ss.android.ugc.aweme.search.ParamsBundle;
import com.ss.android.ugc.aweme.search.components.monitor.ChannelLogHandler;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class CommonChannelLogHandler implements ChannelLogHandler {
    public Map<String, String> data;

    public final Map<String, String> getData() {
        return this.data;
    }

    public final void setData(Map<String, String> map) {
        this.data = map;
    }

    public CommonChannelLogHandler(Map<String, String> map) {
        this.data = map;
    }

    @Override // com.ss.android.ugc.aweme.search.components.monitor.ChannelLogHandler
    public Map<String, String> handleLogData(String eventName, ParamsBundle paramsBundle) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Map<String, String> map = this.data;
        if (map == null) {
            return new LinkedHashMap();
        }
        return map;
    }
}
