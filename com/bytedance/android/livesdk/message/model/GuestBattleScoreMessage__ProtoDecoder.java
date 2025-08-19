package com.bytedance.android.livesdk.message.model;

import X.C09ZQ;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GuestBattleScoreMessage__ProtoDecoder implements IProtoDecoder<GuestBattleScoreMessage> {
    public static final C09ZQ Companion;
    public static final InterfaceC21248117ym<GuestBattleScoreMessage> META;
    public static final InterfaceC21252217zR meta_battle_info;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_crown_upgrade;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09ZQ c09zq = new C09ZQ();
        Companion = c09zq;
        C21247917yk c21247917yk = new C21247917yk("battle_info", 2, new C21247617yh("webcast.data.GuestBattleInfo"), AFLambdaS301S0000000_5.get$arr$(1539));
        meta_battle_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("crown_upgrade", 3, C260360A2d.LIZJ, null);
        meta_crown_upgrade = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1540));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        GuestBattleScoreMessage__ProtoDecoder$Companion$META$1 guestBattleScoreMessage__ProtoDecoder$Companion$META$1 = new GuestBattleScoreMessage__ProtoDecoder$Companion$META$1(c09zq);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GuestBattleScoreMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(GuestBattleScoreMessage.class, c21247617yh, arrayList, arrayList2, guestBattleScoreMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public GuestBattleScoreMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09ZQ.LIZ(flexDataNode);
    }
}
