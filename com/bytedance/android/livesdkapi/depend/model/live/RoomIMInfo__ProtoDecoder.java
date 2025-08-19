package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AKZ;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomIMInfo__ProtoDecoder implements IProtoDecoder<RoomIMInfo> {
    public static final C0AKZ Companion;
    public static final InterfaceC21248117ym<RoomIMInfo> META;
    public static final InterfaceC21252217zR meta_hide_gift_message;
    public static final InterfaceC21252217zR meta_room_tag;
    public static final InterfaceC21252217zR meta_welcome_messages;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0AKZ c0akz = new C0AKZ();
        Companion = c0akz;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("hide_gift_message", 3, c260390A2g, null);
        meta_hide_gift_message = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("room_tag", 2, c260390A2g, null);
        meta_room_tag = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("welcome_messages", 1, new C1607280rop(c260390A2g), null);
        meta_welcome_messages = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        RoomIMInfo__ProtoDecoder$Companion$META$1 roomIMInfo__ProtoDecoder$Companion$META$1 = new RoomIMInfo__ProtoDecoder$Companion$META$1(c0akz);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomIMInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(RoomIMInfo.class, c21247617yh, arrayList, roomIMInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomIMInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AKZ.LIZ(flexDataNode);
    }
}
