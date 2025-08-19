package com.bytedance.android.livesdk.message.model;

import X.C09ZP;
import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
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
public final class GuestBattleMessage__ProtoDecoder implements IProtoDecoder<GuestBattleMessage> {
    public static final C09ZP Companion;
    public static final InterfaceC21248117ym<GuestBattleMessage> META;
    public static final InterfaceC21252217zR meta_battle_info;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_finish_content;
    public static final InterfaceC21252217zR meta_finish_toast;
    public static final InterfaceC21252217zR meta_msg_type;
    public static final InterfaceC21252217zR meta_update_content;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09ZP c09zp = new C09ZP();
        Companion = c09zp;
        C21247917yk c21247917yk = new C21247917yk("msg_type", 2, C0A2Z.LIZJ, null);
        meta_msg_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("finish_toast", 4, C260390A2g.LIZJ, null);
        meta_finish_toast = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("battle_info", 3, new C21247617yh("webcast.data.GuestBattleInfo"), AFLambdaS301S0000000_5.get$arr$(1535));
        meta_battle_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("update_content", 100, new C21247617yh("webcast.im.GuestBattleUpdateContent"), AFLambdaS301S0000000_5.get$arr$(1538));
        meta_update_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("finish_content", 101, new C21247617yh("webcast.im.GuestBattleFinishContent"), AFLambdaS301S0000000_5.get$arr$(1537));
        meta_finish_content = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1536));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk6, c21247917yk, c21247917yk4, c21247917yk2, c21247917yk5};
        GuestBattleMessage__ProtoDecoder$Companion$META$1 guestBattleMessage__ProtoDecoder$Companion$META$1 = new GuestBattleMessage__ProtoDecoder$Companion$META$1(c09zp);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GuestBattleMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(GuestBattleMessage.class, c21247617yh, arrayList, arrayList2, guestBattleMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public GuestBattleMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09ZP.LIZ(flexDataNode);
    }
}
