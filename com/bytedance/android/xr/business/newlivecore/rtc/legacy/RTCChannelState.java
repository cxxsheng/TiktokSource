package com.bytedance.android.xr.business.newlivecore.rtc.legacy;

import X.C0P07;

/* loaded from: classes8.dex */
public final class RTCChannelState {
    public ChannelState LIZ = ChannelState.CHANNEL_STATE_NONE;

    public enum ChannelState {
        CHANNEL_STATE_NONE,
        CHANNEL_STATE_JOIN_CHANNEL,
        CHANNEL_STATE_JOIN_CHANNEL_SUCCESS,
        CHANNEL_STATE_LEAVE_CHANNEL,
        CHANNEL_STATE_LEAVE_CHANNEL_SUCCESS
    }

    public final void LIZ() {
        ChannelState channelState;
        ChannelState channelState2 = ChannelState.CHANNEL_STATE_LEAVE_CHANNEL;
        synchronized (this) {
            int i = C0P07.LIZ[channelState2.ordinal()];
            if (i == 1) {
                ChannelState channelState3 = this.LIZ;
                if (channelState3 == ChannelState.CHANNEL_STATE_NONE || channelState3 == channelState2 || channelState3 == ChannelState.CHANNEL_STATE_LEAVE_CHANNEL_SUCCESS) {
                    this.LIZ = channelState2;
                }
            } else if (i != 2) {
                if ((i == 3 || i == 4) && ((channelState = this.LIZ) == ChannelState.CHANNEL_STATE_JOIN_CHANNEL || channelState == ChannelState.CHANNEL_STATE_JOIN_CHANNEL_SUCCESS)) {
                    this.LIZ = channelState2;
                }
            } else if (this.LIZ == ChannelState.CHANNEL_STATE_JOIN_CHANNEL) {
                this.LIZ = channelState2;
            }
        }
    }
}
