package com.bytedance.android.livesdkapi.depend.model.live.roomchannel;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.RtcExtInfo")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class RoomChannelRtcExtInfo extends FlexModelBase<IRoomChannelRtcExtInfo> implements IRoomChannelRtcExtInfo {

    @SerializedName("link_mic_id_str")
    public String linkMicIdStr;

    @SerializedName("live_core_exr_info")
    public String liveCoreExrInfo;

    @SerializedName("public_stream_id")
    public String publicStreamId;

    @SerializedName("rtc_ext_info")
    public String rtcExtInfo;

    @SerializedName("rtc_strategy")
    public String rtcStrategy;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.roomchannel.IRoomChannelRtcExtInfo
    public String getLinkMicIdStr() {
        return this.linkMicIdStr;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.roomchannel.IRoomChannelRtcExtInfo
    public String getLiveCoreExrInfo() {
        return this.liveCoreExrInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.roomchannel.IRoomChannelRtcExtInfo
    public String getPublicStreamId() {
        return this.publicStreamId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.roomchannel.IRoomChannelRtcExtInfo
    public String getRtcExtInfo() {
        return this.rtcExtInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.roomchannel.IRoomChannelRtcExtInfo
    public String getRtcStrategy() {
        return this.rtcStrategy;
    }

    public RoomChannelRtcExtInfo() {
        super(IRoomChannelRtcExtInfo.class);
    }
}
