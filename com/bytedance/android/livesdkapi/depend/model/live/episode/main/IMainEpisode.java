package com.bytedance.android.livesdkapi.depend.model.live.episode.main;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2556109tE;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes34.dex */
public interface IMainEpisode extends InterfaceC21248217yn<IEpisode>, IEpisode {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    String getOwnerOpenId();

    Map<Integer, C2556109tE> getPrivilegeInfo();

    ReplayPaidInfo getReplayPaidInfo();

    long get_ownerUserId();

    boolean isPaidCameraReplay();

    boolean isPaidReplay();

    boolean isPrivilegeCameraReplay();

    boolean isPrivilegeClarity();

    C2556109tE privilegeCameraReplayInfo();

    void setPrivilegeInfo(Map<Integer, C2556109tE> map);

    void setReplayPaidInfo(ReplayPaidInfo replayPaidInfo);

    C2556109tE subscribeReplayInfo();

    /* loaded from: classes51.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247917yk LJ;
        public static final C21247817yj LJFF;

        static {
            C21247917yk c21247917yk = new C21247917yk("owner_user_id", 6, C0A2Z.LIZJ, null);
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("owner_open_id", 5000, C260390A2g.LIZJ, null);
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("paid_live", 96, new C21247617yh("webcast.data.PaidLiveInfo"), AFLambdaS301S0000000_5.get$arr$(3012));
            LIZLLL = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("privilege_info", 98, new C1607300ror(C260330A2a.LIZJ, new C21247617yh("webcast.data.PrivilegeInfo")), AFLambdaS301S0000000_5.get$arr$(3013));
            LJ = c21247917yk4;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk4, c21247917yk3};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMainEpisodeExtensionImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.Episode");
            ArrayList arrayList = new ArrayList();
            Class cls = new Class[]{IEpisode.class}[0];
            if (cls instanceof Class) {
                arrayList.add(cls);
            }
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 4);
            LJFF = new C21247817yj(IMainEpisodeExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
