package com.bytedance.common.wschannel.event;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class ConnectEvent {
    public final ConnectionState connectionState;
    public final int mChannelId;
    public final ChannelType mType;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConnectEvent{mType=");
        sb.append(this.mType);
        sb.append(", connectionState=");
        sb.append(this.connectionState);
        sb.append(", mChannelId=");
        sb.append(this.mChannelId);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public ConnectEvent(ConnectionState connectionState, ChannelType channelType, int i) {
        this.connectionState = connectionState;
        this.mType = channelType;
        this.mChannelId = i;
    }
}
