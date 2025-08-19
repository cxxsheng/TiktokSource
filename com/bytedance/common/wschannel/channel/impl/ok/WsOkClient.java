package com.bytedance.common.wschannel.channel.impl.ok;

import O.O;
import X.C1894690zIO;
import X.C1894700zIP;
import X.C1894720zIR;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.wschannel.WsChannelSettings;
import com.bytedance.common.wschannel.channel.impl.ok.policy.RetryPolicy;
import com.bytedance.common.wschannel.channel.impl.ok.ws.CustomHeartBeatRealWebSocket;
import com.bytedance.common.wschannel.channel.impl.ok.ws.CustomHeartBeatWebSocket;
import com.bytedance.common.wschannel.channel.impl.ok.ws.WebSocketListener;
import com.bytedance.common.wschannel.heartbeat.BaseHeartBeatPolicy;
import com.bytedance.common.wschannel.heartbeat.CompensateHeartBeatManager;
import com.bytedance.common.wschannel.heartbeat.HeartBeatReactListener;
import com.bytedance.common.wschannel.heartbeat.model.AppState;
import com.bytedance.common.wschannel.heartbeat.normal.NormalHeartBeatMeta;
import com.bytedance.common.wschannel.heartbeat.normal.NormalHeartBeatPolicy;
import com.bytedance.common.wschannel.model.Frame;
import com.bytedance.common.wschannel.server.NetworkUtils;
import com.bytedance.common.wschannel.utils.Utils;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.squareup.wire.Wire;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Closeable;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okio.ByteString;

/* loaded from: classes49.dex */
public class WsOkClient implements WeakHandler.IHandler {
    public boolean isManualClose;
    public CompensateHeartBeatManager mCompensateHeartBeatManager;
    public final Config mConfig;
    public Map<String, Object> mConfigMap;
    public final Context mContext;
    public CustomHeartBeatRealWebSocket mCurrentSocket;
    public int mCurrentStatus;
    public Handler mHandler;
    public BaseHeartBeatPolicy mHeartBeatPolicy;
    public WebSocketListener mListener;
    public OkHttpClient mOkHttpClient;
    public boolean mPendingConnectAfterClosed;
    public WsPolicy mPolicy;
    public Request mRequest;
    public WsStatusListener mWsStatusListener;

    public interface WsStatusListener {
        void onClosed(String str, int i, String str2);

        void onConnecting(String str);

        void onFailure(String str, int i, String str2);

        void onMessage(String str);

        void onMessage(ByteString byteString);

        void onOpen(Response response);
    }

    public static OkHttpClient.Builder enableTls12OnPreLollipop(OkHttpClient.Builder builder) {
        return builder;
    }

    public String getErrorReason(int i) {
        return i == 0 ? "success" : i == 404 ? "uri not found" : i == 409 ? "fpid not registered" : i == 410 ? "invalid device id" : i == 411 ? "appid not registered" : i == 412 ? "websocket protocol not support" : i == 413 ? "the device already connected" : i == 414 ? "server can't accept more connection,try again later" : i == 415 ? "device was blocked" : i == 416 ? "parameter error" : i == 417 ? "authentication failed" : i == 510 ? "server internal error" : i == 511 ? "server is busy，try again later" : i == 512 ? "server is shutting down" : i == 513 ? "auth server is error" : i == 514 ? "auth return error" : "";
    }

    public synchronized int getCurrentStatus() {
        return this.mCurrentStatus;
    }

    public void resetPolicy() {
        WsPolicy wsPolicy = this.mPolicy;
        if (wsPolicy != null) {
            wsPolicy.reset();
        }
    }

    private void ensureWebSocketClosed() {
        CustomHeartBeatRealWebSocket customHeartBeatRealWebSocket = this.mCurrentSocket;
        if (customHeartBeatRealWebSocket != null) {
            customHeartBeatRealWebSocket.closeQuietly(1000, "normal close");
        }
    }

    public void cancelReconnect() {
        resetPolicy();
        QmiHandler.removeMessages2(this.mHandler, 1);
    }

    public boolean isConnected() {
        if (getCurrentStatus() == 4) {
            return true;
        }
        return false;
    }

