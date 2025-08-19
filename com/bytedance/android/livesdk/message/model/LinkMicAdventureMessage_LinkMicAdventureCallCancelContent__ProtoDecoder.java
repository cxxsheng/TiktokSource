package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2432109Ye;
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
public final class LinkMicAdventureMessage_LinkMicAdventureCallCancelContent__ProtoDecoder implements IProtoDecoder<LinkMicAdventureMessage.LinkMicAdventureCallCancelContent> {
    public static final C2432109Ye Companion;
    public static final InterfaceC21248117ym<LinkMicAdventureMessage.LinkMicAdventureCallCancelContent> META;
    public static final InterfaceC21252217zR meta_invitee_open_id;
    public static final InterfaceC21252217zR meta_invitee_user_id;
    public static final InterfaceC21252217zR meta_pair_id;
    public static final InterfaceC21252217zR meta_pair_id_str;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2432109Ye c2432109Ye = new C2432109Ye();
        Companion = c2432109Ye;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("invitee_user_id", 1, c0a2z, null);
        meta_invitee_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("pair_id", 2, c0a2z, null);
        meta_pair_id = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("pair_id_str", 4, c260390A2g, null);
        meta_pair_id_str = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("invitee_open_id", 5000, c260390A2g, null);
        meta_invitee_open_id = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk2, c21247917yk};
        LinkMicAdventureMessage_LinkMicAdventureCallCancelContent__ProtoDecoder$Companion$META$1 linkMicAdventureMessage_LinkMicAdventureCallCancelContent__ProtoDecoder$Companion$META$1 = new LinkMicAdventureMessage_LinkMicAdventureCallCancelContent__ProtoDecoder$Companion$META$1(c2432109Ye);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicAdventureCallCancelContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(LinkMicAdventureMessage.LinkMicAdventureCallCancelContent.class, c21247617yh, arrayList, arrayList2, linkMicAdventureMessage_LinkMicAdventureCallCancelContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicAdventureMessage.LinkMicAdventureCallCancelContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2432109Ye.LIZ(flexDataNode);
    }
}
