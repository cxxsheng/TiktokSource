package com.bytedance.minigame.merge.app.minigame.live.ipc.socket;

import X.C0J9U;
import android.net.LocalSocket;
import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapphost.AppBrandLogger;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes35.dex */
public abstract class IPCSocket {
    public static final AtomicInteger RECEIVE_THREAD_NO = new AtomicInteger();
    public volatile boolean isClosed;
    public volatile ISocketCallback mCallback;
    public LocalSocket mLocalSocket;
    public byte[] mReceiveAudioBuffer;
    public byte[] mReceiveDataBuffer;
    public Thread mReceiveThread;
    public byte[] mReceiveVideoBuffer;
    public final String mSocketPort;
    public String TAG = "GLive.base.ipc.socket";
    public final Object mSendLock = new Object();
    public final Object mRecieveLock = new Object();
    public String mSocketPid = String.valueOf(Process.myPid());

    public interface ISocketCallback {
        void onDataReceived(DataPacket dataPacket);

        void onRemoteConnectionClosed(String str);
    }

    public abstract void processData(byte[] bArr);

    public boolean isConnected() {
        LocalSocket localSocket = this.mLocalSocket;
        if (localSocket != null && localSocket.isConnected() && !this.isClosed) {
            return true;
        }
        return false;
    }

    public void callbackConnectionClosed() {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callbackConnectionClosed:");
        sb.append(this.mSocketPid);
        AppBrandLogger.e(str, StringBuilderCache.release(sb));
        this.isClosed = true;
        ISocketCallback iSocketCallback = this.mCallback;
        if (iSocketCallback != null) {
            iSocketCallback.onRemoteConnectionClosed(this.mSocketPid);
        }
    }

