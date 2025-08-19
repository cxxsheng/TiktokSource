package com.bytedance.jarvis.experiencemap.constant.impl.issue;

import X.C1282230jMY;
import com.bytedance.jarvis.experiencemap.constant.impl.All;

/* loaded from: classes21.dex */
public enum Crash {
    ANR(1),
    OOM(2),
    JAVA(3),
    NATIVE(4);

    public final int mode;

    public int value() {
        return this.mode;
    }

    public long getGroupId() {
        return C1282230jMY.LIZ(All.USER_ISSUE.value(), Issue.CRASH.value(), this.mode, 255L);
    }

    public long getId() {
        return C1282230jMY.LIZ(All.USER_ISSUE.value(), Issue.CRASH.value(), this.mode, 0L);
    }

    Crash(int i) {
        this.mode = i;
    }
}
