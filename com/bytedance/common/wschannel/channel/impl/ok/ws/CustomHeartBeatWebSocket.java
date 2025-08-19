package com.bytedance.common.wschannel.channel.impl.ok.ws;

import okhttp3.WebSocket;

/* loaded from: classes47.dex */
public interface CustomHeartBeatWebSocket extends WebSocket {
    void sendPing();
}
