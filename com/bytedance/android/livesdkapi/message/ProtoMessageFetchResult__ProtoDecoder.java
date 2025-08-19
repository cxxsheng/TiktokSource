package com.bytedance.android.livesdkapi.message;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C265800ANb;
import X.C265810ANc;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ProtoMessageFetchResult__ProtoDecoder implements IProtoDecoder<C265810ANc> {
    public static final C265800ANb Companion;
    public static final InterfaceC21248117ym<C265810ANc> META;
    public static final InterfaceC21252217zR meta_cursor;
    public static final InterfaceC21252217zR meta_fetch_interval;
    public static final InterfaceC21252217zR meta_fetch_type;
    public static final InterfaceC21252217zR meta_heartbeat_duration;
    public static final InterfaceC21252217zR meta_internal_ext;
    public static final InterfaceC21252217zR meta_messages;
    public static final InterfaceC21252217zR meta_need_ack;
    public static final InterfaceC21252217zR meta_now;
    public static final InterfaceC21252217zR meta_push_server;
    public static final InterfaceC21252217zR meta_route_params;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265800ANb c265800ANb = new C265800ANb();
        Companion = c265800ANb;
        C21247917yk c21247917yk = new C21247917yk("messages", 1, new C1607280rop(new C21247617yh("webcast.im.Message")), AFLambdaS301S0000000_5.get$arr$(3179));
        meta_messages = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("cursor", 2, c260390A2g, null);
        meta_cursor = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("fetch_interval", 3, c0a2z, null);
        meta_fetch_interval = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("now", 4, c0a2z, null);
        meta_now = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("internal_ext", 5, c260390A2g, null);
        meta_internal_ext = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("fetch_type", 6, C260330A2a.LIZJ, null);
        meta_fetch_type = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("route_params", 7, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_route_params = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("heartbeat_duration", 8, c0a2z, null);
        meta_heartbeat_duration = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("need_ack", 9, C260360A2d.LIZJ, null);
        meta_need_ack = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("push_server", 10, c260390A2g, null);
        meta_push_server = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk10, c21247917yk6, c21247917yk7, c21247917yk4, c21247917yk, c21247917yk9, c21247917yk8, c21247917yk5};
        ProtoMessageFetchResult__ProtoDecoder$Companion$META$1 protoMessageFetchResult__ProtoDecoder$Companion$META$1 = new ProtoMessageFetchResult__ProtoDecoder$Companion$META$1(c265800ANb);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.Response");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247717yi(C265810ANc.class, c21247617yh, arrayList, protoMessageFetchResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C265810ANc decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265800ANb.LIZ(flexDataNode);
    }
}
