package com.bytedance.android.livesdk.message.model;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.ILiveMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface RoomRankMessage extends FlexModel<RoomRankMessage>, ILiveMessage {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    List<IRoomRank> getRanks();

    void setRanks(List<? extends IRoomRank> list);

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface IRoomRank extends FlexModel<IRoomRank> {
        public static final Companion Companion = Companion.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        boolean getProfileHidden();

        String getScoreStr();

        IBaseUser getUser();

        void setProfileHidden(boolean z);

        void setScoreStr(String str);

        void setUser(IBaseUser iBaseUser);

        public static final class Companion {
            public static final /* synthetic */ Companion LIZ = new Companion();
            public static final C21247917yk LIZIZ;
            public static final C21247917yk LIZJ;
            public static final C21247917yk LIZLLL;
            public static final C21247817yj LJ;

            public static C21247817yj LIZ() {
                return LJ;
            }

            static {
                C21247917yk c21247917yk = new C21247917yk("user", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(2149));
                LIZIZ = c21247917yk;
                C21247917yk c21247917yk2 = new C21247917yk("score_str", 2, C260390A2g.LIZJ, null);
                LIZJ = c21247917yk2;
                C21247917yk c21247917yk3 = new C21247917yk("profile_hidden", 3, C260360A2d.LIZJ, null);
                LIZLLL = c21247917yk3;
                int i = 0;
                InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
                AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomRankMessage_IRoomRankFlexImpl.class));
                C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomRankMessage.RoomRank");
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                do {
                    InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                    if (interfaceC21252217zR instanceof C21247917yk) {
                        arrayList2.add(interfaceC21252217zR);
                    }
                    i++;
                } while (i < 3);
                LJ = new C21247817yj(RoomRankMessage_IRoomRankFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
            }
        }
    }

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247817yj LIZLLL;

        public static C21247817yj LIZ() {
            return LIZLLL;
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("ranks", 2, new C1607280rop(new C21247617yh("webcast.im.RoomRankMessage.RoomRank")), AFLambdaS301S0000000_5.get$arr$(2148));
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2147));
            LIZJ = c21247917yk2;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomRankMessageFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomRankMessage");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            LIZLLL = new C21247817yj(RoomRankMessageFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
