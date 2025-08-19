package com.bytedance.android.xrtc.ws;

import X.C1824460xT7;
import X.InterfaceC1302190jsk;
import com.bytedance.android.xrsdk.api.model.InitScene;
import com.bytedance.android.xrsdk.api.model.ws.ChatRoomWsPSM;
import com.bytedance.android.xrsdk.api.model.ws.OpWsPSM;
import com.bytedance.android.xrsdk.api.model.ws.XRtcWsPSM;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService;
import com.bytedance.android.xrtc.proxy.XrtcSdkProxy;
import com.bytedance.android.xrtc.utils.XrtcAppEnvUtils;
import com.bytedance.android.xrtc.ws.XRtcWsObserver;
import com.bytedance.common.wschannel.event.ConnectEvent;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.frontier.ws.model.WsConnectState;
import com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XRtcWsObserver implements WsDataReceiveListener, WsStateListener {
    public static final XRtcWsObserver a = new XRtcWsObserver();
    public static long b;
    public static Integer c;
    public static final C1824460xT7 d;
    public static boolean e;
    public static volatile boolean f;
    public static final Map<Integer, Integer> g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class WsConnectionState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ WsConnectionState[] $VALUES;
        public static final WsConnectionState CONNECTED;
        public static final WsConnectionState CONNECTING;
        public static final WsConnectionState CONNECTION_UNKNOWN;
        public static final WsConnectionState CONNECT_CLOSED;
        public static final WsConnectionState CONNECT_FAILED;
        public final int STATE;

        public static EnumEntries<WsConnectionState> getEntries() {
            return $ENTRIES;
        }

        public final int getSTATE() {
            return this.STATE;
        }

        public static WsConnectionState[] values() {
            return (WsConnectionState[]) $VALUES.clone();
        }

        static {
            WsConnectionState wsConnectionState = new WsConnectionState("CONNECTION_UNKNOWN", 0, 1);
            CONNECTION_UNKNOWN = wsConnectionState;
            WsConnectionState wsConnectionState2 = new WsConnectionState("CONNECTING", 1, 2);
            CONNECTING = wsConnectionState2;
            WsConnectionState wsConnectionState3 = new WsConnectionState("CONNECT_FAILED", 2, 4);
            CONNECT_FAILED = wsConnectionState3;
            WsConnectionState wsConnectionState4 = new WsConnectionState("CONNECT_CLOSED", 3, 8);
            CONNECT_CLOSED = wsConnectionState4;
            WsConnectionState wsConnectionState5 = new WsConnectionState("CONNECTED", 4, 16);
            CONNECTED = wsConnectionState5;
            WsConnectionState[] wsConnectionStateArr = {wsConnectionState, wsConnectionState2, wsConnectionState3, wsConnectionState4, wsConnectionState5};
            $VALUES = wsConnectionStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(wsConnectionStateArr);
        }

        public static WsConnectionState valueOf(String str) {
            return (WsConnectionState) Enum.valueOf(WsConnectionState.class, str);
        }

        public WsConnectionState(String str, int i, int i2) {
            this.STATE = i2;
        }
    }

    static {
        WsConnectionState wsConnectionState = WsConnectionState.CONNECTION_UNKNOWN;
        c = Integer.valueOf(wsConnectionState.getSTATE());
        d = new C1824460xT7();
        g = MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(wsConnectionState.getSTATE()), 0), TuplesKt.to(Integer.valueOf(WsConnectionState.CONNECTING.getSTATE()), 1), TuplesKt.to(Integer.valueOf(WsConnectionState.CONNECT_FAILED.getSTATE()), 2), TuplesKt.to(Integer.valueOf(WsConnectionState.CONNECT_CLOSED.getSTATE()), 3), TuplesKt.to(Integer.valueOf(WsConnectionState.CONNECTED.getSTATE()), 4));
    }

    public static Map LIZ(List list) {
        if (list == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            WsChannelMsg.MsgHeader msgHeader = (WsChannelMsg.MsgHeader) it.next();
            String key = msgHeader.getKey();
            String value = msgHeader.getValue();
            if (key != null && value != null) {
                linkedHashMap.put(key, value);
            }
        }
        return linkedHashMap;
    }

    public static void LIZJ(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis() - b;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("cost_time", jCurrentTimeMillis);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("rd_xr_ws_init_cost_time", eventMapBuilder.builder(), "com.bytedance.android.xrtc.ws.XRtcWsObserver", "com.bytedance.android.xrtc.ws.XRtcWsObserver", "logCostTime", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener
    public void onReceiveConnectEvent(WsConnectState state) {
        ConnectionState connectionState;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(state, "state");
        ConnectEvent connectEvent = state.getConnectEvent();
        if (connectEvent != null && (connectionState = connectEvent.connectionState) != null && (numValueOf = Integer.valueOf(connectionState.getTypeValue())) != null) {
            c = g.get(numValueOf);
        }
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
    public final void onReceiveMsg(final WsDataHolder data) {
        final String str;
        Intrinsics.checkNotNullParameter(data, "data");
        WsChannelMsg wsChannelMsg = data.getWsChannelMsg();
        Map mapLIZ = LIZ(data.getWsChannelMsg().getMsgHeaders());
        if (mapLIZ == null || (str = (String) ((LinkedHashMap) mapLIZ).get("sequence_id")) == null) {
            str = "";
        }
        if (XrtcAppEnvUtils.LIZ() && f) {
            return;
        }
        f = true;
        if (CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(XRtcWsPSM.LIZJ), Integer.valueOf(OpWsPSM.LIZJ), Integer.valueOf(ChatRoomWsPSM.LIZJ), Integer.valueOf(d.LIZ)}).contains(Integer.valueOf(wsChannelMsg.getService()))) {
            XrtcSdkProxy.LJFF(InitScene.WS_MSG, 2, null, new InterfaceC1302190jsk() { // from class: X.0xTp
                @Override // X.InterfaceC1302190jsk
                public final void onSuccess() {
                    XRtcWsObserver xRtcWsObserver = XRtcWsObserver.a;
                    XRtcWsObserver.f = false;
                    String strValueOf = String.valueOf(data.getWsChannelMsg().getSeqId());
                    Long lValueOf = Long.valueOf(data.getWsChannelMsg().getLogId());
                    int service = data.getWsChannelMsg().getService();
                    int method = data.getWsChannelMsg().getMethod();
                    byte[] payload = data.getWsChannelMsg().getPayload();
                    String payloadType = data.getWsChannelMsg().getPayloadType();
                    String payloadEncoding = data.getWsChannelMsg().getPayloadEncoding();
                    XRtcWsObserver xRtcWsObserver2 = XRtcWsObserver.a;
                    C1822760xQN c1822760xQN = new C1822760xQN(strValueOf, lValueOf, service, method, payload, payloadType, payloadEncoding, XRtcWsObserver.LIZ(data.getWsChannelMsg().getMsgHeaders()), str);
                    IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
                    if (iXrtcSdkServiceLJ != null) {
                        iXrtcSdkServiceLJ.LJJIJIL(c1822760xQN);
                    }
                }

                @Override // X.InterfaceC1302190jsk
                public final void onFailed(int i) {
                    XRtcWsObserver xRtcWsObserver = XRtcWsObserver.a;
                    XRtcWsObserver.f = false;
                }
            }, false, 20);
        }
    }

    public final synchronized void LIZIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (e) {
            return;
        }
        if (PlatformAbility.LIZIZ.getAccount().LJI()) {
            return;
        }
        e = true;
        LIZJ(enterFrom);
        WsChannelBridgeService wsChannelBridgeService = WsServiceManager.INSTANCE.getWsChannelBridgeService();
        Iterator<XRtcWsPSM.Method> it = XRtcWsPSM.LIZ.iterator();
        while (it.hasNext()) {
            wsChannelBridgeService.registerDataReceiveListenerForTargetData(new PsmIdentifier(XRtcWsPSM.LIZJ, it.next().getVALUE()), this);
        }
        Iterator<OpWsPSM.Method> it2 = OpWsPSM.LIZ.iterator();
        while (it2.hasNext()) {
            wsChannelBridgeService.registerDataReceiveListenerForTargetData(new PsmIdentifier(OpWsPSM.LIZJ, it2.next().getVALUE()), this);
        }
        Iterator<ChatRoomWsPSM.Method> it3 = ChatRoomWsPSM.LIZ.iterator();
        while (it3.hasNext()) {
            wsChannelBridgeService.registerDataReceiveListenerForTargetData(new PsmIdentifier(ChatRoomWsPSM.LIZJ, it3.next().getVALUE()), this);
        }
        Set<XRtcWsPSM.Method> set = XRtcWsPSM.LIZ;
        Iterator it4 = ((Set) XRtcWsPSM.LIZIZ.getValue()).iterator();
        while (it4.hasNext()) {
            wsChannelBridgeService.registerDataReceiveListenerForTargetData(new PsmIdentifier(XRtcWsPSM.LIZJ, ((XRtcWsPSM.Method) it4.next()).getVALUE()), this);
        }
        Iterator<Integer> it5 = d.LIZIZ.iterator();
        while (it5.hasNext()) {
            wsChannelBridgeService.registerDataReceiveListenerForTargetData(new PsmIdentifier(d.LIZ, it5.next().intValue()), this);
        }
        wsChannelBridgeService.registerConnectStateListener(this);
    }
}
