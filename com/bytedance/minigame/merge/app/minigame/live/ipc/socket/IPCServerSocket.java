package com.bytedance.minigame.merge.app.minigame.live.ipc.socket;

import android.net.LocalSocket;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCSocket;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapphost.AppBrandLogger;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

/* loaded from: classes35.dex */
public class IPCServerSocket extends IPCSocket {
    public boolean isDuplex;
    public Thread mHeartBeatThread;
    public IServerSocketCallback mServerSocketCallback;

    public interface IServerSocketCallback extends IPCSocket.ISocketCallback {
        void onReceivedRemotePid(String str, IPCServerSocket iPCServerSocket);
    }

    public boolean canWrite() {
        return this.isDuplex;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCSocket
    public void release() {
        super.release();
        Thread thread = this.mHeartBeatThread;
        if (thread != null) {
            thread.interrupt();
            this.mHeartBeatThread = null;
        }
    }

    private synchronized void keepHeartBeat() {
        if (this.mHeartBeatThread != null) {
            return;
        }
        TransmitThread transmitThread = new TransmitThread(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCServerSocket.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws InterruptedException {
                while (!ThreadMethodProxy.currentThread().isInterrupted()) {
                    try {
                        synchronized (IPCServerSocket.this.mSendLock) {
                            OutputStream outputStream = IPCServerSocket.this.mLocalSocket.getOutputStream();
                            outputStream.flush();
                            outputStream.write("SYN".getBytes());
                            outputStream.write(new byte[18 - "SYN".getBytes().length]);
                            outputStream.flush();
                        }
                        try {
                            Thread.sleep(PageSessionHandleDelay.DEFAULT);
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.ip.soc1.IPCServerSocket$1", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                            AppBrandLogger.e("GLive.server.ipc.socket", "heart beat interrupted", e);
                            return;
                        }
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.mi.me.ap.mi.l.ip.soc1.IPCServerSocket$1", "ru", "java/io/IOException", ProfileManager.VERSION);
                        if (!ThreadMethodProxy.currentThread().isInterrupted() && !IPCServerSocket.this.isClosed) {
                            AppBrandLogger.e("GLive.server.ipc.socket", "heart beat trigger remote closed");
                            IPCServerSocket.this.callbackConnectionClosed();
                            IPCServerSocket.this.release();
                            return;
                        }
                        return;
                    }
                }
            }
        }, "heartBeatThread");
        this.mHeartBeatThread = transmitThread;
        ThreadMethodProxy.start(transmitThread);
    }

    private void onReceivedClientPid() throws IOException {
        boolean z;
        try {
            byte[] bArr = new byte[20];
            InputStream inputStream = this.mLocalSocket.getInputStream();
            synchronized (this.mRecieveLock) {
                int i = 0;
                do {
                    int i2 = inputStream.read(bArr, 0, 8 - i);
                    if (i2 >= 0) {
                        i += i2;
                    } else {
                        return;
                    }
                } while (i < 8);
                if (i == 8) {
                    int iDecodeInt = IPCUtils.decodeInt(Arrays.copyOfRange(bArr, 0, 4));
                    if (IPCUtils.decodeInt(Arrays.copyOfRange(bArr, 4, 8)) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.isDuplex = z;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Process ");
                    sb.append(iDecodeInt);
                    sb.append(" connect for first time, duplex?");
                    sb.append(this.isDuplex);
                    AppBrandLogger.i("GLive.server.ipc.socket", StringBuilderCache.release(sb));
                    String strValueOf = String.valueOf(iDecodeInt);
                    this.mSocketPid = strValueOf;
                    IServerSocketCallback iServerSocketCallback = this.mServerSocketCallback;
                    if (iServerSocketCallback != null) {
                        iServerSocketCallback.onReceivedRemotePid(strValueOf, this);
                    }
                    if (this.isDuplex) {
                        keepHeartBeat();
                    }
                }
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.ip.soc1.ipc4", "orec3clipid", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("GLive.server.ipc.socket", "onReceivedClientPid", e);
        }
    }

    public IPCServerSocket(String str) {
        super(str);
        this.TAG = "GLive.server.ipc.socket";
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCSocket
    public void processData(byte[] bArr) throws IOException {
        String str = new String(bArr);
        if (str.startsWith("SYN_PID")) {
            onReceivedClientPid();
        } else {
            if (str.startsWith("SYN_RESYN")) {
                return;
            }
            super.callbackDataReceived(readDataPacket(bArr));
        }
    }

    public void init(LocalSocket localSocket, IServerSocketCallback iServerSocketCallback) {
        super.init(localSocket, (IPCSocket.ISocketCallback) iServerSocketCallback);
        this.mServerSocketCallback = iServerSocketCallback;
    }
}
