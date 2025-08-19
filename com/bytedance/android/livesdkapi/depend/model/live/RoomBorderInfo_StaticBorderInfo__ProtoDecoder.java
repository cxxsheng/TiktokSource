package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C266160AOl;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdkapi.depend.model.live.RoomBorderInfo;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomBorderInfo_StaticBorderInfo__ProtoDecoder implements IProtoDecoder<RoomBorderInfo.StaticBorderInfo> {
    public static final C266160AOl Companion;
    public static final InterfaceC21248117ym<RoomBorderInfo.StaticBorderInfo> META;
    public static final InterfaceC21252217zR meta_bottom;
    public static final InterfaceC21252217zR meta_left;
    public static final InterfaceC21252217zR meta_right;
    public static final InterfaceC21252217zR meta_top;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C266160AOl c266160AOl = new C266160AOl();
        Companion = c266160AOl;
        C21247917yk c21247917yk = new C21247917yk("bottom", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2659));
        meta_bottom = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("right", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2661));
        meta_right = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("left", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2660));
        meta_left = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("top", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2662));
        meta_top = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk, c21247917yk2};
        RoomBorderInfo_StaticBorderInfo__ProtoDecoder$Companion$META$1 roomBorderInfo_StaticBorderInfo__ProtoDecoder$Companion$META$1 = new RoomBorderInfo_StaticBorderInfo__ProtoDecoder$Companion$META$1(c266160AOl);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StaticBorderInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(RoomBorderInfo.StaticBorderInfo.class, c21247617yh, arrayList, roomBorderInfo_StaticBorderInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomBorderInfo.StaticBorderInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266160AOl.LIZ(flexDataNode);
    }
}
