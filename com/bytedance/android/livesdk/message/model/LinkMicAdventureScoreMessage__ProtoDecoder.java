package com.bytedance.android.livesdk.message.model;

import X.C09ZA;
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
public final class LinkMicAdventureScoreMessage__ProtoDecoder implements IProtoDecoder<LinkMicAdventureScoreMessage> {
    public static final C09ZA Companion;
    public static final InterfaceC21248117ym<LinkMicAdventureScoreMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_pair_list;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09ZA c09za = new C09ZA();
        Companion = c09za;
        C21247917yk c21247917yk = new C21247917yk("pair_list", 2, new C1607280rop(new C21247617yh("webcast.data.AdventurePairInfo")), AFLambdaS301S0000000_5.get$arr$(1692));
        meta_pair_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1691));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        LinkMicAdventureScoreMessage__ProtoDecoder$Companion$META$1 linkMicAdventureScoreMessage__ProtoDecoder$Companion$META$1 = new LinkMicAdventureScoreMessage__ProtoDecoder$Companion$META$1(c09za);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicAdventureScoreMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(LinkMicAdventureScoreMessage.class, c21247617yh, arrayList, linkMicAdventureScoreMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicAdventureScoreMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09ZA.LIZ(flexDataNode);
    }
}
