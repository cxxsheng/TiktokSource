package com.bytedance.minigame.merge.app.minigame.live.ipc.socket;

import android.net.LocalSocket;
import android.net.LocalSocketAddress;
import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCSocket;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes35.dex */
public class IPCClientSocket extends IPCSocket {
    private void sendResync() throws IOException {
        try {
            OutputStream outputStream = this.mLocalSocket.getOutputStream();
            synchronized (this.mSendLock) {
                outputStream.flush();
                outputStream.write("SYN_RESYN".getBytes());
                outputStream.flush();
                outputStream.write(new byte[9]);
                outputStream.flush();
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.ip.soc1.ipc3", "senres19", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("GLive.client.ipc.socket", "send rematch failed", e);
        }
    }

    public IPCClientSocket(String str) {
        super(str);
        this.TAG = "GLive.client.ipc.socket";
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCSocket
    public void processData(byte[] bArr) throws IOException {
        if (new String(bArr).startsWith("SYN")) {
            sendResync();
        } else {
            super.callbackDataReceived(readDataPacket(bArr));
        }
    }

    private void sendCurrentPid(boolean z) {
        int i;
        try {
            synchronized (this.mSendLock) {
                OutputStream outputStream = this.mLocalSocket.getOutputStream();
                outputStream.flush();
                outputStream.write("SYN_PID".getBytes());
                outputStream.write(new byte[18 - "SYN_PID".getBytes().length]);
                outputStream.flush();
                byte[] bArr = new byte[8];
                int iMyPid = Process.myPid();
                int i2 = 0;
                do {
                    int i3 = i2 + 1;
                    bArr[i2] = (byte) ((iMyPid >> (32 - (i3 * 8))) & 255);
                    i2 = i3;
                    i = 4;
                } while (i2 < 4);
                do {
                    bArr[i] = (byte) (((z ? 1 : 0) >> (32 - (((i - 4) + 1) * 8))) & 255);
                    i++;
                } while (i < 8);
                outputStream.write(bArr);
                outputStream.flush();
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.ip.soc1.ipc3", "sencupid", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.e("GLive.client.ipc.socket", "sendCurrentPid Failed.", e);
        }
    }

    public void connectServer(boolean z, IPCSocket.ISocketCallback iSocketCallback) throws IOException {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Socket connect Server.isDuplex?");
            sb.append(z);
            AppBrandLogger.d("GLive.client.ipc.socket", StringBuilderCache.release(sb));
            LocalSocket localSocket = new LocalSocket();
            this.mLocalSocket = localSocket;
            localSocket.connect(new LocalSocketAddress(this.mSocketPort));
            super.init(this.mLocalSocket, iSocketCallback);
            sendCurrentPid(z);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Socket connect Server & written pid.");
            sb2.append(z);
            AppBrandLogger.d("GLive.client.ipc.socket", StringBuilderCache.release(sb2));
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.ip.soc1.ipc3", "con9ser1", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("GLive.client.ipc.socket", "init failed", e);
        }
    }
}
