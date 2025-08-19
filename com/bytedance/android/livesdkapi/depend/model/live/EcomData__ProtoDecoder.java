package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AFT;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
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
public final class EcomData__ProtoDecoder implements IProtoDecoder<EcomData> {
    public static final C0AFT Companion;
    public static final InterfaceC21248117ym<EcomData> META;
    public static final InterfaceC21252217zR meta_instant_type;
    public static final InterfaceC21252217zR meta_room_cart_v2;
    public static final InterfaceC21252217zR meta_route_rule;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AFT c0aft = new C0AFT();
        Companion = c0aft;
        C21247917yk c21247917yk = new C21247917yk("room_cart_v2", 5, new C21247617yh("webcast.data.RoomCartV2"), AFLambdaS301S0000000_5.get$arr$(2544));
        meta_room_cart_v2 = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("route_rule", 7, C260390A2g.LIZJ, null);
        meta_route_rule = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("instant_type", 6, C260330A2a.LIZJ, null);
        meta_instant_type = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        EcomData__ProtoDecoder$Companion$META$1 ecomData__ProtoDecoder$Companion$META$1 = new EcomData__ProtoDecoder$Companion$META$1(c0aft);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EcomData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(EcomData.class, c21247617yh, arrayList, arrayList2, ecomData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public EcomData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AFT.LIZ(flexDataNode);
    }
}
