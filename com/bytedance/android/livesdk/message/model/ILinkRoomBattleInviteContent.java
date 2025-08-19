package com.bytedance.android.livesdk.message.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.multiscene.IRoomBattleMode;
import com.bytedance.android.livesdkapi.depend.model.live.link.ILinkInviteRoomInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkRoomBattleInviteContent extends FlexModel<ILinkRoomBattleInviteContent> {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getIntroContent();

    String getInviteTips();

    IBaseUser getInviter();

    IRoomBattleMode getRoomBattleMode();

    ILinkInviteRoomInfo getRoomInfo();

    int getStartType();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247917yk LJ;
        public static final C21247917yk LJFF;
        public static final C21247917yk LJI;
        public static final C21247817yj LJII;

        public static C21247817yj LIZ() {
            return LJII;
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("inviter", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1551));
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("room_info", 2, new C21247617yh("webcast.data.InviteRoomInfo"), AFLambdaS301S0000000_5.get$arr$(1553));
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("start_type", 3, C260330A2a.LIZJ, null);
            LIZLLL = c21247917yk3;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk4 = new C21247917yk("invite_tips", 4, c260390A2g, null);
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("room_battle_mode", 5, new C21247617yh("webcast.data.RoomBattleMode"), AFLambdaS301S0000000_5.get$arr$(1552));
            LJFF = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("introduction_content", 6, c260390A2g, null);
            LJI = c21247917yk6;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk6, c21247917yk2, c21247917yk, c21247917yk3, c21247917yk5};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkRoomBattleInviteContentFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicRoomBattleInviteContent");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 6);
            LJII = new C21247817yj(ILinkRoomBattleInviteContentFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
