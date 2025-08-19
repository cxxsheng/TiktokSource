package com.bytedance.android.livesdk.message.model;

import X.C0A0E;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicGuideMessage_JoinGroupChatGuideContent__ProtoDecoder implements IProtoDecoder<LinkMicGuideMessage.JoinGroupChatGuideContent> {
    public static final C0A0E Companion;
    public static final InterfaceC21248117ym<LinkMicGuideMessage.JoinGroupChatGuideContent> META;
    public static final InterfaceC21252217zR meta_body_text;
    public static final InterfaceC21252217zR meta_conversation_id;
    public static final InterfaceC21252217zR meta_group_id;
    public static final InterfaceC21252217zR meta_group_type;
    public static final InterfaceC21252217zR meta_guide_source;
    public static final InterfaceC21252217zR meta_header_text;
    public static final InterfaceC21252217zR meta_icons;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C0A0E c0a0e = new C0A0E();
        Companion = c0a0e;
        C21247917yk c21247917yk = new C21247917yk("group_id", 1, C0A2Z.LIZJ, null);
        meta_group_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("conversation_id", 2, c260390A2g, null);
        meta_conversation_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("header_text", 3, c260390A2g, null);
        meta_header_text = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("body_text", 4, c260390A2g, null);
        meta_body_text = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("icons", 5, new C1607280rop(new C21247617yh("webcast.data.Image")), AFLambdaS301S0000000_5.get$arr$(1748));
        meta_icons = c21247917yk5;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("group_type", 6, c260330A2a, null);
        meta_group_type = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("guide_source", 7, c260330A2a, null);
        meta_guide_source = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk6, c21247917yk5, c21247917yk7};
        LinkMicGuideMessage_JoinGroupChatGuideContent__ProtoDecoder$Companion$META$1 linkMicGuideMessage_JoinGroupChatGuideContent__ProtoDecoder$Companion$META$1 = new LinkMicGuideMessage_JoinGroupChatGuideContent__ProtoDecoder$Companion$META$1(c0a0e);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.JoinGroupChatGuideContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(LinkMicGuideMessage.JoinGroupChatGuideContent.class, c21247617yh, arrayList, arrayList2, linkMicGuideMessage_JoinGroupChatGuideContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicGuideMessage.JoinGroupChatGuideContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A0E.LIZ(flexDataNode);
    }
}
