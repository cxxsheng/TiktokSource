package com.ss.android.ugc.aweme.frontier.ws;

import X.C13Q2;
import X.C157C;
import X.C158D;
import X.C1823230xR8;
import X.C1DF0;
import X.C1DF1;
import X.C1DF2;
import X.C1DF3;
import X.C1DF5;
import X.C20437814rN;
import X.C459680Htb;
import X.InterfaceC1277160jEN;
import android.os.SystemClock;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.xrtc.proxy.IMXRtcProxyImpl;
import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.frontier.ws.WSMessageManager;
import com.ss.android.ugc.aweme.frontier.ws.settins.WsConnectCostOpAb;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.WsDependImpl;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.notice.WSHelperImpl;
import com.ss.android.ugc.aweme.notice.api.bean.MessageType;
import com.ss.android.ugc.aweme.notice.api.ws.WsFrontierExportService;
import com.ss.android.ugc.aweme.notice.ws.WsFrontierExportServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.websocket.ws.WebSocketStatus$ConnectState;
import com.ss.android.websocket.ws.output.ReceivedMsgEvent;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class WSMessageManager implements InterfaceC1277160jEN, OnWsEventReceiveListener {
    public long firstConnectedTime;
    public volatile boolean isConnected;
    public boolean isPerformancePoor;
    public boolean mIsLastConnectFailed;
    public volatile String mLastToken;
    public volatile String mLastWsUrl;
    public final HashMap<MessageType, Set<C158D>> mMapListeners;
    public boolean mNeedReconnect;
    public long mOpenConnectTime;
    public boolean mWaitConnectResult;

    public static class Holder {
        public static final WSMessageManager INSTANCE = new WSMessageManager();
    }

    @Override // X.InterfaceC1277160jEN
    public void onMainActivityResumed() {
    }

    public static WSMessageManager getInstance() {
        return Holder.INSTANCE;
    }

    public void closeMessageWS() {
        closeMessageWSUrl();
    }

    public long getFirstConnectedTime() {
        return this.firstConnectedTime;
    }

    public String getLastWsUrl() {
        return this.mLastWsUrl;
    }

    public static int getBackgroundState() {
        return AppMonitor.INSTANCE.isAppBackground() ? 1 : 0;
    }

    public String getRealWsUrl() {
        return WsChannelBridge.Companion.get().getLastConnectedUrl();
    }

    public boolean isConnected() {
        return WsChannelBridge.Companion.get().isWsConnected();
    }

    @Override // X.InterfaceC1277160jEN
    public void onAppEnterBackGround() {
        IMLog.i("[aweme-frontier][WsConnectionLog]|WSMessageManager", "onAppEnterBackGround");
        sendBackgroundState();
        ConnectionAliveTimeManager.INSTANCE.onAppEnterBackGround();
    }

    @Override // X.InterfaceC1277160jEN
    public void onAppEnterForeground() {
        IMLog.i("[aweme-frontier][WsConnectionLog]|WSMessageManager", "onAppEnterForeground");
        sendBackgroundState();
        ConnectionAliveTimeManager.INSTANCE.onAppEnterForeground();
    }

    private void closeMessageWSUrl() {
        IMLog.i("[aweme-frontier][WsConnectionLog]|WSMessageManager", "close ws connection");
        WsChannelBridge.Companion.get().close();
    }

    private boolean getNetworkToastInVideoCallingSettings() {
        WsFrontierExportService wsFrontierExportServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(WsFrontierExportService.class, false);
        if (serviceFromMap != null) {
            wsFrontierExportServiceLIZJ = (WsFrontierExportService) serviceFromMap;
        } else {
            wsFrontierExportServiceLIZJ = WsFrontierExportServiceImpl.LIZJ();
        }
        if (wsFrontierExportServiceLIZJ == null) {
            return false;
        }
        return wsFrontierExportServiceLIZJ.LIZIZ();
    }

    private boolean isVideoChatCalling() {
        IIMXRtcProxy iIMXRtcProxyLJJJLZIJ;
        if (!getNetworkToastInVideoCallingSettings() || (iIMXRtcProxyLJJJLZIJ = IMXRtcProxyImpl.LJJJLZIJ()) == null) {
            return false;
        }
        return iIMXRtcProxyLJJJLZIJ.LJIIJJI();
    }

    public WSMessageManager() {
        this.mLastToken = "";
        this.firstConnectedTime = -1L;
        this.mMapListeners = new HashMap<>();
        if (ToolUtils.isMainProcess(AppContextManager.INSTANCE.getApplicationContext())) {
            this.isPerformancePoor = Keva.getRepo("ab_repo_cold_boot").getBoolean("clear_red_point_cost", false);
        }
        WsChannelBridge.Companion.get().registerWsEventReceiveListener(this);
        ConnectionAliveTimeManager.INSTANCE.onAppStart();
    }

    private void sendBackgroundState() {
        HashMap map = new HashMap();
        map.put("IsBackground", String.valueOf(getBackgroundState()));
        EventBusWrapper.post(new C1823230xR8(new C1DF5(9000, 0L, 4, new byte[]{0}, "", "", map)));
    }

    private boolean isTokenChange() {
        boolean z;
        String strLJFF = TTTokenManager.LJFF();
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService == null || !iAccountUserServiceUserService.isLogin()) {
            strLJFF = "";
        }
        if (this.mLastToken != null && !this.mLastToken.isEmpty() && !TextUtils.equals(this.mLastToken, strLJFF)) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is token change ");
        sb.append(z);
        sb.append("check token last token = ");
        sb.append(this.mLastToken);
        sb.append(", current token = ");
        sb.append(strLJFF);
        IMLog.i("[aweme-frontier][WsConnectionLog]|WSMessageManager", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("check token last token = ");
        sb2.append(this.mLastToken);
        sb2.append(", current token = ");
        sb2.append(strLJFF);
        recordWsConnect(StringBuilderCache.release(sb2));
        this.mLastToken = strLJFF;
        if (z) {
            this.mNeedReconnect = true;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$connectMessageWS$0(String str) {
        realConnectMessageWS(str);
        return null;
    }

    public static /* synthetic */ Object lambda$runOnUiThread$7(Runnable runnable) {
        runnable.run();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onEvent, reason: merged with bridge method [inline-methods] */
    public void lambda$onCloseWSSuccessEvent$4(C1DF3 c1df3) {
        IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|WSMessageManager", "ws connection close success");
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.OnWsEventReceiveListener
    public void onCloseWSSuccessEvent(final C1DF3 c1df3) {
        runOnUiThread(new Runnable() { // from class: X.1DEw
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onCloseWSSuccessEvent$4(c1df3);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.OnWsEventReceiveListener
    public void onOpenWSSuccessEvent(final C1DF2 c1df2) {
        this.firstConnectedTime = NetworkUtils.getServerTimeMs();
        runOnUiThread(new Runnable() { // from class: X.1DEu
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.lambda$onOpenWSSuccessEvent$5(c1df2);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.OnWsEventReceiveListener
    public void onReceivedMsgEvent(final ReceivedMsgEvent receivedMsgEvent) {
        runOnUiThread(new Runnable() { // from class: X.1DEt
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onReceivedMsgEvent$6(receivedMsgEvent);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.OnWsEventReceiveListener
    public void onWSFailEvent(final C1DF1 c1df1) {
        runOnUiThread(new Runnable() { // from class: X.1DEs
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.lambda$onWSFailEvent$2(c1df1);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.OnWsEventReceiveListener
    public void onWSStatusChangeEvent(final C1DF0 c1df0) {
        runOnUiThread(new Runnable() { // from class: X.1DEx
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onWSStatusChangeEvent$3(c1df0);
            }
        });
    }

    private void realRecordWsConnect(String event) {
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin != null) {
            iIMServiceCreateIIMServicebyMonsterPlugin.getMobService().getClass();
            Intrinsics.checkNotNullParameter(event, "event");
            C20437814rN.LJII();
            WsDependImpl.a.LJ(event);
        }
    }

    private void recordWsConnect(final String str) {
        if (WsConnectCostOpAb.INSTANCE.enableTaskWorkTypeBackground()) {
            Task.delay(15000L).continueWithTask(new Continuation() { // from class: X.1DEy
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    return this.a.lambda$recordWsConnect$1(str, task);
                }
            });
        } else {
            realRecordWsConnect(str);
        }
    }

    private void runOnUiThread(final Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (ThreadUtils.isMainThread()) {
            runnable.run();
        } else {
            Task.call(new Callable() { // from class: X.1DEv
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return WSMessageManager.lambda$runOnUiThread$7(runnable);
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }

    public void unRegisterMessageListener(C158D c158d) {
        Set<MessageType> setKeySet = this.mMapListeners.keySet();
        if (setKeySet == null) {
            return;
        }
        Iterator<MessageType> it = setKeySet.iterator();
        while (it.hasNext()) {
            unRegisterMessageListener(it.next(), c158d);
        }
    }

    private void dispatchMessage(C157C c157c) {
        if (c157c == null) {
            return;
        }
        Set<C158D> set = this.mMapListeners.get(c157c.getType());
        if (set == null) {
            return;
        }
        Iterator<C158D> it = set.iterator();
        while (it.hasNext()) {
            it.next().LIZ(c157c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onEvent, reason: merged with bridge method [inline-methods] */
    public void lambda$onOpenWSSuccessEvent$5(C1DF2 c1df2) throws JSONException {
        IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|WSMessageManager", "ws connection open success");
        if (this.mWaitConnectResult) {
            this.mIsLastConnectFailed = false;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("total_duration", SystemClock.uptimeMillis() - this.mOpenConnectTime);
                jSONObject.put("ws_connect_type", c1df2.LIZ);
                MonitorUtils.monitorStatusRate("aweme_long_connection_error_rate", 0, jSONObject);
                IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|WSMessageManager", "monitor ws connect success");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fro.ws.wsm", "oe", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        this.mWaitConnectResult = false;
    }

    public void connectMessageWS(final String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("connectMessageWS: ");
        sb.append(str);
        IMLog.i("[aweme-frontier][WsConnectionLog]|WSMessageManager", StringBuilderCache.release(sb));
        if (this.isPerformancePoor) {
            Task.call(new Callable() { // from class: X.1DEz
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.lambda$connectMessageWS$0(str);
                }
            }, ThreadPoolHelper.getBackgroundExecutor());
        } else {
            realConnectMessageWS(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onEvent, reason: merged with bridge method [inline-methods] */
    public void lambda$onWSFailEvent$2(C1DF1 c1df1) throws JSONException {
        IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|WSMessageManager", "ws connection failed");
        if (!this.mIsLastConnectFailed && this.mWaitConnectResult) {
            this.mIsLastConnectFailed = true;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("total_duration", SystemClock.uptimeMillis() - this.mOpenConnectTime);
                jSONObject.put("errorResponse", c1df1.LIZ);
                jSONObject.put("ws_connect_type", c1df1.LIZIZ);
                MonitorUtils.monitorStatusRate("aweme_long_connection_error_rate", 1, jSONObject);
                IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|WSMessageManager", "monitor ws connect failed");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fro.ws.wsm", "oe", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        this.mWaitConnectResult = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* renamed from: onEvent, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void lambda$onReceivedMsgEvent$6(com.ss.android.websocket.ws.output.ReceivedMsgEvent r4) {
        /*
            r3 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ReceivedMsgEvent receive message method="
            r1.append(r0)
            int r0 = r4.LIZLLL
            r1.append(r0)
            java.lang.String r0 = "  service="
            r1.append(r0)
            int r0 = r4.LJ
            r1.append(r0)
            java.lang.String r0 = " url="
            r1.append(r0)
            java.lang.String r0 = r4.LIZ
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "[aweme-frontier][WsConnectionLog]|WSMessageManager"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZIZ(r0, r1)
            java.lang.Object r1 = r4.LIZJ
            boolean r0 = r1 instanceof X.C157C
            if (r0 == 0) goto L37
            X.157C r1 = (X.C157C) r1
            r3.dispatchMessage(r1)
        L36:
            return
        L37:
            int r1 = r4.LIZLLL
            r0 = 1
            if (r1 != r0) goto L4a
            int r1 = r4.LJ
            r0 = 1004(0x3ec, float:1.407E-42)
            if (r1 != r0) goto L4c
            com.ss.android.ugc.aweme.notice.api.helper.WSHelper r0 = com.ss.android.ugc.aweme.notice.WSHelperImpl.LJ()
            r0.LIZIZ(r4)
            return
        L4a:
            if (r1 != r0) goto L5a
        L4c:
            int r1 = r4.LJ
            r0 = 20003(0x4e23, float:2.803E-41)
            if (r1 != r0) goto L5a
            com.ss.android.ugc.aweme.notice.api.helper.WSHelper r0 = com.ss.android.ugc.aweme.notice.WSHelperImpl.LJ()
            r0.LIZJ(r4)
            return
        L5a:
            int r1 = r4.LJ
            r0 = 3001(0xbb9, float:4.205E-42)
            if (r1 != r0) goto L36
            com.ss.android.ugc.aweme.account.service.IAccountUserService r2 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r1 = new java.lang.String
            byte[] r0 = r4.LIZIZ
            r1.<init>(r0)
            int r0 = r4.LIZLLL
            r2.onReceiveLongConnectionMessage(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.frontier.ws.WSMessageManager.lambda$onReceivedMsgEvent$6(com.ss.android.websocket.ws.output.ReceivedMsgEvent):void");
    }

    public void realConnectMessageWS(String str) {
        String str2;
        synchronized (this) {
            EventBusWrapper.register(this);
        }
        IMLog.i("[aweme-frontier][WsConnectionLog]|WSMessageManager", "real connect ws connection");
        List<String> wsUrlList = WsUrlHelper.getWsUrlList();
        if (wsUrlList.size() > 0) {
            str2 = wsUrlList.get(0);
        } else {
            str2 = "wss://frontier-aweme.snssdk.com/ws/v2";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start connect ws: wsUrlList=");
        sb.append(wsUrlList);
        sb.append(", lastWsUrl=");
        sb.append(this.mLastWsUrl);
        recordWsConnect(StringBuilderCache.release(sb));
        String str3 = this.mLastWsUrl;
        this.mLastWsUrl = str2;
        boolean zIsTokenChange = isTokenChange();
        if ((!StringUtils.isEmpty(str3) && !StringUtils.equal(this.mLastWsUrl, str3)) || zIsTokenChange) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("url change : close last connection url = ");
            sb2.append(str3);
            sb2.append(" mLastWsUrl ");
            sb2.append(this.mLastWsUrl);
            sb2.append(" token change ");
            sb2.append(zIsTokenChange);
            IMLog.i("[aweme-frontier][WsConnectionLog]|WSMessageManager", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("start close last connection: lastWsUrl=");
            sb3.append(str3);
            recordWsConnect(StringBuilderCache.release(sb3));
            closeMessageWSUrl();
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("start connect ws real, urlList = ");
        sb4.append(wsUrlList);
        sb4.append(",  token = ");
        sb4.append(this.mLastToken);
        recordWsConnect(StringBuilderCache.release(sb4));
        WSHelperImpl.LJ().LIZ(this);
        WsChannelBridge.Companion.get().open(wsUrlList, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onEvent, reason: merged with bridge method [inline-methods] */
    public void lambda$onWSStatusChangeEvent$3(C1DF0 c1df0) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ws connection status change ");
        sb.append(c1df0.LIZ);
        IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|WSMessageManager", StringBuilderCache.release(sb));
        WebSocketStatus$ConnectState webSocketStatus$ConnectState = c1df0.LIZ;
        boolean z = false;
        if ((webSocketStatus$ConnectState == null || webSocketStatus$ConnectState == WebSocketStatus$ConnectState.CLOSED) && this.mNeedReconnect) {
            this.mNeedReconnect = false;
            connectMessageWS("WSStatusChange");
            MonitorUtils.monitorStatusRate("aweme_long_connection_progress", 12, null);
        }
        if (c1df0.LIZ == WebSocketStatus$ConnectState.OPENING) {
            this.mOpenConnectTime = SystemClock.uptimeMillis();
            this.mWaitConnectResult = true;
            IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|WSMessageManager", "monitor ws connect duration start!");
        }
        if (c1df0.LIZ == WebSocketStatus$ConnectState.CONNECTED) {
            z = true;
        }
        this.isConnected = z;
    }

    @Subscribe
    public void onEvent(C459680Htb c459680Htb) {
        IMLog.i("[aweme-frontier][WsConnectionLog]|WSMessageManager", "NetStateChange: " + NetworkStateManager.getInstance().getNetworkType());
        if (NetworkStateManager.getInstance().LIZ()) {
            if (getInstance().isConnected) {
                IMLog.e("[aweme-frontier][WsConnectionLog]|WSMessageManager", "NetStateChange but last connection is connected, we should return");
                return;
            } else {
                connectMessageWS("NetStateChange");
                MonitorUtils.monitorStatusRate("aweme_long_connection_progress", 11, null);
                return;
            }
        }
        if (!WSHelperImpl.LJ().isAppBackground() && !isVideoChatCalling()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("network_speed", Double.valueOf(C13Q2.LIZ().LIZ));
            eventMapBuilderNewBuilder.appendParam("network_speed_timestamp", C13Q2.LIZ().LIZIZ);
            eventMapBuilderNewBuilder.appendParam("network_status", 1);
            eventMapBuilderNewBuilder.appendParam("toast_content", R.string.error_no_network);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("network_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.frontier.ws.WSMessageManager", "com.ss.android.ugc.aweme.frontier.ws.WSMessageManager", "onEvent", "(Lcom/ss/android/ugc/aweme/common/net/NetStateChangeEvent;)V", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Task lambda$recordWsConnect$1(String str, Task task) {
        IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|WSMessageManager", "call realRecordWsConnect");
        realRecordWsConnect(str);
        return null;
    }

    public void unRegisterMessageListener(MessageType messageType, C158D c158d) {
        Set<C158D> set = this.mMapListeners.get(messageType);
        if (set != null) {
            set.remove(c158d);
        }
    }

    public void registerMessageListener(MessageType messageType, C158D c158d) {
        if (c158d == null) {
            return;
        }
        Set<C158D> hashSet = this.mMapListeners.get(messageType);
        if (hashSet == null) {
            hashSet = new HashSet<>();
            this.mMapListeners.put(messageType, hashSet);
        }
        hashSet.add(c158d);
    }
}
