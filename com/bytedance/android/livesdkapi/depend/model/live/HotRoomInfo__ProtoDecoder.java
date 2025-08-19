package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A1I;
import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class HotRoomInfo__ProtoDecoder implements IProtoDecoder<HotRoomInfo> {
    public static final C0A1I Companion;
    public static final InterfaceC21248117ym<HotRoomInfo> META;
    public static final InterfaceC21252217zR meta_BitMap;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0A1I c0a1i = new C0A1I();
        Companion = c0a1i;
        C21247917yk c21247917yk = new C21247917yk("BitMap", 1, C0A2Z.LIZJ, null);
        meta_BitMap = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        HotRoomInfo__ProtoDecoder$Companion$META$1 hotRoomInfo__ProtoDecoder$Companion$META$1 = new HotRoomInfo__ProtoDecoder$Companion$META$1(c0a1i);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.HotRoomInfo");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(HotRoomInfo.class, c21247617yh, arrayList, hotRoomInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public HotRoomInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A1I.LIZ(flexDataNode);
    }
}
