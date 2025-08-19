package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AGS;
import X.C0AGT;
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
public final class RoomUserAttr__ProtoDecoder implements IProtoDecoder<C0AGT> {
    public static final C0AGS Companion;
    public static final InterfaceC21248117ym<C0AGT> META;
    public static final InterfaceC21252217zR meta_admin_flag;
    public static final InterfaceC21252217zR meta_rank;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_room_id_str;
    public static final InterfaceC21252217zR meta_silence_flag;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AGS c0ags = new C0AGS();
        Companion = c0ags;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("rank", 5, c0a2z, null);
        meta_rank = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("room_id_str", 2, C260390A2g.LIZJ, null);
        meta_room_id_str = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("room_id", 1, c0a2z, null);
        meta_room_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("silence_flag", 3, c0a2z, null);
        meta_silence_flag = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("admin_flag", 4, c0a2z, null);
        meta_admin_flag = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk2, c21247917yk, c21247917yk4};
        RoomUserAttr__ProtoDecoder$Companion$META$1 roomUserAttr__ProtoDecoder$Companion$META$1 = new RoomUserAttr__ProtoDecoder$Companion$META$1(c0ags);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomUserAttr");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C0AGT.class, c21247617yh, arrayList, roomUserAttr__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AGT decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AGS.LIZ(flexDataNode);
    }
}
