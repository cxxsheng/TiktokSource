package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2428609Wv;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicArmiesMessage__ProtoDecoder implements IProtoDecoder<LinkMicArmiesMessage> {
    public static final C2428609Wv Companion;
    public static final InterfaceC21248117ym<LinkMicArmiesMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2428609Wv c2428609Wv = new C2428609Wv();
        Companion = c2428609Wv;
        C21247917yk c21247917yk = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1693));
        meta_common = c21247917yk;
        LinkMicArmiesMessage__ProtoDecoder$Companion$META$1 linkMicArmiesMessage__ProtoDecoder$Companion$META$1 = new LinkMicArmiesMessage__ProtoDecoder$Companion$META$1(c2428609Wv);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicArmies");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(LinkMicArmiesMessage.class, c21247617yh, arrayList, arrayList2, linkMicArmiesMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicArmiesMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2428609Wv.LIZ(flexDataNode);
    }
}
