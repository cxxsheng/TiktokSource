package com.bytedance.android.livesdk.rank;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.ranklist.RankListHourEnterResponse.ResponseData")
/* loaded from: classes51.dex */
public class RankEntranceResponse {

    @SerializedName("hour_enter_info")
    public RankEntranceInfo entranceData;

    public RankEntranceInfo getEntranceData() {
        return this.entranceData;
    }

    public void setEntranceData(RankEntranceInfo rankEntranceInfo) {
        this.entranceData = rankEntranceInfo;
    }
}
