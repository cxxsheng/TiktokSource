package com.bytedance.ies.im.core.ws;

import X.C1354600lFH;
import X.C20437814rN;
import X.C20437914rO;
import X.InterfaceC1488705lS;
import X.InterfaceC20352914dg;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.WsDependImpl;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class WsBridge implements InterfaceC20352914dg, InterfaceC1488705lS {
    public static final WsBridge a;
    public static final Lazy b;

    public final CopyOnWriteArraySet<InterfaceC20352914dg> LIZJ() {
        return (CopyOnWriteArraySet) b.getValue();
    }

    public final boolean LIZLLL() {
        C20437814rN.LJII();
        return WsDependImpl.a.LIZLLL();
    }

    static {
        WsBridge wsBridge = new WsBridge();
        a = wsBridge;
        b = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(61));
        C20437814rN.LJII();
        WsDependImpl.a.LJFF(wsBridge);
    }

    public final void LIZ() {
        C20437814rN.LIZLLL();
        C20437914rO.LIZ.LIZJ("WsBridge", "connectWs");
        C20437814rN.LJII();
        WsDependImpl.a.LIZIZ();
    }

    public final void LIZIZ() {
        C20437814rN.LIZLLL();
        C20437914rO.LIZ.LIZJ("WsBridge", "connectWs");
        C20437814rN.LJII();
        WsDependImpl.a.LIZJ();
    }

    public final void LJFF(InterfaceC20352914dg bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        LIZJ().add(bridge);
    }

    public final void LJI(WsChannelMsg wsChannelMsg) {
        Intrinsics.checkNotNullParameter(wsChannelMsg, "wsChannelMsg");
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendMsg: ");
        sb.append(wsChannelMsg.getService());
        sb.append(", ");
        sb.append(wsChannelMsg.getMethod());
        c20437914rO.LIZ("WsBridge", StringBuilderCache.release(sb));
        C20437814rN.LJII();
        WsDependImpl.a.LJI(wsChannelMsg);
    }

    @Override // X.InterfaceC20352914dg
    public final void LJIIJJI(C1354600lFH stateInfo) {
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStateChanged: ");
        sb.append(stateInfo);
        c20437914rO.LIZJ("WsBridge", StringBuilderCache.release(sb));
        Iterator<InterfaceC20352914dg> it = LIZJ().iterator();
        while (it.hasNext()) {
            it.next().LJIIJJI(stateInfo);
        }
    }

    @Override // X.InterfaceC20352914dg
    public void onLogConnectEvent(String str) {
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLogConnectEvent: ");
        sb.append(str);
        c20437914rO.LIZJ("WsBridge", StringBuilderCache.release(sb));
        Iterator<InterfaceC20352914dg> it = LIZJ().iterator();
        while (it.hasNext()) {
            it.next().onLogConnectEvent(str);
        }
    }

    @Override // X.InterfaceC20352914dg
    public final void LJ(WsChannelMsg channelMsg, TraceStruct traceParam) {
        Intrinsics.checkNotNullParameter(channelMsg, "channelMsg");
        Intrinsics.checkNotNullParameter(traceParam, "traceParam");
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceivedMsg: ");
        sb.append(channelMsg.getService());
        sb.append(", ");
        sb.append(channelMsg.getMethod());
        c20437914rO.LIZ("WsBridge", StringBuilderCache.release(sb));
        Iterator<InterfaceC20352914dg> it = LIZJ().iterator();
        while (it.hasNext()) {
            it.next().LJ(channelMsg, traceParam);
        }
    }
}
