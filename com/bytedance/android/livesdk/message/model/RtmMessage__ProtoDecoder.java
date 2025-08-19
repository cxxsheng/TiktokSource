package com.bytedance.android.livesdk.message.model;

import X.C0A2Y;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2432609Yj;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RtmMessage__ProtoDecoder implements IProtoDecoder<RtmMessage> {
    public static final C2432609Yj Companion;
    public static final InterfaceC21248117ym<RtmMessage> META;
    public static final InterfaceC21252217zR meta_header;
    public static final InterfaceC21252217zR meta_payload;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2432609Yj c2432609Yj = new C2432609Yj();
        Companion = c2432609Yj;
        C21247917yk c21247917yk = new C21247917yk("payload", 2, C0A2Y.LIZJ, null);
        meta_payload = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("header", 1, new C21247617yh("webcast.data.RTMMessage.Header"), AFLambdaS301S0000000_5.get$arr$(2165));
        meta_header = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        RtmMessage__ProtoDecoder$Companion$META$1 rtmMessage__ProtoDecoder$Companion$META$1 = new RtmMessage__ProtoDecoder$Companion$META$1(c2432609Yj);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RTMMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(RtmMessage.class, c21247617yh, arrayList, arrayList2, rtmMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RtmMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2432609Yj.LIZ(flexDataNode);
    }
}
