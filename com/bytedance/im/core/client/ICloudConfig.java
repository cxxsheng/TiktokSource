package com.bytedance.im.core.client;

import com.bytedance.im.core.proto.Config;
import java.util.List;

/* loaded from: classes37.dex */
public interface ICloudConfig {
    boolean autoPollingWhenNoWs();

    int getConversationMsgRepairCount();

    long getConversationMsgRepairInterval();

    float getConversationMsgRepairRatio();

    long getConversationMsgRepairStart();

    float getDBReportRate();

    long getDefaultPollingMsgInterval();

    long getP2PMinInterval();

    long getRecentMsgInterval();

    boolean isAutoPollingMsgEnabled();

    boolean isForceHttpCmd(int i);

    boolean isP2PEnabled();

    boolean isRepairEnabled();

    boolean isTriggerPollingMsgEnabled();

    void loadConfig(List<Config> list);
}
