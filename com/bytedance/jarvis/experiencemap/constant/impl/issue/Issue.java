package com.bytedance.jarvis.experiencemap.constant.impl.issue;

import X.C1282230jMY;
import com.bytedance.jarvis.experiencemap.constant.impl.All;

/* loaded from: classes21.dex */
public enum Issue {
    CRASH(0),
    PERF(1),
    FEATURE(2);

    public final int type;

    public int value() {
        return this.type;
    }

    public long getGroupId() {
        return C1282230jMY.LIZ(All.USER_ISSUE.value(), this.type, 255L, 255L);
    }

    public long getId() {
        return C1282230jMY.LIZ(All.USER_ISSUE.value(), this.type, 0L, 0L);
    }

    Issue(int i) {
        this.type = i;
    }
}
