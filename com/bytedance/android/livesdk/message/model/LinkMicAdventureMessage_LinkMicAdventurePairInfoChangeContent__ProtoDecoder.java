package com.bytedance.android.livesdk.message.model;

import X.C09XC;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicAdventureMessage_LinkMicAdventurePairInfoChangeContent__ProtoDecoder implements IProtoDecoder<LinkMicAdventureMessage.LinkMicAdventurePairInfoChangeContent> {
    public static final C09XC Companion;
    public static final InterfaceC21248117ym<LinkMicAdventureMessage.LinkMicAdventurePairInfoChangeContent> META;
    public static final InterfaceC21252217zR meta_pair_info;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09XC c09xc = new C09XC();
        Companion = c09xc;
        C21247917yk c21247917yk = new C21247917yk("pair_info", 1, new C21247617yh("webcast.data.AdventurePairInfo"), AFLambdaS301S0000000_5.get$arr$(1675));
        meta_pair_info = c21247917yk;
        LinkMicAdventureMessage_LinkMicAdventurePairInfoChangeContent__ProtoDecoder$Companion$META$1 linkMicAdventureMessage_LinkMicAdventurePairInfoChangeContent__ProtoDecoder$Companion$META$1 = new LinkMicAdventureMessage_LinkMicAdventurePairInfoChangeContent__ProtoDecoder$Companion$META$1(c09xc);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicAdventurePairInfoChangeContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(LinkMicAdventureMessage.LinkMicAdventurePairInfoChangeContent.class, c21247617yh, arrayList, arrayList2, linkMicAdventureMessage_LinkMicAdventurePairInfoChangeContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicAdventureMessage.LinkMicAdventurePairInfoChangeContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09XC.LIZ(flexDataNode);
    }
}
