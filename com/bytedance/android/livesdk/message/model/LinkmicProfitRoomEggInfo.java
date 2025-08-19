package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C09P5;
import X.C0A2Z;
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
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.LinkmicProfitRoomEggInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicProfitRoomEggInfo extends FlexModelBase<ILinkmicProfitRoomEggInfo> implements ILinkmicProfitRoomEggInfo, InterfaceC2508409lX, C07WH {
    public static final C09P5 Companion = new C09P5();
    public static final InterfaceC21248117ym<LinkmicProfitRoomEggInfo> META;
    public static final InterfaceC21252217zR meta_play_mode;
    public static final InterfaceC21252217zR meta_teamfight_egg_info;
    public static final InterfaceC21252217zR meta_version;

    @SerializedName("play_mode")
    public int playMode;

    @SerializedName("teamfight_egg_info")
    public TeamfightEggInfo teamfightEggInfo;
    public NullableCachedModelProperty<TeamfightEggInfo> teamfightEggInfoDelegate;

    @SerializedName("version")
    public long version;

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitRoomEggInfo
    public int getPlayMode() {
        return ((Integer) getDataNode().get(meta_play_mode, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitRoomEggInfo
    public TeamfightEggInfo getTeamfightEggInfo() {
        return this.teamfightEggInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitRoomEggInfo
    public long getVersion() {
        return ((Long) getDataNode().get(meta_version, 0L)).longValue();
    }

    public void setPlayMode(int i) {
        getDataNode().set(meta_play_mode, Integer.valueOf(i));
    }

    public void setTeamfightEggInfo(TeamfightEggInfo teamfightEggInfo) {
        this.teamfightEggInfoDelegate.setValue(teamfightEggInfo);
    }

    public void setVersion(long j) {
        getDataNode().set(meta_version, Long.valueOf(j));
    }

    public LinkmicProfitRoomEggInfo() {
        super(ILinkmicProfitRoomEggInfo.class);
        this.teamfightEggInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_teamfight_egg_info, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("play_mode", 1, C260330A2a.LIZJ, null);
        meta_play_mode = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("teamfight_egg_info", 2, new C21247617yh("webcast.data.TeamfightEggInfo"), AFLambdaS301S0000000_5.get$arr$(1936));
        meta_teamfight_egg_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("version", 255, C0A2Z.LIZJ, null);
        meta_version = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicProfitRoomEggInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicProfitRoomEggInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(LinkmicProfitRoomEggInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicProfitRoomEggInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.teamfightEggInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_teamfight_egg_info, null);
        getDataNode().initWith(reader, META);
    }
}
