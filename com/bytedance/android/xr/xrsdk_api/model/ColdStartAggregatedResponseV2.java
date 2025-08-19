package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ColdStartAggregatedResponseV2 {

    @SerializedName("voip_miss_call")
    public final ResultData<MissCallResponse> missCalls;

    @SerializedName("room_pull")
    public final ResultData<List<VoipInfoV2>> roomInfo;

    public final ColdStartAggregatedResponseV2 copy(ResultData<List<VoipInfoV2>> resultData, ResultData<MissCallResponse> resultData2) {
        return new ColdStartAggregatedResponseV2(resultData, resultData2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ColdStartAggregatedResponseV2)) {
            return false;
        }
        ColdStartAggregatedResponseV2 coldStartAggregatedResponseV2 = (ColdStartAggregatedResponseV2) obj;
        return Intrinsics.areEqual(this.roomInfo, coldStartAggregatedResponseV2.roomInfo) && Intrinsics.areEqual(this.missCalls, coldStartAggregatedResponseV2.missCalls);
    }

    public int hashCode() {
        ResultData<List<VoipInfoV2>> resultData = this.roomInfo;
        int iHashCode = (resultData == null ? 0 : resultData.hashCode()) * 31;
        ResultData<MissCallResponse> resultData2 = this.missCalls;
        return iHashCode + (resultData2 != null ? resultData2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColdStartAggregatedResponseV2(roomInfo=");
        sb.append(this.roomInfo);
        sb.append(", missCalls=");
        sb.append(this.missCalls);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ResultData<MissCallResponse> getMissCalls() {
        return this.missCalls;
    }

    public final ResultData<List<VoipInfoV2>> getRoomInfo() {
        return this.roomInfo;
    }

    public ColdStartAggregatedResponseV2() {
        this(null, null);
    }

    public ColdStartAggregatedResponseV2(ResultData<List<VoipInfoV2>> resultData, ResultData<MissCallResponse> resultData2) {
        this.roomInfo = resultData;
        this.missCalls = resultData2;
    }
}
