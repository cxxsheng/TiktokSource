package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.link.IRoomBattleProcessInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkmicRoomBattleRandomMatchSuccessContent extends FlexModel<ILinkmicRoomBattleRandomMatchSuccessContent> {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    Long getInviteSource();

    int getMatchType();

    IRoomBattleProcessInfo getProcessInfo();

    Long getRivalChatRoomRank();

    Long getRivalFollowStatus();

    Long getRivalUserCount();

    String get_operatorOpenId();

    Long get_operatorUserId();

    Long get_rivalAnchorId();

    String get_rivalAnchorOpenId();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247917yk LJ;
        public static final C21247917yk LJFF;
        public static final C21247917yk LJI;
        public static final C21247917yk LJII;
        public static final C21247917yk LJIIIIZZ;
        public static final C21247917yk LJIIIZ;
        public static final C21247917yk LJIIJ;
        public static final C21247817yj LJIIJJI;

        public static C21247817yj LIZ() {
            return LJIIJJI;
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("match_type", 1, C260330A2a.LIZJ, null);
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("process_info", 2, new C21247617yh("webcast.data.RoomBattleProcessInfo"), AFLambdaS301S0000000_5.get$arr$(1561));
            LIZJ = c21247917yk2;
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk3 = new C21247917yk("rival_user_count", 4, c0a2z, null);
            LIZLLL = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("rival_chat_room_rank", 5, c0a2z, null);
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("rival_follow_status", 6, c0a2z, null);
            LJFF = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("invite_source", 7, c0a2z, null);
            LJI = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("rival_anchor_id", 3, c0a2z, null);
            LJII = c21247917yk7;
            C21247917yk c21247917yk8 = new C21247917yk("operator_user_id", 8, c0a2z, null);
            LJIIIIZZ = c21247917yk8;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk9 = new C21247917yk("rival_open_id", 5000, c260390A2g, null);
            LJIIIZ = c21247917yk9;
            C21247917yk c21247917yk10 = new C21247917yk("operator_open_id", 5001, c260390A2g, null);
            LJIIJ = c21247917yk10;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk6, c21247917yk2, c21247917yk5, c21247917yk8, c21247917yk4, c21247917yk, c21247917yk10, c21247917yk9, c21247917yk7};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkmicRoomBattleRandomMatchSuccessContentFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicRoomBattleMatchSuccessContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 10);
            LJIIJJI = new C21247817yj(ILinkmicRoomBattleRandomMatchSuccessContentFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
