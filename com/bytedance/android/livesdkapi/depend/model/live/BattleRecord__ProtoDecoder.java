package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AP7;
import X.C0AP8;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
public final class BattleRecord__ProtoDecoder implements IProtoDecoder<C0AP8> {
    public static final C0AP7 Companion;
    public static final InterfaceC21248117ym<C0AP8> META;
    public static final InterfaceC21252217zR meta_battle_result_type;
    public static final InterfaceC21252217zR meta_battle_start_time;
    public static final InterfaceC21252217zR meta_channel_id;
    public static final InterfaceC21252217zR meta_match_type;
    public static final InterfaceC21252217zR meta_own_historic_room_id;
    public static final InterfaceC21252217zR meta_rival_living_room;
    public static final InterfaceC21252217zR meta_rival_living_room_id;
    public static final InterfaceC21252217zR meta_rival_open_id;
    public static final InterfaceC21252217zR meta_user_info;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AP7 c0ap7 = new C0AP7();
        Companion = c0ap7;
        C21247917yk c21247917yk = new C21247917yk("user_info", 1, new C21247617yh("webcast.data.BattleUserInfo"), AFLambdaS301S0000000_5.get$arr$(2516));
        meta_user_info = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("battle_start_time", 2, c0a2z, null);
        meta_battle_start_time = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("rival_living_room_id", 3, c0a2z, null);
        meta_rival_living_room_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("battle_result_type", 4, C260330A2a.LIZJ, null);
        meta_battle_result_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("own_historic_room_id", 5, c0a2z, null);
        meta_own_historic_room_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("channel_id", 6, c0a2z, null);
        meta_channel_id = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("match_type", 7, c0a2z, null);
        meta_match_type = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("rival_open_id", 5000, C260390A2g.LIZJ, null);
        meta_rival_open_id = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("rival_living_room", 9, new C21247617yh("webcast.data.Room"), AFLambdaS301S0000000_5.get$arr$(2515));
        meta_rival_living_room = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk, c21247917yk9, c21247917yk3, c21247917yk7, c21247917yk8, c21247917yk6, c21247917yk2};
        BattleRecord__ProtoDecoder$Companion$META$1 battleRecord__ProtoDecoder$Companion$META$1 = new BattleRecord__ProtoDecoder$Companion$META$1(c0ap7);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.RecordResponse.BattleRecord");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(C0AP8.class, c21247617yh, arrayList, battleRecord__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AP8 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AP7.LIZ(flexDataNode);
    }
}
