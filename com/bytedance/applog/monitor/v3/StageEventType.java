package com.bytedance.applog.monitor.v3;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes37.dex */
public enum StageEventType {
    V3_EVENT(0),
    V1_EVENT(1),
    LOG_DATA(2),
    LAUNCH(3),
    TERMINATE(4),
    ITEM_IMPRESSION(5);

    public final int label;

    public int getLabel() {
        return this.label;
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(name());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(this.label);
        return StringBuilderCache.release(sb);
    }

    public static StageEventType fromLabel(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return V3_EVENT;
                    }
                    return TERMINATE;
                }
                return LAUNCH;
            }
            return LOG_DATA;
        }
        return V1_EVENT;
    }

    public static StageEventType parse(String str) {
        for (StageEventType stageEventType : values()) {
            if (stageEventType.name().equals(str)) {
                return stageEventType;
            }
        }
        return V3_EVENT;
    }

    StageEventType(int i) {
        this.label = i;
    }
}
