package com.bytedance.jarvis.experiencemap.constant.impl.issue;

import X.C1282230jMY;
import com.bytedance.jarvis.experiencemap.constant.impl.All;

/* loaded from: classes21.dex */
public enum PerfInfo {
    BOOT_PERF(1),
    FEED_PERF(2),
    FLUENCY_PERF(3),
    POWER_PERF(4),
    STORAGE_PERF(5),
    TRAFFIC_PERF(6),
    PLAY_PERF(7),
    SYSTEM_PERF(8),
    MEMORY_PERF(9),
    FEEDBACK_PERF(10),
    LYNX_PERF(11);

    public final int mode;

    public int value() {
        return this.mode;
    }

    public long getGroupId() {
        return C1282230jMY.LIZ(All.USER_ISSUE.value(), Issue.PERF.value(), this.mode, 255L);
    }

    public long getId() {
        return C1282230jMY.LIZ(All.USER_ISSUE.value(), Issue.PERF.value(), this.mode, 0L);
    }

    public long getId(int i) {
        return C1282230jMY.LIZ(All.USER_ISSUE.value(), Issue.PERF.value(), this.mode, i);
    }

    PerfInfo(int i) {
        this.mode = i;
    }
}
