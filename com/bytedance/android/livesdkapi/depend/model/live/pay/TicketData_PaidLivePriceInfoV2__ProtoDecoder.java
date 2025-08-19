package com.bytedance.android.livesdkapi.depend.model.live.pay;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C262890ABw;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TicketData_PaidLivePriceInfoV2__ProtoDecoder implements IProtoDecoder<TicketData.PaidLivePriceInfoV2> {
    public static final C262890ABw Companion;
    public static final InterfaceC21248117ym<TicketData.PaidLivePriceInfoV2> META;
    public static final InterfaceC21252217zR meta_amount;
    public static final InterfaceC21252217zR meta_currency;
    public static final InterfaceC21252217zR meta_pay_type;
    public static final InterfaceC21252217zR meta_pos;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262890ABw c262890ABw = new C262890ABw();
        Companion = c262890ABw;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("amount", 1, c260390A2g, null);
        meta_amount = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("currency", 2, c260390A2g, null);
        meta_currency = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("pos", 3, C0A2Z.LIZJ, null);
        meta_pos = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("pay_type", 4, new C1607280rop(C260330A2a.LIZJ), null);
        meta_pay_type = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2, c21247917yk4};
        TicketData_PaidLivePriceInfoV2__ProtoDecoder$Companion$META$1 ticketData_PaidLivePriceInfoV2__ProtoDecoder$Companion$META$1 = new TicketData_PaidLivePriceInfoV2__ProtoDecoder$Companion$META$1(c262890ABw);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TicketData.PaidLivePriceInfoV2");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(TicketData.PaidLivePriceInfoV2.class, c21247617yh, arrayList, arrayList2, ticketData_PaidLivePriceInfoV2__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TicketData.PaidLivePriceInfoV2 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262890ABw.LIZ(flexDataNode);
    }
}
