package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C09PL;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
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

@ProtoMessage("webcast.im.RoomLinkMicProfitEggSyncData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class RoomLinkMicProfitEggSyncData extends FlexModelBase<IRoomLinkMicProfitEggSyncData> implements IRoomLinkMicProfitEggSyncData, InterfaceC2508409lX, C07WH {
    public static final C09PL Companion = new C09PL();
    public static final InterfaceC21248117ym<RoomLinkMicProfitEggSyncData> META;
    public static final InterfaceC21252217zR meta_room_egg_info;

    @SerializedName("room_egg_info")
    public LinkmicProfitRoomEggInfo eggInfo;
    public NullableCachedModelProperty<LinkmicProfitRoomEggInfo> eggInfoDelegate;

    @Override // com.bytedance.android.livesdk.message.model.IRoomLinkMicProfitEggSyncData
    public LinkmicProfitRoomEggInfo getEggInfo() {
        return this.eggInfoDelegate.getValue();
    }

    public void setEggInfo(LinkmicProfitRoomEggInfo linkmicProfitRoomEggInfo) {
        this.eggInfoDelegate.setValue(linkmicProfitRoomEggInfo);
    }

    public RoomLinkMicProfitEggSyncData() {
        super(IRoomLinkMicProfitEggSyncData.class);
        this.eggInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_egg_info, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("room_egg_info", 1, new C21247617yh("webcast.data.LinkmicProfitRoomEggInfo"), AFLambdaS301S0000000_5.get$arr$(2130));
        meta_room_egg_info = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomLinkMicProfitEggSyncData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomLinkMicProfitEggSyncData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(RoomLinkMicProfitEggSyncData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomLinkMicProfitEggSyncData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.eggInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_egg_info, null);
        getDataNode().initWith(reader, META);
    }
}
