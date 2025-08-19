package com.bytedance.android.livesdkapi.depend.model.live.pay;

import X.C0AGG;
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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TicketBriefData__ProtoDecoder implements IProtoDecoder<TicketBriefData> {
    public static final C0AGG Companion;
    public static final InterfaceC21248117ym<TicketBriefData> META;
    public static final InterfaceC21252217zR meta_pay_ab_type;
    public static final InterfaceC21252217zR meta_price;
    public static final InterfaceC21252217zR meta_price_info;
    public static final InterfaceC21252217zR meta_title;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AGG c0agg = new C0AGG();
        Companion = c0agg;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("price", 4, c260390A2g, null);
        meta_price = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("pay_ab_type", 13, C260330A2a.LIZJ, null);
        meta_pay_ab_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
        meta_title = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("price_info", 10, new C21247617yh("webcast.api.room.PriceInfo"), AFLambdaS301S0000000_5.get$arr$(3148));
        meta_price_info = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk, c21247917yk3};
        TicketBriefData__ProtoDecoder$Companion$META$1 ticketBriefData__ProtoDecoder$Companion$META$1 = new TicketBriefData__ProtoDecoder$Companion$META$1(c0agg);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.TicketBriefInfoResponse.TicketBriefData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(TicketBriefData.class, c21247617yh, arrayList, ticketBriefData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TicketBriefData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AGG.LIZ(flexDataNode);
    }
}
