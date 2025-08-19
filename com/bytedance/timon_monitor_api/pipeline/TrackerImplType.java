package com.bytedance.timon_monitor_api.pipeline;

/* loaded from: classes21.dex */
public enum TrackerImplType {
    Empty(0),
    SingleThread(1),
    ScenceId(2),
    MultiThread(3);

    public final int type;

    public final int getType() {
        return this.type;
    }

    TrackerImplType(int i) {
        this.type = i;
    }
}
