package com.bytedance.live.livelink.kmp.api.base.params;

/* loaded from: classes8.dex */
public enum LiveRtcVideoParamsMode {
    DEFAULT_LIVE_VIDEO_MODE(0),
    SERVER_LIVE_VIDEO_MODE(1),
    ONE_TO_ONE_lIVE_VIDEO_MODE(3);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    LiveRtcVideoParamsMode(int i) {
        this.value = i;
    }
}
