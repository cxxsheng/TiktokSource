package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2422709Uo;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicAdventureMessage__ProtoDecoder implements IProtoDecoder<LinkMicAdventureMessage> {
    public static final C2422709Uo Companion;
    public static final InterfaceC21248117ym<LinkMicAdventureMessage> META;
    public static final InterfaceC21252217zR meta_call_cancel_content;
    public static final InterfaceC21252217zR meta_call_invite_content;
    public static final InterfaceC21252217zR meta_call_reply_content;
    public static final InterfaceC21252217zR meta_card_content;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_finish_content;
    public static final InterfaceC21252217zR meta_invite_content;
    public static final InterfaceC21252217zR meta_msg_type;
    public static final InterfaceC21252217zR meta_pair_finish_content;
    public static final InterfaceC21252217zR meta_pair_info_change;
    public static final InterfaceC21252217zR meta_play_mode_info_change;
    public static final InterfaceC21252217zR meta_reply_content;
    public static final InterfaceC21252217zR meta_start_content;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2422709Uo c2422709Uo = new C2422709Uo();
        Companion = c2422709Uo;
        C21247917yk c21247917yk = new C21247917yk("msg_type", 2, C260330A2a.LIZJ, null);
        meta_msg_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("start_content", 100, new C21247617yh("webcast.im.LinkMicAdventureStartContent"), AFLambdaS301S0000000_5.get$arr$(1690));
        meta_start_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("finish_content", 101, new C21247617yh("webcast.im.LinkMicAdventureFinishContent"), AFLambdaS301S0000000_5.get$arr$(1684));
        meta_finish_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("play_mode_info_change", 108, new C21247617yh("webcast.im.LinkMicAdventurePlayModeInfoChangeContent"), AFLambdaS301S0000000_5.get$arr$(1688));
        meta_play_mode_info_change = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("invite_content", 102, new C21247617yh("webcast.im.LinkMicAdventureInviteContent"), AFLambdaS301S0000000_5.get$arr$(1685));
        meta_invite_content = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("reply_content", 103, new C21247617yh("webcast.im.LinkMicAdventureReplyContent"), AFLambdaS301S0000000_5.get$arr$(1689));
        meta_reply_content = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("card_content", 105, new C21247617yh("webcast.im.LinkMicAdventureCardContent"), AFLambdaS301S0000000_5.get$arr$(1682));
        meta_card_content = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("call_invite_content", 106, new C21247617yh("webcast.im.LinkMicAdventureCallInviteContent"), AFLambdaS301S0000000_5.get$arr$(1680));
        meta_call_invite_content = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("call_reply_content", 107, new C21247617yh("webcast.im.LinkMicAdventureCallReplyContent"), AFLambdaS301S0000000_5.get$arr$(1681));
        meta_call_reply_content = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("pair_info_change", 109, new C21247617yh("webcast.im.LinkMicAdventurePairInfoChangeContent"), AFLambdaS301S0000000_5.get$arr$(1687));
        meta_pair_info_change = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("pair_finish_content", 110, new C21247617yh("webcast.im.LinkMicAdventurePairFinishContent"), AFLambdaS301S0000000_5.get$arr$(1686));
        meta_pair_finish_content = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("call_cancel_content", 111, new C21247617yh("webcast.im.LinkMicAdventureCallCancelContent"), AFLambdaS301S0000000_5.get$arr$(1679));
        meta_call_cancel_content = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1683));
        meta_common = c21247917yk13;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk10, c21247917yk8, c21247917yk9, c21247917yk12, c21247917yk13, c21247917yk4, c21247917yk, c21247917yk7, c21247917yk2, c21247917yk6, c21247917yk11, c21247917yk3};
        LinkMicAdventureMessage__ProtoDecoder$Companion$META$1 linkMicAdventureMessage__ProtoDecoder$Companion$META$1 = new LinkMicAdventureMessage__ProtoDecoder$Companion$META$1(c2422709Uo);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicAdventureMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        META = new C21247817yj(LinkMicAdventureMessage.class, c21247617yh, arrayList, arrayList2, linkMicAdventureMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicAdventureMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2422709Uo.LIZ(flexDataNode);
    }
}
