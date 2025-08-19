package com.bytedance.android.livesdkapi.depend.model.live.room;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.room.BizResp")
/* loaded from: classes51.dex */
public class BizResp {

    @SerializedName("actual_room_id")
    public long actualRoomId;

    @SerializedName("data")
    public byte[] data;

    @SerializedName("data_type")
    public String dataType;

    @SerializedName("err_detail")
    public BizErrInfo errorInfo;

    @SerializedName("is_success")
    public boolean isSuccess;

    @SerializedName("data_str")
    public String jsonData;

    @SerializedName("resp_type")
    public long respType;

    @SerializedName("wait_time_ms")
    public long waitTime;
}
