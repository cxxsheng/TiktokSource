package com.tt.miniapp.debug.push;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.tt.miniapp.debug.remote.RemoteDebugSocket;
import com.tt.miniapp.net.NetBus;
import com.xiaomi.push.BuildConfig;
import java.io.EOFException;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

/* loaded from: classes4.dex */
public abstract class AbsPushDebugServer {
    public OkHttpClient mOkHttpClient;
    public volatile WebSocket mWebSocket;
    public RemoteDebugSocket.WebSocketStatus mWebSocketStatus;

    public abstract boolean handleTmaTest(Context context, Uri uri);

    public void onClosed(Context context) {
    }

    public void onConnectFailed(Context context, Throwable th, Response response, long j, String str, int i) {
    }

    public void onConnected(Context context, WebSocket webSocket, long j, String str, int i) {
    }

    public abstract void onReceiveMessage(Context context, String str);

    public void onReceiveMessage(Context context, ByteString byteString) {
    }

    private OkHttpClient getOkHttpClient() {
        if (this.mOkHttpClient == null) {
            OkHttpClient.Builder builderNewBuilder = NetBus.getDebugClient().newBuilder();
            builderNewBuilder.retryOnConnectionFailure(true);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            builderNewBuilder.readTimeout(ImSdkSlowDbOpCostLimitSettings.DEFAULT, timeUnit);
            builderNewBuilder.writeTimeout(ImSdkSlowDbOpCostLimitSettings.DEFAULT, timeUnit);
            builderNewBuilder.connectTimeout(PageSessionHandleDelay.DEFAULT, timeUnit);
            this.mOkHttpClient = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builderNewBuilder);
        }
        return this.mOkHttpClient;
    }

    private void releaseIfNeed() {
        try {
            WebSocket webSocket = this.mWebSocket;
            if (webSocket != null) {
                webSocket.close(1000, BuildConfig.BUILD_TYPE);
            }
            this.mWebSocket = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.deb.pus.abs106", "relifnee", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("AbsPushDebugServer", e);
        }
    }

    public void send(String str) {
        WebSocket webSocket = this.mWebSocket;
        if (webSocket == null) {
            return;
        }
        try {
            webSocket.send(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.deb.pus.abs106", "sen", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("AbsPushDebugServer", th);
        }
    }

    public void connect(Context context, String str) {
        connect(context, str, null);
    }

    public void connect(final Context context, final String str, final String str2) {
        String str3;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.mWebSocketStatus = RemoteDebugSocket.WebSocketStatus.CONNECTING;
        releaseIfNeed();
        if (str2 != null) {
            str3 = str2;
        } else {
            str3 = str;
        }
        BdpLogger.i("AbsPushDebugServer", "connect", str3);
        OkHttpClient okHttpClient = getOkHttpClient();
        Request.Builder builder = new Request.Builder();
        builder.url(str3);
        okHttpClient.newWebSocket(builder.build(), new WebSocketListener() { // from class: com.tt.miniapp.debug.push.AbsPushDebugServer.1
            @Override // okhttp3.WebSocketListener
            public void onMessage(WebSocket webSocket, ByteString byteString) {
                AbsPushDebugServer.this.onReceiveMessage(context, byteString);
            }

            @Override // okhttp3.WebSocketListener
            public void onMessage(WebSocket webSocket, String str4) {
                BdpLogger.i("AbsPushDebugServer", str4);
                AbsPushDebugServer.this.onReceiveMessage(context, str4);
            }

            @Override // okhttp3.WebSocketListener
            public void onOpen(WebSocket webSocket, Response response) {
                BdpLogger.i("AbsPushDebugServer", "onOpen");
                AbsPushDebugServer.this.mWebSocket = webSocket;
                AbsPushDebugServer absPushDebugServer = AbsPushDebugServer.this;
                RemoteDebugSocket.WebSocketStatus webSocketStatus = RemoteDebugSocket.WebSocketStatus.OPEN;
                absPushDebugServer.mWebSocketStatus = webSocketStatus;
                absPushDebugServer.onConnected(context, webSocket, jElapsedRealtime, str, webSocketStatus.ordinal());
            }

            @Override // okhttp3.WebSocketListener
            public void onClosing(WebSocket webSocket, int i, String str4) {
                super.onClosing(webSocket, i, str4);
                BdpLogger.i("AbsPushDebugServer", "onClosing");
                AbsPushDebugServer.this.mWebSocketStatus = RemoteDebugSocket.WebSocketStatus.CLOSING;
            }

            @Override // okhttp3.WebSocketListener
            public void onClosed(WebSocket webSocket, int i, String str4) {
                super.onClosed(webSocket, i, str4);
                BdpLogger.i("AbsPushDebugServer", "onClosed");
                AbsPushDebugServer.this.onClosed(context);
                AbsPushDebugServer absPushDebugServer = AbsPushDebugServer.this;
                absPushDebugServer.mWebSocketStatus = RemoteDebugSocket.WebSocketStatus.CLOSED;
                absPushDebugServer.mWebSocket = null;
            }

            @Override // okhttp3.WebSocketListener
            public void onFailure(WebSocket webSocket, Throwable th, Response response) {
                AbsPushDebugServer absPushDebugServer;
                RemoteDebugSocket.WebSocketStatus webSocketStatus;
                BdpLogger.e("AbsPushDebugServer", th);
                if (!(th instanceof EOFException) && (webSocketStatus = (absPushDebugServer = AbsPushDebugServer.this).mWebSocketStatus) == RemoteDebugSocket.WebSocketStatus.CONNECTING) {
                    if (str2 != null) {
                        absPushDebugServer.connect(context, str, null);
                    } else {
                        absPushDebugServer.onConnectFailed(context, th, response, jElapsedRealtime, str, webSocketStatus.ordinal());
                    }
                }
            }
        });
    }
}
