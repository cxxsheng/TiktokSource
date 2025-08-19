package com.bytedance.android.livesdkapi.depend.model.live.pay;

import X.C0A2Z;
import X.C0AGF;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TicketPriceInfo__ProtoDecoder implements IProtoDecoder<TicketPriceInfo> {
    public static final C0AGF Companion;
    public static final InterfaceC21248117ym<TicketPriceInfo> META;
    public static final InterfaceC21252217zR meta_amount;
    public static final InterfaceC21252217zR meta_currency;
    public static final InterfaceC21252217zR meta_full_price;
    public static final InterfaceC21252217zR meta_pay_type;
    public static final InterfaceC21252217zR meta_pos;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AGF c0agf = new C0AGF();
        Companion = c0agf;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("full_price", 5, c260390A2g, null);
        meta_full_price = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("amount", 1, c260390A2g, null);
        meta_amount = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("currency", 2, c260390A2g, null);
        meta_currency = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("pos", 3, C0A2Z.LIZJ, null);
        meta_pos = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("pay_type", 4, new C1607280rop(C260330A2a.LIZJ), null);
        meta_pay_type = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk3, c21247917yk5, c21247917yk};
        TicketPriceInfo__ProtoDecoder$Companion$META$1 ticketPriceInfo__ProtoDecoder$Companion$META$1 = new TicketPriceInfo__ProtoDecoder$Companion$META$1(c0agf);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.PriceInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(TicketPriceInfo.class, c21247617yh, arrayList, ticketPriceInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TicketPriceInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AGF.LIZ(flexDataNode);
    }
}
