package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2442309as;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BroadcastPCUMessage__ProtoDecoder implements IProtoDecoder<BroadcastPCUMessage> {
    public static final C2442309as Companion;
    public static final InterfaceC21248117ym<BroadcastPCUMessage> META;
    public static final InterfaceC21252217zR meta_aweme_live_preview_pcu;
    public static final InterfaceC21252217zR meta_common;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2442309as c2442309as = new C2442309as();
        Companion = c2442309as;
        C21247917yk c21247917yk = new C21247917yk("aweme_live_preview_pcu", 2, C0A2Z.LIZJ, null);
        meta_aweme_live_preview_pcu = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1353));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        BroadcastPCUMessage__ProtoDecoder$Companion$META$1 broadcastPCUMessage__ProtoDecoder$Companion$META$1 = new BroadcastPCUMessage__ProtoDecoder$Companion$META$1(c2442309as);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BroadcastPCUMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(BroadcastPCUMessage.class, c21247617yh, arrayList, broadcastPCUMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public BroadcastPCUMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2442309as.LIZ(flexDataNode);
    }
}
