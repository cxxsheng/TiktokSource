package com.bytedance.android.livesdkapi.depend.model.live.pay;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C262900ABx;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TicketData__ProtoDecoder implements IProtoDecoder<TicketData> {
    public static final C262900ABx Companion;
    public static final InterfaceC21248117ym<TicketData> META;
    public static final InterfaceC21252217zR meta_cover;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_final_price_info;
    public static final InterfaceC21252217zR meta_last_duration;
    public static final InterfaceC21252217zR meta_paid_conversion_jump_url;
    public static final InterfaceC21252217zR meta_parent_ticket_session_id;
    public static final InterfaceC21252217zR meta_parent_ticket_session_id_str;
    public static final InterfaceC21252217zR meta_prepay_cashier_jump_url;
    public static final InterfaceC21252217zR meta_price;
    public static final InterfaceC21252217zR meta_price_info;
    public static final InterfaceC21252217zR meta_release_time;
    public static final InterfaceC21252217zR meta_sell_status;
    public static final InterfaceC21252217zR meta_sku_details;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_subscribe_member_mark;
    public static final InterfaceC21252217zR meta_tags;
    public static final InterfaceC21252217zR meta_ticket_anchor_id;
    public static final InterfaceC21252217zR meta_ticket_anchor_open_id;
    public static final InterfaceC21252217zR meta_ticket_category;
    public static final InterfaceC21252217zR meta_ticket_explanation_card_jump_url;
    public static final InterfaceC21252217zR meta_ticket_explanation_card_status;
    public static final InterfaceC21252217zR meta_ticket_panel_jump_url;
    public static final InterfaceC21252217zR meta_ticket_panel_nine_jump_url;
    public static final InterfaceC21252217zR meta_ticket_panel_six_jump_url;
    public static final InterfaceC21252217zR meta_ticket_session_id;
    public static final InterfaceC21252217zR meta_title;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262900ABx c262900ABx = new C262900ABx();
        Companion = c262900ABx;
        C21247917yk c21247917yk = new C21247917yk("final_price_info", 59, new C21247617yh("webcast.data.TicketData.PaidLivePriceInfoV2"), AFLambdaS301S0000000_5.get$arr$(3152));
        meta_final_price_info = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("paid_conversion_jump_url", 44, c260390A2g, null);
        meta_paid_conversion_jump_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("prepay_cashier_jump_url", 63, c260390A2g, null);
        meta_prepay_cashier_jump_url = c21247917yk3;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("ticket_category", 62, c260330A2a, null);
        meta_ticket_category = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("last_duration", 43, c260330A2a, null);
        meta_last_duration = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("parent_ticket_session_id_str", 61, c260390A2g, null);
        meta_parent_ticket_session_id_str = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("tags", 6, new C1607280rop(c260390A2g), null);
        meta_tags = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("ticket_panel_six_jump_url", 45, c260390A2g, null);
        meta_ticket_panel_six_jump_url = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("status", 27, c260330A2a, null);
        meta_status = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("sell_status", 10, c260330A2a, null);
        meta_sell_status = c21247917yk10;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk11 = new C21247917yk("parent_ticket_session_id", 60, c0a2z, null);
        meta_parent_ticket_session_id = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("release_time", 41, c260390A2g, null);
        meta_release_time = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("ticket_panel_nine_jump_url", 46, c260390A2g, null);
        meta_ticket_panel_nine_jump_url = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("price", 4, c260390A2g, null);
        meta_price = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("ticket_explanation_card_jump_url", 7, c260390A2g, null);
        meta_ticket_explanation_card_jump_url = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("price_info", 55, new C1607300ror(c0a2z, new C21247617yh("webcast.data.TicketData.PaidLivePriceInfoV2")), AFLambdaS301S0000000_5.get$arr$(3153));
        meta_price_info = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
        meta_title = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk(MiPushMessage.KEY_EXTRA, 57, c260390A2g, null);
        meta_extra = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("ticket_session_id", 1, c0a2z, null);
        meta_ticket_session_id = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("subscribe_member_mark", 64, new C21247617yh("webcast.data.SubscribeMemberMark"), AFLambdaS301S0000000_5.get$arr$(3155));
        meta_subscribe_member_mark = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("cover", 47, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3151));
        meta_cover = c21247917yk21;
        C21247917yk c21247917yk22 = new C21247917yk("sku_details", 58, new C1607280rop(new C21247617yh("webcast.data.TicketData.TicketSkuDetail")), AFLambdaS301S0000000_5.get$arr$(3154));
        meta_sku_details = c21247917yk22;
        C21247917yk c21247917yk23 = new C21247917yk("ticket_anchor_open_id", 5000, c260390A2g, null);
        meta_ticket_anchor_open_id = c21247917yk23;
        C21247917yk c21247917yk24 = new C21247917yk("ticket_panel_jump_url", 8, c260390A2g, null);
        meta_ticket_panel_jump_url = c21247917yk24;
        C21247917yk c21247917yk25 = new C21247917yk("ticket_anchor_id", 56, c0a2z, null);
        meta_ticket_anchor_id = c21247917yk25;
        C21247917yk c21247917yk26 = new C21247917yk("ticket_explanation_card_status", 42, c260330A2a, null);
        meta_ticket_explanation_card_status = c21247917yk26;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk19, c21247917yk26, c21247917yk2, c21247917yk6, c21247917yk20, c21247917yk17, c21247917yk13, c21247917yk24, c21247917yk21, c21247917yk8, c21247917yk11, c21247917yk14, c21247917yk18, c21247917yk5, c21247917yk12, c21247917yk16, c21247917yk23, c21247917yk4, c21247917yk, c21247917yk25, c21247917yk3, c21247917yk10, c21247917yk7, c21247917yk15, c21247917yk22, c21247917yk9};
        TicketData__ProtoDecoder$Companion$META$1 ticketData__ProtoDecoder$Companion$META$1 = new TicketData__ProtoDecoder$Companion$META$1(c262900ABx);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TicketData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 26);
        META = new C21247817yj(TicketData.class, c21247617yh, arrayList, arrayList2, ticketData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TicketData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262900ABx.LIZ(flexDataNode);
    }
}
