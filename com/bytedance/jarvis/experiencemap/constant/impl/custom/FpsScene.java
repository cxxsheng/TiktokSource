package com.bytedance.jarvis.experiencemap.constant.impl.custom;

import X.C1282230jMY;
import com.bytedance.jarvis.experiencemap.constant.impl.All;

/* loaded from: classes21.dex */
public enum FpsScene {
    ENTER(1),
    EXIT(2);

    public final int mode;

    public int value() {
        return this.mode;
    }

    public long getGroupId() {
        return C1282230jMY.LIZ(All.USER_CUSTOM.value(), Custom.FPS_SCENE.value(), this.mode, 255L);
    }

    public long getId() {
        return C1282230jMY.LIZ(All.USER_CUSTOM.value(), Custom.FPS_SCENE.value(), this.mode, 0L);
    }

    FpsScene(int i) {
        this.mode = i;
    }
}
