package com.bytedance.android.livesdkapi.depend.model.live.pay;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C262880ABv;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TicketData_TicketSkuDetail__ProtoDecoder implements IProtoDecoder<TicketData.TicketSkuDetail> {
    public static final C262880ABv Companion;
    public static final InterfaceC21248117ym<TicketData.TicketSkuDetail> META;
    public static final InterfaceC21252217zR meta_closing_sell_time;
    public static final InterfaceC21252217zR meta_dou_price_info;
    public static final InterfaceC21252217zR meta_price_info;
    public static final InterfaceC21252217zR meta_sell_status;
    public static final InterfaceC21252217zR meta_sku_id;
    public static final InterfaceC21252217zR meta_start_sell_time;
    public static final InterfaceC21252217zR meta_ticket_name;
    public static final InterfaceC21252217zR meta_ticket_type;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262880ABv c262880ABv = new C262880ABv();
        Companion = c262880ABv;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("sell_status", 5, c260330A2a, null);
        meta_sell_status = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("start_sell_time", 3, c0a2z, null);
        meta_start_sell_time = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("dou_price_info", 7, new C21247617yh("webcast.data.TicketData.PaidLivePriceInfoV2"), AFLambdaS301S0000000_5.get$arr$(3149));
        meta_dou_price_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("ticket_type", 1, c260330A2a, null);
        meta_ticket_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("price_info", 6, new C21247617yh("webcast.data.TicketData.PaidLivePriceInfoV2"), AFLambdaS301S0000000_5.get$arr$(3150));
        meta_price_info = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("ticket_name", 2, C260390A2g.LIZJ, null);
        meta_ticket_name = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("closing_sell_time", 4, c0a2z, null);
        meta_closing_sell_time = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("sku_id", 8, c0a2z, null);
        meta_sku_id = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk6, c21247917yk2, c21247917yk7, c21247917yk8, c21247917yk, c21247917yk3};
        TicketData_TicketSkuDetail__ProtoDecoder$Companion$META$1 ticketData_TicketSkuDetail__ProtoDecoder$Companion$META$1 = new TicketData_TicketSkuDetail__ProtoDecoder$Companion$META$1(c262880ABv);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TicketData.TicketSkuDetail");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(TicketData.TicketSkuDetail.class, c21247617yh, arrayList, arrayList2, ticketData_TicketSkuDetail__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TicketData.TicketSkuDetail decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262880ABv.LIZ(flexDataNode);
    }
}
