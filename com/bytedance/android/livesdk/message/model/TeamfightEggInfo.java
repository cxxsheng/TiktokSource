package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C09PR;
import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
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
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.TeamfightEggInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class TeamfightEggInfo extends FlexModelBase<ITeamfightEggInfo> implements ITeamfightEggInfo, InterfaceC2508409lX, C07WH {
    public static final C09PR Companion = new C09PR();
    public static final InterfaceC21248117ym<TeamfightEggInfo> META;
    public static final InterfaceC21252217zR meta_team_battle_team_type;
    public static final InterfaceC21252217zR meta_team_egg_map;

    @SerializedName("team_battle_team_type")
    public Integer teamBattleTeamType;

    @SerializedName("team_egg_map")
    public Map<Long, LinkmicProfitEggInfo> teamEggMap;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TeamfightEggInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.message.model.ITeamfightEggInfo
    public Integer getTeamBattleTeamType() {
        return (Integer) getDataNode().get(meta_team_battle_team_type, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.ITeamfightEggInfo
    public Map<Long, LinkmicProfitEggInfo> getTeamEggMap() {
        return (Map) getDataNode().get(meta_team_egg_map, new LinkedHashMap());
    }

    public void setTeamBattleTeamType(Integer num) {
        getDataNode().set(meta_team_battle_team_type, num);
    }

    public void setTeamEggMap(Map<Long, LinkmicProfitEggInfo> map) {
        getDataNode().set(meta_team_egg_map, map);
    }

    public TeamfightEggInfo() {
        super(ITeamfightEggInfo.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("team_egg_map", 1, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.data.LinkmicProfitEggInfo")), AFLambdaS301S0000000_5.get$arr$(2228));
        meta_team_egg_map = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("team_battle_team_type", 2, C260330A2a.LIZJ, null);
        meta_team_battle_team_type = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TeamfightEggInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TeamfightEggInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(TeamfightEggInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
