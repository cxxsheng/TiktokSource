package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2479109go;
import X.C2479209gp;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class WGameXStatusUpdateMessage__ProtoDecoder implements IProtoDecoder<C2479209gp> {
    public static final C2479109go Companion;
    public static final InterfaceC21248117ym<C2479209gp> META;
    public static final InterfaceC21252217zR meta_anchor_id;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_config_extra;
    public static final InterfaceC21252217zR meta_event_time;
    public static final InterfaceC21252217zR meta_game_id;
    public static final InterfaceC21252217zR meta_game_kind;
    public static final InterfaceC21252217zR meta_play_kind;
    public static final InterfaceC21252217zR meta_present_msg_type;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_round_id;
    public static final InterfaceC21252217zR meta_switch_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2479109go c2479109go = new C2479109go();
        Companion = c2479109go;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("anchor_id", 2, c0a2z, null);
        meta_anchor_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("room_id", 3, c0a2z, null);
        meta_room_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("game_id", 5, c0a2z, null);
        meta_game_id = c21247917yk3;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("game_kind", 4, c260330A2a, null);
        meta_game_kind = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("round_id", 6, c0a2z, null);
        meta_round_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("event_time", 7, c260330A2a, null);
        meta_event_time = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("present_msg_type", 8, c260330A2a, null);
        meta_present_msg_type = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("config_extra", 9, C260390A2g.LIZJ, null);
        meta_config_extra = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("play_kind", 10, c0a2z, null);
        meta_play_kind = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("switch_id", 11, c0a2z, null);
        meta_switch_id = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2302));
        meta_common = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk5, c21247917yk8, c21247917yk, c21247917yk11, c21247917yk7, c21247917yk4, c21247917yk10, c21247917yk9, c21247917yk6, c21247917yk3};
        WGameXStatusUpdateMessage__ProtoDecoder$Companion$META$1 wGameXStatusUpdateMessage__ProtoDecoder$Companion$META$1 = new WGameXStatusUpdateMessage__ProtoDecoder$Companion$META$1(c2479109go);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GameStatusUpdateMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247717yi(C2479209gp.class, c21247617yh, arrayList, wGameXStatusUpdateMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2479209gp decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2479109go.LIZ(flexDataNode);
    }
}
