package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AFX;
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
public final class RoomCart_RoomCartStateVertical__ProtoDecoder implements IProtoDecoder<RoomCart.RoomCartStateVertical> {
    public static final C0AFX Companion;
    public static final InterfaceC21248117ym<RoomCart.RoomCartStateVertical> META;
    public static final InterfaceC21252217zR meta_allow_show_cart;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AFX c0afx = new C0AFX();
        Companion = c0afx;
        C21247917yk c21247917yk = new C21247917yk("allow_show_cart", 1, C260360A2d.LIZJ, null);
        meta_allow_show_cart = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        RoomCart_RoomCartStateVertical__ProtoDecoder$Companion$META$1 roomCart_RoomCartStateVertical__ProtoDecoder$Companion$META$1 = new RoomCart_RoomCartStateVertical__ProtoDecoder$Companion$META$1(c0afx);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CartVertical");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(RoomCart.RoomCartStateVertical.class, c21247617yh, arrayList, roomCart_RoomCartStateVertical__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomCart.RoomCartStateVertical decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AFX.LIZ(flexDataNode);
    }
}
