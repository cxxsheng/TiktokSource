package com.bytedance.minigame.merge.app.minigame.live.server;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.api.IBdpLiveSDKService;
import com.bytedance.minigame.merge.app.minigame.live.api.stream.ILivePushStream;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.DataPacket;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCServer;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCUtils;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler;
import com.bytedance.minigame.merge.app.minigame.live.module.living.data.SpecialActEntity;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GLiveServerSpecialAction implements ISocketDataHandler {
    public static final Companion Companion = new Companion();
    public final Gson mGJson;
    public final IPCServer mIPCServer;
    public volatile String mJumpGameAppId;
    public final GLiveHostServerManager mServerManager;

    public static final class Companion {
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler
    public void onClientConnected(String str) {
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler
    public void onRemoteConnectionClosed(String str) {
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler
    public boolean onDataReceived(DataPacket dataPacket) {
        JSONObject jSONObjectDecodeMethodFrame;
        Object objDecodeMethodParams;
        String string;
        String string2;
        if (!this.mServerManager.getMStream$minigame_ext_live_stream_release().isLiving() || dataPacket == null || dataPacket.type != 3 || (jSONObjectDecodeMethodFrame = IPCUtils.decodeMethodFrame(dataPacket.data)) == null) {
            return false;
        }
        String strDecodeMethodName = IPCUtils.decodeMethodName(jSONObjectDecodeMethodFrame);
        if (Intrinsics.areEqual("method_special_act", strDecodeMethodName)) {
            Object objDecodeMethodParams2 = IPCUtils.decodeMethodParams(jSONObjectDecodeMethodFrame);
            if (objDecodeMethodParams2 == null || (string2 = objDecodeMethodParams2.toString()) == null) {
                return false;
            }
            SpecialActEntity entity = (SpecialActEntity) GsonProtectorUtils.fromJson(this.mGJson, string2, SpecialActEntity.class);
            Intrinsics.checkNotNullExpressionValue(entity, "entity");
            onSpecialAct(entity);
        }
        if ((Intrinsics.areEqual("method_special_act_jump_start", strDecodeMethodName) || Intrinsics.areEqual("method_special_act_jump_ended", strDecodeMethodName)) && (objDecodeMethodParams = IPCUtils.decodeMethodParams(jSONObjectDecodeMethodFrame)) != null && (string = objDecodeMethodParams.toString()) != null) {
            onJumpAct(new JSONObject(string));
            return false;
        }
        return false;
    }

    public final boolean onJumpGameFinished(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (this.mJumpGameAppId == null) {
            BdpLogger.w("GLive.server.m.special", "server call jump finish: useless");
            return false;
        }
        this.mJumpGameAppId = null;
        BdpLogger.i("GLive.server.m.special", "server call jump finish");
        ((IBdpLiveSDKService) BdpManager.getInst().getService(IBdpLiveSDKService.class)).getPushStream().changeGameFinish();
        this.mIPCServer.sendMsg2AllProcess(IPCUtils.buildMethodPacket("method_special_acted_jump", GsonProtectorUtils.toJson(this.mGJson, new SpecialActEntity(4, 0, appId))));
        return true;
    }

    private final void onJumpAct(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("tip", "");
        String strOptString2 = jSONObject.optString(Constants.APP_ID, "");
        String strOptString3 = jSONObject.optString(MiPushMessage.KEY_TITLE, "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("client act jump: mJumpGameAppId=");
        sb.append(this.mJumpGameAppId);
        sb.append(", appId=");
        sb.append(strOptString2);
        BdpLogger.i("GLive.server.m.special", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString3)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("client call jump start: ");
            sb2.append(strOptString2);
            BdpLogger.i("GLive.server.m.special", StringBuilderCache.release(sb2));
            this.mJumpGameAppId = strOptString2;
            ((IBdpLiveSDKService) BdpManager.getInst().getService(IBdpLiveSDKService.class)).getPushStream().changeGame(strOptString2, strOptString3, strOptString);
            return;
        }
        if (this.mJumpGameAppId == null) {
            return;
        }
        BdpLogger.i("GLive.server.m.special", "client call jump finish");
        this.mJumpGameAppId = null;
        ((IBdpLiveSDKService) BdpManager.getInst().getService(IBdpLiveSDKService.class)).getPushStream().changeGameFinish();
    }

    private final void onSpecialAct(SpecialActEntity specialActEntity) {
        String extra;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSpecialAct:code=");
        sb.append(specialActEntity.getType());
        sb.append(",state=");
        sb.append(specialActEntity.getState());
        sb.append(",extra=");
        sb.append(specialActEntity.getExtra());
        BdpLogger.i("GLive.server.m.special", StringBuilderCache.release(sb));
        if (specialActEntity.getState() == 1) {
            extra = specialActEntity.getExtra();
        } else {
            extra = null;
        }
        int type = specialActEntity.getType();
        if (type != 1 && type != 2 && type != 3) {
            return;
        }
        if (specialActEntity.getState() == 1) {
            ILivePushStream pushStream = ((IBdpLiveSDKService) BdpManager.getInst().getService(IBdpLiveSDKService.class)).getPushStream();
            int type2 = specialActEntity.getType();
            if (extra == null) {
                extra = "";
            }
            pushStream.showSeiMessage(type2, extra);
            return;
        }
        ((IBdpLiveSDKService) BdpManager.getInst().getService(IBdpLiveSDKService.class)).getPushStream().hideSeiMessage(specialActEntity.getType());
    }

    public GLiveServerSpecialAction(GLiveHostServerManager mServerManager, IPCServer mIPCServer) {
        Intrinsics.checkNotNullParameter(mServerManager, "mServerManager");
        Intrinsics.checkNotNullParameter(mIPCServer, "mIPCServer");
        this.mServerManager = mServerManager;
        this.mIPCServer = mIPCServer;
        this.mGJson = new Gson();
        mIPCServer.registerDataHandler(this);
    }
}
