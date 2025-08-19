package com.bytedance.android.livesdk.message.model;

import X.C09VV;
import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.LinkMicAdventureMessage;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicAdventureMessage_LinkMicAdventureInviteContent__ProtoDecoder implements IProtoDecoder<LinkMicAdventureMessage.LinkMicAdventureInviteContent> {
    public static final C09VV Companion;
    public static final InterfaceC21248117ym<LinkMicAdventureMessage.LinkMicAdventureInviteContent> META;
    public static final InterfaceC21252217zR meta_to_open_id;
    public static final InterfaceC21252217zR meta_to_user_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09VV c09vv = new C09VV();
        Companion = c09vv;
        C21247917yk c21247917yk = new C21247917yk("to_user_id", 1, C0A2Z.LIZJ, null);
        meta_to_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("to_open_id", 5000, C260390A2g.LIZJ, null);
        meta_to_open_id = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        LinkMicAdventureMessage_LinkMicAdventureInviteContent__ProtoDecoder$Companion$META$1 linkMicAdventureMessage_LinkMicAdventureInviteContent__ProtoDecoder$Companion$META$1 = new LinkMicAdventureMessage_LinkMicAdventureInviteContent__ProtoDecoder$Companion$META$1(c09vv);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicAdventureInviteContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LinkMicAdventureMessage.LinkMicAdventureInviteContent.class, c21247617yh, arrayList, arrayList2, linkMicAdventureMessage_LinkMicAdventureInviteContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicAdventureMessage.LinkMicAdventureInviteContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09VV.LIZ(flexDataNode);
    }
}
