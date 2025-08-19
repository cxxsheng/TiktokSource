package com.ss.android.ugc.aweme.search.model.card;

import com.ss.android.ugc.aweme.discover.mixfeed.LogControl;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import java.util.Map;

/* loaded from: classes15.dex */
public interface IChannelLogData {
    ChannelLogData getChannelLogData();

    LogControl getLogControl();

    String getSendBackStr();

    Map<String, String> getServerLogData();

    Map<String, Object> getSubcardCommonData();

    void setChannelLogData(ChannelLogData channelLogData);

    void setSendBackStr(String str);
}
