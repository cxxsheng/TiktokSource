package com.bytedance.minigame.merge.app.minigame.live.server;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.api.IBdpLiveSDKService;
import com.bytedance.minigame.merge.app.minigame.live.api.msg.ILiveMsgListener;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.DataPacket;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCServer;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCUtils;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GLiveServerMessage implements ISocketDataHandler, ILiveMsgListener {
    public static final Companion Companion = new Companion();
    public final IPCServer mIPCServer;
    public final List<JSONObject> mMessageList;
    public final GLiveHostServerManager mServerManager;

    public static final class Companion {
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler
    public void onRemoteConnectionClosed(String pid) {
        Intrinsics.checkNotNullParameter(pid, "pid");
    }

    public final void onLiveStarted() {
        ((IBdpLiveSDKService) BdpManager.getInst().getService(IBdpLiveSDKService.class)).getMessageModule().setMessageListener(this);
    }

    public final void onLiveStopped() {
        this.mMessageList.clear();
        AppBrandLogger.d("GLive.server.m.message", "onLiveStopped: clean message list");
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler
    public void onClientConnected(String str) {
        List<JSONObject> mMessageList = this.mMessageList;
        Intrinsics.checkNotNullExpressionValue(mMessageList, "mMessageList");
        synchronized (mMessageList) {
            this.mIPCServer.sendMsg2TargetProcess(str, IPCUtils.buildMethodPacket("method_init_message", new JSONArray((Collection) this.mMessageList).toString()));
        }
    }

    private final boolean filterStopLive(JSONObject jSONObject) {
        int iOptInt;
        if (jSONObject.optInt("type", -1) != 5 || ((iOptInt = jSONObject.optInt("subtype", -1)) != 3 && iOptInt != 4)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("message trigger stop live(");
        sb.append(jSONObject);
        sb.append(')');
        AppBrandLogger.i("GLive.server.m.message", StringBuilderCache.release(sb));
        this.mServerManager.triggerStopLive();
        this.mIPCServer.sendMsg2AllProcess(IPCUtils.buildMethodPacket("method_live_status_changed", Boolean.FALSE));
        return true;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler
    public boolean onDataReceived(DataPacket dataPacket) {
        String str;
        Intrinsics.checkNotNullParameter(dataPacket, "dataPacket");
        if (dataPacket.type == 3) {
            JSONObject jSONObjectDecodeMethodFrame = IPCUtils.decodeMethodFrame(dataPacket.data);
            if (Intrinsics.areEqual("method_click_message", IPCUtils.decodeMethodName(jSONObjectDecodeMethodFrame)) && (str = (String) IPCUtils.decodeMethodParamsAs(jSONObjectDecodeMethodFrame, String.class)) != null) {
                ((IBdpLiveSDKService) BdpManager.getInst().getService(IBdpLiveSDKService.class)).getMessageModule().getMessageClickListener().onMessageClick(new SandboxJsonObject(str).toJson());
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.msg.ILiveMsgListener
    public void onMessage(JSONObject msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        List<JSONObject> mMessageList = this.mMessageList;
        Intrinsics.checkNotNullExpressionValue(mMessageList, "mMessageList");
        synchronized (mMessageList) {
            if (filterStopLive(msg)) {
                return;
            }
            if (this.mMessageList.size() + 1 >= 200) {
                int i = 0;
                do {
                    this.mMessageList.remove(0);
                    i++;
                } while (i < 70);
            }
            this.mMessageList.add(msg);
            int iSendMsg2AllProcess = this.mIPCServer.sendMsg2AllProcess(IPCUtils.buildMethodPacket("method_on_received_message", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(msg)));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMessage(");
            sb.append(msg);
            sb.append(")\n     -> send ");
            sb.append(iSendMsg2AllProcess);
            sb.append(" client");
            AppBrandLogger.i("GLive.server.m.message", StringBuilderCache.release(sb));
        }
    }

    public GLiveServerMessage(GLiveHostServerManager mServerManager, IPCServer mIPCServer) {
        Intrinsics.checkNotNullParameter(mServerManager, "mServerManager");
        Intrinsics.checkNotNullParameter(mIPCServer, "mIPCServer");
        this.mServerManager = mServerManager;
        this.mIPCServer = mIPCServer;
        this.mMessageList = Collections.synchronizedList(new LinkedList());
        mIPCServer.registerDataHandler(this);
    }
}