    private void resyncInput() throws IOException {
        int i;
        try {
            InputStream inputStream = this.mLocalSocket.getInputStream();
            byte[] bArr = new byte[18];
            byte[] bytes = "SYN_RESYN".getBytes();
            synchronized (this.mRecieveLock) {
                loop0: do {
                    bArr[0] = (byte) inputStream.read();
                    int i2 = 0;
                    do {
                        if ((-i2) < 0) {
                            i = (-i2) + 18;
                        } else {
                            i = -i2;
                        }
                        if (bArr[i] == bytes[8 - i2]) {
                            if (i2 == 8) {
                                break loop0;
                            } else {
                                i2++;
                            }
                        } else {
                            break;
                        }
                    } while (i2 < 9);
                } while (0 == 0);
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.ip.soc1.ipc", "res19inp", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.e(this.TAG, "resync exception", e);
        }
    }

    public void receiveData() {
        AppBrandLogger.d(this.TAG, "receiveData: reading...");
        byte[] bArr = new byte[18];
        do {
            try {
                recieveHeader(this.mLocalSocket.getInputStream(), bArr);
                processData(bArr);
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.ip.soc1.ipc", "rec1d", "java/io/IOException", ProfileManager.VERSION);
                if (String.valueOf(e.getMessage()).contains("socket")) {
                    callbackConnectionClosed();
                }
                AppBrandLogger.w(this.TAG, "receive data failed", e);
                return;
            }
        } while (!ThreadMethodProxy.currentThread().isInterrupted());
    }

    public void release() {
        Thread thread;
        try {
            try {
                this.isClosed = true;
                this.mCallback = null;
                this.mLocalSocket.close();
                thread = this.mReceiveThread;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.ip.soc1.ipc", "rel", "java/io/IOException", ProfileManager.VERSION);
                AppBrandLogger.e(this.TAG, "release socket failed", e);
                thread = this.mReceiveThread;
                if (thread != null) {
                }
            }
            if (thread != null) {
                thread.interrupt();
                this.mReceiveThread = null;
            }
        } catch (Throwable th) {
            Thread thread2 = this.mReceiveThread;
            if (thread2 != null) {
                thread2.interrupt();
                this.mReceiveThread = null;
            }
            throw th;
        }
    }

    public void callbackDataReceived(DataPacket dataPacket) {
        ISocketCallback iSocketCallback;
        if (dataPacket != null && (iSocketCallback = this.mCallback) != null) {
            iSocketCallback.onDataReceived(dataPacket);
        }
    }

    public void postSendData(final DataPacket dataPacket) {
        C0J9U.LJFF(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCSocket.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                IPCSocket.this.directSendData(dataPacket);
            }
        }, ThreadPools.longIO(), true);
    }

    public IPCSocket(String str) {
        this.mSocketPort = str;
    }

    public void directSendData(DataPacket dataPacket) {
        if (dataPacket == null || !validateData(IPCUtils.encodeHeader(dataPacket), dataPacket.data)) {
            return;
        }
        try {
            synchronized (this.mSendLock) {
                OutputStream outputStream = this.mLocalSocket.getOutputStream();
                outputStream.flush();
                outputStream.write(IPCUtils.encodeHeader(dataPacket));
                outputStream.flush();
                outputStream.write(dataPacket.data);
                outputStream.flush();
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.ip.soc1.ipc", "dir1send", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.w(this.TAG, "internal send data failed", e);
            callbackConnectionClosed();
        }
    }

    public DataPacket readDataPacket(byte[] bArr) throws IOException {
        byte[] bArr2;
        DataPacket dataPacketDecodeHeader = IPCUtils.decodeHeader(bArr);
        int i = (int) dataPacketDecodeHeader.data_len;
        try {
            byte b = dataPacketDecodeHeader.type;
            if (b == 2) {
                byte[] bArr3 = this.mReceiveAudioBuffer;
                if (bArr3 == null || bArr3.length < i) {
                    this.mReceiveAudioBuffer = new byte[i];
                }
                bArr2 = this.mReceiveAudioBuffer;
            } else if (b == 1) {
                byte[] bArr4 = this.mReceiveVideoBuffer;
                if (bArr4 == null || bArr4.length < i) {
                    this.mReceiveVideoBuffer = new byte[i];
                }
                bArr2 = this.mReceiveVideoBuffer;
            } else {
                if (b != 3 || i <= 0) {
                    return null;
                }
                bArr2 = new byte[i];
            }
            byte[] bArr5 = this.mReceiveDataBuffer;
            if (bArr5 == null || bArr5.length < i) {
                this.mReceiveDataBuffer = new byte[i];
            }
            synchronized (this.mRecieveLock) {
                int i2 = 0;
                while (true) {
                    long j = i2;
                    if (j < dataPacketDecodeHeader.data_len) {
                        try {
                            int i3 = this.mLocalSocket.getInputStream().read(this.mReceiveDataBuffer, i2, (int) (dataPacketDecodeHeader.data_len - j));
                            if (i3 < 0) {
                                return null;
                            }
                            i2 += i3;
                        } catch (IOException | IndexOutOfBoundsException e) {
                            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.ip.soc1.ipc", "readpac2", "java/io/IOException", ProfileManager.VERSION);
                            AppBrandLogger.e(this.TAG, "revieve data body failed", e);
                            return null;
                        }
                    } else {
                        System.arraycopy(this.mReceiveDataBuffer, 0, bArr2, 0, i2);
                        dataPacketDecodeHeader.data = bArr2;
                        return dataPacketDecodeHeader;
                    }
                }
            }
        } catch (OutOfMemoryError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.mi.me.ap.mi.l.ip.soc1.ipc", "readpac2", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
            resyncInput();
            return null;
        }
    }

    private boolean validateData(byte[] bArr, byte[] bArr2) {
        if (IPCUtils.decodeLong(bArr, 6) != bArr2.length) {
            return false;
        }
        return true;
    }

    private void recieveHeader(InputStream inputStream, byte[] bArr) {
        synchronized (this.mRecieveLock) {
            int i = 0;
            do {
                int i2 = inputStream.read(bArr, i, 18 - i);
                if (i2 >= 0) {
                    i += i2;
                } else {
                    throw new IOException("socket closed");
                }
            } while (i < 18);
        }
    }

    public void directSendData(byte[] bArr, byte[] bArr2) {
        if (!validateData(bArr, bArr2)) {
            return;
        }
        synchronized (this.mSendLock) {
            try {
                OutputStream outputStream = this.mLocalSocket.getOutputStream();
                outputStream.flush();
                outputStream.write(bArr);
                outputStream.flush();
                outputStream.write(bArr2);
                outputStream.flush();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.ip.soc1.ipc", "dir1send", "java/io/IOException", ProfileManager.VERSION);
                AppBrandLogger.e(this.TAG, "direct send data failed", e);
                callbackConnectionClosed();
            }
        }
    }

    public synchronized void init(LocalSocket localSocket, ISocketCallback iSocketCallback) {
        this.mLocalSocket = localSocket;
        this.mCallback = iSocketCallback;
        try {
            this.mLocalSocket.setSendBufferSize(10485760);
            this.mLocalSocket.setReceiveBufferSize(10485760);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.ip.soc1.ipc", "in", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.e(this.TAG, "init socket failed", e);
        }
        TransmitThread transmitThread = new TransmitThread(this.TAG + "#" + RECEIVE_THREAD_NO.incrementAndGet()) { // from class: com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCSocket.1
            public CallbackRunnable _d_p;

            @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    StackCarrier.replay((IContextGetter) this);
                    com_bytedance_minigame_merge_app_minigame_live_ipc_socket_IPCSocket$1_fork_by_async_run();
                } finally {
                    StackCarrier.restore((IContextGetter) this);
                }
            }

            public void com_bytedance_minigame_merge_app_minigame_live_ipc_socket_IPCSocket$1_fork_by_async_run() {
                IPCSocket.this.receiveData();
            }
        };
        this.mReceiveThread = transmitThread;
        ThreadMethodProxy.start(transmitThread);
        this.isClosed = false;
    }
}
