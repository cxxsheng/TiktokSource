package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A2Z;
import X.C0ANM;
import X.C0ANN;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BattleLinkerInviteMessageExtra__ProtoDecoder implements IProtoDecoder<C0ANN> {
    public static final C0ANM Companion;
    public static final InterfaceC21248117ym<C0ANN> META;
    public static final InterfaceC21252217zR meta_activity_name;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_game_info;
    public static final InterfaceC21252217zR meta_invite_room;
    public static final InterfaceC21252217zR meta_invite_type;
    public static final InterfaceC21252217zR meta_match_type;
    public static final InterfaceC21252217zR meta_preview_live_stream;
    public static final InterfaceC21252217zR meta_recommend_reason;
    public static final InterfaceC21252217zR meta_room_tags;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_sub_type;
    public static final InterfaceC21252217zR meta_switch_play_mode;
    public static final InterfaceC21252217zR meta_tags;
    public static final InterfaceC21252217zR meta_theme;
    public static final InterfaceC21252217zR meta_tips;
    public static final InterfaceC21252217zR meta_user_tags;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0ANM c0anm = new C0ANM();
        Companion = c0anm;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("match_type", 1, c0a2z, null);
        meta_match_type = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("tips", 2, c260390A2g, null);
        meta_tips = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("invite_type", 3, c0a2z, null);
        meta_invite_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("sub_type", 4, c0a2z, null);
        meta_sub_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk(Scene.SCENE_SERVICE, 5, c0a2z, null);
        meta_scene = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("theme", 6, c260390A2g, null);
        meta_theme = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("duration", 7, c0a2z, null);
        meta_duration = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("invite_room", 10, new C21247617yh("webcast.data.Room"), AFLambdaS301S0000000_5.get$arr$(3020));
        meta_invite_room = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("game_info", 17, new C21247617yh("webcast.data.BattleLinkerInviteMessageExtra.GameInfo"), AFLambdaS301S0000000_5.get$arr$(3019));
        meta_game_info = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("tags", 9, new C1607280rop(new C21247617yh("webcast.data.BattleRivalTag")), AFLambdaS301S0000000_5.get$arr$(3022));
        meta_tags = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("preview_live_stream", 11, C260360A2d.LIZJ, null);
        meta_preview_live_stream = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("room_tags", 12, new C1607280rop(new C21247617yh("webcast.data.BattleRivalTag")), AFLambdaS301S0000000_5.get$arr$(3021));
        meta_room_tags = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("user_tags", 13, new C1607280rop(new C21247617yh("webcast.data.BattleRivalTag")), AFLambdaS301S0000000_5.get$arr$(3023));
        meta_user_tags = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("recommend_reason", 14, c260390A2g, null);
        meta_recommend_reason = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("activity_name", 15, c260390A2g, null);
        meta_activity_name = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("switch_play_mode", 20, C260330A2a.LIZJ, null);
        meta_switch_play_mode = c21247917yk16;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk15, c21247917yk11, c21247917yk14, c21247917yk2, c21247917yk8, c21247917yk5, c21247917yk10, c21247917yk16, c21247917yk3, c21247917yk7, c21247917yk13, c21247917yk4, c21247917yk, c21247917yk6, c21247917yk9, c21247917yk12};
        BattleLinkerInviteMessageExtra__ProtoDecoder$Companion$META$1 battleLinkerInviteMessageExtra__ProtoDecoder$Companion$META$1 = new BattleLinkerInviteMessageExtra__ProtoDecoder$Companion$META$1(c0anm);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleLinkerInviteMessageExtra");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 16);
        META = new C21247717yi(C0ANN.class, c21247617yh, arrayList, battleLinkerInviteMessageExtra__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ANN decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ANM.LIZ(flexDataNode);
    }
}
