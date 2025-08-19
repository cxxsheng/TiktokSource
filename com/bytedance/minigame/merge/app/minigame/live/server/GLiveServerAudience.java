package com.bytedance.minigame.merge.app.minigame.live.server;

import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.api.IActionCallback;
import com.bytedance.minigame.merge.app.minigame.live.api.IBdpLiveSDKService;
import com.bytedance.minigame.merge.app.minigame.live.api.audience.IAudienceCountListener;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.DataPacket;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCServer;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCUtils;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GLiveServerAudience implements ISocketDataHandler, IAudienceCountListener {
    public static final Companion Companion = new Companion();
    public long mAudienceCntNum;
    public String mAudienceCntStr;
    public final IPCServer mIPCServer;
    public long mPraiseCntNum;
    public String mPraiseCntStr;

    public static final class Companion {
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler
    public void onRemoteConnectionClosed(String pid) {
        Intrinsics.checkNotNullParameter(pid, "pid");
    }

    public final void onLiveStarted() {
        ((IBdpLiveSDKService) BdpManager.getInst().getService(IBdpLiveSDKService.class)).getAudienceModule().setAudienceCountListener(this);
    }

    public final void onLiveStopped() {
        this.mAudienceCntStr = "0";
        this.mAudienceCntNum = 0L;
        this.mPraiseCntStr = "0";
        this.mPraiseCntNum = 0L;
        AppBrandLogger.d("GLive.server.m.audience", "onLiveStopped: clean count");
    }

    public GLiveServerAudience(IPCServer mIPCServer) {
        Intrinsics.checkNotNullParameter(mIPCServer, "mIPCServer");
        this.mIPCServer = mIPCServer;
        this.mAudienceCntStr = "0";
        this.mPraiseCntStr = "0";
        mIPCServer.registerDataHandler(this);
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler
    public void onClientConnected(String pid) {
        Intrinsics.checkNotNullParameter(pid, "pid");
        this.mIPCServer.sendMsg2TargetProcess(pid, IPCUtils.buildMethodPacket("method_on_audience_cnt_changed", build(this.mAudienceCntStr, this.mAudienceCntNum)));
        this.mIPCServer.sendMsg2TargetProcess(pid, IPCUtils.buildMethodPacket("method_on_praise_cnt_changed", build(this.mPraiseCntStr, this.mPraiseCntNum)));
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler
    public boolean onDataReceived(DataPacket dataPacket) {
        final String str;
        Intrinsics.checkNotNullParameter(dataPacket, "dataPacket");
        if (dataPacket.type != 3) {
            return false;
        }
        JSONObject jSONObjectDecodeMethodFrame = IPCUtils.decodeMethodFrame(dataPacket.data);
        if (Intrinsics.areEqual("method_fetch_audience", IPCUtils.decodeMethodName(jSONObjectDecodeMethodFrame))) {
            ((IBdpLiveSDKService) BdpManager.getInst().getService(IBdpLiveSDKService.class)).getAudienceModule().fetchAudienceList(new ALambdaS923S0100000_39(this, 441));
            return true;
        }
        if (Intrinsics.areEqual("method_fetch_live_data", IPCUtils.decodeMethodName(jSONObjectDecodeMethodFrame))) {
            ((IBdpLiveSDKService) BdpManager.getInst().getService(IBdpLiveSDKService.class)).getAudienceModule().fetchLiveData(new ALambdaS923S0100000_39(this, 442));
            return true;
        }
        if (!Intrinsics.areEqual("method_follow_audience", IPCUtils.decodeMethodName(jSONObjectDecodeMethodFrame)) || (str = (String) IPCUtils.decodeMethodParamsAs(jSONObjectDecodeMethodFrame, String.class)) == null) {
            return false;
        }
        ((IBdpLiveSDKService) BdpManager.getInst().getService(IBdpLiveSDKService.class)).getAudienceModule().follow(str, new IActionCallback() { // from class: com.bytedance.minigame.merge.app.minigame.live.server.GLiveServerAudience.onDataReceived.3
            @Override // com.bytedance.minigame.merge.app.minigame.live.api.IActionCallback
            public void onResult(int i) {
                if (i == 0) {
                    GLiveServerAudience.this.mIPCServer.sendMsg2AllProcess(IPCUtils.buildMethodPacket("method_follow_audience_result", str));
                }
            }
        });
        return true;
    }

    private final String build(String str, long j) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("cnt_str", str).put("cnt_num", j));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject()\n           …              .toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.audience.IAudienceCountListener
    public void onAudienceUpdated(String cnt, long j) {
        Intrinsics.checkNotNullParameter(cnt, "cnt");
        this.mAudienceCntStr = cnt;
        this.mAudienceCntNum = j;
        int iSendMsg2AllProcess = this.mIPCServer.sendMsg2AllProcess(IPCUtils.buildMethodPacket("method_on_audience_cnt_changed", build(cnt, j)));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAudienceCountUpdated: ");
        sb.append(cnt);
        sb.append(" send ");
        sb.append(iSendMsg2AllProcess);
        sb.append(" client");
        AppBrandLogger.i("GLive.server.m.audience", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.audience.IAudienceCountListener
    public void onPraiseUpdated(String cnt, long j) {
        Intrinsics.checkNotNullParameter(cnt, "cnt");
        this.mPraiseCntStr = cnt;
        this.mPraiseCntNum = j;
        int iSendMsg2AllProcess = this.mIPCServer.sendMsg2AllProcess(IPCUtils.buildMethodPacket("method_on_praise_cnt_changed", build(cnt, j)));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPraiseUpdated: ");
        sb.append(cnt);
        sb.append(" send ");
        sb.append(iSendMsg2AllProcess);
        sb.append(" client");
        AppBrandLogger.i("GLive.server.m.audience", StringBuilderCache.release(sb));
    }
}
