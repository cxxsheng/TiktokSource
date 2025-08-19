package com.bytedance.applog.priority.original;

import X.C21682819mh;

/* loaded from: classes41.dex */
public enum Model$EventType {
    V3(0, "event_v3"),
    V1(1, "event_v1"),
    LogData(2, "log_data"),
    Launch(3, "launch"),
    Terminate(4, "terminate"),
    Impression(5, "item_impression"),
    ForwardV3(6, "forward_v3"),
    Unknown(99, "unknown");

    public static final C21682819mh Companion = new C21682819mh();
    public final String alias;
    public final int type;

    public final String getAlias() {
        return this.alias;
    }

    public final int getType() {
        return this.type;
    }

    Model$EventType(int i, String str) {
        this.type = i;
        this.alias = str;
    }
}
