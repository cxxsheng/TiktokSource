package com.bytedance.minigame.merge.app.minigame.live.ipc.socket;

import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCSocket;
import com.tt.miniapphost.AppBrandLogger;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes35.dex */
public class IPCClient implements IPCSocket.ISocketCallback {
    public final IPCClientSocket mAudioDataSocket;
    public final List<ISocketDataHandler> mHandlers = new CopyOnWriteArrayList();
    public final IPCClientSocket mMethodSocket;
    public final IPCClientSocket mVideoDataSocket;

    public boolean isConnected() {
        if (this.mAudioDataSocket.isConnected() && this.mVideoDataSocket.isConnected() && this.mMethodSocket.isConnected()) {
            return true;
        }
        return false;
    }

    public void disconnectServer() {
        if (!isConnected()) {
            return;
        }
        sendMethodPacketNow(IPCUtils.buildMethodPacket("method_process_state_changed", 1));
        this.mAudioDataSocket.release();
        this.mVideoDataSocket.release();
        this.mMethodSocket.release();
    }

    public void tryConnectServer() throws IOException {
        if (isConnected()) {
            return;
        }
        AppBrandLogger.d("GLive.client.ipc.socket.manager", "tryConnectServer");
        if (!this.mAudioDataSocket.isConnected()) {
            this.mAudioDataSocket.connectServer(false, this);
        }
        if (!this.mVideoDataSocket.isConnected()) {
            this.mVideoDataSocket.connectServer(false, this);
        }
        if (!this.mMethodSocket.isConnected()) {
            this.mMethodSocket.connectServer(true, this);
        }
    }

    public void registerHandler(ISocketDataHandler iSocketDataHandler) {
        this.mHandlers.add(iSocketDataHandler);
    }

    public void sendMethodPacket(DataPacket dataPacket) {
        if (dataPacket == null) {
            return;
        }
        if (!this.mMethodSocket.isConnected()) {
            AppBrandLogger.w("GLive.client.ipc.socket.manager", "sendMethodPacket canceled: socket not connected");
        } else {
            this.mMethodSocket.postSendData(dataPacket);
        }
    }

    public void sendMethodPacketNow(DataPacket dataPacket) {
        if (dataPacket == null) {
            return;
        }
        if (!this.mMethodSocket.isConnected()) {
            AppBrandLogger.e("GLive.client.ipc.socket.manager", "sendMethodPacket canceled: socket not connected");
        } else {
            this.mMethodSocket.directSendData(dataPacket);
        }
    }

    public IPCClient(String str) {
        AppBrandLogger.d("GLive.client.ipc.socket.manager", "port:", str);
        this.mAudioDataSocket = new IPCClientSocket(str);
        this.mVideoDataSocket = new IPCClientSocket(str);
        this.mMethodSocket = new IPCClientSocket(str);
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCSocket.ISocketCallback
    public void onDataReceived(DataPacket dataPacket) {
        AppBrandLogger.d("GLive.client.ipc.socket.manager", "onDataReceived Packet:", String.valueOf(dataPacket));
        Iterator<ISocketDataHandler> it = this.mHandlers.iterator();
        while (it.hasNext() && !it.next().onDataReceived(dataPacket)) {
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCSocket.ISocketCallback
    public void onRemoteConnectionClosed(String str) {
        this.mAudioDataSocket.release();
        this.mVideoDataSocket.release();
        this.mMethodSocket.release();
        Iterator<ISocketDataHandler> it = this.mHandlers.iterator();
        while (it.hasNext()) {
            it.next().onRemoteConnectionClosed(str);
        }
    }

    public void sendDataRow(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr2 != null) {
            if (this.mAudioDataSocket.isConnected() && this.mVideoDataSocket.isConnected()) {
                if (bArr[1] == 1) {
                    this.mVideoDataSocket.directSendData(bArr, bArr2);
                }
                if (bArr[1] == 2) {
                    this.mAudioDataSocket.directSendData(bArr, bArr2);
                    return;
                }
                return;
            }
            AppBrandLogger.e("GLive.client.ipc.socket.manager", "sendDataRow canceled: socket not connected");
        }
    }
}
