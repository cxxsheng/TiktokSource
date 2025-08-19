package com.ss.android.ugc.aweme.im.sdk.iescore.depend;

import X.C11KM;
import X.C1354600lFH;
import X.C1754270vdu;
import X.C1DF5;
import X.InterfaceC1488705lS;
import X.InterfaceC1827610xYC;
import X.InterfaceC20352914dg;
import com.bytedance.common.wschannel.event.ConnectEvent;
import com.bytedance.common.wschannel.event.ConnectionState;
import com.bytedance.common.wschannel.model.NewMsgTimeHolder;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.im.core.model.ReceiveMsgTraceConstants;
import com.bytedance.im.core.model.TraceStruct;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.utils.BoeUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class WsDependImpl implements InterfaceC1488705lS, C11KM, InterfaceC1827610xYC {
    public static final WsDependImpl a;
    public static final Lazy b;
    public static C1354600lFH c;

    public final void LIZIZ() {
        C1754270vdu.LIZ().getProxy().connectWS();
    }

    public final void LIZJ() {
        PlatformAbility.LIZIZ.getFrontier().closeMessageWS();
    }

    public final boolean LIZLLL() {
        C1354600lFH c1354600lFH = c;
        if (c1354600lFH != null) {
            Intrinsics.checkNotNull(c1354600lFH);
            if (c1354600lFH.LIZ == ConnectionState.CONNECTED) {
                return true;
            }
            return false;
        }
        return false;
    }

    static {
        WsDependImpl wsDependImpl = new WsDependImpl();
        a = wsDependImpl;
        b = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(410));
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getFrontier().LJ(1015, wsDependImpl);
        platformAbility.getFrontier().LJ(5, wsDependImpl);
        platformAbility.getFrontier().LJ(20364, wsDependImpl);
        if (BoeUtils.inst().isEnableBoe()) {
            platformAbility.getFrontier().LJ(16778067, wsDependImpl);
        } else {
            platformAbility.getFrontier().LJ(33554542, wsDependImpl);
        }
        platformAbility.getFrontier().LJ(33554856, wsDependImpl);
        platformAbility.getFrontier().LIZLLL(wsDependImpl);
    }

    public final void LJ(String str) {
        Iterator it = ((CopyOnWriteArraySet) b.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC20352914dg) it.next()).onLogConnectEvent(str);
        }
    }

    public final void LJFF(InterfaceC20352914dg bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        ((CopyOnWriteArraySet) b.getValue()).add(bridge);
    }

    public final void LJII(InterfaceC20352914dg bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        ((CopyOnWriteArraySet) b.getValue()).remove(bridge);
    }

    public final void LJI(WsChannelMsg wsChannelMsg) {
        Intrinsics.checkNotNullParameter(wsChannelMsg, "wsChannelMsg");
        PlatformAbility.LIZIZ.getFrontier().getLastConnectedUrl();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<WsChannelMsg.MsgHeader> msgHeaders = wsChannelMsg.getMsgHeaders();
        if (msgHeaders != null) {
            for (WsChannelMsg.MsgHeader msgHeader : msgHeaders) {
                linkedHashMap.put(msgHeader.getKey(), msgHeader.getValue());
            }
        }
        PlatformAbility.LIZIZ.getFrontier().sendMsgAsync(new C1DF5(wsChannelMsg.getService(), wsChannelMsg.getSeqId(), wsChannelMsg.getMethod(), wsChannelMsg.getPayload(), wsChannelMsg.getPayloadType(), wsChannelMsg.getPayloadEncoding(), linkedHashMap));
    }

    @Override // X.C11KM
    public void onReceiveConnectEvent(Object obj, JSONObject jSONObject) {
        ConnectEvent connectEvent = (ConnectEvent) obj;
        if (connectEvent != null) {
            ConnectionState connectionState = connectEvent.connectionState;
            Intrinsics.checkNotNullExpressionValue(connectionState, "connectionState");
            c = new C1354600lFH(connectionState, PlatformAbility.LIZIZ.getFrontier().getLastConnectedUrl());
            Iterator it = ((CopyOnWriteArraySet) b.getValue()).iterator();
            while (it.hasNext()) {
                InterfaceC20352914dg interfaceC20352914dg = (InterfaceC20352914dg) it.next();
                C1354600lFH c1354600lFH = c;
                Intrinsics.checkNotNull(c1354600lFH);
                interfaceC20352914dg.LJIIJJI(c1354600lFH);
            }
        }
    }

    @Override // X.InterfaceC1827610xYC
    public final void LIZ(long j, long j2, WsChannelMsg wsChannelMsg) {
        Intrinsics.checkNotNullParameter(wsChannelMsg, "wsChannelMsg");
        TraceStruct traceStruct = TraceStruct.getInstance();
        NewMsgTimeHolder newMsgTimeHolder = wsChannelMsg.getNewMsgTimeHolder();
        int i = ReceiveMsgTraceConstants.LIZ;
        traceStruct.LIZ(-1000, newMsgTimeHolder.receiveRawDataTs);
        traceStruct.LIZ(ReceiveMsgTraceConstants.LIZ, newMsgTimeHolder.startDecodeTs);
        traceStruct.LIZ(ReceiveMsgTraceConstants.LIZIZ, newMsgTimeHolder.endDecodeTs);
        traceStruct.LIZ(ReceiveMsgTraceConstants.LIZJ, j2);
        traceStruct.LIZ(ReceiveMsgTraceConstants.LIZLLL, j);
        Iterator it = ((CopyOnWriteArraySet) b.getValue()).iterator();
        while (it.hasNext()) {
            InterfaceC20352914dg interfaceC20352914dg = (InterfaceC20352914dg) it.next();
            Intrinsics.checkNotNull(traceStruct);
            interfaceC20352914dg.LJ(wsChannelMsg, traceStruct);
        }
    }
}
