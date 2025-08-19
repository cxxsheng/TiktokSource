package com.bytedance.android.livesdk.vs.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAppearance;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes34.dex */
public interface VSRoom extends InterfaceC21248217yn<IRoom>, IRoom {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IRoomAppearance getAppearance();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.android.livesdkapi.depend.model.live.IRoomBase
    EpisodeExtraInfo getEpisodeExtra();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    long getStartTime();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    /* synthetic */ boolean isD3Room();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    /* synthetic */ boolean isKoiRoom();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    /* synthetic */ boolean isMatchRoom();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, X.InterfaceC1593910rTG
    /* synthetic */ boolean isMediaRoom();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    /* synthetic */ boolean isMergeFirstShow();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom, X.InterfaceC1593910rTG
    /* synthetic */ boolean isMergeVSRoom();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    /* synthetic */ boolean isStar();

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoom
    /* synthetic */ boolean isVsRoom();

    /* loaded from: classes51.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247817yj LJ;

        static {
            C21247917yk c21247917yk = new C21247917yk("episode_extra", 168, new C21247617yh("webcast.data.EpisodeExtraInfo"), AFLambdaS301S0000000_5.get$arr$(2355));
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("start_time", 63, C0A2Z.LIZJ, null);
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("appearance", 196, new C21247617yh("webcast.data.Appearance"), AFLambdaS301S0000000_5.get$arr$(2354));
            LIZLLL = c21247917yk3;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(VSRoomExtensionImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.Room");
            ArrayList arrayList = new ArrayList();
            Class cls = new Class[]{IRoom.class}[0];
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
            } while (i < 3);
            LJ = new C21247817yj(VSRoomExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
