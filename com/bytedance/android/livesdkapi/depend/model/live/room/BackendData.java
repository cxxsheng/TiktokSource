package com.bytedance.android.livesdkapi.depend.model.live.room;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@ProtoMessage("webcast.api.room.EnterRoomBackendResponse.BackendData")
/* loaded from: classes16.dex */
public class BackendData {

    @SerializedName("biz_resp")
    public Map<String, BizResp> bizResp;
    public boolean isApiAllFailure;
    public long localBackendResponseTimeStamp;
    public String logId;
    public long now;
    public int requestType;
    public long roomId;
    public String traceId;
}
