package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2535809px;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CrossRoomRTCInfoContent__ProtoDecoder implements IProtoDecoder<CrossRoomRTCInfoContent> {
    public static final C2535809px Companion;
    public static final InterfaceC21248117ym<CrossRoomRTCInfoContent> META;
    public static final InterfaceC21252217zR meta_multi_channel_info;
    public static final InterfaceC21252217zR meta_other_multi_channel_info;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2535809px c2535809px = new C2535809px();
        Companion = c2535809px;
        C21247917yk c21247917yk = new C21247917yk("multi_channel_info", 1, new C21247617yh("webcast.data.MultiChannelInfo"), AFLambdaS301S0000000_5.get$arr$(1424));
        meta_multi_channel_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("other_multi_channel_info", 3, new C21247617yh("webcast.data.MultiChannelInfo"), AFLambdaS301S0000000_5.get$arr$(1425));
        meta_other_multi_channel_info = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        CrossRoomRTCInfoContent__ProtoDecoder$Companion$META$1 crossRoomRTCInfoContent__ProtoDecoder$Companion$META$1 = new CrossRoomRTCInfoContent__ProtoDecoder$Companion$META$1(c2535809px);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CrossRoomRTCInfoContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(CrossRoomRTCInfoContent.class, c21247617yh, arrayList, arrayList2, crossRoomRTCInfoContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public CrossRoomRTCInfoContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2535809px.LIZ(flexDataNode);
    }
}
