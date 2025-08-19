package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2479309gq;
import X.C2479409gr;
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
public final class GameInviteMessage__ProtoDecoder implements IProtoDecoder<C2479409gr> {
    public static final C2479309gq Companion;
    public static final InterfaceC21248117ym<C2479409gr> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_config_extra;
    public static final InterfaceC21252217zR meta_invitation_switch;
    public static final InterfaceC21252217zR meta_invite_item;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2479309gq c2479309gq = new C2479309gq();
        Companion = c2479309gq;
        C21247917yk c21247917yk = new C21247917yk("invite_item", 2, new C21247617yh("webcast.data.GameInvite"), AFLambdaS301S0000000_5.get$arr$(1489));
        meta_invite_item = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("invitation_switch", 3, new C21247617yh("webcast.data.InvitationSwitch"), AFLambdaS301S0000000_5.get$arr$(1488));
        meta_invitation_switch = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("config_extra", 4, C260390A2g.LIZJ, null);
        meta_config_extra = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1487));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk4, c21247917yk2};
        GameInviteMessage__ProtoDecoder$Companion$META$1 gameInviteMessage__ProtoDecoder$Companion$META$1 = new GameInviteMessage__ProtoDecoder$Companion$META$1(c2479309gq);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GameInviteMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C2479409gr.class, c21247617yh, arrayList, gameInviteMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2479409gr decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2479309gq.LIZ(flexDataNode);
    }
}
