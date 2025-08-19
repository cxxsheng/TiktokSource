package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2465509ec;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicBattleInviteMessage__ProtoDecoder implements IProtoDecoder<LinkMicBattleInviteMessage> {
    public static final C2465509ec Companion;
    public static final InterfaceC21248117ym<LinkMicBattleInviteMessage> META;
    public static final InterfaceC21252217zR meta_battle_id;
    public static final InterfaceC21252217zR meta_channel_id;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_invite_open_uid;
    public static final InterfaceC21252217zR meta_invite_type;
    public static final InterfaceC21252217zR meta_invite_uid;
    public static final InterfaceC21252217zR meta_multiple_again_prompts;
    public static final InterfaceC21252217zR meta_sign_extra;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2465509ec c2465509ec = new C2465509ec();
        Companion = c2465509ec;
        C21247917yk c21247917yk = new C21247917yk("invite_type", 2, C260330A2a.LIZJ, null);
        meta_invite_type = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("channel_id", 3, c0a2z, null);
        meta_channel_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("invite_uid", 5, c0a2z, null);
        meta_invite_uid = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("invite_open_uid", 5000, c260390A2g, null);
        meta_invite_open_uid = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("battle_id", 6, c0a2z, null);
        meta_battle_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("multiple_again_prompts", 7, c260390A2g, null);
        meta_multiple_again_prompts = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("sign_extra", 4, c260390A2g, null);
        meta_sign_extra = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1703));
        meta_common = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk6, c21247917yk3, c21247917yk8, c21247917yk7, c21247917yk5, c21247917yk4, c21247917yk2};
        LinkMicBattleInviteMessage__ProtoDecoder$Companion$META$1 linkMicBattleInviteMessage__ProtoDecoder$Companion$META$1 = new LinkMicBattleInviteMessage__ProtoDecoder$Companion$META$1(c2465509ec);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattleInviteMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(LinkMicBattleInviteMessage.class, c21247617yh, arrayList, arrayList2, linkMicBattleInviteMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicBattleInviteMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2465509ec.LIZ(flexDataNode);
    }
}
