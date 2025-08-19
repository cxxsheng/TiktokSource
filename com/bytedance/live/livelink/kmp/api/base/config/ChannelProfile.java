package com.bytedance.live.livelink.kmp.api.base.config;

/* loaded from: classes8.dex */
public enum ChannelProfile {
    CHANNEL_PROFILE_COMMUNICATION(0),
    CHANNEL_PROFILE_LIVE_BROADCASTING(1),
    CHANNEL_PROFILE_GAME(2),
    CHANNEL_PROFILE_CLOUD_GAME(3);

    public final int channelProfileNumber;

    public final String getStringNum() {
        return String.valueOf(this.channelProfileNumber);
    }

    ChannelProfile(int i) {
        this.channelProfileNumber = i;
    }
}
