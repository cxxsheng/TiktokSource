package com.tt.miniapp.websocket.mgr;

import android.util.SparseArray;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.service.protocol.request.IWebSocketInterceptor;
import com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.websocket.common.IWebSocketTask;
import com.tt.miniapp.websocket.common.WSRequest;
import com.tt.miniapp.websocket.common.WsStatusListener;
import com.tt.miniapp.websocket.task.SocketTaskFactory;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import okio.ByteString;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class SocketManager extends ContextService<BdpAppContext> {
    public static final AtomicInteger SOCKET_ID = new AtomicInteger(0);
    public boolean hasRegisterForeBackgroundListener;
    public final SparseArray<IWebSocketTask> mWebSockets;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        closeAllSocket();
    }

    public class WsListener extends WsStatusListener {
        public SocketRequest.Callback mCallback;
        public int mWebSocketId;

        @Override // com.tt.miniapp.websocket.common.WsStatusListener
        public void onClosing(int i, String str) {
        }

        private void removeSocketTask() {
            SocketManager.this.removeSocketTask(this.mWebSocketId);
        }

        @Override // com.tt.miniapp.websocket.common.WsStatusListener
        public void onMessage(String str) {
            if (this.mCallback != null) {
                int i = this.mWebSocketId;
                SocketRequest.RequestState.Builder builder = new SocketRequest.RequestState.Builder(i, SocketRequest.StateType.ON_MESSAGE, SocketManager.this.getSocketType(i), SocketManager.this.getTransportProtocol(this.mWebSocketId));
                SocketRequest.Callback callback = this.mCallback;
                builder.setTextData(str);
                callback.onStateChanged(builder.build());
            }
        }

        @Override // com.tt.miniapp.websocket.common.WsStatusListener
        public void onFailure(Throwable th) {
            if (this.mCallback != null) {
                int i = this.mWebSocketId;
                SocketRequest.RequestState.Builder builder = new SocketRequest.RequestState.Builder(i, SocketRequest.StateType.ON_FAIL, SocketManager.this.getSocketType(i), SocketManager.this.getTransportProtocol(this.mWebSocketId));
                if (th != null) {
                    builder.setReason(th.getMessage());
                } else {
                    builder.setReason("connect failed: Error in connection establishment.");
                }
                SocketRequest.Callback callback = this.mCallback;
                builder.setThrowable(th);
                builder.setCode(1006);
                callback.onStateChanged(builder.build());
            }
            removeSocketTask();
        }

        @Override // com.tt.miniapp.websocket.common.WsStatusListener
        public void onMessage(byte[] bArr) {
            if (bArr != null && this.mCallback != null) {
                int i = this.mWebSocketId;
                SocketRequest.RequestState.Builder builder = new SocketRequest.RequestState.Builder(i, SocketRequest.StateType.ON_MESSAGE, SocketManager.this.getSocketType(i), SocketManager.this.getTransportProtocol(this.mWebSocketId));
                SocketRequest.Callback callback = this.mCallback;
                builder.setByteData(bArr);
                callback.onStateChanged(builder.build());
            }
        }

        @Override // com.tt.miniapp.websocket.common.WsStatusListener
        public void onOpen(JSONObject jSONObject) {
            if (this.mCallback != null) {
                int i = this.mWebSocketId;
                SocketRequest.RequestState.Builder builder = new SocketRequest.RequestState.Builder(i, SocketRequest.StateType.ON_OPEN, SocketManager.this.getSocketType(i), SocketManager.this.getTransportProtocol(this.mWebSocketId));
                builder.setHeaders(jSONObject);
                if (!MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.BDP_SOCKET_CTRL}).optBoolean(Settings.BdpSocketControl.RETURN_OBJECT_HEADER.name(), true)) {
                    StringBuilder sb = new StringBuilder();
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        sb.append(next);
                        sb.append(": ");
                        sb.append(jSONObject.optString(next));
                        sb.append("\n");
                    }
                    builder.setHeaders(sb.toString());
                }
                this.mCallback.onStateChanged(builder.build());
            }
        }

        @Override // com.tt.miniapp.websocket.common.WsStatusListener
        public void onClosed(int i, String str) {
            if (this.mCallback != null) {
                int i2 = this.mWebSocketId;
                SocketRequest.RequestState.Builder builder = new SocketRequest.RequestState.Builder(i2, SocketRequest.StateType.ON_CLOSED, SocketManager.this.getSocketType(i2), SocketManager.this.getTransportProtocol(this.mWebSocketId));
                if (i == -1) {
                    if (str != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("The connection was closed abnormally. ");
                        sb.append(str);
                        builder.setReason(StringBuilderCache.release(sb));
                    } else {
                        builder.setReason("The connection was closed abnormally.");
                    }
                    SocketRequest.Callback callback = this.mCallback;
                    builder.setCode(1006);
                    callback.onStateChanged(builder.build());
                } else {
                    SocketRequest.Callback callback2 = this.mCallback;
                    builder.setCode(Integer.valueOf(i));
                    builder.setReason(str);
                    callback2.onStateChanged(builder.build());
                }
            }
            removeSocketTask();
        }

        public WsListener(int i, SocketRequest.Callback callback) {
            this.mWebSocketId = i;
            this.mCallback = callback;
        }
    }

    private int createSocketId() {
        return SOCKET_ID.incrementAndGet();
    }

    private synchronized void registerForeBackgroundListenerIfNecessary() {
        if (!this.hasRegisterForeBackgroundListener) {
            this.hasRegisterForeBackgroundListener = true;
            ((ForeBackgroundService) getAppContext().getService(ForeBackgroundService.class)).registerForeBackgroundListener(new ForeBackgroundService.DefaultForeBackgroundListener() { // from class: com.tt.miniapp.websocket.mgr.SocketManager.1
                @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
                public void onBackgroundOverLimitTime() {
                    BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.websocket.mgr.SocketManager.1.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            SocketManager.this.closeAllSocket();
                        }
                    });
                }
            });
        }
    }

    public void closeAllSocket() {
        SparseArray<IWebSocketTask> sparseArrayClone;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("_Socket_Mgr", "closeAllSocket");
        }
        synchronized (this.mWebSockets) {
            sparseArrayClone = this.mWebSockets.clone();
        }
        int size = sparseArrayClone.size();
        for (int i = 0; i < size; i++) {
            closeSocket(sparseArrayClone.keyAt(i), 1001, "app in background (5s)", null);
        }
    }

    public SocketManager(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        this.mWebSockets = new SparseArray<>();
        this.hasRegisterForeBackgroundListener = false;
    }

    public IWebSocketTask getSocketTask(int i) {
        IWebSocketTask iWebSocketTask;
        synchronized (this.mWebSockets) {
            iWebSocketTask = this.mWebSockets.get(i);
        }
        return iWebSocketTask;
    }

    public String getSocketType(int i) {
        IWebSocketTask socketTask = getSocketTask(i);
        if (socketTask == null) {
            return CharacterUtils.empty();
        }
        return socketTask.getSocketType();
    }

    public String getTransportProtocol(int i) {
        IWebSocketTask socketTask = getSocketTask(i);
        if (socketTask == null) {
            return CharacterUtils.empty();
        }
        return socketTask.getTransportProtocol();
    }

    public void removeSocketTask(int i) {
        synchronized (this.mWebSockets) {
            this.mWebSockets.remove(i);
        }
    }

    public WsStatusListener createWsStatusListener(int i, SocketRequest.Callback callback) {
        return new WsListener(i, callback);
    }

    public void sendArrayBuffer(int i, ByteString byteString, SocketRequest.OperateTask.Callback callback) {
        IWebSocketTask socketTask = getSocketTask(i);
        if (socketTask != null) {
            if (socketTask.isWsConnected()) {
                socketTask.sendMessage(byteString, callback);
                return;
            } else {
                callback.onOperateFail(SocketRequest.OperateTask.OperationFailType.WsNotConnect);
                return;
            }
        }
        callback.onOperateFail(SocketRequest.OperateTask.OperationFailType.SocketIsNull);
    }

    public void sendText(int i, String str, SocketRequest.OperateTask.Callback callback) {
        IWebSocketTask socketTask = getSocketTask(i);
        if (socketTask != null) {
            if (socketTask.isWsConnected()) {
                socketTask.sendMessage(str, callback);
                return;
            } else {
                callback.onOperateFail(SocketRequest.OperateTask.OperationFailType.WsNotConnect);
                return;
            }
        }
        callback.onOperateFail(SocketRequest.OperateTask.OperationFailType.SocketIsNull);
    }

    public void closeSocket(int i, int i2, String str, SocketRequest.OperateTask.Callback callback) {
        IWebSocketTask socketTask = getSocketTask(i);
        if (socketTask != null) {
            socketTask.stopConnect(i2, str, callback);
        } else {
            if (callback == null) {
                return;
            }
            callback.onOperateFail(SocketRequest.OperateTask.OperationFailType.SocketIsNull);
        }
    }

    public final int createTask(WSRequest wSRequest, SocketRequest.Callback callback, AppConfig appConfig, IWebSocketInterceptor... iWebSocketInterceptorArr) {
        registerForeBackgroundListenerIfNecessary();
        int iCreateSocketId = createSocketId();
        JsonUtils.safePutObj(wSRequest.extra, "taskId", Integer.valueOf(iCreateSocketId));
        final IWebSocketTask iWebSocketTaskCreateWsTask = SocketTaskFactory.createWsTask(getAppContext(), wSRequest, appConfig, iWebSocketInterceptorArr);
        if (iWebSocketTaskCreateWsTask == null) {
            return -1;
        }
        iWebSocketTaskCreateWsTask.setStatusListener(createWsStatusListener(iCreateSocketId, callback));
        synchronized (this.mWebSockets) {
            this.mWebSockets.put(iCreateSocketId, iWebSocketTaskCreateWsTask);
        }
        BdpPool.postIOQuickly(new Runnable() { // from class: com.tt.miniapp.websocket.mgr.SocketManager.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                iWebSocketTaskCreateWsTask.startConnect();
            }
        });
        return iCreateSocketId;
    }
}
