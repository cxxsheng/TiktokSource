package com.bytedance.android.livesdk.message.model;

import X.C09XD;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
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
public final class LinkMicAdventureMessage_LinkMicAdventurePairFinishContent__ProtoDecoder implements IProtoDecoder<LinkMicAdventureMessage.LinkMicAdventurePairFinishContent> {
    public static final C09XD Companion;
    public static final InterfaceC21248117ym<LinkMicAdventureMessage.LinkMicAdventurePairFinishContent> META;
    public static final InterfaceC21252217zR meta_finish_reason;
    public static final InterfaceC21252217zR meta_pair_info;
    public static final InterfaceC21252217zR meta_toast;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09XD c09xd = new C09XD();
        Companion = c09xd;
        C21247917yk c21247917yk = new C21247917yk("pair_info", 1, new C21247617yh("webcast.data.AdventurePairInfo"), AFLambdaS301S0000000_5.get$arr$(1674));
        meta_pair_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("toast", 2, C260390A2g.LIZJ, null);
        meta_toast = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("finish_reason", 3, C260330A2a.LIZJ, null);
        meta_finish_reason = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        LinkMicAdventureMessage_LinkMicAdventurePairFinishContent__ProtoDecoder$Companion$META$1 linkMicAdventureMessage_LinkMicAdventurePairFinishContent__ProtoDecoder$Companion$META$1 = new LinkMicAdventureMessage_LinkMicAdventurePairFinishContent__ProtoDecoder$Companion$META$1(c09xd);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicAdventurePairFinishContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(LinkMicAdventureMessage.LinkMicAdventurePairFinishContent.class, c21247617yh, arrayList, arrayList2, linkMicAdventureMessage_LinkMicAdventurePairFinishContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicAdventureMessage.LinkMicAdventurePairFinishContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09XD.LIZ(flexDataNode);
    }
}
