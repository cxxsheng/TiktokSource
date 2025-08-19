package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C263740AFd;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomBorderInfo__ProtoDecoder implements IProtoDecoder<RoomBorderInfo> {
    public static final C263740AFd Companion;
    public static final InterfaceC21248117ym<RoomBorderInfo> META;
    public static final InterfaceC21252217zR meta_border_type;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_dynamic_border;
    public static final InterfaceC21252217zR meta_static_border;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C263740AFd c263740AFd = new C263740AFd();
        Companion = c263740AFd;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("border_type", 1, c0a2z, null);
        meta_border_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("static_border", 2, new C21247617yh("webcast.data.StaticBorderInfo"), AFLambdaS301S0000000_5.get$arr$(2664));
        meta_static_border = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("duration", 4, c0a2z, null);
        meta_duration = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("dynamic_border", 3, new C21247617yh("webcast.data.DynamicBorderInfo"), AFLambdaS301S0000000_5.get$arr$(2663));
        meta_dynamic_border = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk4, c21247917yk};
        RoomBorderInfo__ProtoDecoder$Companion$META$1 roomBorderInfo__ProtoDecoder$Companion$META$1 = new RoomBorderInfo__ProtoDecoder$Companion$META$1(c263740AFd);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BorderInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(RoomBorderInfo.class, c21247617yh, arrayList, roomBorderInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomBorderInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C263740AFd.LIZ(flexDataNode);
    }
}
