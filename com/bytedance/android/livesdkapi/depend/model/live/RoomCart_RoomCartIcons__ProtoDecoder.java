package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C263710AFa;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdkapi.depend.model.live.RoomCart;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomCart_RoomCartIcons__ProtoDecoder implements IProtoDecoder<RoomCart.RoomCartIcons> {
    public static final C263710AFa Companion;
    public static final InterfaceC21248117ym<RoomCart.RoomCartIcons> META;
    public static final InterfaceC21252217zR meta_animated_common_icon_url;
    public static final InterfaceC21252217zR meta_animated_icon_url;
    public static final InterfaceC21252217zR meta_static_icon_url;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C263710AFa c263710AFa = new C263710AFa();
        Companion = c263710AFa;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("animated_common_icon_url", 3, c260390A2g, null);
        meta_animated_common_icon_url = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("static_icon_url", 1, c260390A2g, null);
        meta_static_icon_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("animated_icon_url", 2, c260390A2g, null);
        meta_animated_icon_url = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        RoomCart_RoomCartIcons__ProtoDecoder$Companion$META$1 roomCart_RoomCartIcons__ProtoDecoder$Companion$META$1 = new RoomCart_RoomCartIcons__ProtoDecoder$Companion$META$1(c263710AFa);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GlobalCustomIcons");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(RoomCart.RoomCartIcons.class, c21247617yh, arrayList, roomCart_RoomCartIcons__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomCart.RoomCartIcons decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C263710AFa.LIZ(flexDataNode);
    }
}
