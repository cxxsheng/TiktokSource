package com.ss.bytertc.engine.type;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes45.dex */
public enum RemoteUserPriority {
    REMOTE_USER_PRIORITY_LOW(0),
    REMOTE_USER_PRIORITY_MEDIUM(100),
    REMOTE_USER_PRIORITY_HIGH(CameraPositionSearchWaitTime.DEFAULT);

    public int value;

    public int value() {
        return this.value;
    }

    RemoteUserPriority(int i) {
        this.value = i;
    }
}