    public void reactOnSendPing() {
        this.mHandler.post(new Runnable() { // from class: com.bytedance.common.wschannel.channel.impl.ok.WsOkClient.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    CustomHeartBeatRealWebSocket customHeartBeatRealWebSocket = WsOkClient.this.mCurrentSocket;
                    if (customHeartBeatRealWebSocket != null) {
                        customHeartBeatRealWebSocket.sendPing();
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        });
    }

    public void stopConnect() {
        runOnHandlerThread(new Runnable() { // from class: com.bytedance.common.wschannel.channel.impl.ok.WsOkClient.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                WsOkClient wsOkClient = WsOkClient.this;
                wsOkClient.isManualClose = true;
                wsOkClient.stopConnectInternal();
            }
        });
    }

    /* loaded from: classes46.dex */
    public static final class Builder {
        public Context mContext;
        public BaseHeartBeatPolicy mHeartBeatPolicy;
        public OkHttpClient mOkHttpClient;
        public RetryPolicy mRetryPolicy;
        public List<String> wsUrls;

        public WsOkClient build() {
            return new WsOkClient(new Config(this.mContext, this.wsUrls, this.mOkHttpClient, this.mRetryPolicy, this.mHeartBeatPolicy));
        }

        public Builder client(OkHttpClient okHttpClient) {
            this.mOkHttpClient = okHttpClient;
            return this;
        }

        public Builder retryPolicy(RetryPolicy retryPolicy) {
            this.mRetryPolicy = retryPolicy;
            return this;
        }

        public Builder setUrls(List<String> list) {
            this.wsUrls = list;
            return this;
        }

        public Builder(Context context) {
            this.mContext = context;
        }

        public Builder heartBeatPolicy(BaseHeartBeatPolicy baseHeartBeatPolicy) {
            if (baseHeartBeatPolicy != null) {
                this.mHeartBeatPolicy = baseHeartBeatPolicy;
            }
            return this;
        }
    }

    public void stopConnectInternal() {
        QmiHandler.removeMessages2(this.mHandler, 2);
        QmiHandler.removeMessages2(this.mHandler, 1);
        QmiHandler.removeMessages2(this.mHandler, 3);
        QmiHandler.removeMessages2(this.mHandler, 5);
        cancelReconnect();
        disconnect();
    }

    /* loaded from: classes46.dex */
    public static final class Config {
        public Context mContext;
        public BaseHeartBeatPolicy mHeartBeatPolicy;
        public OkHttpClient mOkHttpClient;
        public RetryPolicy mRetryPolicy;
        public List<String> wsUrls;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config{mHeartBeatPolicy=");
            sb.append(this.mHeartBeatPolicy);
            sb.append(", mContext=");
            sb.append(this.mContext);
            sb.append(", wsUrls=");
            sb.append(this.wsUrls);
            sb.append(", mOkHttpClient=");
            sb.append(this.mOkHttpClient);
            sb.append(", mRetryPolicy=");
            sb.append(this.mRetryPolicy);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public Config(Context context, List<String> list, OkHttpClient okHttpClient, RetryPolicy retryPolicy, BaseHeartBeatPolicy baseHeartBeatPolicy) {
            this.mContext = context;
            this.wsUrls = list;
            this.mOkHttpClient = okHttpClient;
            this.mRetryPolicy = retryPolicy;
            this.mHeartBeatPolicy = baseHeartBeatPolicy;
        }
    }

    private int networkType() {
        NetworkUtils.NetworkType networkType = NetworkUtils.getNetworkType(this.mContext);
        if (networkType == null || networkType == NetworkUtils.NetworkType.NONE) {
            return 0;
        }
        if (networkType == NetworkUtils.NetworkType.WIFI) {
            return 1;
        }
        if (networkType == NetworkUtils.NetworkType.MOBILE_2G) {
            return 2;
        }
        if (networkType == NetworkUtils.NetworkType.MOBILE_3G) {
            return 3;
        }
        return 4;
    }

    public void destroy() {
        QmiHandler.removeMessages2(this.mHandler, 2);
        QmiHandler.removeMessages2(this.mHandler, 1);
        QmiHandler.removeMessages2(this.mHandler, 3);
        QmiHandler.removeMessages2(this.mHandler, 5);
        runOnHandlerThread(new Runnable() { // from class: com.bytedance.common.wschannel.channel.impl.ok.WsOkClient.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                WsOkClient.this.stopConnect();
            }
        });
    }

