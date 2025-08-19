package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2595609zb;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicGuideMessage_CreateGroupChatGuideContent__ProtoDecoder implements IProtoDecoder<LinkMicGuideMessage.CreateGroupChatGuideContent> {
    public static final C2595609zb Companion;
    public static final InterfaceC21248117ym<LinkMicGuideMessage.CreateGroupChatGuideContent> META;
    public static final InterfaceC21252217zR meta_anchor_id;
    public static final InterfaceC21252217zR meta_body_text;
    public static final InterfaceC21252217zR meta_header_text;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2595609zb c2595609zb = new C2595609zb();
        Companion = c2595609zb;
        C21247917yk c21247917yk = new C21247917yk("anchor_id", 1, C0A2Z.LIZJ, null);
        meta_anchor_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("header_text", 2, c260390A2g, null);
        meta_header_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("body_text", 3, c260390A2g, null);
        meta_body_text = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        LinkMicGuideMessage_CreateGroupChatGuideContent__ProtoDecoder$Companion$META$1 linkMicGuideMessage_CreateGroupChatGuideContent__ProtoDecoder$Companion$META$1 = new LinkMicGuideMessage_CreateGroupChatGuideContent__ProtoDecoder$Companion$META$1(c2595609zb);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CreateGroupChatGuideContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(LinkMicGuideMessage.CreateGroupChatGuideContent.class, c21247617yh, arrayList, arrayList2, linkMicGuideMessage_CreateGroupChatGuideContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicGuideMessage.CreateGroupChatGuideContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2595609zb.LIZ(flexDataNode);
    }
}
