package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2478909gm;
import X.C2479009gn;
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
public final class GameInviteMessage_InvitationSwitch__ProtoDecoder implements IProtoDecoder<C2479009gn> {
    public static final C2478909gm Companion;
    public static final InterfaceC21248117ym<C2479009gn> META;
    public static final InterfaceC21252217zR meta_extra_base;
    public static final InterfaceC21252217zR meta_extra_for_open;
    public static final InterfaceC21252217zR meta_game_id;
    public static final InterfaceC21252217zR meta_game_kind;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_id_str;
    public static final InterfaceC21252217zR meta_message;
    public static final InterfaceC21252217zR meta_play_kind;
    public static final InterfaceC21252217zR meta_status;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2478909gm c2478909gm = new C2478909gm();
        Companion = c2478909gm;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c0a2z, null);
        meta_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("game_kind", 2, C260330A2a.LIZJ, null);
        meta_game_kind = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("game_id", 3, c0a2z, null);
        meta_game_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("play_kind", 4, c0a2z, null);
        meta_play_kind = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("status", 5, c0a2z, null);
        meta_status = c21247917yk5;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("message", 6, c260390A2g, null);
        meta_message = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("extra_base", 7, new C21247617yh("webcast.data.SwitchExtraBase"), AFLambdaS301S0000000_5.get$arr$(1485));
        meta_extra_base = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("extra_for_open", 8, new C21247617yh("webcast.data.SwitchExtraForOpen"), AFLambdaS301S0000000_5.get$arr$(1486));
        meta_extra_for_open = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("id_str", 9, c260390A2g, null);
        meta_id_str = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk9, c21247917yk2, c21247917yk, c21247917yk7, c21247917yk4, c21247917yk6, c21247917yk3, c21247917yk5};
        GameInviteMessage_InvitationSwitch__ProtoDecoder$Companion$META$1 gameInviteMessage_InvitationSwitch__ProtoDecoder$Companion$META$1 = new GameInviteMessage_InvitationSwitch__ProtoDecoder$Companion$META$1(c2478909gm);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.InvitationSwitch");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(C2479009gn.class, c21247617yh, arrayList, gameInviteMessage_InvitationSwitch__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2479009gn decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2478909gm.LIZ(flexDataNode);
    }
}
