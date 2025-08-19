package com.bytedance.jarvis.experiencemap.constant.impl;

import X.C1282230jMY;

/* loaded from: classes21.dex */
public enum All {
    USER_INFO(0),
    USER_SENSE(1),
    USER_ISSUE(2),
    USER_CUSTOM(3);

    public final int category;

    public int value() {
        return this.category;
    }

    public long getGroupId() {
        return C1282230jMY.LIZ(this.category, 255L, 255L, 255L);
    }

    public long getId() {
        return C1282230jMY.LIZ(this.category, 0L, 0L, 0L);
    }

    All(int i) {
        this.category = i;
    }
}
