package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C261440A6h;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class RoomGameDataChannelConfig extends FlexModelBase<IRoomGameDataChannelConfig> implements IRoomGameDataChannelConfig, InterfaceC2508409lX, C07WH {
    public static final C261440A6h Companion = new C261440A6h();
    public static final InterfaceC21248117ym<RoomGameDataChannelConfig> META;
    public static final InterfaceC21252217zR meta_fusion_tag_id;
    public static final InterfaceC21252217zR meta_game_id;
    public static final InterfaceC21252217zR meta_live_stay_limit;

    @SerializedName("fusion_tag_id")
    public String fusionTagId;

    @SerializedName("game_id")
    public String gameId;

    @SerializedName("live_stay_limit")
    public Long liveStayLimit;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomGameDataChannelConfig(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    public final String getFusionTagId() {
        return (String) getDataNode().get(meta_fusion_tag_id, null);
    }

    public final String getGameId() {
        return (String) getDataNode().get(meta_game_id, null);
    }

    public final Long getLiveStayLimit() {
        return (Long) getDataNode().get(meta_live_stay_limit, 0L);
    }

    public final void setFusionTagId(String str) {
        getDataNode().set(meta_fusion_tag_id, str);
    }

    public final void setGameId(String str) {
        getDataNode().set(meta_game_id, str);
    }

    public final void setLiveStayLimit(Long l) {
        getDataNode().set(meta_live_stay_limit, l);
    }

    public RoomGameDataChannelConfig() {
        super(IRoomGameDataChannelConfig.class);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("fusion_tag_id", 1, c260390A2g, null);
        meta_fusion_tag_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("game_id", 2, c260390A2g, null);
        meta_game_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("live_stay_limit", 3, C0A2Z.LIZJ, null);
        meta_live_stay_limit = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomGameDataChannelConfig.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomGameDataChannelConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(RoomGameDataChannelConfig.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
