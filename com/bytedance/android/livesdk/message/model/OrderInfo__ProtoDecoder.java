package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C0ATD;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class OrderInfo__ProtoDecoder implements IProtoDecoder<OrderInfo> {
    public static final C0ATD Companion;
    public static final InterfaceC21248117ym<OrderInfo> META;
    public static final InterfaceC21252217zR meta_has_added;
    public static final InterfaceC21252217zR meta_order_count;
    public static final InterfaceC21252217zR meta_score;
    public static final InterfaceC21252217zR meta_top_user;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_top_user$_anonymous_() {
        InteractiveSongUserInfo.Companion.getClass();
        return InteractiveSongUserInfo.META;
    }

    static {
        C0ATD c0atd = new C0ATD();
        Companion = c0atd;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("order_count", 3, c0a2z, null);
        meta_order_count = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("score", 2, c0a2z, null);
        meta_score = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("has_added", 4, C260360A2d.LIZJ, null);
        meta_has_added = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("top_user", 1, new C21247617yh("webcast.data.KtvSongStruct.UserInfo"), new AObjectS15S0000000_5(278));
        meta_top_user = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3, c21247917yk4};
        OrderInfo__ProtoDecoder$Companion$META$1 orderInfo__ProtoDecoder$Companion$META$1 = new OrderInfo__ProtoDecoder$Companion$META$1(c0atd);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.KtvSongStruct.OrderInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(OrderInfo.class, c21247617yh, arrayList, arrayList2, orderInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public OrderInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ATD.LIZ(flexDataNode);
    }
}
