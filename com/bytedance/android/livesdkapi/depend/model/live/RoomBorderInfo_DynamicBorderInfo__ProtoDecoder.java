package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C263730AFc;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdkapi.depend.model.live.RoomBorderInfo;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomBorderInfo_DynamicBorderInfo__ProtoDecoder implements IProtoDecoder<RoomBorderInfo.DynamicBorderInfo> {
    public static final C263730AFc Companion;
    public static final InterfaceC21248117ym<RoomBorderInfo.DynamicBorderInfo> META;
    public static final InterfaceC21252217zR meta_id;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C263730AFc c263730AFc = new C263730AFc();
        Companion = c263730AFc;
        C21247917yk c21247917yk = new C21247917yk("id", 1, C0A2Z.LIZJ, null);
        meta_id = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        RoomBorderInfo_DynamicBorderInfo__ProtoDecoder$Companion$META$1 roomBorderInfo_DynamicBorderInfo__ProtoDecoder$Companion$META$1 = new RoomBorderInfo_DynamicBorderInfo__ProtoDecoder$Companion$META$1(c263730AFc);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.DynamicBorderInfo");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(RoomBorderInfo.DynamicBorderInfo.class, c21247617yh, arrayList, roomBorderInfo_DynamicBorderInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomBorderInfo.DynamicBorderInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C263730AFc.LIZ(flexDataNode);
    }
}
