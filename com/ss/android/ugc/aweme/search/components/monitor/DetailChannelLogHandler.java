package com.ss.android.ugc.aweme.search.components.monitor;

import X.C228300ne;
import X.C888760Yn1;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.ParamsBundle;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.components.tool.ChannelLogDataWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class DetailChannelLogHandler implements ChannelLogHandler {
    public ChannelLogDataWrapper channelLogDataWrapper;

    public final ChannelLogDataWrapper getChannelLogDataWrapper() {
        return this.channelLogDataWrapper;
    }

    public DetailChannelLogHandler() {
        this(null);
    }

    public final void setChannelLogDataWrapper(ChannelLogDataWrapper channelLogDataWrapper) {
        this.channelLogDataWrapper = channelLogDataWrapper;
    }

    public DetailChannelLogHandler(ChannelLogDataWrapper channelLogDataWrapper) {
        this.channelLogDataWrapper = channelLogDataWrapper;
    }

    @Override // com.ss.android.ugc.aweme.search.components.monitor.ChannelLogHandler
    public Map<String, String> handleLogData(String eventName, ParamsBundle paramsBundle) {
        Aweme aweme;
        ChannelLogData channelLogData;
        String aid;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Set<String> coverWhiteList = null;
        if (paramsBundle != null) {
            aweme = (Aweme) paramsBundle.get(Aweme.class);
        } else {
            aweme = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (aweme != null) {
            if (C228300ne.LIZ) {
                if (aweme.isLive()) {
                    aid = aweme.getGroupId();
                } else {
                    aid = aweme.getAid();
                }
                if (aid != null) {
                    linkedHashMap.put("list_item_id", aid);
                }
            } else {
                String groupId = aweme.getGroupId();
                if (groupId != null) {
                    linkedHashMap.put("list_item_id", groupId);
                }
            }
        }
        C888760Yn1 c888760Yn1 = ChannelLogData.Companion;
        ChannelLogDataWrapper channelLogDataWrapper = this.channelLogDataWrapper;
        if (channelLogDataWrapper != null) {
            channelLogData = channelLogDataWrapper.getChannelLogData();
        } else {
            channelLogData = null;
        }
        ChannelLogDataWrapper channelLogDataWrapper2 = this.channelLogDataWrapper;
        if (channelLogDataWrapper2 != null) {
            coverWhiteList = channelLogDataWrapper2.getCoverWhiteList();
        }
        c888760Yn1.getClass();
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_params", GsonUtil.toJson(C888760Yn1.LIZIZ(linkedHashMap, channelLogData, coverWhiteList, true))));
    }
}
