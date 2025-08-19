package com.ss.android.ugc.aweme.frontier.ws;

import X.C1287130jUS;
import X.C158B;
import X.C1754240vdr;
import X.C1823230xR8;
import X.C1DF0;
import X.C1DF1;
import X.C1DF2;
import X.C1DF5;
import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.util.Log;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.ChannelInfo;
import com.bytedance.common.wschannel.ConfigProvider;
import com.bytedance.common.wschannel.TransportMode;
import com.bytedance.common.wschannel.WsChannelSdk;
import com.bytedance.common.wschannel.WsConstants;
import com.bytedance.common.wschannel.WschannelSdkInitParam;
import com.bytedance.common.wschannel.app.OnMessageAckListener;
import com.bytedance.common.wschannel.app.OnMessageReceiveListener;
import com.bytedance.common.wschannel.app.OnServiceConnectListener;
import com.bytedance.common.wschannel.event.ConnectEvent;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.common.wschannel.event.MessageAckEvent;
import com.bytedance.common.wschannel.model.NewMsgTimeHolder;
import com.bytedance.common.wschannel.model.ServiceConnectEvent;
import com.bytedance.common.wschannel.model.SocketState;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.common.wschannel.server.FrontierMessageManager;
import com.bytedance.common.wschannel.utils.TimeCompactUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.NetworkCommonParams;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.account.TTAccountInit;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.ab.WsDidNotEqualOptAB;
import com.ss.android.ugc.aweme.frontier.ws.ab.WsPrivateProtocolExperiment;
import com.ss.android.ugc.aweme.frontier.ws.ab.WsQosExperiment;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsMsgReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener;
import com.ss.android.ugc.aweme.frontier.ws.mob.WsErrorReportHelper;
import com.ss.android.ugc.aweme.frontier.ws.mob.WsStateReportHelper;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.frontier.ws.model.WsConnectState;
import com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder;
import com.ss.android.ugc.aweme.frontier.ws.setting.WsRemoveUUIDSetting;
import com.ss.android.ugc.aweme.frontier.ws.settins.WsConnectCostOpAb;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.websocket.internal.proto.Frame;
import com.ss.android.websocket.ws.WebSocketStatus$ConnectState;
import com.ss.android.websocket.ws.output.ReceivedMsgEvent;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class WsChannelBridge {
    public static final Companion Companion = new Companion();
    public static WsChannelBridge inst;
    public boolean disableConnectInLocalTest;
    public OnWsEventReceiveListener globalWsEventReceiveListener;
    public WsMsgReceiveListener globalWsMsgReceiveListener;
    public boolean isConnectEventReceived;
    public volatile boolean isInit;
    public ConnectionState lastConnectionState;
    public long lastConnectionTime;
    public final Lazy wsServiceIdList$delegate = LazyKt__LazyJVMKt.lazy((WsChannelBridge$wsServiceIdList$2) new Function0<List<? extends Integer>>() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsChannelBridge$wsServiceIdList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Integer> invoke() {
            return CollectionsKt__CollectionsJVMKt.listOf(5);
        }
    });
    public final Lazy wsStateWatchServiceIdList$delegate = LazyKt__LazyJVMKt.lazy((WsChannelBridge$wsStateWatchServiceIdList$2) new Function0<List<? extends Integer>>() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsChannelBridge$wsStateWatchServiceIdList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Integer> invoke() {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{5, 1777, 1, 3001});
        }
    });
    public String lastConnectedUrl = "";
    public final AtomicBoolean hasDidChangeCallback = new AtomicBoolean(false);
    public final Lazy sendMsgExecutor$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(746));
    public final Lazy payloadParserProxy$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(326));
    public final OnMessageReceiveListener listener = new OnMessageReceiveListener() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsChannelBridge$listener$1

        /* loaded from: classes35.dex */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ConnectionState.values().length];
                try {
                    iArr[ConnectionState.CONNECTED.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fro.ws.WsChannelBridge$listener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[ConnectionState.CONNECT_CLOSED.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fro.ws.WsChannelBridge$listener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[ConnectionState.CONNECT_FAILED.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fro.ws.WsChannelBridge$listener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[ConnectionState.CONNECTING.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.fro.ws.WsChannelBridge$listener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private final long getWsChannelTs(long j) {
            if (j <= 0) {
                return TimeCompactUtil.getTimeStampNanos();
            }
            return j;
        }

        @Override // com.bytedance.common.wschannel.app.OnMessageReceiveListener
        public void onReceiveMsg(final WsChannelMsg wsChannelMsg) {
            long timeStampNanos = TimeCompactUtil.getTimeStampNanos();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive Msg:");
            sb.append(WsDataLoggerKt.toSimpleString(wsChannelMsg));
            IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|WsChannelBridge", StringBuilderCache.release(sb));
            if (wsChannelMsg != null) {
                final WsChannelBridge wsChannelBridge = this.this$0;
                Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsChannelBridge$listener$1$onReceiveMsg$1$1
                    @Override // java.util.concurrent.Callable
                    public /* bridge */ /* synthetic */ Object call() throws JSONException {
                        call();
                        return Unit.INSTANCE;
                    }

                    @Override // java.util.concurrent.Callable
                    public final void call() throws JSONException {
                        JSONObject jSONObject = new JSONObject();
                        WsChannelMsg wsChannelMsg2 = wsChannelMsg;
                        jSONObject.put("service_id", wsChannelMsg2.getService());
                        jSONObject.put("method_id", wsChannelMsg2.getMethod());
                        byte[] payload = wsChannelMsg2.getPayload();
                        if (payload != null) {
                            jSONObject.put("payload_size", payload.length);
                        }
                        C1287130jUS.LIZIZ("long_connection_recv", jSONObject, null, null, 0, false);
                        wsChannelBridge.checkWsChannelMsg(wsChannelMsg);
                    }
                });
                WsMsgReceiveListener globalWsMsgReceiveListener = wsChannelBridge.getGlobalWsMsgReceiveListener();
                if (globalWsMsgReceiveListener != null) {
                    globalWsMsgReceiveListener.onReceiveMsg(wsChannelMsg);
                }
                if (wsChannelBridge.getPayloadParserProxy() != null) {
                    C158B payloadParserProxy = wsChannelBridge.getPayloadParserProxy();
                    Intrinsics.checkNotNull(payloadParserProxy);
                    ReceivedMsgEvent receivedMsgEvent = new ReceivedMsgEvent(wsChannelBridge.lastConnectedUrl, wsChannelMsg.getPayload(), payloadParserProxy.LIZ(new WsChannelFrame(wsChannelMsg)));
                    receivedMsgEvent.LIZLLL = wsChannelMsg.getMethod();
                    receivedMsgEvent.LJ = Integer.valueOf(wsChannelMsg.getService()).intValue();
                    receivedMsgEvent.LJFF = wsChannelBridge.convertMsgHeaders(wsChannelMsg);
                    OnWsEventReceiveListener globalWsEventReceiveListener = wsChannelBridge.getGlobalWsEventReceiveListener();
                    if (globalWsEventReceiveListener != null) {
                        globalWsEventReceiveListener.onReceivedMsgEvent(receivedMsgEvent);
                    }
                    wsChannelBridge.postEvent(receivedMsgEvent);
                }
                NewMsgTimeHolder newMsgTimeHolder = wsChannelMsg.getNewMsgTimeHolder();
                wsChannelMsg.setNewMsgTimeHolder(new NewMsgTimeHolder(getWsChannelTs(newMsgTimeHolder.receiveRawDataTs), getWsChannelTs(newMsgTimeHolder.startDecodeTs), getWsChannelTs(newMsgTimeHolder.endDecodeTs)));
                long wsChannelTs = getWsChannelTs(wsChannelMsg.receiveDataFromIpcTs);
                wsChannelMsg.receiveDataFromIpcTs = wsChannelTs;
                WsDataHolder wsDataHolder = new WsDataHolder(wsChannelMsg, timeStampNanos, wsChannelTs);
                List<WsDataReceiveListener> list = wsChannelBridge.targetDataListener.get(new PsmIdentifier(wsChannelMsg.getService(), wsChannelMsg.getMethod()));
                if (list != null) {
                    Iterator<WsDataReceiveListener> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().onReceiveMsg(wsDataHolder);
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v20, types: [X.1DF3] */
        @Override // com.bytedance.common.wschannel.app.OnMessageReceiveListener
        public void onReceiveConnectEvent(ConnectEvent connectEvent, JSONObject jSONObject) {
            WebSocketStatus$ConnectState webSocketStatus$ConnectState;
            OnWsEventReceiveListener globalWsEventReceiveListener;
            if (connectEvent != null && jSONObject != null) {
                WsConnectionReportManager.INSTANCE.onConnectEvent(connectEvent, jSONObject);
                WsConnectCheckManager.INSTANCE.onConnectEvent(connectEvent);
                WsConnectCloseRetryManager.INSTANCE.onConnectEvent(connectEvent);
                SocketState socketStateFromJson = SocketState.fromJson(jSONObject);
                Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "toString(...)");
                this.this$0.setConnectEventReceived(true);
                this.this$0.setLastConnectionState(connectEvent.connectionState);
                this.this$0.setLastConnectionTime(SystemClock.uptimeMillis());
                ConnectionState connectionState = connectEvent.connectionState;
                if (connectionState != null) {
                    int i = WhenMappings.$EnumSwitchMapping$0[connectionState.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i == 4) {
                                    webSocketStatus$ConnectState = WebSocketStatus$ConnectState.OPENING;
                                }
                            } else {
                                OnWsEventReceiveListener globalWsEventReceiveListener2 = this.this$0.getGlobalWsEventReceiveListener();
                                if (globalWsEventReceiveListener2 != null) {
                                    globalWsEventReceiveListener2.onWSFailEvent(new C1DF1(socketStateFromJson.error, socketStateFromJson.channelType));
                                }
                            }
                        } else {
                            webSocketStatus$ConnectState = WebSocketStatus$ConnectState.CLOSED;
                            OnWsEventReceiveListener globalWsEventReceiveListener3 = this.this$0.getGlobalWsEventReceiveListener();
                            if (globalWsEventReceiveListener3 != 0) {
                                globalWsEventReceiveListener3.onCloseWSSuccessEvent(new Object() { // from class: X.1DF3
                                });
                            }
                        }
                    } else {
                        WsChannelBridge wsChannelBridge = this.this$0;
                        String connectionUrl = socketStateFromJson.connectionUrl;
                        Intrinsics.checkNotNullExpressionValue(connectionUrl, "connectionUrl");
                        wsChannelBridge.lastConnectedUrl = connectionUrl;
                        webSocketStatus$ConnectState = WebSocketStatus$ConnectState.CONNECTED;
                        OnWsEventReceiveListener globalWsEventReceiveListener4 = this.this$0.getGlobalWsEventReceiveListener();
                        if (globalWsEventReceiveListener4 != null) {
                            globalWsEventReceiveListener4.onOpenWSSuccessEvent(new C1DF2(socketStateFromJson.channelType));
                        }
                    }
                    if (webSocketStatus$ConnectState != null && (globalWsEventReceiveListener = this.this$0.getGlobalWsEventReceiveListener()) != null) {
                        globalWsEventReceiveListener.onWSStatusChangeEvent(new C1DF0(webSocketStatus$ConnectState));
                    }
                }
                Iterator it = new ArrayList(this.this$0.connectStateListenerList).iterator();
                while (it.hasNext()) {
                    ((WsStateListener) it.next()).onReceiveConnectEvent(new WsConnectState(connectEvent, jSONObject));
                }
            }
        }
    };
    public final List<WsStateListener> connectStateListenerList = Collections.synchronizedList(new ArrayList());
    public final List<OnServiceConnectListener> serviceStateListenerList = Collections.synchronizedList(new ArrayList());
    public final ConcurrentHashMap<PsmIdentifier, List<WsDataReceiveListener>> targetDataListener = new ConcurrentHashMap<>();

    public final void finishDelay() {
        WsChannelSdk.finishDelay();
    }

    public final boolean getDisableConnectInLocalTest() {
        return this.disableConnectInLocalTest;
    }

    public final OnWsEventReceiveListener getGlobalWsEventReceiveListener() {
        return this.globalWsEventReceiveListener;
    }

    public final WsMsgReceiveListener getGlobalWsMsgReceiveListener() {
        return this.globalWsMsgReceiveListener;
    }

    public final String getLastConnectedUrl() {
        return this.lastConnectedUrl;
    }

    public final ConnectionState getLastConnectionState() {
        return this.lastConnectionState;
    }

    public final long getLastConnectionTime() {
        return this.lastConnectionTime;
    }

    public final boolean isConnectEventReceived() {
        return this.isConnectEventReceived;
    }

    public final boolean isInit() {
        return this.isInit;
    }

    private final int getAppVersionCode() {
        return (int) AppContextManager.INSTANCE.getBussinessVersionCode();
    }

    public final boolean isPrivateProtocolEnabled() {
        return WsChannelSdkManager.INSTANCE.isPrivateProtocolEnabled();
    }

    public final boolean isWsChannelConnected() {
        return WsChannelSdkManager.INSTANCE.isWsConnected();
    }

    public final boolean isWsConnected() {
        return WsChannelSdkManager.INSTANCE.isWsConnected();
    }

    /* loaded from: classes37.dex */
    public static final class Companion {
        private final WsChannelBridge getInst() {
            if (WsChannelBridge.inst == null) {
                WsChannelBridge.inst = new WsChannelBridge();
            }
            return WsChannelBridge.inst;
        }

        public final synchronized WsChannelBridge get() {
            WsChannelBridge inst;
            inst = getInst();
            Intrinsics.checkNotNull(inst);
            return inst;
        }
    }

    private final boolean enableWsTest() {
        return getWsTestKeva().getBoolean("enable_ws_test", false);
    }

    private final ExecutorService getSendMsgExecutor() {
        return (ExecutorService) this.sendMsgExecutor$delegate.getValue();
    }

    private final List<Integer> getWsServiceIdList() {
        return (List) this.wsServiceIdList$delegate.getValue();
    }

    private final List<Integer> getWsStateWatchServiceIdList() {
        return (List) this.wsStateWatchServiceIdList$delegate.getValue();
    }

    private final Keva getWsTestKeva() {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("im_frontier_test", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public final C158B getPayloadParserProxy() {
        return (C158B) this.payloadParserProxy$delegate.getValue();
    }

    public final boolean isConnected() {
        if (isPrivateProtocolEnabled()) {
            return true;
        }
        return isWsConnected();
    }

    private final List<Integer> getServiceIdList() {
        ArrayList arrayList = new ArrayList(getWsServiceIdList());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getServiceIdList: ");
        sb.append(arrayList);
        IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|WsChannelBridge", StringBuilderCache.release(sb));
        return arrayList;
    }

    private final void tryReconnectWsAfterDidReady() {
        DeviceRegisterManager.addOnDeviceConfigUpdateListener(new DeviceRegisterManager.OnDeviceConfigUpdateListener() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsChannelBridge$tryReconnectWsAfterDidReady$didConfigUpdateListener$1
            @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
            public void onDidLoadLocally(boolean z) {
                this.this$0.tryReconnectWs();
            }

            @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
            public void onDeviceRegistrationInfoChanged(String str, String str2) {
                this.this$0.tryReconnectWs();
            }

            @Override // com.ss.android.deviceregister.DeviceRegisterManager.OnDeviceConfigUpdateListener
            public void onRemoteConfigUpdate(boolean z, boolean z2) {
                this.this$0.tryReconnectWs();
            }
        });
        if (AppLog.getSwitchToBdtracker()) {
            com.bytedance.applog.AppLog.resetAndReInstall(30000L, null);
        } else {
            DeviceRegisterManager.updateDidAndIid();
        }
    }

    public final void ensureInitBeforeOpenConnect() {
        Application application;
        if (!this.isInit) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext().getApplicationContext();
            if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                init(application);
            }
        }
    }

    public final void tryReconnectWs() {
        if (this.hasDidChangeCallback.getAndSet(true)) {
            return;
        }
        open(WsUrlHelper.getWsUrlList(), "retry_connect_after_did_ready");
    }

    private final void tryRegisterListenerBeforeConnect() {
        ServiceManager.get();
        Set<IWsListenerRegister> setCom_ss_android_ugc_aweme_frontier_ws_IWsListenerRegister = MonsterSingleTon.com_ss_android_ugc_aweme_frontier_ws_IWsListenerRegister(false);
        if (setCom_ss_android_ugc_aweme_frontier_ws_IWsListenerRegister != null) {
            for (IWsListenerRegister iWsListenerRegister : setCom_ss_android_ugc_aweme_frontier_ws_IWsListenerRegister) {
                iWsListenerRegister.beforeConnect();
                Pair<PsmIdentifier, WsDataReceiveListener> wsListener = iWsListenerRegister.getWsListener();
                if (wsListener != null) {
                    PsmIdentifier first = wsListener.getFirst();
                    WsDataReceiveListener second = wsListener.getSecond();
                    if (first != null && second != null) {
                        registerDataReceiveListenerForTargetData(first, second);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("listener is null for service ");
                sb.append(iWsListenerRegister);
                IMLog.i("[aweme-frontier][WsConnectionLog]|WsChannelBridge", StringBuilderCache.release(sb));
            }
        }
    }

    public final void close() {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current ws state ");
            WsChannelSdkManager wsChannelSdkManager = WsChannelSdkManager.INSTANCE;
            sb.append(wsChannelSdkManager.getWsState());
            sb.append(", close ws connect from ");
            sb.append(Log.getStackTraceString(new Exception()));
            IMLog.i("[aweme-frontier][WsConnectionLog]|WsChannelBridge", StringBuilderCache.release(sb));
            wsChannelSdkManager.unregisterChannel(1239108);
            OnWsEventReceiveListener onWsEventReceiveListener = this.globalWsEventReceiveListener;
            if (onWsEventReceiveListener != null) {
                onWsEventReceiveListener.onWSStatusChangeEvent(new C1DF0(WebSocketStatus$ConnectState.CLOSING));
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fro.ws.wsc", "clo", "java/lang/IllegalStateException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }

    public final String getDataReceiverInfo() {
        StringBuilder sb = new StringBuilder();
        for (PsmIdentifier psmIdentifier : this.targetDataListener.keySet()) {
            Intrinsics.checkNotNullExpressionValue(psmIdentifier, "next(...)");
            PsmIdentifier psmIdentifier2 = psmIdentifier;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[service=");
            sb2.append(psmIdentifier2.getService());
            sb2.append(",method=");
            sb2.append(psmIdentifier2.getMethod());
            sb2.append(']');
            sb.append(StringBuilderCache.release(sb2));
            sb.append('\n');
            List<WsDataReceiveListener> list = this.targetDataListener.get(psmIdentifier2);
            if (list != null) {
                for (WsDataReceiveListener wsDataReceiveListener : list) {
                    sb.append("+--- ");
                    sb.append(wsDataReceiveListener.toString());
                    sb.append('\n');
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final int getNetworkCode() {
        try {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            Object systemService = appContextManager.getApplicationContext().getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) systemService);
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                return 0;
            }
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() == 1) {
                return 1;
            }
            Object systemService2 = appContextManager.getApplicationContext().getSystemService("phone");
            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            switch (TelephonyManagerEntry.Companion.getNetworkTypeUnsafe((TelephonyManager) systemService2, TokenCert.Companion.with("bpea-frontier_ws_channel_extras_network_type"))) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    return 2;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    return 3;
                case 13:
                    return 4;
                default:
                    return 0;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fro.ws.wsc", "gnetcod", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return 0;
        }
    }

    public final void setConnectEventReceived(boolean z) {
        this.isConnectEventReceived = z;
    }

    public final void setDisableConnectInLocalTest(boolean z) {
        this.disableConnectInLocalTest = z;
    }

    public final void setGlobalWsEventReceiveListener(OnWsEventReceiveListener onWsEventReceiveListener) {
        this.globalWsEventReceiveListener = onWsEventReceiveListener;
    }

    public final void setGlobalWsMsgReceiveListener(WsMsgReceiveListener wsMsgReceiveListener) {
        this.globalWsMsgReceiveListener = wsMsgReceiveListener;
    }

    public final void setLastConnectionState(ConnectionState connectionState) {
        this.lastConnectionState = connectionState;
    }

    public final void setLastConnectionTime(long j) {
        this.lastConnectionTime = j;
    }

    public final boolean isWsServiceConnected(int i) {
        return WsChannelSdkManager.INSTANCE.isServiceConnect(i);
    }

    public final void registerWsEventReceiveListener(OnWsEventReceiveListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.globalWsEventReceiveListener = listener;
    }

    @Subscribe
    public final void onSendWs(C1823230xR8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        sendMsg(event.LIZ);
    }

    public final void postEvent(final Object obj) {
        Task.call(new Callable() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsChannelBridge.postEvent.1
            @Override // java.util.concurrent.Callable
            public final void call() {
                EventBusWrapper.post(obj);
            }

            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public final void sendMsg(WsChannelMsg wsChannelMsg) {
        if (wsChannelMsg != null) {
            wsChannelMsg.setChannelId(1239108);
            WsChannelSdkManager.INSTANCE.sendPayload(wsChannelMsg);
        }
    }

    public final void sendMsgAsync(final C1DF5 c1df5) {
        Task.call(new Callable() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsChannelBridge.sendMsgAsync.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() {
                WsChannelBridge.this.sendMsg(c1df5);
            }
        }, getSendMsgExecutor());
    }

    private final String getDidFromExtraMap(Map<String, String> map) {
        String str = map.get("device_id");
        if (str == null || str.length() == 0) {
            return "0";
        }
        return str;
    }

    public final void registerConnectStateListenerList(WsStateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.connectStateListenerList.contains(listener)) {
            this.connectStateListenerList.add(listener);
        }
    }

    public final void registerServiceStateListenerList(OnServiceConnectListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.serviceStateListenerList.contains(listener)) {
            this.serviceStateListenerList.add(listener);
        }
    }

    public final void unregisterConnectStateListenerList(WsStateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.connectStateListenerList.contains(listener)) {
            this.connectStateListenerList.remove(listener);
        }
    }

    public final void unregisterServiceStateListenerList(OnServiceConnectListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.serviceStateListenerList.contains(listener)) {
            this.serviceStateListenerList.remove(listener);
        }
    }

    private final void tryAddConnTag(HashMap<String, String> map) {
        StringBuilder sb;
        if (map.containsKey("conn_tag")) {
            String str = map.get("conn_tag");
            if (str == null) {
                str = "";
            }
            sb = new StringBuilder(str);
        } else {
            sb = new StringBuilder();
        }
        if (IPadUIService.LIZ.getInstance().isPad()) {
            appendConnTag(sb, "is_android_pad");
        }
        if (sb.length() > 0) {
            map.put("conn_tag", sb.toString());
        }
    }

    public final boolean checkTokenHeaderError(Map<String, String> map) {
        if (map == null) {
            return true;
        }
        try {
            String str = map.get("X-Tt-Token");
            if (str == null) {
                return true;
            }
            if (str.length() == 0) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fro.ws.wsc", "chtokheaer", "java/lang/Throwable", ProfileManager.VERSION);
            return true;
        }
    }

    public final List<ReceivedMsgEvent.MsgHeader> convertMsgHeaders(WsChannelMsg wsChannelMsg) {
        List<WsChannelMsg.MsgHeader> msgHeaders;
        if (wsChannelMsg != null && (msgHeaders = wsChannelMsg.getMsgHeaders()) != null) {
            ArrayList arrayList = new ArrayList();
            for (WsChannelMsg.MsgHeader msgHeader : msgHeaders) {
                ReceivedMsgEvent.MsgHeader msgHeader2 = new ReceivedMsgEvent.MsgHeader();
                msgHeader2.a = msgHeader.getKey();
                msgHeader2.b = msgHeader.getValue();
                arrayList.add(msgHeader2);
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void checkWsChannelMsg(WsChannelMsg wsChannelMsg) {
        try {
            if (wsChannelMsg.getPayloadType() == null || wsChannelMsg.getPayload() == null || wsChannelMsg.getPayloadEncoding() == null) {
                WsErrorReportHelper wsErrorReportHelper = WsErrorReportHelper.INSTANCE;
                boolean zIsEnablePrivateProtocol = WsPrivateProtocolExperiment.isEnablePrivateProtocol();
                boolean zIsAckMsg = wsChannelMsg.isAckMsg();
                String string = wsChannelMsg.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                wsErrorReportHelper.reportWsChannelMsgError(zIsEnablePrivateProtocol, zIsAckMsg, string);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkWsChannelMsg error, isAckMsg: ");
                sb.append(wsChannelMsg.isAckMsg());
                sb.append(", isPrivateProtocol: ");
                sb.append(WsPrivateProtocolExperiment.isEnablePrivateProtocol());
                sb.append(", wsChannelMsg: ");
                sb.append(wsChannelMsg);
                IMLog.LIZJ(StringBuilderCache.release(sb));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fro.ws.wsc", "chwscha2ms", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void sendMsg(final C1DF5 c1df5) {
        if (c1df5 != null) {
            WsChannelMsg.Builder builderCreate = WsChannelMsg.Builder.create(1239108);
            builderCreate.setLogId(0L);
            builderCreate.setSeqId(c1df5.LIZIZ);
            builderCreate.setMethod(c1df5.LIZLLL);
            builderCreate.setService(c1df5.LIZJ);
            builderCreate.setPayload(c1df5.LIZ);
            builderCreate.setPayloadType(c1df5.LJ);
            builderCreate.setPayloadEncoding(c1df5.LJFF);
            new Frame.ExtendedEntry("", "");
            Map<String, String> map = c1df5.LJI;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    builderCreate.addMsgHeader(entry.getKey(), entry.getValue());
                }
            }
            Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsChannelBridge$sendMsg$1$2
                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ Object call() throws JSONException {
                    call();
                    return Unit.INSTANCE;
                }

                @Override // java.util.concurrent.Callable
                public final void call() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    C1DF5 c1df52 = c1df5;
                    jSONObject.put("service_id", c1df52.LIZJ);
                    jSONObject.put("method_id", c1df52.LIZLLL);
                    byte[] bArr = c1df52.LIZ;
                    if (bArr != null) {
                        jSONObject.put("payload_size", bArr.length);
                    }
                    C1287130jUS.LIZIZ("long_connection_send", jSONObject, null, null, 0, false);
                }
            });
            WsChannelSdkManager wsChannelSdkManager = WsChannelSdkManager.INSTANCE;
            WsChannelMsg wsChannelMsgBuild = builderCreate.build();
            Intrinsics.checkNotNullExpressionValue(wsChannelMsgBuild, "build(...)");
            wsChannelSdkManager.sendPayload(wsChannelMsgBuild);
        }
    }

    public final synchronized void init(Application context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.isInit) {
            IMLog.i("[aweme-frontier][WsConnectionLog]|WsChannelBridge", "already inited, not need to init again!!");
            return;
        }
        WsConnectionReportManager.INSTANCE.setInitStartTime(SystemClock.uptimeMillis());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init start, enableQos2: ");
        WsQosExperiment wsQosExperiment = WsQosExperiment.INSTANCE;
        sb.append(wsQosExperiment.isEnable());
        IMLog.i("[aweme-frontier][WsConnectionLog]|WsChannelBridge", StringBuilderCache.release(sb));
        FrontierMessageManager.enableQos2OnFrontierConnection(wsQosExperiment.isEnable(), context, new FrontierMessageManager.IFrontierMessageDepend() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsChannelBridge.init.1
            @Override // com.bytedance.common.wschannel.server.FrontierMessageManager.IFrontierMessageDepend
            public final void messageLogReport(String str, JSONObject jSONObject) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("messageLogReport logType: ");
                sb2.append(str);
                IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|WsChannelBridge", StringBuilderCache.release(sb2));
            }
        });
        WsConstants.setMessageAckListener(new OnMessageAckListener() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsChannelBridge.init.2
            @Override // com.bytedance.common.wschannel.app.OnMessageAckListener
            public final void onReceiveMsgAck(MessageAckEvent messageAckEvent) throws JSONException {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ack: ");
                sb2.append(messageAckEvent);
                IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|WsChannelBridge", StringBuilderCache.release(sb2));
                JSONObject logInfo = messageAckEvent.getLogInfo();
                int iOptInt = 0;
                if (logInfo != null) {
                    iOptInt = logInfo.optInt(MiPushCommandMessage.KEY_REASON, 0);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("channel_id", messageAckEvent.getChannelId());
                jSONObject.put("method_id", messageAckEvent.getMethodId());
                jSONObject.put("service_id", messageAckEvent.getServiceId());
                jSONObject.put("unique_id", messageAckEvent.getUniqueId());
                jSONObject.put("status_code", iOptInt);
                WsStateReportHelper.INSTANCE.report("aweme_frontier_pp_send_msg", iOptInt, jSONObject, null, messageAckEvent.getLogInfo(), 1.0f);
            }
        });
        WsConstants.setServiceConnectListener(new OnServiceConnectListener() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsChannelBridge.init.3
            @Override // com.bytedance.common.wschannel.app.OnServiceConnectListener
            public final void onServiceConnectEvent(ServiceConnectEvent serviceConnectEvent) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onServiceConnectEvent: ");
                sb2.append(serviceConnectEvent);
                IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|WsChannelBridge", StringBuilderCache.release(sb2));
                List<OnServiceConnectListener> list = WsChannelBridge.this.serviceStateListenerList;
                Intrinsics.checkNotNullExpressionValue(list, "access$getServiceStateListenerList$p(...)");
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((OnServiceConnectListener) it.next()).onServiceConnectEvent(serviceConnectEvent);
                }
            }
        });
        synchronized (this) {
            EventBusWrapper.register(this);
            if (WsConnectCostOpAb.INSTANCE.enableWsConnectOp()) {
                WsChannelSdkManager.INSTANCE.init(null, this.listener);
            } else {
                WschannelSdkInitParam.Builder builder = new WschannelSdkInitParam.Builder();
                builder.application(context);
                builder.messageReceiveListener(this.listener);
                builder.delayStartPushProcess(true);
                builder.calculateAppState(true);
                builder.enableOfflineDetect(true);
                WschannelSdkInitParam wschannelSdkInitParamBuild = builder.build();
                wschannelSdkInitParamBuild.setOptLogic(new ConfigProvider() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsChannelBridge$init$initParam$1$1
                    @Override // com.bytedance.common.wschannel.ConfigProvider
                    public final Boolean get() {
                        return Boolean.TRUE;
                    }
                });
                WsChannelSdkManager.INSTANCE.init(wschannelSdkInitParamBuild, this.listener);
            }
            tryRegisterListenerBeforeConnect();
            this.isInit = true;
        }
    }

    public final ChannelInfo getConnectChannelInfo(List<String> list) throws JSONException {
        boolean z;
        String serverDeviceId;
        String installId;
        TransportMode transportMode;
        List<String> wsUrlList = list;
        Intrinsics.checkNotNullParameter(wsUrlList, "wsUrlList");
        HashMap<String, String> map = new HashMap<>();
        NetworkCommonParams.loadTo$default(map, "/ws/v2", "frontier-aweme.snssdk.com", false, null, null, 48, null);
        String serverDeviceId2 = TeaAgent.getServerDeviceId();
        if (serverDeviceId2 != null && serverDeviceId2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            serverDeviceId = "0";
        } else {
            serverDeviceId = TeaAgent.getServerDeviceId();
        }
        String installId2 = TeaAgent.getInstallId();
        if (installId2 == null || installId2.length() == 0) {
            installId = "0";
        } else {
            installId = TeaAgent.getInstallId();
        }
        Intrinsics.checkNotNull(serverDeviceId);
        tryMonitorDidNotEqual(map, serverDeviceId);
        if (WsDidNotEqualOptAB.INSTANCE.enable() && !this.hasDidChangeCallback.get() && checkIfDidNotEqual(map, serverDeviceId)) {
            tryReconnectWsAfterDidReady();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("did not equal, did from extras:");
            sb.append(map.get("device_id"));
            sb.append(", did from tea agent:");
            sb.append(serverDeviceId);
            IMLog.i("[aweme-frontier][WsConnectionLog]|WsChannelBridge", StringBuilderCache.release(sb));
            return null;
        }
        map.remove("mac_address");
        if (WsRemoveUUIDSetting.isEnabled()) {
            map.remove(UserBox.TYPE);
        }
        map.put("ne", String.valueOf(getNetworkCode()));
        map.put("ping-interval", "30");
        map.put("ttnet_heartbeat_interval", "30");
        map.put("is_background", String.valueOf(WSMessageManager.getBackgroundState()));
        map.put("ttnet_ignore_offline", ProfileManager.VERSION);
        map.put("ws_connect_protocol", "0");
        if (WsPrivateProtocolExperiment.isEnablePrivateProtocol()) {
            map.put("ttnet_timeout_millis", String.valueOf(WsPrivateProtocolExperiment.getTtnetTimeoutMillis()));
        }
        map.put("qos_level", "2");
        int appId = AppContextManager.INSTANCE.getAppId();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append(TTAccountInit.getConfig().host());
        Map<String, String> mapAddRequestHeader = TTTokenManager.addRequestHeader(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getConnectChannelInfo, ttTokenHeader=");
        sb3.append(mapAddRequestHeader);
        IMLog.i("[aweme-frontier][WsConnectionLog]|WsChannelBridge", StringBuilderCache.release(sb3));
        ((C1754240vdr) IMProxy.get().getMobService()).LJIILL();
        HashMap map2 = new HashMap();
        map2.putAll(mapAddRequestHeader);
        if (AccountProxyService.userService().isLogin() && checkTokenHeaderError(mapAddRequestHeader)) {
            WsErrorReportHelper.INSTANCE.reportConnectParamError(true, mapAddRequestHeader);
        }
        HashMap map3 = new HashMap();
        String str = "prod";
        if (LocalTest.get().enableBoe()) {
            String boeLane = LocalTest.get().getBoeLane();
            if (boeLane != null) {
                str = boeLane;
            }
            map3.put("x-tt-env", str);
            map3.put("x-use-boe", ProfileManager.VERSION);
        } else if (LocalTest.get().enablePpe()) {
            String ppeLane = LocalTest.get().getPpeLane();
            if (ppeLane != null) {
                str = ppeLane;
            }
            map3.put("x-tt-env", str);
            map3.put("x-use-ppe", ProfileManager.VERSION);
        }
        map.putAll(map3);
        map2.putAll(map3);
        if (WsPrivateProtocolExperiment.isEnableNewFrontierAccess()) {
            map2.put("x-frontier-msg-log", ProfileManager.VERSION);
        }
        if (WsPrivateProtocolExperiment.isEnableNewFrontierAccess()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(WsPrivateProtocolExperiment.getPrivateProtocolUrl());
            sb4.append("ws/v2");
            wsUrlList = CollectionsKt__CollectionsJVMKt.listOf(StringBuilderCache.release(sb4));
        }
        tryAddConnTag(map);
        ChannelInfo.Builder builderCreate = ChannelInfo.Builder.create(1239108);
        builderCreate.setAppKey("e1bd35ec9db7b8d846de66ed140b1ad9");
        builderCreate.setFPID(9);
        builderCreate.setAid(appId);
        builderCreate.setAppVersion(getAppVersionCode());
        builderCreate.setDeviceId(serverDeviceId);
        builderCreate.setInstallId(installId);
        boolean z2 = this.disableConnectInLocalTest;
        builderCreate.urls(wsUrlList);
        builderCreate.extras(map);
        builderCreate.headers(map2);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("PrivateProtocolInfo: ");
        sb5.append(WsPrivateProtocolExperiment.INSTANCE.getConfig());
        IMLog.i("[aweme-frontier][WsConnectionLog]|WsChannelBridge", StringBuilderCache.release(sb5));
        if (WsPrivateProtocolExperiment.isEnablePrivateProtocol()) {
            int transportMode2 = WsPrivateProtocolExperiment.getTransportMode();
            if (transportMode2 == 0 || transportMode2 != 1) {
                transportMode = TransportMode.TUDP;
            } else {
                transportMode = TransportMode.TLS;
            }
            builderCreate.enablePrivateProtocol(true);
            builderCreate.uniqueServiceIdList(getServiceIdList());
            builderCreate.urlForPrivateProtocol(WsPrivateProtocolExperiment.getPrivateProtocolUrl());
            builderCreate.transportModeForPrivateProtocol(transportMode);
        }
        return builderCreate.builder();
    }

    private final boolean checkIfDidNotEqual(Map<String, String> map, String str) {
        return !Intrinsics.areEqual(getDidFromExtraMap(map), str);
    }

    private final void appendConnTag(StringBuilder sb, String str) {
        if (sb.length() == 0) {
            sb.append(str);
        } else {
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(str);
        }
    }

    public final void open(final List<String> wsUrlList, final String source) {
        Intrinsics.checkNotNullParameter(wsUrlList, "wsUrlList");
        Intrinsics.checkNotNullParameter(source, "source");
        Task.call(new Callable() { // from class: com.ss.android.ugc.aweme.frontier.ws.WsChannelBridge.open.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() throws JSONException {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() throws JSONException {
                WsChannelBridge.this.ensureInitBeforeOpenConnect();
                WsChannelBridge.this.innerOpen(wsUrlList, source);
            }
        }, ThreadPoolHelper.getIOExecutor());
    }

    private final void tryMonitorDidNotEqual(Map<String, String> map, String str) throws JSONException {
        if (checkIfDidNotEqual(map, str)) {
            String didFromExtraMap = getDidFromExtraMap(map);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("did_from_header", didFromExtraMap);
            jSONObject.put("did_from_tea_agent", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ws_did_not_equal", jSONObject, "com.ss.android.ugc.aweme.frontier.ws.WsChannelBridge", "com.ss.android.ugc.aweme.frontier.ws.WsChannelBridge", "tryMonitorDidNotEqual", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
        }
    }

    public final void unregisterDataReceiveListener(PsmIdentifier psm, WsDataReceiveListener listener) {
        Intrinsics.checkNotNullParameter(psm, "psm");
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.targetDataListener) {
            List<WsDataReceiveListener> list = this.targetDataListener.get(psm);
            if (list != null) {
                list.remove(listener);
            }
            if (!this.isInit) {
            }
        }
    }

    public final void innerOpen(List<String> list, String str) throws JSONException {
        ChannelInfo connectChannelInfo = getConnectChannelInfo(list);
        if (connectChannelInfo == null) {
            return;
        }
        WsConnectionReportManager.INSTANCE.setConnectStartTime(SystemClock.uptimeMillis());
        try {
            WsChannelSdkManager.INSTANCE.registerChannel(connectChannelInfo, str);
            IMLog.i("[aweme-frontier][WsConnectionLog]|WsChannelBridge", "registerChannel: " + connectChannelInfo);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fro.ws.wsc", "innop", "java/lang/IllegalStateException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fro.ws.wsc", "innop", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
        }
    }

    public final void registerDataReceiveListenerForTargetData(PsmIdentifier psm, WsDataReceiveListener listener) {
        List<WsDataReceiveListener> list;
        Intrinsics.checkNotNullParameter(psm, "psm");
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.targetDataListener) {
            if (this.targetDataListener.get(psm) == null) {
                this.targetDataListener.put(psm, new ArrayList());
            }
            List<WsDataReceiveListener> list2 = this.targetDataListener.get(psm);
            if ((list2 == null || !list2.contains(listener)) && (list = this.targetDataListener.get(psm)) != null) {
                list.add(listener);
            }
            if (!this.isInit) {
            }
        }
    }
}
