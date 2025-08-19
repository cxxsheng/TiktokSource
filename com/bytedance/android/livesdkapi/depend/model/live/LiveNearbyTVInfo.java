package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.TVStation")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LiveNearbyTVInfo extends FlexModelBase<ILiveNearbyTVInfo> implements ILiveNearbyTVInfo {

    @SerializedName("is_idle")
    public boolean isIdle;

    @SerializedName("state_desc")
    public String statesDesc;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveNearbyTVInfo
    public String getStatesDesc() {
        return this.statesDesc;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILiveNearbyTVInfo
    public boolean isIsIdle() {
        return this.isIdle;
    }

    public LiveNearbyTVInfo() {
        super(ILiveNearbyTVInfo.class);
    }
}
