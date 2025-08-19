package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2432309Yg;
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
public final class LinkMicAdventureMessage_LinkMicAdventureCallReplyContent__ProtoDecoder implements IProtoDecoder<LinkMicAdventureMessage.LinkMicAdventureCallReplyContent> {
    public static final C2432309Yg Companion;
    public static final InterfaceC21248117ym<LinkMicAdventureMessage.LinkMicAdventureCallReplyContent> META;
    public static final InterfaceC21252217zR meta_inviter_live_core_info;
    public static final InterfaceC21252217zR meta_inviter_rtc_ext_info;
    public static final InterfaceC21252217zR meta_next_call_time;
    public static final InterfaceC21252217zR meta_pair_info;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_to_open_id;
    public static final InterfaceC21252217zR meta_to_user_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2432309Yg c2432309Yg = new C2432309Yg();
        Companion = c2432309Yg;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("to_user_id", 1, c0a2z, null);
        meta_to_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("status", 2, C260330A2a.LIZJ, null);
        meta_status = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("pair_info", 3, new C21247617yh("webcast.data.AdventurePairInfo"), AFLambdaS301S0000000_5.get$arr$(1669));
        meta_pair_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("next_call_time", 4, c0a2z, null);
        meta_next_call_time = c21247917yk4;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("inviter_rtc_ext_info", 5, c260390A2g, null);
        meta_inviter_rtc_ext_info = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("inviter_live_core_info", 6, c260390A2g, null);
        meta_inviter_live_core_info = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("to_open_id", 5000, c260390A2g, null);
        meta_to_open_id = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk7, c21247917yk, c21247917yk3, c21247917yk5, c21247917yk4, c21247917yk2};
        LinkMicAdventureMessage_LinkMicAdventureCallReplyContent__ProtoDecoder$Companion$META$1 linkMicAdventureMessage_LinkMicAdventureCallReplyContent__ProtoDecoder$Companion$META$1 = new LinkMicAdventureMessage_LinkMicAdventureCallReplyContent__ProtoDecoder$Companion$META$1(c2432309Yg);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicAdventureCallReplyContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(LinkMicAdventureMessage.LinkMicAdventureCallReplyContent.class, c21247617yh, arrayList, arrayList2, linkMicAdventureMessage_LinkMicAdventureCallReplyContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicAdventureMessage.LinkMicAdventureCallReplyContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2432309Yg.LIZ(flexDataNode);
    }
}
