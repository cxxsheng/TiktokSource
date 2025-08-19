package com.bytedance.minigame.merge.app.minigame.live.server;

import X.C485420Iu1;
import android.os.Bundle;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.api.IActionCallback;
import com.bytedance.minigame.merge.app.minigame.live.api.IBdpLiveConst;
import com.bytedance.minigame.merge.app.minigame.live.api.IBdpLiveSDKService;
import com.bytedance.minigame.merge.app.minigame.live.api.stream.ILivePushStream;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.DataPacket;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCServer;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.IPCUtils;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GLiveHostServerManager implements ISocketDataHandler {
    public static final Companion Companion = new Companion();
    public final GLiveServerAudience mAudience;
    public volatile boolean mEnvReady;
    public final IPCServer mIPCServer;
    public final GLiveServerJumpGame mJumpGame;
    public final GLiveServerMessage mMessage;
    public final GLiveServerSpecialAction mSpecialAction;
    public final GLiveServerStream mStream;

    public static final class Companion {
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler
    public void onClientConnected(String str) {
    }

    public final GLiveServerSpecialAction getMSpecialAction() {
        return this.mSpecialAction;
    }

    public final GLiveServerStream getMStream$minigame_ext_live_stream_release() {
        return this.mStream;
    }

    public GLiveHostServerManager() {
        IPCServer iPCServer = new IPCServer(IBdpLiveConst.INSTANCE.getLOCAL_SOCKET_PORT());
        iPCServer.registerDataHandler(this);
        this.mIPCServer = iPCServer;
        this.mStream = new GLiveServerStream(this, iPCServer);
        this.mAudience = new GLiveServerAudience(iPCServer);
        this.mMessage = new GLiveServerMessage(this, iPCServer);
        this.mJumpGame = new GLiveServerJumpGame();
        this.mSpecialAction = new GLiveServerSpecialAction(this, iPCServer);
    }

    public final void triggerStopLive() {
        if (!this.mEnvReady) {
            return;
        }
        synchronized (GLiveHostServerManager.class) {
            if (!this.mEnvReady) {
                return;
            }
            this.mEnvReady = false;
            AppBrandLogger.i("GLive.server.manager", "trigger stop live.");
            BdpPool.runOnMain(new ALambdaS870S0100000_39(this, 441));
        }
    }

    private final void initCreateRoomFailedCode() {
        JSONArray jSONArrayOptJSONArray;
        if (HostAppInfoUtil.getHostApplication() == null) {
            return;
        }
        JSONObject jSONObjectLIZLLL = C485420Iu1.LIZLLL(GameSettings.BDP_GAME_LIVE_CONFIG);
        if (jSONObjectLIZLLL == null || (jSONArrayOptJSONArray = jSONObjectLIZLLL.optJSONArray(GameSettings.BdpGameLiveConfig.CODE_LIVE_CR_ERR_AUTH.toString())) == null || jSONArrayOptJSONArray.length() <= 0) {
            return;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            IBdpLiveConst iBdpLiveConst = IBdpLiveConst.INSTANCE;
            iBdpLiveConst.getCODE_LIVE_CR_FOR_AUTH().add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i, ((Number) CollectionsKt___CollectionsKt.first(iBdpLiveConst.getCODE_LIVE_CR_FOR_AUTH())).intValue())));
        }
    }

    public final void canStartLive(final IpcBaseCallback<Integer> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        realInitHostEnv(new IActionCallback() { // from class: com.bytedance.minigame.merge.app.minigame.live.server.GLiveHostServerManager.canStartLive.1
            @Override // com.bytedance.minigame.merge.app.minigame.live.api.IActionCallback
            public void onResult(int i) {
                if (i == 0) {
                    IBdpLiveSDKService iBdpLiveSDKService = (IBdpLiveSDKService) BdpManager.getInst().getService(IBdpLiveSDKService.class);
                    final IpcBaseCallback<Integer> ipcBaseCallback = handler;
                    iBdpLiveSDKService.canStartLive(new IActionCallback() { // from class: com.bytedance.minigame.merge.app.minigame.live.server.GLiveHostServerManager$canStartLive$1$onResult$1
                        @Override // com.bytedance.minigame.merge.app.minigame.live.api.IActionCallback
                        public void onResult(int i2) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("canStartLive return code=");
                            sb.append(i2);
                            AppBrandLogger.i("GLive.server.manager", StringBuilderCache.release(sb));
                            ipcBaseCallback.onResponse(100, null, Integer.valueOf(i2));
                        }
                    });
                } else {
                    AppBrandLogger.e("GLive.server.manager", "canStartLive return false: HostEnvError");
                    handler.onResponse(100, null, Integer.valueOf(i));
                }
            }
        });
    }

    public final void initHostEnv(final IpcBaseCallback<Bundle> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        realInitHostEnv(new IActionCallback() { // from class: com.bytedance.minigame.merge.app.minigame.live.server.GLiveHostServerManager.initHostEnv.1
            @Override // com.bytedance.minigame.merge.app.minigame.live.api.IActionCallback
            public void onResult(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initHostEnv return code=");
                sb.append(i);
                AppBrandLogger.i("GLive.server.manager", StringBuilderCache.release(sb));
                Bundle bundle = new Bundle();
                GLiveHostServerManager gLiveHostServerManager = this;
                bundle.putBoolean("live_init_result", gLiveHostServerManager.mEnvReady);
                bundle.putBoolean("live_is_living", gLiveHostServerManager.getMStream$minigame_ext_live_stream_release().isLiving());
                handler.onResponse(100, null, bundle);
            }
        });
    }

    public final boolean jump2Game(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        return this.mJumpGame.jump2Game(bundle);
    }

    public final void dispatchLiveState(boolean z) {
        if (z) {
            this.mStream.onLiveStarted();
            this.mAudience.onLiveStarted();
            this.mMessage.onLiveStarted();
        } else {
            this.mStream.onLiveStopped();
            this.mMessage.onLiveStopped();
            this.mAudience.onLiveStopped();
            ((IBdpLiveSDKService) BdpManager.getInst().getService(IBdpLiveSDKService.class)).destroy();
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler
    public void onRemoteConnectionClosed(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("client closed: ");
        sb.append(str);
        AppBrandLogger.i("GLive.server.manager", StringBuilderCache.release(sb));
        if (this.mIPCServer.getConnectedClientCount() <= 0) {
            AppBrandLogger.i("GLive.server.manager", "client closed trigger stop live");
            triggerStopLive();
        }
    }

    private final void realInitHostEnv(final IActionCallback iActionCallback) {
        if (this.mEnvReady) {
            iActionCallback.onResult(0);
            return;
        }
        synchronized (GLiveHostServerManager.class) {
            if (this.mEnvReady) {
                iActionCallback.onResult(0);
                return;
            }
            initCreateRoomFailedCode();
            IBdpLiveSDKService iBdpLiveSDKService = (IBdpLiveSDKService) BdpManager.getInst().getService(IBdpLiveSDKService.class);
            if (this.mIPCServer.initSocketServerEnv()) {
                iBdpLiveSDKService.initTTLiveSDK(new IActionCallback() { // from class: com.bytedance.minigame.merge.app.minigame.live.server.GLiveHostServerManager$realInitHostEnv$1$1
                    @Override // com.bytedance.minigame.merge.app.minigame.live.api.IActionCallback
                    public void onResult(int i) {
                        GLiveHostServerManager gLiveHostServerManager = this;
                        IActionCallback iActionCallback2 = iActionCallback;
                        synchronized (GLiveHostServerManager.class) {
                            boolean z = false;
                            if (gLiveHostServerManager.mEnvReady) {
                                iActionCallback2.onResult(0);
                                return;
                            }
                            if (i == 0) {
                                z = true;
                            }
                            gLiveHostServerManager.mEnvReady = z;
                            iActionCallback.onResult(i);
                        }
                    }
                });
            } else {
                AppBrandLogger.e("GLive.server.manager", "initSocketServerEnv failed");
                iActionCallback.onResult(-255);
            }
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.ipc.socket.ISocketDataHandler
    public boolean onDataReceived(DataPacket dataPacket) {
        JSONObject jSONObjectDecodeMethodFrame;
        Intrinsics.checkNotNullParameter(dataPacket, "dataPacket");
        if (this.mStream.isLiving() && dataPacket.type == 3 && (jSONObjectDecodeMethodFrame = IPCUtils.decodeMethodFrame(dataPacket.data)) != null && Intrinsics.areEqual("method_process_state_changed", IPCUtils.decodeMethodName(jSONObjectDecodeMethodFrame))) {
            Object objDecodeMethodParams = IPCUtils.decodeMethodParams(jSONObjectDecodeMethodFrame);
            if ((objDecodeMethodParams instanceof Integer) && 1 == ((Number) objDecodeMethodParams).intValue()) {
                AppBrandLogger.i("GLive.server.manager", "client call disconnect to trigger stop live.");
                this.mIPCServer.removeClientSockets(String.valueOf(dataPacket.pid));
                triggerStopLive();
                this.mIPCServer.sendMsg2AllProcess(IPCUtils.buildMethodPacket("method_live_status_changed", Boolean.FALSE));
                return true;
            }
        }
        return false;
    }

    public final void startLive(final String title, final String str, final String appId, final String appName, final boolean z, final ILivePushStream.PushParams pushParams, final IpcBaseCallback<Bundle> handler) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(pushParams, "pushParams");
        Intrinsics.checkNotNullParameter(handler, "handler");
        realInitHostEnv(new IActionCallback() { // from class: com.bytedance.minigame.merge.app.minigame.live.server.GLiveHostServerManager.startLive.1
            @Override // com.bytedance.minigame.merge.app.minigame.live.api.IActionCallback
            public void onResult(int i) {
                if (i == 0) {
                    GLiveServerStream mStream$minigame_ext_live_stream_release = GLiveHostServerManager.this.getMStream$minigame_ext_live_stream_release();
                    String str2 = title;
                    String str3 = str;
                    String str4 = appId;
                    String str5 = appName;
                    boolean z2 = z;
                    ILivePushStream.PushParams pushParams2 = pushParams;
                    final IpcBaseCallback<Bundle> ipcBaseCallback = handler;
                    final GLiveHostServerManager gLiveHostServerManager = GLiveHostServerManager.this;
                    mStream$minigame_ext_live_stream_release.startPushStream(str2, str3, str4, str5, z2, pushParams2, new IActionCallback() { // from class: com.bytedance.minigame.merge.app.minigame.live.server.GLiveHostServerManager$startLive$1$onResult$1
                        @Override // com.bytedance.minigame.merge.app.minigame.live.api.IActionCallback
                        public void onResult(int i2) {
                            String json;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("startLive return code=");
                            sb.append(i2);
                            sb.append(", isUIThread?");
                            sb.append(BdpPool.isOnMain());
                            AppBrandLogger.i("GLive.server.manager", StringBuilderCache.release(sb));
                            Bundle bundle = new Bundle();
                            GLiveHostServerManager gLiveHostServerManager2 = gLiveHostServerManager;
                            bundle.putInt("live_action_code", i2);
                            ILivePushStream.PushParams currentPushParams = gLiveHostServerManager2.getMStream$minigame_ext_live_stream_release().getCurrentPushParams();
                            if (currentPushParams != null) {
                                json = currentPushParams.toJson();
                            } else {
                                json = null;
                            }
                            bundle.putString("live_push_params", json);
                            ipcBaseCallback.onResponse(100, null, bundle);
                            if (i2 == 0) {
                                gLiveHostServerManager.dispatchLiveState(true);
                            }
                        }
                    });
                    return;
                }
                AppBrandLogger.e("GLive.server.manager", "startLive return false: HostEnvError");
                Bundle bundle = new Bundle();
                bundle.putInt("live_action_code", i);
                handler.onResponse(100, null, bundle);
            }
        });
    }
}
