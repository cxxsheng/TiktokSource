package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ColdStartAggregatedResponse {

    @SerializedName("voip_miss_call")
    public final ResultData<MissCallResponse> missCalls;

    @SerializedName("room_pull")
    public final ResultData<PullRoomResponse> roomInfo;

    @SerializedName("user_setting")
    public final ResultData<XrPullUserSettingData> userSettings;

    public final ColdStartAggregatedResponse copy(ResultData<PullRoomResponse> resultData, ResultData<MissCallResponse> resultData2, ResultData<XrPullUserSettingData> resultData3) {
        return new ColdStartAggregatedResponse(resultData, resultData2, resultData3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ColdStartAggregatedResponse)) {
            return false;
        }
        ColdStartAggregatedResponse coldStartAggregatedResponse = (ColdStartAggregatedResponse) obj;
        return Intrinsics.areEqual(this.roomInfo, coldStartAggregatedResponse.roomInfo) && Intrinsics.areEqual(this.missCalls, coldStartAggregatedResponse.missCalls) && Intrinsics.areEqual(this.userSettings, coldStartAggregatedResponse.userSettings);
    }

    public int hashCode() {
        ResultData<PullRoomResponse> resultData = this.roomInfo;
        int iHashCode = (resultData == null ? 0 : resultData.hashCode()) * 31;
        ResultData<MissCallResponse> resultData2 = this.missCalls;
        int iHashCode2 = (iHashCode + (resultData2 == null ? 0 : resultData2.hashCode())) * 31;
        ResultData<XrPullUserSettingData> resultData3 = this.userSettings;
        return iHashCode2 + (resultData3 != null ? resultData3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColdStartAggregatedResponse(roomInfo=");
        sb.append(this.roomInfo);
        sb.append(", missCalls=");
        sb.append(this.missCalls);
        sb.append(", userSettings=");
        sb.append(this.userSettings);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ResultData<MissCallResponse> getMissCalls() {
        return this.missCalls;
    }

    public final ResultData<PullRoomResponse> getRoomInfo() {
        return this.roomInfo;
    }

    public final ResultData<XrPullUserSettingData> getUserSettings() {
        return this.userSettings;
    }

    public ColdStartAggregatedResponse() {
        this(null, null, null);
    }

    public ColdStartAggregatedResponse(ResultData<PullRoomResponse> resultData, ResultData<MissCallResponse> resultData2, ResultData<XrPullUserSettingData> resultData3) {
        this.roomInfo = resultData;
        this.missCalls = resultData2;
        this.userSettings = resultData3;
    }
}
