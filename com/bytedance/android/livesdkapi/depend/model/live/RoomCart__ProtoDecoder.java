package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AFZ;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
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
public final class RoomCart__ProtoDecoder implements IProtoDecoder<RoomCart> {
    public static final C0AFZ Companion;
    public static final InterfaceC21248117ym<RoomCart> META;
    public static final InterfaceC21252217zR meta_cart_icon;
    public static final InterfaceC21252217zR meta_contain_cart;
    public static final InterfaceC21252217zR meta_flash_total;
    public static final InterfaceC21252217zR meta_global_custom_icons;
    public static final InterfaceC21252217zR meta_horizontal;
    public static final InterfaceC21252217zR meta_show_cart;
    public static final InterfaceC21252217zR meta_total;
    public static final InterfaceC21252217zR meta_vertical;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AFZ c0afz = new C0AFZ();
        Companion = c0afz;
        C21247917yk c21247917yk = new C21247917yk("horizontal", 7, new C21247617yh("webcast.data.CartHorizontal"), AFLambdaS301S0000000_5.get$arr$(2666));
        meta_horizontal = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("contain_cart", 1, C260360A2d.LIZJ, null);
        meta_contain_cart = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("flash_total", 3, c0a2z, null);
        meta_flash_total = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("cart_icon", 4, C260390A2g.LIZJ, null);
        meta_cart_icon = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("global_custom_icons", 8, new C21247617yh("webcast.data.GlobalCustomIcons"), AFLambdaS301S0000000_5.get$arr$(2665));
        meta_global_custom_icons = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("total", 2, c0a2z, null);
        meta_total = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("show_cart", 5, C260330A2a.LIZJ, null);
        meta_show_cart = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("vertical", 6, new C21247617yh("webcast.data.CartVertical"), AFLambdaS301S0000000_5.get$arr$(2667));
        meta_vertical = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk6, c21247917yk4, c21247917yk5, c21247917yk7, c21247917yk8, c21247917yk3};
        RoomCart__ProtoDecoder$Companion$META$1 roomCart__ProtoDecoder$Companion$META$1 = new RoomCart__ProtoDecoder$Companion$META$1(c0afz);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomCart");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(RoomCart.class, c21247617yh, arrayList, arrayList2, roomCart__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomCart decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AFZ.LIZ(flexDataNode);
    }
}
