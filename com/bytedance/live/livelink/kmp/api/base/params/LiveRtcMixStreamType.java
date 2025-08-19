package com.bytedance.live.livelink.kmp.api.base.params;

/* loaded from: classes8.dex */
public enum LiveRtcMixStreamType {
    SERVER_MIX(0),
    RTC_CLIENT_MIX(1),
    AUTO_MIX(2),
    DISABLE_MIX(3);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    LiveRtcMixStreamType(int i) {
        this.value = i;
    }
}
