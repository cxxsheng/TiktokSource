package com.bytedance.minigame.merge.app.minigame.live.ipc.socket;

import X.C0J9U;
import android.net.LocalServerSocket;
import android.net.LocalSocket;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCServerSocket;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapphost.AppBrandLogger;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class IPCServer implements IPCServerSocket.IServerSocketCallback {
    public final Map<String, List<IPCServerSocket>> mCurrentSockets;
    public List<ISocketDataHandler> mDataHandlers;
    public String mForegroundPid;
    public volatile boolean mServerReady;
    public volatile LocalServerSocket mServerSocket;
    public final String mSocketPort;

    public int getConnectedClientCount() {
        return this.mCurrentSockets.size();
    }

    public void listening() {
        AppBrandLogger.i("GLive.server.ipc.socket.manager", "start listening localSocket");
        while (this.mServerSocket != null && !ThreadMethodProxy.currentThread().isInterrupted()) {
            try {
                LocalSocket localSocketAccept = this.mServerSocket.accept();
                AppBrandLogger.i("GLive.server.ipc.socket.manager", "socket acquired");
                new IPCServerSocket(this.mSocketPort).init(localSocketAccept, (IPCServerSocket.IServerSocketCallback) this);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.ap.mi.l.ip.soc1.ipc2", "lis5", "java/lang/Throwable", ProfileManager.VERSION);
                AppBrandLogger.eWithThrowable("GLive.server.ipc.socket.manager", "server-listen exp", th);
            }
        }
        AppBrandLogger.i("GLive.server.ipc.socket.manager", "server stop listening");
    }

    public boolean initSocketServerEnv() {
        String str;
        String str2;
        String str3;
        String str4;
        boolean z;
        LocalServerSocket localServerSocket;
        if (this.mServerReady) {
            return true;
        }
        synchronized (IPCServer.class) {
            if (this.mServerReady) {
                return true;
            }
            AppBrandLogger.d("GLive.server.ipc.socket.manager", "initiating socket server...");
            try {
                if (this.mServerSocket == null) {
                    this.mServerSocket = new LocalServerSocket(this.mSocketPort);
                }
                C0J9U.LJFF(new Runnable() { // from class: com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCServer.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        IPCServer.this.listening();
                    }
                }, ThreadPools.longIO(), true);
                this.mServerReady = true;
                AppBrandLogger.d("GLive.server.ipc.socket.manager", "initiating socket server succeed.");
                if (!z) {
                    if (localServerSocket != null) {
                        try {
                            this.mServerSocket.close();
                        } catch (IOException e) {
                            e = e;
                            str = "c.b.mi.me.ap.mi.l.ip.soc1.ipc2";
                            str2 = "insocser1env";
                            str3 = "java/io/IOException";
                            str4 = ProfileManager.VERSION;
                            CatcherTrace.reportThrowable(e, str, str2, str3, str4);
                            return this.mServerReady;
                        }
                    }
                }
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.mi.me.ap.mi.l.ip.soc1.ipc2", "insocser1env", "java/lang/Throwable", ProfileManager.VERSION);
                    AppBrandLogger.e("GLive.server.ipc.socket.manager", th);
                    this.mServerReady = false;
                    AppBrandLogger.e("GLive.server.ipc.socket.manager", "initiating socket server failed.");
                    if (!this.mServerReady && this.mServerSocket != null) {
                        try {
                            this.mServerSocket.close();
                        } catch (IOException e2) {
                            e = e2;
                            str = "c.b.mi.me.ap.mi.l.ip.soc1.ipc2";
                            str2 = "insocser1env";
                            str3 = "java/io/IOException";
                            str4 = ProfileManager.VERSION;
                            CatcherTrace.reportThrowable(e, str, str2, str3, str4);
                            return this.mServerReady;
                        }
                    }
                } finally {
                    if (!this.mServerReady && this.mServerSocket != null) {
                        try {
                            this.mServerSocket.close();
                        } catch (IOException e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.mi.me.ap.mi.l.ip.soc1.ipc2", "insocser1env", "java/io/IOException", ProfileManager.VERSION);
                        }
                    }
                }
            }
            return this.mServerReady;
        }
    }

    public boolean isForegroundProcess(String str) {
        return TextUtils.equals(this.mForegroundPid, str);
    }

    public void registerDataHandler(ISocketDataHandler iSocketDataHandler) {
        this.mDataHandlers.add(iSocketDataHandler);
    }

    public IPCServer(String str) {
        AppBrandLogger.d("GLive.server.ipc.socket.manager", "port:", str);
        this.mSocketPort = str;
        this.mCurrentSockets = new ConcurrentHashMap();
        this.mDataHandlers = new CopyOnWriteArrayList();
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCSocket.ISocketCallback
    public void onRemoteConnectionClosed(String str) {
        removeClientSockets(str);
        Iterator<ISocketDataHandler> it = this.mDataHandlers.iterator();
        while (it.hasNext()) {
            it.next().onRemoteConnectionClosed(str);
        }
        if (TextUtils.equals(this.mForegroundPid, str)) {
            this.mForegroundPid = null;
            AppBrandLogger.i("GLive.server.ipc.socket.manager", "onRemoteConnectionClosed: update foreground process id = null");
        }
    }

    public int sendMsg2AllProcess(DataPacket dataPacket) {
        int iSend;
        synchronized (this.mCurrentSockets) {
            Iterator it = new HashSet(this.mCurrentSockets.keySet()).iterator();
            iSend = 0;
            while (it.hasNext()) {
                iSend += send((String) it.next(), dataPacket);
            }
        }
        return iSend;
    }

    private int tryDecodeProcessState(DataPacket dataPacket) {
        if (dataPacket == null || dataPacket.type != 3) {
            return 0;
        }
        JSONObject jSONObjectDecodeMethodFrame = IPCUtils.decodeMethodFrame(dataPacket.data);
        String strDecodeMethodName = IPCUtils.decodeMethodName(jSONObjectDecodeMethodFrame);
        if ("method_process_state_changed".equals(strDecodeMethodName)) {
            Object objDecodeMethodParams = IPCUtils.decodeMethodParams(jSONObjectDecodeMethodFrame);
            if (!(objDecodeMethodParams instanceof Integer)) {
                return 0;
            }
            return ((Integer) objDecodeMethodParams).intValue();
        }
        if ("method_special_act_jump_start".equals(strDecodeMethodName)) {
            return 2;
        }
        if (!"method_special_act_jump_ended".equals(strDecodeMethodName)) {
            return 0;
        }
        return 4;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCSocket.ISocketCallback
    public void onDataReceived(DataPacket dataPacket) {
        int iTryDecodeProcessState = tryDecodeProcessState(dataPacket);
        String strValueOf = String.valueOf(dataPacket.pid);
        if (4 == iTryDecodeProcessState) {
            this.mForegroundPid = strValueOf;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDataReceived: update foreground process id = ");
            sb.append(strValueOf);
            AppBrandLogger.i("GLive.server.ipc.socket.manager", StringBuilderCache.release(sb));
        }
        Iterator<ISocketDataHandler> it = this.mDataHandlers.iterator();
        while (it.hasNext() && !it.next().onDataReceived(dataPacket)) {
        }
        if ((2 == iTryDecodeProcessState || iTryDecodeProcessState == 1) && TextUtils.equals(this.mForegroundPid, strValueOf)) {
            this.mForegroundPid = null;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onDataReceived: update foreground process id = null;state=");
            sb2.append(iTryDecodeProcessState);
            AppBrandLogger.i("GLive.server.ipc.socket.manager", StringBuilderCache.release(sb2));
        }
    }

    public void removeClientSockets(String str) {
        synchronized (this.mCurrentSockets) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRemoteConnectionClosed remove: ");
            sb.append(str);
            AppBrandLogger.i("GLive.server.ipc.socket.manager", StringBuilderCache.release(sb));
            List<IPCServerSocket> list = this.mCurrentSockets.get(str);
            if (list != null) {
                Iterator<IPCServerSocket> it = list.iterator();
                while (it.hasNext()) {
                    it.next().release();
                }
                this.mCurrentSockets.remove(str);
            }
        }
    }

    public void sendMsg2TargetProcess(String str, DataPacket dataPacket) {
        synchronized (this.mCurrentSockets) {
            send(str, dataPacket);
        }
    }

    private int send(String str, DataPacket dataPacket) {
        List<IPCServerSocket> list = this.mCurrentSockets.get(str);
        if (list == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendPacket2Client ERROR(empty socket list):");
            sb.append(str);
            AppBrandLogger.e("GLive.server.ipc.socket.manager", StringBuilderCache.release(sb));
            return 0;
        }
        int i = 0;
        for (IPCServerSocket iPCServerSocket : list) {
            if (iPCServerSocket != null && iPCServerSocket.canWrite()) {
                iPCServerSocket.postSendData(dataPacket);
                i++;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sendPacket2Client:");
                sb2.append(iPCServerSocket.mSocketPid);
                AppBrandLogger.d("GLive.server.ipc.socket.manager", StringBuilderCache.release(sb2));
            }
        }
        return i;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCServerSocket.IServerSocketCallback
    public void onReceivedRemotePid(String str, IPCServerSocket iPCServerSocket) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Process ");
        sb.append(str);
        sb.append(" connected");
        AppBrandLogger.i("GLive.server.ipc.socket.manager", StringBuilderCache.release(sb));
        synchronized (this.mCurrentSockets) {
            List<IPCServerSocket> copyOnWriteArrayList = this.mCurrentSockets.get(str);
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            }
            copyOnWriteArrayList.add(iPCServerSocket);
            this.mCurrentSockets.put(str, copyOnWriteArrayList);
        }
        if (this.mForegroundPid == null) {
            this.mForegroundPid = str;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onReceivedRemotePid: update foreground process id = ");
            sb2.append(str);
            AppBrandLogger.i("GLive.server.ipc.socket.manager", StringBuilderCache.release(sb2));
        }
        Iterator<ISocketDataHandler> it = this.mDataHandlers.iterator();
        while (it.hasNext()) {
            it.next().onClientConnected(str);
        }
    }
}
