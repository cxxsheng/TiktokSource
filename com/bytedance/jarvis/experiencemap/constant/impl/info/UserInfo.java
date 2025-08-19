package com.bytedance.jarvis.experiencemap.constant.impl.info;

import X.C1282230jMY;
import com.bytedance.jarvis.experiencemap.constant.impl.All;

/* loaded from: classes21.dex */
public enum UserInfo {
    USER(0),
    DEVICE(1),
    SPATIAL(2),
    RUNTIME(3);

    public final int type;

    public int value() {
        return this.type;
    }

    public long getGroupId() {
        return C1282230jMY.LIZ(All.USER_INFO.value(), this.type, 255L, 255L);
    }

    public long getId() {
        return C1282230jMY.LIZ(All.USER_INFO.value(), this.type, 0L, 0L);
    }

    UserInfo(int i) {
        this.type = i;
    }
}