    public void reactOnHeartBeatTimeout() {
        WsStatusListener wsStatusListener;
        Request request = this.mRequest;
        if (request != null && (wsStatusListener = this.mWsStatusListener) != null) {
            wsStatusListener.onFailure(request.url().toString(), 3, "heatbeat timeout");
        }
        Pair<String, Long> retryUrlAndInterval = this.mPolicy.getRetryUrlAndInterval(null);
        stopConnectInternal();
        ensureWebSocketClosed();
        tryReconnect(0L, (String) retryUrlAndInterval.first, true);
    }

    private boolean disconnect() {
        int currentStatus = getCurrentStatus();
        if (currentStatus == 3 || currentStatus == 2 || currentStatus == 5) {
            return true;
        }
        this.mHeartBeatPolicy.onDisconnected();
        CustomHeartBeatRealWebSocket customHeartBeatRealWebSocket = this.mCurrentSocket;
        if (customHeartBeatRealWebSocket == null) {
            return true;
        }
        this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(6, customHeartBeatRealWebSocket), 1000L);
        if (currentStatus == 4) {
            this.mCurrentSocket.close(1000, "normal close");
            setStatus(6);
            return false;
        }
        this.mCurrentSocket.cancel();
        setStatus(3);
        if (currentStatus != 1) {
            return true;
        }
        return false;
    }

    public void setWsStatusListener(WsStatusListener wsStatusListener) {
        this.mWsStatusListener = wsStatusListener;
    }

    public class WsListener extends WebSocketListener {
        public boolean canRetry(int i) {
            return i <= 0 || i == 414 || i == 511 || i == 512 || i == 513;
        }

        public WsListener() {
        }

        @Override // com.bytedance.common.wschannel.channel.impl.ok.ws.WebSocketListener
        public void onMessage(CustomHeartBeatWebSocket customHeartBeatWebSocket, final String str) {
            WsOkClient.this.runOnHandlerThread(new Runnable() { // from class: com.bytedance.common.wschannel.channel.impl.ok.WsOkClient.WsListener.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    WsStatusListener wsStatusListener = WsOkClient.this.mWsStatusListener;
                    if (wsStatusListener != null) {
                        wsStatusListener.onMessage(str);
                    }
                }
            });
        }

        @Override // com.bytedance.common.wschannel.channel.impl.ok.ws.WebSocketListener
        public void onOpen(final CustomHeartBeatWebSocket customHeartBeatWebSocket, final Response response) {
            WsOkClient.this.runOnHandlerThread(new Runnable() { // from class: com.bytedance.common.wschannel.channel.impl.ok.WsOkClient.WsListener.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    WsOkClient wsOkClient = WsOkClient.this;
                    if (wsOkClient.mCurrentSocket == customHeartBeatWebSocket) {
                        wsOkClient.setStatus(4);
                        WsOkClient.this.cancelReconnect();
                        WsOkClient.this.mHeartBeatPolicy.onConnected(response);
                        WsStatusListener wsStatusListener = WsOkClient.this.mWsStatusListener;
                        if (wsStatusListener != null) {
                            wsStatusListener.onOpen(response);
                        }
                    }
                }
            });
        }

        @Override // com.bytedance.common.wschannel.channel.impl.ok.ws.WebSocketListener
        public void onPong(final CustomHeartBeatWebSocket customHeartBeatWebSocket, ByteString byteString) {
            WsOkClient.this.runOnHandlerThread(new Runnable() { // from class: com.bytedance.common.wschannel.channel.impl.ok.WsOkClient.WsListener.7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    CustomHeartBeatWebSocket customHeartBeatWebSocket2 = customHeartBeatWebSocket;
                    WsOkClient wsOkClient = WsOkClient.this;
                    if (customHeartBeatWebSocket2 != wsOkClient.mCurrentSocket) {
                        return;
                    }
                    if (wsOkClient.mCompensateHeartBeatManager.isWaitingPong()) {
                        WsOkClient.this.mCompensateHeartBeatManager.onReceivePong();
                    } else {
                        WsOkClient.this.mHeartBeatPolicy.onReceivePong();
                    }
                }
            });
        }

        @Override // com.bytedance.common.wschannel.channel.impl.ok.ws.WebSocketListener
        public void onMessage(CustomHeartBeatWebSocket customHeartBeatWebSocket, final ByteString byteString) {
            WsOkClient.this.runOnHandlerThread(new Runnable() { // from class: com.bytedance.common.wschannel.channel.impl.ok.WsOkClient.WsListener.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        WsOkClient.this.sendMessageAckIfNeeded(byteString.toByteArray());
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cha1.im.ok.WsOkClient$WsListener$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    WsStatusListener wsStatusListener = WsOkClient.this.mWsStatusListener;
                    if (wsStatusListener != null) {
                        wsStatusListener.onMessage(byteString);
                    }
                }
            });
        }

        @Override // com.bytedance.common.wschannel.channel.impl.ok.ws.WebSocketListener
        public void onClosing(CustomHeartBeatWebSocket customHeartBeatWebSocket, int i, String str) {
            super.onClosing(customHeartBeatWebSocket, i, str);
            WsOkClient.this.runOnHandlerThread(new Runnable() { // from class: com.bytedance.common.wschannel.channel.impl.ok.WsOkClient.WsListener.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    WsOkClient.this.setStatus(6);
                }
            });
        }

        @Override // com.bytedance.common.wschannel.channel.impl.ok.ws.WebSocketListener
        public void onClosed(final CustomHeartBeatWebSocket customHeartBeatWebSocket, final int i, final String str) {
            final String strSafeGetUrl = WsOkClient.this.safeGetUrl(customHeartBeatWebSocket);
            WsOkClient.this.runOnHandlerThread(new Runnable() { // from class: com.bytedance.common.wschannel.channel.impl.ok.WsOkClient.WsListener.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    WsOkClient wsOkClient = WsOkClient.this;
                    if (wsOkClient.mCurrentSocket == customHeartBeatWebSocket) {
                        wsOkClient.setStatus(3);
                        WsOkClient wsOkClient2 = WsOkClient.this;
                        wsOkClient2.mCurrentSocket = null;
                        wsOkClient2.mHeartBeatPolicy.onDisconnected();
                        WsStatusListener wsStatusListener = WsOkClient.this.mWsStatusListener;
                        if (wsStatusListener != null) {
                            wsStatusListener.onClosed(strSafeGetUrl, i, str);
                        }
                        WsOkClient wsOkClient3 = WsOkClient.this;
                        if (wsOkClient3.mPendingConnectAfterClosed) {
                            wsOkClient3.mPendingConnectAfterClosed = false;
                            wsOkClient3.tryConnect(wsOkClient3.mPolicy.getUrl());
                        } else if (!wsOkClient3.isManualClose) {
                            Pair<String, Long> retryUrlAndInterval = wsOkClient3.mPolicy.getRetryUrlAndInterval(null);
                            WsOkClient.this.tryReconnect(((Long) retryUrlAndInterval.second).longValue(), (String) retryUrlAndInterval.first, true);
                        }
                    }
                }
            });
        }

        @Override // com.bytedance.common.wschannel.channel.impl.ok.ws.WebSocketListener
        public void onFailure(final CustomHeartBeatWebSocket customHeartBeatWebSocket, Throwable th, Response response) {
            final String strSafeGetUrl = WsOkClient.this.safeGetUrl(customHeartBeatWebSocket);
            final int errorCode = WsOkClient.this.getErrorCode(response);
            final String errorReason = WsOkClient.this.getErrorReason(errorCode);
            if (StringUtils.isEmpty(errorReason)) {
                if (StringUtils.isEmpty(th.getMessage())) {
                    errorReason = Log.getStackTraceString(th);
                } else {
                    errorReason = th.getMessage();
                }
            }
            final Pair<String, Long> retryUrlAndInterval = WsOkClient.this.mPolicy.getRetryUrlAndInterval(response);
            WsOkClient.this.safeClose(response);
            WsOkClient.this.runOnHandlerThread(new Runnable() { // from class: com.bytedance.common.wschannel.channel.impl.ok.WsOkClient.WsListener.6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    WsStatusListener wsStatusListener = WsOkClient.this.mWsStatusListener;
                    if (wsStatusListener != null) {
                        wsStatusListener.onFailure(strSafeGetUrl, errorCode, errorReason);
                    }
                    WsListener wsListener = WsListener.this;
                    WsOkClient wsOkClient = WsOkClient.this;
                    if (wsOkClient.mPendingConnectAfterClosed) {
                        wsOkClient.mPendingConnectAfterClosed = false;
                        wsOkClient.tryConnect(wsOkClient.mPolicy.getUrl());
                    } else {
                        if (wsOkClient.mCurrentSocket != customHeartBeatWebSocket) {
                            return;
                        }
                        if (wsListener.canRetry(errorCode)) {
                            WsOkClient.this.mHeartBeatPolicy.onDisconnected();
                            WsOkClient.this.tryReconnect(((Long) retryUrlAndInterval.second).longValue(), (String) retryUrlAndInterval.first, false);
                        } else {
                            WsOkClient.this.setStatus(2);
                            WsOkClient.this.resetPolicy();
                        }
                    }
                }
            });
        }
    }

    private boolean isNetworkConnected(Context context) {
        return NetworkUtils.isNetworkAvailable(context);
    }

    public void runOnHandlerThread(Runnable runnable) {
        this.mHandler.post(runnable);
    }

    public boolean sendMessage(String str) {
        return send(str);
    }

    private boolean sendMessage(ByteString byteString) {
        return send(byteString);
    }

    public void onAppStateChanged(boolean z) {
        this.mHandler.obtainMessage(5, Boolean.valueOf(z)).sendToTarget();
    }

    public void onNetworkStateChanged(int i) {
        this.mHandler.obtainMessage(3, Integer.valueOf(i)).sendToTarget();
    }

    public void setConfigMap(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        map.remove("channel_id");
        this.mConfigMap.putAll(map);
    }

    public int getErrorCode(Response response) {
        if (response != null) {
            try {
                return Integer.parseInt(response.header("Handshake-Status"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cha1.im.ok.WsOkClient", "gercod", "java/lang/Throwable", ProfileManager.VERSION);
                return -1;
            }
        }
        return -1;
    }

    public void safeClose(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cha1.im.ok.WsOkClient", "safclo", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public String safeGetUrl(WebSocket webSocket) {
        Request request;
        HttpUrl httpUrlUrl;
        if (webSocket != null && (request = webSocket.request()) != null && (httpUrlUrl = request.url()) != null) {
            return httpUrlUrl.toString();
        }
        return "";
    }

    public boolean sendMessage(byte[] bArr) {
        return sendMessage(ByteString.of(bArr));
    }

    public synchronized void setStatus(int i) {
        this.mCurrentStatus = i;
        if (i == 1 || i == 2 || i == 3 || i != 4) {
        }
    }

    private boolean send(Object obj) {
        if (this.mCurrentSocket != null && isConnected()) {
            if (obj instanceof String) {
                return this.mCurrentSocket.send((String) obj);
            }
            if (obj instanceof ByteString) {
                return this.mCurrentSocket.send((ByteString) obj);
            }
            return false;
        }
        return false;
    }

    public WsOkClient(Config config) {
        this.mCurrentStatus = 3;
        this.mConfigMap = new ConcurrentHashMap();
        WeakHandler weakHandler = new WeakHandler(Looper.myLooper(), this);
        QmiHandler.setName2(weakHandler, "WsOkClient_<init>_mHandler");
        this.mHandler = weakHandler;
        this.mListener = new WsListener();
        this.mConfig = config;
        this.mContext = config.mContext;
        this.mOkHttpClient = config.mOkHttpClient;
        BaseHeartBeatPolicy baseHeartBeatPolicy = config.mHeartBeatPolicy;
        this.mHeartBeatPolicy = baseHeartBeatPolicy;
        if (baseHeartBeatPolicy == null) {
            this.mHeartBeatPolicy = new NormalHeartBeatPolicy(new NormalHeartBeatMeta().provideDefaultMeta());
        }
        this.mHeartBeatPolicy.init(new HeartBeatReactListener() { // from class: com.bytedance.common.wschannel.channel.impl.ok.WsOkClient.1
            @Override // com.bytedance.common.wschannel.heartbeat.HeartBeatReactListener
            public void onHeartBeatTimeout() {
                WsOkClient.this.reactOnHeartBeatTimeout();
            }

            @Override // com.bytedance.common.wschannel.heartbeat.HeartBeatReactListener
            public void onSendPing() {
                WsOkClient.this.reactOnSendPing();
            }
        }, this.mHandler);
        this.mCompensateHeartBeatManager = new CompensateHeartBeatManager(new CompensateHeartBeatManager.OnHeartBeatTimeoutListener() { // from class: com.bytedance.common.wschannel.channel.impl.ok.WsOkClient.2
            @Override // com.bytedance.common.wschannel.heartbeat.CompensateHeartBeatManager.OnHeartBeatTimeoutListener
            public void onTimeout() {
                WsOkClient.this.reactOnHeartBeatTimeout();
            }
        }, this.mHandler);
    }

    private String doUrlDispatch(String str) throws Exception {
        if (!((ArrayList) C1894690zIO.LJI().LIZLLL).isEmpty()) {
            C1894700zIP c1894700zIPLIZ = C1894690zIO.LJI().LIZ(new C1894720zIR(str));
            if (c1894700zIPLIZ != null && !str.equals(c1894700zIPLIZ.LIZ)) {
                if (c1894700zIPLIZ.LIZ.isEmpty() && !((ArrayList) c1894700zIPLIZ.LIZIZ).isEmpty()) {
                    throw new Exception("ERR_TTNET_TRAFFIC_CONTROL_DROP, -555 ");
                }
                if (UrlUtils.isValidUrl(c1894700zIPLIZ.LIZ)) {
                    return c1894700zIPLIZ.LIZ;
                }
            }
        } else {
            String strLJFF = C1894690zIO.LJI().LJFF(str);
            if (!str.equals(strLJFF) && UrlUtils.isValidUrl(strLJFF)) {
                return strLJFF;
            }
        }
        return str;
    }

    public void tryConnect(String str) {
        if (!isNetworkConnected(this.mContext)) {
            notifyFailedAndReset(str, 1, "network error", true);
            return;
        }
        int currentStatus = getCurrentStatus();
        if (currentStatus != 4 && currentStatus != 1) {
            try {
                initAndConnect(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cha1.im.ok.WsOkClient", "tryConnect", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                if (this.mWsStatusListener != null) {
                    this.mWsStatusListener.onFailure(str, 4, Log.getStackTraceString(th));
                }
                if ("ERR_TTNET_TRAFFIC_CONTROL_DROP, -555 ".equals(th.getMessage())) {
                    String nextUrl = this.mPolicy.getNextUrl();
                    if (!TextUtils.isEmpty(nextUrl)) {
                        tryReconnect(0L, nextUrl, true);
                    } else {
                        this.mPolicy.reset();
                    }
                }
            }
        }
    }

    private void initAndConnect(String str) throws Exception {
        Map map;
        if (this.mOkHttpClient == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            builder.protocols(Collections.singletonList(Protocol.HTTP_1_1));
            enableTls12OnPreLollipop(builder);
            this.mOkHttpClient = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder);
        }
        Map<String, Object> map2 = this.mConfigMap;
        String strCreateUrl = createUrl(str, map2);
        if (map2 != null) {
            map = (Map) map2.get("custom_headers");
        } else {
            map = null;
        }
        if (StringUtils.isEmpty(strCreateUrl)) {
            return;
        }
        ensureWebSocketClosed();
        Request request = this.mRequest;
        if (request == null || !strCreateUrl.equals(request.url().toString())) {
            Request.Builder builder2 = new Request.Builder();
            builder2.addHeader("Sec-Websocket-Protocol", "pbbp");
            builder2.addHeader("x-support-ack", ProfileManager.VERSION);
            builder2.url(strCreateUrl);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    builder2.addHeader((String) entry.getKey(), (String) entry.getValue());
                }
            }
            this.mRequest = builder2.build();
        }
        setStatus(1);
        CustomHeartBeatRealWebSocket customHeartBeatRealWebSocketCreate = CustomHeartBeatRealWebSocket.create(this.mRequest, WsChannelSettings.inst(this.mContext).getSocketReadLimitSize(), this.mListener);
        this.mCurrentSocket = customHeartBeatRealWebSocketCreate;
        customHeartBeatRealWebSocketCreate.connect(this.mOkHttpClient);
        this.mCompensateHeartBeatManager.setWebSocket(this.mCurrentSocket);
        WsStatusListener wsStatusListener = this.mWsStatusListener;
        if (wsStatusListener != null) {
            wsStatusListener.onConnecting(strCreateUrl);
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        AppState appState;
        if (message == null) {
            return;
        }
        int i = message.what;
        if (i == 1) {
            if (isConnected()) {
                return;
            }
            QmiHandler.removeMessages2(this.mHandler, 1);
            QmiHandler.removeMessages2(this.mHandler, 2);
            tryConnect((String) message.obj);
            return;
        }
        if (i == 2) {
            try {
                QmiHandler.removeMessages2(this.mHandler, 2);
                QmiHandler.removeMessages2(this.mHandler, 1);
                Config config = this.mConfig;
                List<String> list = (List) message.obj;
                config.wsUrls = list;
                this.isManualClose = false;
                this.mPolicy = new WsPolicy(list, config.mRetryPolicy);
                cancelReconnect();
                tryConnect(this.mPolicy.getUrl());
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cha1.im.ok.WsOkClient", "hms", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return;
            }
        }
        if (i == 3) {
            QmiHandler.removeMessages2(this.mHandler, 2);
            QmiHandler.removeMessages2(this.mHandler, 1);
            if (isConnected()) {
                return;
            }
            cancelReconnect();
            if (isNetworkConnected(this.mContext)) {
                if (disconnect()) {
                    WsPolicy wsPolicy = this.mPolicy;
                    if (wsPolicy == null) {
                        return;
                    }
                    tryConnect(wsPolicy.getUrl());
                    return;
                }
                this.mPendingConnectAfterClosed = true;
                return;
            }
            return;
        }
        if (i == 5) {
            if (((Boolean) message.obj).booleanValue()) {
                appState = AppState.STATE_FOREGROUND;
            } else {
                appState = AppState.STATE_BACKGROUND;
            }
            this.mCompensateHeartBeatManager.updateCurrentAppState(appState);
            this.mHeartBeatPolicy.onAppStateUpdate(appState);
            return;
        }
        if (i == 7) {
            try {
                QmiHandler.removeMessages2(this.mHandler, 2);
                QmiHandler.removeMessages2(this.mHandler, 1);
                Config config2 = this.mConfig;
                List<String> list2 = (List) message.obj;
                config2.wsUrls = list2;
                this.isManualClose = false;
                this.mPolicy = new WsPolicy(list2, config2.mRetryPolicy);
                cancelReconnect();
                if (disconnect()) {
                    tryConnect(this.mPolicy.getUrl());
                } else {
                    this.mPendingConnectAfterClosed = true;
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.com.wsc4.cha1.im.ok.WsOkClient", "hms", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
        }
    }

    public void sendMessageAckIfNeeded(byte[] bArr) {
        Frame frameDecode = Frame.ADAPTER.decode(bArr);
        List list = (List) Wire.get(frameDecode.headers, Collections.emptyList());
        if (list != null && list.size() > 0) {
            Iterator it = list.iterator();
            boolean z = false;
            String str = null;
            while (true) {
                if (it.hasNext()) {
                    Frame.ExtendedEntry extendedEntry = (Frame.ExtendedEntry) it.next();
                    if (extendedEntry.key.equals("need_ack") && extendedEntry.value.equals(ProfileManager.VERSION)) {
                        z = true;
                    } else {
                        if (extendedEntry.key.equals("x_frontier_msgid") && !TextUtils.isEmpty(extendedEntry.value)) {
                            str = extendedEntry.value;
                        }
                        if (z && !TextUtils.isEmpty(str)) {
                            break;
                        }
                    }
                } else if (!z) {
                    return;
                }
            }
            ArrayList arrayList = new ArrayList();
            Frame.ExtendedEntry.Builder builder = new Frame.ExtendedEntry.Builder();
            builder.key("is_ack");
            builder.value(ProfileManager.VERSION);
            arrayList.add(builder.build());
            Frame.ExtendedEntry.Builder builder2 = new Frame.ExtendedEntry.Builder();
            builder2.key("ack_id");
            builder2.value((String) Wire.get(frameDecode.logidnew, ""));
            arrayList.add(builder2.build());
            Frame.ExtendedEntry.Builder builder3 = new Frame.ExtendedEntry.Builder();
            builder3.key("ack_code");
            builder3.value("0");
            arrayList.add(builder3.build());
            if (!TextUtils.isEmpty(str)) {
                Frame.ExtendedEntry.Builder builder4 = new Frame.ExtendedEntry.Builder();
                builder4.key("x_frontier_msgid");
                builder4.value(str);
                arrayList.add(builder4.build());
            }
            Frame.Builder builder5 = new Frame.Builder();
            builder5.seqid((Long) Wire.get(frameDecode.seqid, Frame.DEFAULT_SEQID));
            builder5.logid((Long) Wire.get(frameDecode.logid, Frame.DEFAULT_LOGID));
            builder5.service((Integer) Wire.get(frameDecode.service, Frame.DEFAULT_SERVICE));
            builder5.method((Integer) Wire.get(frameDecode.method, Frame.DEFAULT_METHOD));
            builder5.logidnew((String) Wire.get(frameDecode.logidnew, ""));
            builder5.headers(arrayList);
            sendMessage(Frame.ADAPTER.encode(builder5.build()));
        }
    }

    public void connect(final Map<String, Object> map, final List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        runOnHandlerThread(new Runnable() { // from class: com.bytedance.common.wschannel.channel.impl.ok.WsOkClient.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int currentStatus = WsOkClient.this.getCurrentStatus();
                if (currentStatus != 4 && currentStatus != 1 && currentStatus != 5) {
                    WsOkClient.this.setConfigMap(map);
                    WsOkClient wsOkClient = WsOkClient.this;
                    wsOkClient.handleMsg(wsOkClient.mHandler.obtainMessage(2, list));
                }
            }
        });
    }

    public void onParameterChange(final Map<String, Object> map, final List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        runOnHandlerThread(new Runnable() { // from class: com.bytedance.common.wschannel.channel.impl.ok.WsOkClient.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                WsOkClient.this.setConfigMap(map);
                WsOkClient wsOkClient = WsOkClient.this;
                wsOkClient.handleMsg(wsOkClient.mHandler.obtainMessage(7, list));
            }
        });
    }

    public static OkHttpClient.Builder enableTls12WithTwoParamsMethod(OkHttpClient.Builder builder, SSLContext sSLContext) throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                builder.sslSocketFactory(new Tls12SocketFactory(sSLContext.getSocketFactory()), (X509TrustManager) trustManager);
                return builder;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unexpected default trust managers:");
        sb.append(Arrays.toString(trustManagers));
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    private String createUrl(String str, Map<String, Object> map) throws Exception {
        String string;
        if (TextUtils.isEmpty(str) || map == null) {
            return "";
        }
        String strValueOf = String.valueOf(map.get("fpid"));
        String strValueOf2 = String.valueOf(map.get("app_key"));
        String strValueOf3 = String.valueOf(map.get("device_id"));
        new StringBuilder();
        String lowerCase = Utils.md5(O.C(strValueOf, strValueOf2, strValueOf3, "f8a69f1719916z")).toLowerCase();
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry != null && !TextUtils.isEmpty(entry.getKey()) && !TextUtils.equals(entry.getKey(), "custom_headers")) {
                if (entry.getValue() == null) {
                    string = "";
                } else {
                    string = entry.getValue().toString();
                }
                String key = entry.getKey();
                if (!StringUtils.equal("app_key", key) && !StringUtils.equal(key, MiPushMessage.KEY_EXTRA)) {
                    if (StringUtils.equal(Constants.EXTRA_KEY_APP_VERSION, key)) {
                        builderBuildUpon.appendQueryParameter("version_code", string);
                    } else {
                        builderBuildUpon.appendQueryParameter(key, string);
                    }
                }
            }
        }
        String str2 = (String) map.get(MiPushMessage.KEY_EXTRA);
        if (!StringUtils.isEmpty(str2)) {
            for (String str3 : str2.split("&")) {
                if (!TextUtils.isEmpty(str3)) {
                    String[] strArrSplit = str3.split("=");
                    if (strArrSplit.length == 2) {
                        builderBuildUpon.appendQueryParameter(strArrSplit[0], Uri.decode(strArrSplit[1]));
                    }
                }
            }
        }
        builderBuildUpon.appendQueryParameter("access_key", lowerCase);
        builderBuildUpon.appendQueryParameter("ne", String.valueOf(networkType()));
        try {
            return doUrlDispatch(builderBuildUpon.build().toString());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.cha1.im.ok.WsOkClient", "createUrl", "java/lang/Exception", ProfileManager.VERSION);
            throw e;
        }
    }

    public void tryReconnect(long j, String str, boolean z) {
        QmiHandler.removeMessages2(this.mHandler, 1);
        if (!isNetworkConnected(this.mContext)) {
            notifyFailedAndReset(str, 1, "network error", z);
            return;
        }
        if (this.isManualClose) {
            return;
        }
        if (j != -1 && !StringUtils.isEmpty(str)) {
            setStatus(5);
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("method", "tryReconnect");
            bundle.putLong("interval", j);
            notifyFailedAndReset(str, 2, "retry failed", z);
            str = this.mPolicy.getUrl();
        }
        Message message = new Message();
        message.what = 1;
        message.obj = str;
        this.mHandler.sendMessageDelayed(message, j);
    }

    private void notifyFailedAndReset(String str, int i, String str2, boolean z) {
        setStatus(2);
        resetPolicy();
        WsStatusListener wsStatusListener = this.mWsStatusListener;
        if (wsStatusListener != null && z) {
            wsStatusListener.onFailure(str, i, str2);
        }
    }
}
