package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AFW;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdkapi.depend.model.live.RoomCart;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomCart_RoomCartStateHorizontal__ProtoDecoder implements IProtoDecoder<RoomCart.RoomCartStateHorizontal> {
    public static final C0AFW Companion;
    public static final InterfaceC21248117ym<RoomCart.RoomCartStateHorizontal> META;
    public static final InterfaceC21252217zR meta_allow_show_cart;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AFW c0afw = new C0AFW();
        Companion = c0afw;
        C21247917yk c21247917yk = new C21247917yk("allow_show_cart", 1, C260360A2d.LIZJ, null);
        meta_allow_show_cart = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        RoomCart_RoomCartStateHorizontal__ProtoDecoder$Companion$META$1 roomCart_RoomCartStateHorizontal__ProtoDecoder$Companion$META$1 = new RoomCart_RoomCartStateHorizontal__ProtoDecoder$Companion$META$1(c0afw);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CartHorizontal");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(RoomCart.RoomCartStateHorizontal.class, c21247617yh, arrayList, roomCart_RoomCartStateHorizontal__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomCart.RoomCartStateHorizontal decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AFW.LIZ(flexDataNode);
    }
}
