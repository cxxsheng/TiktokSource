package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2525609oJ;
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
public final class RoomTicketMessage__ProtoDecoder implements IProtoDecoder<RoomTicketMessage> {
    public static final C2525609oJ Companion;
    public static final InterfaceC21248117ym<RoomTicketMessage> META;
    public static final InterfaceC21252217zR meta_action_type;
    public static final InterfaceC21252217zR meta_bring_product_switch_status;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_last_duration;
    public static final InterfaceC21252217zR meta_owner_id;
    public static final InterfaceC21252217zR meta_owner_open_id;
    public static final InterfaceC21252217zR meta_product_list_tool_bar;
    public static final InterfaceC21252217zR meta_ticket_explanation_card_jump_url;
    public static final InterfaceC21252217zR meta_ticket_id;
    public static final InterfaceC21252217zR meta_ticket_panel_6_jump_url;
    public static final InterfaceC21252217zR meta_ticket_panel_9_jump_url;
    public static final InterfaceC21252217zR meta_ticket_panel_jump_url;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2525609oJ c2525609oJ = new C2525609oJ();
        Companion = c2525609oJ;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("action_type", 2, c260330A2a, null);
        meta_action_type = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("ticket_id", 4, c0a2z, null);
        meta_ticket_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("owner_id", 9, c0a2z, null);
        meta_owner_id = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("owner_open_id", 5000, c260390A2g, null);
        meta_owner_open_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("ticket_panel_jump_url", 6, c260390A2g, null);
        meta_ticket_panel_jump_url = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("ticket_panel_6_jump_url", 7, c260390A2g, null);
        meta_ticket_panel_6_jump_url = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("ticket_panel_9_jump_url", 8, c260390A2g, null);
        meta_ticket_panel_9_jump_url = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("last_duration", 3, c260330A2a, null);
        meta_last_duration = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("ticket_explanation_card_jump_url", 5, c260390A2g, null);
        meta_ticket_explanation_card_jump_url = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("product_list_tool_bar", 10, new C21247617yh("webcast.im.RoomTicketMessage.ToolBar"), AFLambdaS301S0000000_5.get$arr$(2155));
        meta_product_list_tool_bar = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("bring_product_switch_status", 11, c260330A2a, null);
        meta_bring_product_switch_status = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2154));
        meta_common = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk11, c21247917yk10, c21247917yk4, c21247917yk12, c21247917yk, c21247917yk9, c21247917yk3, c21247917yk6, c21247917yk7, c21247917yk2, c21247917yk5, c21247917yk8};
        RoomTicketMessage__ProtoDecoder$Companion$META$1 roomTicketMessage__ProtoDecoder$Companion$META$1 = new RoomTicketMessage__ProtoDecoder$Companion$META$1(c2525609oJ);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomTicketMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        META = new C21247817yj(RoomTicketMessage.class, c21247617yh, arrayList, arrayList2, roomTicketMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomTicketMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2525609oJ.LIZ(flexDataNode);
    }
}
