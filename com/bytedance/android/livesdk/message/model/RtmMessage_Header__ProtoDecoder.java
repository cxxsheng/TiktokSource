package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2445709bQ;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.RtmMessage;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RtmMessage_Header__ProtoDecoder implements IProtoDecoder<RtmMessage.Header> {
    public static final C2445709bQ Companion;
    public static final InterfaceC21248117ym<RtmMessage.Header> META;
    public static final InterfaceC21252217zR meta_create_time;
    public static final InterfaceC21252217zR meta_method;
    public static final InterfaceC21252217zR meta_msg_id;
    public static final InterfaceC21252217zR meta_room_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2445709bQ c2445709bQ = new C2445709bQ();
        Companion = c2445709bQ;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("msg_id", 2, c0a2z, null);
        meta_msg_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("room_id", 3, c0a2z, null);
        meta_room_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("create_time", 4, c0a2z, null);
        meta_create_time = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("method", 1, C260390A2g.LIZJ, null);
        meta_method = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk};
        RtmMessage_Header__ProtoDecoder$Companion$META$1 rtmMessage_Header__ProtoDecoder$Companion$META$1 = new RtmMessage_Header__ProtoDecoder$Companion$META$1(c2445709bQ);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RTMMessage.Header");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(RtmMessage.Header.class, c21247617yh, arrayList, arrayList2, rtmMessage_Header__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RtmMessage.Header decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2445709bQ.LIZ(flexDataNode);
    }
}
