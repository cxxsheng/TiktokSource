package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2432009Yd;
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
public final class LinkMicAdventureMessage_LinkMicAdventureReplyContent__ProtoDecoder implements IProtoDecoder<LinkMicAdventureMessage.LinkMicAdventureReplyContent> {
    public static final C2432009Yd Companion;
    public static final InterfaceC21248117ym<LinkMicAdventureMessage.LinkMicAdventureReplyContent> META;
    public static final InterfaceC21252217zR meta_invite_source;
    public static final InterfaceC21252217zR meta_pair_info;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_to_open_id;
    public static final InterfaceC21252217zR meta_to_user_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2432009Yd c2432009Yd = new C2432009Yd();
        Companion = c2432009Yd;
        C21247917yk c21247917yk = new C21247917yk("to_user_id", 1, C0A2Z.LIZJ, null);
        meta_to_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("status", 2, C260330A2a.LIZJ, null);
        meta_status = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("pair_info", 3, new C21247617yh("webcast.data.AdventurePairInfo"), AFLambdaS301S0000000_5.get$arr$(1677));
        meta_pair_info = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("invite_source", 4, c260390A2g, null);
        meta_invite_source = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("to_open_id", 5000, c260390A2g, null);
        meta_to_open_id = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk, c21247917yk3, c21247917yk2};
        LinkMicAdventureMessage_LinkMicAdventureReplyContent__ProtoDecoder$Companion$META$1 linkMicAdventureMessage_LinkMicAdventureReplyContent__ProtoDecoder$Companion$META$1 = new LinkMicAdventureMessage_LinkMicAdventureReplyContent__ProtoDecoder$Companion$META$1(c2432009Yd);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicAdventureReplyContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(LinkMicAdventureMessage.LinkMicAdventureReplyContent.class, c21247617yh, arrayList, arrayList2, linkMicAdventureMessage_LinkMicAdventureReplyContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicAdventureMessage.LinkMicAdventureReplyContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2432009Yd.LIZ(flexDataNode);
    }
}
