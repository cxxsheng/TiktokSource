package com.bytedance.android.xr.business.newlivecore;

/* loaded from: classes31.dex */
public final class XRBaseModularizationConfig {

    public enum RtcEnvironment {
        ONLINE,
        BOE,
        TEST
    }

    /* loaded from: classes8.dex */
    public enum ChannelProfile {
        CHANNEL_PROFILE_COMMUNICATION(0),
        CHANNEL_PROFILE_LIVE_BROADCASTING(1),
        CHANNEL_PROFILE_GAME(2),
        CHANNEL_PROFILE_CLOUD_GAME(3);

        public int channelProfileNumber;

        public String getStringNum() {
            return Integer.toString(this.channelProfileNumber);
        }

        ChannelProfile(int i) {
            this.channelProfileNumber = i;
        }
    }
}
