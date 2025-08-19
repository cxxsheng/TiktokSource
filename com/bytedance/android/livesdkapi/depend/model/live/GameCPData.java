package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0A2Z;
import X.C0AF2;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.GameCPData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class GameCPData extends FlexModelBase<IGameCPData> implements IGameCPData, InterfaceC2508409lX, C07WH {
    public static final C0AF2 Companion = new C0AF2();
    public static final InterfaceC21248117ym<GameCPData> META;
    public static final InterfaceC21252217zR meta_game_id;
    public static final InterfaceC21252217zR meta_game_name;
    public static final InterfaceC21252217zR meta_is_live_a_promoted_a;
    public static final InterfaceC21252217zR meta_promote_instance_id;

    @SerializedName("game_id")
    public final String gameId;

    @SerializedName("game_name")
    public final String gameName;

    @SerializedName("is_live_a_promoted_a")
    public final int isAPromotedA;

    @SerializedName("promote_instance_id")
    public final Long promoteInstanceId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameCPData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IGameCPData
    public String getGameId() {
        return (String) getDataNode().get(meta_game_id, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IGameCPData
    public String getGameName() {
        return (String) getDataNode().get(meta_game_name, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IGameCPData
    public Long getPromoteInstanceId() {
        return (Long) getDataNode().get(meta_promote_instance_id, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IGameCPData
    public int isAPromotedA() {
        return ((Integer) getDataNode().get(meta_is_live_a_promoted_a, 0)).intValue();
    }

    public GameCPData() {
        super(IGameCPData.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("is_live_a_promoted_a", 1, C260330A2a.LIZJ, null);
        meta_is_live_a_promoted_a = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("game_id", 2, c260390A2g, null);
        meta_game_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("game_name", 3, c260390A2g, null);
        meta_game_name = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("promote_instance_id", 4, C0A2Z.LIZJ, null);
        meta_promote_instance_id = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameCPData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GameCPData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(GameCPData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
