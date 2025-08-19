package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.EcomData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class EcomData extends FlexModelBase<IEcomData> implements IEcomData {

    @SerializedName("instant_type")
    public int instantType;

    @SerializedName("room_cart_v2")
    public RoomCartV2 roomCartV2;

    @SerializedName("route_rule")
    public String routeRule;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IEcomData
    public IRoomCartV2 getRoomCartV2() {
        return this.roomCartV2;
    }

    public EcomData() {
        super(IEcomData.class);
    }
}
