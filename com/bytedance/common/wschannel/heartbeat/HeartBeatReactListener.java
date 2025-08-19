package com.bytedance.common.wschannel.heartbeat;

/* loaded from: classes49.dex */
public interface HeartBeatReactListener {
    void onHeartBeatTimeout();

    void onSendPing();
}
