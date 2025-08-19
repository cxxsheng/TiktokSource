package com.bytedance.minigame.merge.app.minigame.live.ipc.socket;

/* loaded from: classes35.dex */
public interface ISocketDataHandler {
    void onClientConnected(String str);

    boolean onDataReceived(DataPacket dataPacket);

    void onRemoteConnectionClosed(String str);
}
