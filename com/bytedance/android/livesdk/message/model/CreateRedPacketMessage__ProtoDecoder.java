package com.bytedance.android.livesdk.message.model;

import X.C09WW;
import X.C09WX;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CreateRedPacketMessage__ProtoDecoder implements IProtoDecoder<C09WX> {
    public static final C09WW Companion;
    public static final InterfaceC21248117ym<C09WX> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_red_packets;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09WW c09ww = new C09WW();
        Companion = c09ww;
        C21247917yk c21247917yk = new C21247917yk("red_packets", 2, new C1607280rop(new C21247617yh("webcast.im.RedPacket")), AFLambdaS301S0000000_5.get$arr$(1423));
        meta_red_packets = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1422));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        CreateRedPacketMessage__ProtoDecoder$Companion$META$1 createRedPacketMessage__ProtoDecoder$Companion$META$1 = new CreateRedPacketMessage__ProtoDecoder$Companion$META$1(c09ww);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CreateRedPacketMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C09WX.class, c21247617yh, arrayList, createRedPacketMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C09WX decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09WW.LIZ(flexDataNode);
    }
}
