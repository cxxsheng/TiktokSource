package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2432209Yf;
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
public final class LinkMicAdventureMessage_LinkMicAdventureCallInviteContent__ProtoDecoder implements IProtoDecoder<LinkMicAdventureMessage.LinkMicAdventureCallInviteContent> {
    public static final C2432209Yf Companion;
    public static final InterfaceC21248117ym<LinkMicAdventureMessage.LinkMicAdventureCallInviteContent> META;
    public static final InterfaceC21252217zR meta_invite_timeout_duration_s;
    public static final InterfaceC21252217zR meta_inviter_id;
    public static final InterfaceC21252217zR meta_inviter_open_id;
    public static final InterfaceC21252217zR meta_to_open_id;
    public static final InterfaceC21252217zR meta_to_user_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2432209Yf c2432209Yf = new C2432209Yf();
        Companion = c2432209Yf;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("to_user_id", 1, c0a2z, null);
        meta_to_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("invite_timeout_duration_s", 2, c0a2z, null);
        meta_invite_timeout_duration_s = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("inviter_id", 3, c0a2z, null);
        meta_inviter_id = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("to_open_id", 5000, c260390A2g, null);
        meta_to_open_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("inviter_open_id", 5001, c260390A2g, null);
        meta_inviter_open_id = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk, c21247917yk3, c21247917yk5};
        LinkMicAdventureMessage_LinkMicAdventureCallInviteContent__ProtoDecoder$Companion$META$1 linkMicAdventureMessage_LinkMicAdventureCallInviteContent__ProtoDecoder$Companion$META$1 = new LinkMicAdventureMessage_LinkMicAdventureCallInviteContent__ProtoDecoder$Companion$META$1(c2432209Yf);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicAdventureCallInviteContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(LinkMicAdventureMessage.LinkMicAdventureCallInviteContent.class, c21247617yh, arrayList, arrayList2, linkMicAdventureMessage_LinkMicAdventureCallInviteContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicAdventureMessage.LinkMicAdventureCallInviteContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2432209Yf.LIZ(flexDataNode);
    }
}
