package com.bytedance.jarvis.experiencemap.constant.impl.custom;

import X.C1282230jMY;
import com.bytedance.jarvis.experiencemap.constant.impl.All;

/* loaded from: classes21.dex */
public enum Custom {
    FPS_SCENE(1),
    LYNX_SCENE(2),
    GENERAL_SCENE(3);

    public final int type;

    public int value() {
        return this.type;
    }

    public long getGroupId() {
        return C1282230jMY.LIZ(All.USER_CUSTOM.value(), this.type, 255L, 255L);
    }

    public long getId() {
        return C1282230jMY.LIZ(All.USER_CUSTOM.value(), this.type, 0L, 0L);
    }

    Custom(int i) {
        this.type = i;
    }
}
