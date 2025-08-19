package com.tt.miniapp.websocket.task.tradition;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.net.NetBus;
import com.tt.miniapp.websocket.common.WSRequest;
import com.tt.miniapp.websocket.task.base.BaseWebSocketTask;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.Dispatcher;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class TraditionWebSocketTask extends BaseWebSocketTask {
    public int mCode;
    public Lock mLock;
    public OkHttpClient mOkHttpClient;
    public String mReason;
    public Request mRequest;
    public WebSocket mWebSocket;
    public WebSocketListener mWebSocketListener;
    public final Long timeout;

    @Override // com.tt.miniapp.websocket.common.IWebSocketTask
    public String getSocketType() {
        return "tradition";
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000d  */
    @Override // com.tt.miniapp.websocket.common.IWebSocketTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean isWsConnected() {
        /*
            r2 = this;
            monitor-enter(r2)
            okhttp3.WebSocket r0 = r2.mWebSocket     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto Ld
            int r1 = r2.getCurrentStatus()     // Catch: java.lang.Throwable -> L10
            r0 = 1
            if (r1 != r0) goto Ld
            goto Le
        Ld:
            r0 = 0
        Le:
            monitor-exit(r2)
            return r0
        L10:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.websocket.task.tradition.TraditionWebSocketTask.isWsConnected():boolean");
    }

    private Request createRequest() {
        Request.Builder builder = new Request.Builder();
        builder.url(this.mWSRequest.url);
        try {
            setupHeader(builder);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web3.ta.tra34.tra35", "cre", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("_Socket_Task.tradition", e);
        }
        return builder.build();
    }

    private void initClientAndListener() {
        OkHttpClient.Builder builderNewBuilder = ((NetBus) this.mAppContext.getService(NetBus.class)).getOkHttpClient().newBuilder();
        builderNewBuilder.dispatcher(new Dispatcher());
        builderNewBuilder.retryOnConnectionFailure(true);
        long jLongValue = this.timeout.longValue();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        builderNewBuilder.readTimeout(jLongValue, timeUnit);
        builderNewBuilder.writeTimeout(this.timeout.longValue(), timeUnit);
        builderNewBuilder.connectTimeout(this.timeout.longValue(), timeUnit);
        this.mOkHttpClient = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder);
        this.mWebSocketListener = new WebSocketListener() { // from class: com.tt.miniapp.websocket.task.tradition.TraditionWebSocketTask.1
            public volatile boolean isClosed;

            @Override // okhttp3.WebSocketListener
            public void onMessage(WebSocket webSocket, ByteString byteString) {
                byte[] byteArray;
                TraditionWebSocketTask traditionWebSocketTask = TraditionWebSocketTask.this;
                if (byteString != null) {
                    byteArray = byteString.toByteArray();
                } else {
                    byteArray = new byte[0];
                }
                traditionWebSocketTask.onReceivedMessage(byteArray);
            }

            @Override // okhttp3.WebSocketListener
            public void onMessage(WebSocket webSocket, String str) {
                TraditionWebSocketTask traditionWebSocketTask = TraditionWebSocketTask.this;
                if (str == null) {
                    str = CharacterUtils.empty();
                }
                traditionWebSocketTask.onReceivedMessage(str);
            }

            @Override // okhttp3.WebSocketListener
            public void onOpen(WebSocket webSocket, Response response) {
                this.isClosed = false;
                synchronized (TraditionWebSocketTask.this) {
                    TraditionWebSocketTask.this.mWebSocket = webSocket;
                }
                JSONObject jSONObject = new JSONObject();
                Headers headers = response.headers();
                for (String str : headers.names()) {
                    JsonUtils.safePutObj(jSONObject, str, headers.get(str));
                }
                TraditionWebSocketTask.this.onConnected(jSONObject, "tcp");
            }

            @Override // okhttp3.WebSocketListener
            public void onClosing(WebSocket webSocket, int i, String str) {
                TraditionWebSocketTask.this.onDisconnecting(i, str);
                onClosed(webSocket, i, str);
            }

            @Override // okhttp3.WebSocketListener
            public void onClosed(WebSocket webSocket, int i, String str) {
                synchronized (this) {
                    if (!this.isClosed) {
                        TraditionWebSocketTask.this.onDisconnected(i, str);
                        this.isClosed = true;
                    }
                }
                OkHttpClient okHttpClient = TraditionWebSocketTask.this.mOkHttpClient;
                if (okHttpClient != null) {
                    okHttpClient.dispatcher().cancelAll();
                }
            }

            @Override // okhttp3.WebSocketListener
            public void onFailure(WebSocket webSocket, Throwable th, Response response) {
                TraditionWebSocketTask.this.onFailed(th);
                if (TraditionWebSocketTask.this.mAppContext.getAppInfo().isGame()) {
                    TraditionWebSocketTask traditionWebSocketTask = TraditionWebSocketTask.this;
                    onClosed(webSocket, traditionWebSocketTask.mCode, traditionWebSocketTask.mReason);
                }
            }
        };
    }

    @Override // com.tt.miniapp.websocket.task.base.BaseWebSocketTask
    public void startConnectReal() throws InterruptedException {
        if (this.mOkHttpClient == null) {
            initClientAndListener();
        }
        if (this.mRequest == null) {
            this.mRequest = createRequest();
        }
        this.mOkHttpClient.dispatcher().cancelAll();
        try {
            this.mLock.lockInterruptibly();
            try {
                this.mOkHttpClient.newWebSocket(this.mRequest, this.mWebSocketListener);
            } finally {
                this.mLock.unlock();
            }
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web3.ta.tra34.tra35", "stcon9rea1", "java/lang/InterruptedException", ProfileManager.VERSION);
            BdpLogger.e("_Socket_Task.tradition", e);
        }
    }

    private void setupHeader(Request.Builder builder) {
        JSONObject jSONObject;
        Iterator<String> itKeys;
        WSRequest wSRequest = this.mWSRequest;
        if (wSRequest != null && (jSONObject = wSRequest.header) != null && (itKeys = jSONObject.keys()) != null) {
            JSONObject jSONObject2 = this.mWSRequest.header;
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                builder.addHeader(next, jSONObject2.optString(next));
            }
        }
    }

    @Override // com.tt.miniapp.websocket.task.base.BaseWebSocketTask, com.tt.miniapp.websocket.common.IWebSocketTask
    public void sendMessage(String str, SocketRequest.OperateTask.Callback callback) {
        super.sendMessage(str, callback);
        if (this.mWebSocket.send(str)) {
            callback.onOperateSuccess();
        } else {
            callback.onOperateFail(SocketRequest.OperateTask.OperationFailType.InternalError, "operation fail");
        }
    }

    @Override // com.tt.miniapp.websocket.task.base.BaseWebSocketTask, com.tt.miniapp.websocket.common.IWebSocketTask
    public void sendMessage(ByteString byteString, SocketRequest.OperateTask.Callback callback) {
        super.sendMessage(byteString, callback);
        if (this.mWebSocket.send(byteString)) {
            callback.onOperateSuccess();
        } else {
            callback.onOperateFail(SocketRequest.OperateTask.OperationFailType.InternalError, "operation fail");
        }
    }

    public TraditionWebSocketTask(BdpAppContext bdpAppContext, WSRequest wSRequest, Long l) {
        long jLongValue;
        super(bdpAppContext, wSRequest);
        this.TAG = "_Socket_Task.tradition";
        this.mLock = new ReentrantLock();
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 60000;
        }
        this.timeout = Long.valueOf(jLongValue);
    }

    @Override // com.tt.miniapp.websocket.task.base.BaseWebSocketTask
    public void stopConnectReal(int i, String str, SocketRequest.OperateTask.Callback callback) {
        this.mCode = i;
        this.mReason = str;
        WebSocket webSocket = this.mWebSocket;
        if (webSocket != null && !webSocket.close(i, str)) {
            onDisconnected(i, str);
        }
        if (callback != null) {
            callback.onOperateSuccess();
        }
    }
}
