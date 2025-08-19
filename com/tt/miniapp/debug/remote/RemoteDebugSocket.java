package com.tt.miniapp.debug.remote;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceService;
import com.bytedance.bdp.appbase.service.protocol.device.RegularDeviceInfo;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.host.RegularHostAppInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.tt.miniapp.debug.remote.RemoteDebugSocket;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.manager.NetStateManager;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS33S1101000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class RemoteDebugSocket {
    public static final Companion Companion = new Companion();
    public final boolean entrustCompleted;
    public final boolean isPerformanceTest;
    public final BdpAppContext mAppContext;
    public final Callback mCallback;
    public int mConnectRetryCount;
    public volatile WebSocket mCurrentWebSocket;
    public final RemoteDebugSocket$mHandler$1 mHandler;
    public final String mIdeDebugUrl;
    public final int mInspectVersion;
    public final boolean mIsInFastMode;
    public final boolean mIsServerSwitch;
    public int mMessageRetryCount;
    public final Lazy mRemoteClient$delegate;
    public final Lazy mRemoteMessageQueue$delegate;
    public final long mStartOpenDebugTs;
    public Status mStatus;
    public final RemoteDebugSocket$mWebSocketListener$1 mWebSocketListener;
    public WebSocketStatus mWebSocketStatus;

    public enum Status {
        NOT_INIT,
        CONNECTING,
        CONNECTING_RETRY,
        ENTRUSTING,
        ENTRUSTING_RETRY,
        MESSAGING,
        MESSAGING_RETRY,
        CANCEL_ENTRUST,
        CONNECTING_FAILED,
        ENTRUSTED_FAILED,
        MESSAGING_FAILED,
        CLOSE
    }

    public enum WebSocketStatus {
        CONNECTING,
        OPEN,
        CLOSING,
        CLOSED
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Status.values().length];
            try {
                iArr[Status.CONNECTING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.deb.rem.RemoteDebugSocket$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[Status.CONNECTING_RETRY.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.deb.rem.RemoteDebugSocket$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[Status.ENTRUSTING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.deb.rem.RemoteDebugSocket$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[Status.ENTRUSTING_RETRY.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.deb.rem.RemoteDebugSocket$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[Status.MESSAGING.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.tt.m.deb.rem.RemoteDebugSocket$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[Status.MESSAGING_RETRY.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.tt.m.deb.rem.RemoteDebugSocket$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final void connect() {
        sendEmptyMessage(4);
    }

    public final String getDebugStatus() {
        return this.mStatus.name();
    }

    private final OkHttpClient getMRemoteClient() {
        return (OkHttpClient) this.mRemoteClient$delegate.getValue();
    }

    public final RemoteMessageQueue getMRemoteMessageQueue() {
        return (RemoteMessageQueue) this.mRemoteMessageQueue$delegate.getValue();
    }

    public final int getWebSocketStatus() {
        WebSocketStatus webSocketStatus = this.mWebSocketStatus;
        if (webSocketStatus != null) {
            return webSocketStatus.ordinal();
        }
        return -1;
    }

    public final boolean isClose() {
        if (this.mStatus == Status.CLOSE) {
            return true;
        }
        return false;
    }

    public final boolean isConnected() {
        if (this.mStatus == Status.MESSAGING) {
            return true;
        }
        return false;
    }

    public static final class Companion {
        public final long getRetryDelayTime() {
            JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_remote_debug_config");
            if (settings != null) {
                return settings.optLong("reconnect_delay_time");
            }
            return PageSessionHandleDelay.DEFAULT;
        }

        public final int getRetryLimitCount() {
            JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_remote_debug_config");
            if (settings != null) {
                return settings.optInt("reconnect_max_count");
            }
            return 6;
        }
    }

    public final void retryConnect() {
        this.mMessageRetryCount = 1;
        sendEmptyMessage(13);
        mpRemoteDebugRetry("click", this.mMessageRetryCount);
    }

    public final void createWebSocket() {
        BdpLogger.i("RemoteDebugSocket", "connectSocket", this.mIdeDebugUrl);
        this.mWebSocketStatus = WebSocketStatus.CONNECTING;
        Request.Builder builder = new Request.Builder();
        builder.url(this.mIdeDebugUrl);
        builder.addHeader("Connection", "close");
        Request requestBuild = builder.build();
        WebSocket webSocket = this.mCurrentWebSocket;
        this.mCurrentWebSocket = getMRemoteClient().newWebSocket(requestBuild, this.mWebSocketListener);
        if (webSocket != null) {
            safeClose(webSocket, 1000, "create new socket");
        }
    }

    public final void sendAppOnlineToIde() throws JSONException {
        RegularDeviceInfo regularDeviceInfo = ((DeviceInfoService) this.mAppContext.getService(DeviceInfoService.class)).getRegularDeviceInfo();
        RegularHostAppInfo regularHostAppInfo = ((HostInfoService) this.mAppContext.getService(HostInfoService.class)).getRegularHostAppInfo();
        WebSocket webSocket = this.mCurrentWebSocket;
        if (webSocket != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("platform", regularDeviceInfo.getOsName());
            jSONObject.put(Constants.PHONE_BRAND, regularDeviceInfo.getBrand());
            jSONObject.put("model", regularDeviceInfo.getModel());
            jSONObject.put("system", regularDeviceInfo.getOsVersion());
            jSONObject.put("appName", regularHostAppInfo.getAppName());
            jSONObject.put("version", regularHostAppInfo.getOfficialAppVersion());
            jSONObject.put("nativeSDKVersion", MiniAppVersionHelper.INSTANCE.getMiniAppSdkVersion());
            jSONObject.put("SDKVersion", ((JsRuntimeService) this.mAppContext.getService(JsRuntimeService.class)).getBaseBundleVerString());
            jSONObject.put("appChannel", BdpAppInfoUtil.getInstance().getChannel());
            if (this.isPerformanceTest) {
                String upperCase = ((DeviceService) this.mAppContext.getService(DeviceService.class)).getNetworkManager().getNetworkType().toUpperCase();
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                jSONObject.put("net_type", upperCase);
            }
            sendToIde(webSocket, "app_online", jSONObject);
        }
    }

    public final void close(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        RemoteDebugSocket$mHandler$1 remoteDebugSocket$mHandler$1 = this.mHandler;
        remoteDebugSocket$mHandler$1.sendMessage(Message.obtain(remoteDebugSocket$mHandler$1, 8, reason));
    }

    public final void release(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        WebSocket webSocket = this.mCurrentWebSocket;
        if (webSocket != null) {
            safeClose(webSocket, 1000, reason);
        }
        getMRemoteMessageQueue().release();
        this.mCurrentWebSocket = null;
    }

    public final void send(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        RemoteMessageQueue mRemoteMessageQueue = getMRemoteMessageQueue();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(data);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "data.toString()");
        mRemoteMessageQueue.send(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public final JSONObject toJson(String str) {
        try {
            return new JSONObject(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.deb.rem.rem14", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final void wifiDisconnectWhenUseLocalServer(String str) {
        BdpLogger.i("RemoteDebugSocket", "wifiDisconnectWhenUseLocalServer", str);
        int iOrdinal = -1;
        switch (WhenMappings.$EnumSwitchMapping$0[this.mStatus.ordinal()]) {
            case 1:
            case 2:
                Status status = Status.CONNECTING_FAILED;
                this.mStatus = status;
                Callback callback = this.mCallback;
                String strName = status.name();
                WebSocketStatus webSocketStatus = this.mWebSocketStatus;
                if (webSocketStatus != null) {
                    iOrdinal = webSocketStatus.ordinal();
                }
                callback.onSocketFailed(1000, str, strName, iOrdinal);
                break;
            case 3:
            case 4:
                Status status2 = Status.ENTRUSTED_FAILED;
                this.mStatus = status2;
                Callback callback2 = this.mCallback;
                String strName2 = status2.name();
                WebSocketStatus webSocketStatus2 = this.mWebSocketStatus;
                if (webSocketStatus2 != null) {
                    iOrdinal = webSocketStatus2.ordinal();
                }
                callback2.onEntrustFailed(1000, str, strName2, iOrdinal);
                break;
            case 5:
            case 6:
                Status status3 = Status.MESSAGING_FAILED;
                this.mStatus = status3;
                Callback callback3 = this.mCallback;
                String strName3 = status3.name();
                WebSocketStatus webSocketStatus3 = this.mWebSocketStatus;
                if (webSocketStatus3 != null) {
                    iOrdinal = webSocketStatus3.ordinal();
                }
                callback3.onMessageFailed(false, 1000, str, strName3, iOrdinal, false, true);
                if (!this.mIsInFastMode) {
                    BdpPool.postMain(new ALambdaS842S0100000_11(this, 559));
                    break;
                }
                break;
            default:
                BdpLogger.e("RemoteDebugSocket", "wifiDisconnectWhenUseLocalServer", this.mStatus, str);
                break;
        }
    }

    public final void mpRemoteDebugRetry(String str, int i) {
        BdpPool.executeQuickly(new ALambdaS33S1101000_11(this, str, i, 2));
    }

    public final boolean safeClose(WebSocket webSocket, int i, String str) {
        try {
            return webSocket.close(i, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.deb.rem.rem14", "safclo", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("RemoteDebugSocket", e);
            return false;
        }
    }

    private final boolean sendToIde(WebSocket webSocket, String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("target", "ide");
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("cursor", "ide");
        jSONObject3.put("context_id", this.mAppContext.getUniqueId());
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("method", str);
        jSONObject4.put("params", jSONObject);
        jSONObject3.put("data", jSONObject4);
        jSONObject2.put("body", jSONObject3);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …  })\n        }.toString()");
        return webSocket.send(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public static /* synthetic */ boolean sendToIde$default(RemoteDebugSocket remoteDebugSocket, WebSocket webSocket, String str, JSONObject jSONObject, int i, Object obj) {
        if ((i & 2) != 0) {
            jSONObject = new JSONObject();
        }
        return remoteDebugSocket.sendToIde(webSocket, str, jSONObject);
    }

    public interface Callback {
        void onClose(int i, String str, String str2, int i2);

        void onEndTest();

        void onEntrustFailed(int i, String str, String str2, int i2);

        void onEntrusted(String str, int i);

        void onMessage(String str, JSONObject jSONObject);

        void onMessageFailed(boolean z, int i, String str, String str2, int i2, boolean z2, boolean z3);

        void onMessageRetry(boolean z, int i);

        void onSocketFailed(int i, String str, String str2, int i2);

        void onSocketOpen(String str, int i);

        public static final class DefaultImpls {
            public static /* synthetic */ void onMessageFailed$default(Callback callback, boolean z, int i, String str, String str2, int i2, boolean z2, boolean z3, int i3, Object obj) {
                if (obj == null) {
                    if ((i3 & 32) != 0) {
                        z2 = true;
                    }
                    if ((i3 & 64) != 0) {
                        z3 = false;
                    }
                    callback.onMessageFailed(z, i, str, str2, i2, z2, z3);
                    return;
                }
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onMessageFailed");
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [com.tt.miniapp.debug.remote.RemoteDebugSocket$mWebSocketListener$1] */
    public RemoteDebugSocket(BdpAppContext mAppContext, String mIdeDebugUrl, int i, long j, boolean z, boolean z2, boolean z3, boolean z4, final Looper looper, Callback mCallback) {
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        Intrinsics.checkNotNullParameter(mIdeDebugUrl, "mIdeDebugUrl");
        Intrinsics.checkNotNullParameter(looper, "looper");
        Intrinsics.checkNotNullParameter(mCallback, "mCallback");
        this.mAppContext = mAppContext;
        this.mIdeDebugUrl = mIdeDebugUrl;
        this.mInspectVersion = i;
        this.mStartOpenDebugTs = j;
        this.mIsInFastMode = z;
        this.mIsServerSwitch = z2;
        this.entrustCompleted = z3;
        this.isPerformanceTest = z4;
        this.mCallback = mCallback;
        this.mRemoteClient$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 557));
        this.mRemoteMessageQueue$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(looper, 558));
        this.mStatus = Status.NOT_INIT;
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: com.tt.miniapp.debug.remote.RemoteDebugSocket$mHandler$1

            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[RemoteDebugSocket.Status.values().length];
                    try {
                        iArr[RemoteDebugSocket.Status.CONNECTING.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.deb.rem.RemoteDebugSocket$mHandler$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[RemoteDebugSocket.Status.CONNECTING_RETRY.ordinal()] = 2;
                    } catch (NoSuchFieldError e2) {
                        CatcherTrace.reportThrowable(e2, "c.tt.m.deb.rem.RemoteDebugSocket$mHandler$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[RemoteDebugSocket.Status.ENTRUSTING.ordinal()] = 3;
                    } catch (NoSuchFieldError e3) {
                        CatcherTrace.reportThrowable(e3, "c.tt.m.deb.rem.RemoteDebugSocket$mHandler$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[RemoteDebugSocket.Status.ENTRUSTING_RETRY.ordinal()] = 4;
                    } catch (NoSuchFieldError e4) {
                        CatcherTrace.reportThrowable(e4, "c.tt.m.deb.rem.RemoteDebugSocket$mHandler$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[RemoteDebugSocket.Status.MESSAGING.ordinal()] = 5;
                    } catch (NoSuchFieldError e5) {
                        CatcherTrace.reportThrowable(e5, "c.tt.m.deb.rem.RemoteDebugSocket$mHandler$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    try {
                        iArr[RemoteDebugSocket.Status.MESSAGING_RETRY.ordinal()] = 6;
                    } catch (NoSuchFieldError e6) {
                        CatcherTrace.reportThrowable(e6, "c.tt.m.deb.rem.RemoteDebugSocket$mHandler$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    com_tt_miniapp_debug_remote_RemoteDebugSocket$mHandler$1_fork_by_async_handleMessage(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public void com_tt_miniapp_debug_remote_RemoteDebugSocket$mHandler$1_fork_by_async_handleMessage(Message msg) throws JSONException {
                int iOrdinal;
                int iOrdinal2;
                int iOrdinal3;
                int iOrdinal4;
                int iOrdinal5;
                int iOrdinal6;
                int iOrdinal7;
                int iOrdinal8;
                int iOrdinal9;
                Intrinsics.checkNotNullParameter(msg, "msg");
                Boolean boolValueOf = null;
                switch (msg.what) {
                    case 1:
                        QmiHandler.removeMessages2(this, 1);
                        RemoteDebugSocket remoteDebugSocket = this;
                        RemoteDebugSocket.Status status = remoteDebugSocket.mStatus;
                        if (status == RemoteDebugSocket.Status.ENTRUSTING) {
                            remoteDebugSocket.mStatus = RemoteDebugSocket.Status.ENTRUSTING_RETRY;
                            WebSocket webSocket = remoteDebugSocket.mCurrentWebSocket;
                            if (webSocket != null) {
                                RemoteDebugSocket.sendToIde$default(this, webSocket, "retry_online", null, 2, null);
                            }
                            sendEmptyMessageDelayed(1, 4000L);
                            this.mpRemoteDebugRetry("entrust", 1);
                            break;
                        } else if (status == RemoteDebugSocket.Status.ENTRUSTING_RETRY) {
                            RemoteDebugSocket.Status status2 = RemoteDebugSocket.Status.ENTRUSTED_FAILED;
                            remoteDebugSocket.mStatus = status2;
                            RemoteDebugSocket.Callback callback = remoteDebugSocket.mCallback;
                            String strName = status2.name();
                            RemoteDebugSocket.WebSocketStatus webSocketStatus = this.mWebSocketStatus;
                            if (webSocketStatus != null) {
                                iOrdinal9 = webSocketStatus.ordinal();
                            } else {
                                iOrdinal9 = -1;
                            }
                            callback.onEntrustFailed(1000, "timeout", strName, iOrdinal9);
                            break;
                        }
                        break;
                    case 2:
                        QmiHandler.removeMessages2(this, 2);
                        RemoteDebugSocket remoteDebugSocket2 = this;
                        if (remoteDebugSocket2.mStatus == RemoteDebugSocket.Status.MESSAGING) {
                            WebSocket webSocket2 = remoteDebugSocket2.mCurrentWebSocket;
                            if (webSocket2 != null) {
                                boolValueOf = Boolean.valueOf(RemoteDebugSocket.sendToIde$default(this, webSocket2, "ping", null, 2, null));
                            }
                            BdpLogger.i("RemoteDebugSocket", "ping", this.mCurrentWebSocket, boolValueOf);
                        }
                        sendEmptyMessageDelayed(2, 5000L);
                        break;
                    case 3:
                        QmiHandler.removeMessages2(this, 2);
                        sendEmptyMessageDelayed(2, 5000L);
                        break;
                    case 4:
                        RemoteDebugSocket remoteDebugSocket3 = this;
                        if (remoteDebugSocket3.mStatus == RemoteDebugSocket.Status.NOT_INIT) {
                            remoteDebugSocket3.mStatus = RemoteDebugSocket.Status.CONNECTING;
                            remoteDebugSocket3.createWebSocket();
                            break;
                        }
                        break;
                    case 5:
                        Object obj = msg.obj;
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type okhttp3.WebSocket");
                        WebSocket webSocket3 = (WebSocket) obj;
                        RemoteDebugSocket remoteDebugSocket4 = this;
                        RemoteDebugSocket.Status status3 = remoteDebugSocket4.mStatus;
                        if (status3 != RemoteDebugSocket.Status.CONNECTING && status3 != RemoteDebugSocket.Status.CONNECTING_RETRY) {
                            if (status3 == RemoteDebugSocket.Status.MESSAGING_RETRY) {
                                remoteDebugSocket4.mStatus = RemoteDebugSocket.Status.MESSAGING;
                                BdpLogger.i("RemoteDebugSocket", "message connected");
                                this.getMRemoteMessageQueue().setSocket(webSocket3);
                                this.getMRemoteMessageQueue().enable();
                                RemoteDebugSocket remoteDebugSocket5 = this;
                                remoteDebugSocket5.mCallback.onMessageRetry(true, remoteDebugSocket5.mMessageRetryCount);
                                RemoteDebugSocket remoteDebugSocket6 = this;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("message_");
                                sb.append(this.mMessageRetryCount);
                                remoteDebugSocket6.mpRemoteDebugRetry(StringBuilderCache.release(sb), this.mMessageRetryCount);
                                break;
                            }
                        } else {
                            if (status3 == RemoteDebugSocket.Status.CONNECTING_RETRY) {
                                remoteDebugSocket4.mpRemoteDebugRetry("connect", remoteDebugSocket4.mConnectRetryCount);
                            }
                            RemoteDebugSocket remoteDebugSocket7 = this;
                            remoteDebugSocket7.mStatus = RemoteDebugSocket.Status.ENTRUSTING;
                            remoteDebugSocket7.sendAppOnlineToIde();
                            BdpLogger.i("RemoteDebugSocket", "open connected");
                            RemoteDebugSocket remoteDebugSocket8 = this;
                            RemoteDebugSocket.Callback callback2 = remoteDebugSocket8.mCallback;
                            String strName2 = remoteDebugSocket8.mStatus.name();
                            RemoteDebugSocket.WebSocketStatus webSocketStatus2 = this.mWebSocketStatus;
                            if (webSocketStatus2 != null) {
                                iOrdinal8 = webSocketStatus2.ordinal();
                            } else {
                                iOrdinal8 = -1;
                            }
                            callback2.onSocketOpen(strName2, iOrdinal8);
                            if (this.entrustCompleted) {
                                sendMessage(Message.obtain(this, 6, webSocket3));
                                break;
                            } else {
                                QmiHandler.removeMessages2(this, 1);
                                sendEmptyMessageDelayed(1, 4000L);
                                break;
                            }
                        }
                        break;
                    case 6:
                        Object obj2 = msg.obj;
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type okhttp3.WebSocket");
                        WebSocket webSocket4 = (WebSocket) obj2;
                        RemoteDebugSocket remoteDebugSocket9 = this;
                        RemoteDebugSocket.Status status4 = remoteDebugSocket9.mStatus;
                        if (status4 != RemoteDebugSocket.Status.ENTRUSTING && status4 != RemoteDebugSocket.Status.ENTRUSTING_RETRY) {
                            BdpLogger.e("RemoteDebugSocket", webSocket4, "reEntrustDebug");
                            break;
                        } else {
                            remoteDebugSocket9.mStatus = RemoteDebugSocket.Status.MESSAGING;
                            BdpLogger.i("RemoteDebugSocket", "entrust");
                            QmiHandler.removeMessages2(this, 1);
                            this.getMRemoteMessageQueue().setSocket(webSocket4);
                            this.getMRemoteMessageQueue().enable();
                            RemoteDebugSocket remoteDebugSocket10 = this;
                            RemoteDebugSocket.Callback callback3 = remoteDebugSocket10.mCallback;
                            String strName3 = remoteDebugSocket10.mStatus.name();
                            RemoteDebugSocket.WebSocketStatus webSocketStatus3 = this.mWebSocketStatus;
                            if (webSocketStatus3 != null) {
                                iOrdinal6 = webSocketStatus3.ordinal();
                            } else {
                                iOrdinal6 = -1;
                            }
                            callback3.onEntrusted(strName3, iOrdinal6);
                            sendEmptyMessage(2);
                            break;
                        }
                        break;
                    case 7:
                        RemoteDebugSocket remoteDebugSocket11 = this;
                        RemoteDebugSocket.Status status5 = remoteDebugSocket11.mStatus;
                        RemoteDebugSocket.Status status6 = RemoteDebugSocket.Status.CANCEL_ENTRUST;
                        if (status5 != status6) {
                            remoteDebugSocket11.mStatus = status6;
                            QmiHandler.removeMessages2(this, 1);
                            RemoteDebugSocket remoteDebugSocket12 = this;
                            RemoteDebugSocket.Callback callback4 = remoteDebugSocket12.mCallback;
                            String strName4 = remoteDebugSocket12.mStatus.name();
                            RemoteDebugSocket.WebSocketStatus webSocketStatus4 = this.mWebSocketStatus;
                            if (webSocketStatus4 != null) {
                                iOrdinal5 = webSocketStatus4.ordinal();
                            } else {
                                iOrdinal5 = -1;
                            }
                            callback4.onEntrustFailed(1000, "cancel", strName4, iOrdinal5);
                            break;
                        } else {
                            BdpLogger.e("RemoteDebugSocket", "reCancelEntrustDebug");
                            break;
                        }
                    case 8:
                        RemoteDebugSocket remoteDebugSocket13 = this;
                        RemoteDebugSocket.Status status7 = remoteDebugSocket13.mStatus;
                        RemoteDebugSocket.Status status8 = RemoteDebugSocket.Status.CLOSE;
                        if (status7 != status8) {
                            remoteDebugSocket13.mStatus = status8;
                            QmiHandler.removeMessages2(this, 1);
                            String string = msg.obj.toString();
                            WebSocket webSocket5 = this.mCurrentWebSocket;
                            if (webSocket5 != null) {
                                this.safeClose(webSocket5, 1000, string);
                            }
                            this.getMRemoteMessageQueue().release();
                            this.mCurrentWebSocket = null;
                            RemoteDebugSocket remoteDebugSocket14 = this;
                            RemoteDebugSocket.Callback callback5 = remoteDebugSocket14.mCallback;
                            String strName5 = remoteDebugSocket14.mStatus.name();
                            RemoteDebugSocket.WebSocketStatus webSocketStatus5 = this.mWebSocketStatus;
                            if (webSocketStatus5 != null) {
                                iOrdinal7 = webSocketStatus5.ordinal();
                            } else {
                                iOrdinal7 = -1;
                            }
                            callback5.onClose(1000, string, strName5, iOrdinal7);
                            break;
                        }
                        break;
                    case 9:
                        Object obj3 = msg.obj;
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Pair<kotlin.String, org.json.JSONObject>");
                        Pair pair = (Pair) obj3;
                        String str = (String) pair.getFirst();
                        JSONObject jSONObject = (JSONObject) pair.getSecond();
                        RemoteDebugSocket remoteDebugSocket15 = this;
                        RemoteDebugSocket.Status status9 = remoteDebugSocket15.mStatus;
                        if (status9 == RemoteDebugSocket.Status.MESSAGING) {
                            remoteDebugSocket15.mCallback.onMessage(str, jSONObject);
                            break;
                        } else {
                            BdpLogger.e("RemoteDebugSocket", status9, "not entrust", msg.obj);
                            break;
                        }
                    case 10:
                        String string2 = msg.obj.toString();
                        QmiHandler.removeMessages2(this, 1);
                        this.getMRemoteMessageQueue().disable();
                        RemoteDebugSocket remoteDebugSocket16 = this;
                        if (!remoteDebugSocket16.mIsServerSwitch && NetStateManager.getLatestNetworkType(remoteDebugSocket16.mAppContext.getApplicationContext()) != NetStateManager.NetworkType.WIFI) {
                            this.wifiDisconnectWhenUseLocalServer(string2);
                            break;
                        } else {
                            switch (WhenMappings.$EnumSwitchMapping$0[this.mStatus.ordinal()]) {
                                case 1:
                                    BdpLogger.i("RemoteDebugSocket", "retry connect", string2);
                                    this.mConnectRetryCount = 1;
                                    sendEmptyMessage(12);
                                    break;
                                case 2:
                                    BdpLogger.i("RemoteDebugSocket", "reConnect failed", string2);
                                    RemoteDebugSocket remoteDebugSocket17 = this;
                                    int i2 = remoteDebugSocket17.mConnectRetryCount + 1;
                                    remoteDebugSocket17.mConnectRetryCount = i2;
                                    RemoteDebugSocket.Companion companion = RemoteDebugSocket.Companion;
                                    if (i2 <= companion.getRetryLimitCount() && this.mIsServerSwitch) {
                                        sendEmptyMessageDelayed(12, companion.getRetryDelayTime());
                                        break;
                                    } else {
                                        RemoteDebugSocket remoteDebugSocket18 = this;
                                        RemoteDebugSocket.Status status10 = RemoteDebugSocket.Status.CONNECTING_FAILED;
                                        remoteDebugSocket18.mStatus = status10;
                                        RemoteDebugSocket.Callback callback6 = remoteDebugSocket18.mCallback;
                                        String strName6 = status10.name();
                                        RemoteDebugSocket.WebSocketStatus webSocketStatus6 = this.mWebSocketStatus;
                                        if (webSocketStatus6 != null) {
                                            iOrdinal4 = webSocketStatus6.ordinal();
                                        } else {
                                            iOrdinal4 = -1;
                                        }
                                        callback6.onSocketFailed(1000, string2, strName6, iOrdinal4);
                                        break;
                                    }
                                    break;
                                case 3:
                                case 4:
                                    this.mStatus = RemoteDebugSocket.Status.ENTRUSTED_FAILED;
                                    BdpLogger.i("RemoteDebugSocket", "entrusting failed", string2);
                                    RemoteDebugSocket remoteDebugSocket19 = this;
                                    RemoteDebugSocket.Callback callback7 = remoteDebugSocket19.mCallback;
                                    String strName7 = remoteDebugSocket19.mStatus.name();
                                    RemoteDebugSocket.WebSocketStatus webSocketStatus7 = this.mWebSocketStatus;
                                    if (webSocketStatus7 != null) {
                                        iOrdinal3 = webSocketStatus7.ordinal();
                                    } else {
                                        iOrdinal3 = -1;
                                    }
                                    callback7.onEntrustFailed(1000, string2, strName7, iOrdinal3);
                                    break;
                                case 5:
                                    BdpLogger.i("RemoteDebugSocket", "message failed", string2);
                                    RemoteDebugSocket remoteDebugSocket20 = this;
                                    if (remoteDebugSocket20.mInspectVersion >= 5) {
                                        remoteDebugSocket20.mMessageRetryCount = 1;
                                        sendEmptyMessage(13);
                                        break;
                                    } else {
                                        RemoteDebugSocket.Status status11 = RemoteDebugSocket.Status.MESSAGING_FAILED;
                                        remoteDebugSocket20.mStatus = status11;
                                        RemoteDebugSocket.Callback callback8 = remoteDebugSocket20.mCallback;
                                        String strName8 = status11.name();
                                        RemoteDebugSocket.WebSocketStatus webSocketStatus8 = this.mWebSocketStatus;
                                        if (webSocketStatus8 != null) {
                                            iOrdinal2 = webSocketStatus8.ordinal();
                                        } else {
                                            iOrdinal2 = -1;
                                        }
                                        RemoteDebugSocket.Callback.DefaultImpls.onMessageFailed$default(callback8, false, 1000, string2, strName8, iOrdinal2, false, false, 96, null);
                                        break;
                                    }
                                case 6:
                                    BdpLogger.i("RemoteDebugSocket", "retry messaging failed", Integer.valueOf(this.mMessageRetryCount), string2);
                                    RemoteDebugSocket remoteDebugSocket21 = this;
                                    int i3 = remoteDebugSocket21.mMessageRetryCount + 1;
                                    remoteDebugSocket21.mMessageRetryCount = i3;
                                    RemoteDebugSocket.Companion companion2 = RemoteDebugSocket.Companion;
                                    if (i3 <= companion2.getRetryLimitCount()) {
                                        sendEmptyMessageDelayed(13, companion2.getRetryDelayTime());
                                        break;
                                    } else {
                                        RemoteDebugSocket remoteDebugSocket22 = this;
                                        RemoteDebugSocket.Status status12 = RemoteDebugSocket.Status.MESSAGING_FAILED;
                                        remoteDebugSocket22.mStatus = status12;
                                        RemoteDebugSocket.Callback callback9 = remoteDebugSocket22.mCallback;
                                        String strName9 = status12.name();
                                        RemoteDebugSocket.WebSocketStatus webSocketStatus9 = this.mWebSocketStatus;
                                        if (webSocketStatus9 != null) {
                                            iOrdinal = webSocketStatus9.ordinal();
                                        } else {
                                            iOrdinal = -1;
                                        }
                                        RemoteDebugSocket.Callback.DefaultImpls.onMessageFailed$default(callback9, true, 1000, string2, strName9, iOrdinal, false, false, 96, null);
                                        break;
                                    }
                                default:
                                    BdpLogger.e("RemoteDebugSocket", this.mStatus, string2);
                                    break;
                            }
                        }
                        break;
                    case 11:
                        BdpLogger.i("RemoteDebugSocket", "receive ide ping");
                        WebSocket webSocket6 = this.mCurrentWebSocket;
                        if (webSocket6 != null) {
                            RemoteDebugSocket.sendToIde$default(this, webSocket6, "pong", null, 2, null);
                            break;
                        }
                        break;
                    case 12:
                        RemoteDebugSocket remoteDebugSocket23 = this;
                        remoteDebugSocket23.mStatus = RemoteDebugSocket.Status.CONNECTING_RETRY;
                        remoteDebugSocket23.createWebSocket();
                        break;
                    case 13:
                        RemoteDebugSocket remoteDebugSocket24 = this;
                        remoteDebugSocket24.mStatus = RemoteDebugSocket.Status.MESSAGING_RETRY;
                        remoteDebugSocket24.createWebSocket();
                        RemoteDebugSocket remoteDebugSocket25 = this;
                        remoteDebugSocket25.mCallback.onMessageRetry(false, remoteDebugSocket25.mMessageRetryCount);
                        break;
                    case 14:
                        RemoteDebugSocket remoteDebugSocket26 = this;
                        RemoteDebugSocket.Status status13 = remoteDebugSocket26.mStatus;
                        if (status13 == RemoteDebugSocket.Status.MESSAGING) {
                            remoteDebugSocket26.mCallback.onEndTest();
                            break;
                        } else {
                            BdpLogger.e("RemoteDebugSocket", status13, "not entrust", msg.obj);
                            break;
                        }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "RemoteDebugSocket_<init>_mHandler");
        this.mHandler = (RemoteDebugSocket$mHandler$1) transmitHandler;
        this.mWebSocketListener = new WebSocketListener() { // from class: com.tt.miniapp.debug.remote.RemoteDebugSocket$mWebSocketListener$1
            private final boolean checkWebSocketValid(WebSocket webSocket) {
                if (this.this$0.mCurrentWebSocket == null || Intrinsics.areEqual(this.this$0.mCurrentWebSocket, webSocket)) {
                    return true;
                }
                BdpLogger.e("RemoteDebugSocket", webSocket, "not equal current", this.this$0.mCurrentWebSocket);
                return false;
            }

            @Override // okhttp3.WebSocketListener
            public void onOpen(WebSocket webSocket, Response response) {
                if (!checkWebSocketValid(webSocket)) {
                    return;
                }
                RemoteDebugSocket remoteDebugSocket = this.this$0;
                remoteDebugSocket.mWebSocketStatus = RemoteDebugSocket.WebSocketStatus.OPEN;
                RemoteDebugSocket$mHandler$1 remoteDebugSocket$mHandler$1 = remoteDebugSocket.mHandler;
                remoteDebugSocket$mHandler$1.sendMessage(Message.obtain(remoteDebugSocket$mHandler$1, 5, webSocket));
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            @Override // okhttp3.WebSocketListener
            public void onMessage(WebSocket webSocket, String str) {
                JSONObject json;
                String strOptString;
                JSONObject jSONObjectOptJSONObject;
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                BdpLogger.i("RemoteDebugSocket", webSocket, str);
                if (checkWebSocketValid(webSocket) && str != null && (json = this.this$0.toJson(str)) != null) {
                    if (json.optInt("code", 0) == 1) {
                        RemoteDebugSocket$mHandler$1 remoteDebugSocket$mHandler$1 = this.this$0.mHandler;
                        remoteDebugSocket$mHandler$1.sendMessage(Message.obtain(remoteDebugSocket$mHandler$1, 8, "room_service_close"));
                        return;
                    }
                    JSONObject jSONObjectOptJSONObject2 = json.optJSONObject("body");
                    if (jSONObjectOptJSONObject2 == null || (strOptString = jSONObjectOptJSONObject2.optString("cursor")) == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("data")) == null) {
                        return;
                    }
                    String strOptString2 = jSONObjectOptJSONObject.optString("method");
                    BdpLogger.i("RemoteDebugSocket", strOptString, jSONObjectOptJSONObject);
                    if (strOptString2 != null) {
                        switch (strOptString2.hashCode()) {
                            case -1591561393:
                                if (strOptString2.equals("entrust")) {
                                    RemoteDebugSocket$mHandler$1 remoteDebugSocket$mHandler$12 = this.this$0.mHandler;
                                    remoteDebugSocket$mHandler$12.sendMessage(Message.obtain(remoteDebugSocket$mHandler$12, 6, webSocket));
                                    return;
                                }
                                break;
                            case -1367724422:
                                if (strOptString2.equals("cancel")) {
                                    sendEmptyMessage(7);
                                    return;
                                }
                                break;
                            case 3441010:
                                if (strOptString2.equals("ping")) {
                                    sendEmptyMessage(11);
                                    return;
                                }
                                break;
                            case 3446776:
                                if (strOptString2.equals("pong")) {
                                    sendEmptyMessage(3);
                                    return;
                                }
                                break;
                            case 94756344:
                                if (strOptString2.equals("close")) {
                                    RemoteDebugSocket$mHandler$1 remoteDebugSocket$mHandler$13 = this.this$0.mHandler;
                                    remoteDebugSocket$mHandler$13.sendMessage(Message.obtain(remoteDebugSocket$mHandler$13, 8, "ide_close"));
                                    return;
                                }
                                break;
                            case 1725547894:
                                if (strOptString2.equals("end_test")) {
                                    sendEmptyMessage(14);
                                    return;
                                }
                                break;
                        }
                    }
                    RemoteDebugSocket$mHandler$1 remoteDebugSocket$mHandler$14 = this.this$0.mHandler;
                    remoteDebugSocket$mHandler$14.sendMessage(Message.obtain(remoteDebugSocket$mHandler$14, 9, new Pair(strOptString, jSONObjectOptJSONObject2)));
                }
            }

            @Override // okhttp3.WebSocketListener
            public void onClosed(WebSocket webSocket, int i2, String str) {
                if (!checkWebSocketValid(webSocket)) {
                    return;
                }
                RemoteDebugSocket remoteDebugSocket = this.this$0;
                remoteDebugSocket.mWebSocketStatus = RemoteDebugSocket.WebSocketStatus.CLOSED;
                RemoteDebugSocket$mHandler$1 remoteDebugSocket$mHandler$1 = remoteDebugSocket.mHandler;
                if (str == null) {
                    str = "socket close";
                }
                remoteDebugSocket$mHandler$1.sendMessage(Message.obtain(remoteDebugSocket$mHandler$1, 8, str));
            }

            @Override // okhttp3.WebSocketListener
            public void onFailure(WebSocket webSocket, Throwable th, Response response) {
                String stackTraceString;
                BdpLogger.e("RemoteDebugSocket", response, Log.getStackTraceString(th));
                if (!checkWebSocketValid(webSocket)) {
                    return;
                }
                if ((th == null || (stackTraceString = th.getMessage()) == null) && (response == null || (stackTraceString = response.message()) == null)) {
                    stackTraceString = Log.getStackTraceString(th);
                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(t)");
                }
                RemoteDebugSocket$mHandler$1 remoteDebugSocket$mHandler$1 = this.this$0.mHandler;
                remoteDebugSocket$mHandler$1.sendMessage(Message.obtain(remoteDebugSocket$mHandler$1, 10, stackTraceString));
            }
        };
    }
}
