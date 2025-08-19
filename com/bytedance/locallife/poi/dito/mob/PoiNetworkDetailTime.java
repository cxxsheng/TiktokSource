package com.bytedance.locallife.poi.dito.mob;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PoiNetworkDetailTime implements Serializable {

    @SerializedName("chunk_info_list")
    public List<ChunkInfo> chunkInfoList;

    @SerializedName("official_wait_to_return_time")
    public Long officialWaitToReturnTime;

    @SerializedName("request_start_time")
    public Long requestStartTime;

    @SerializedName("response_back_time")
    public Long responseBackTime;

    public final PoiNetworkDetailTime copy(Long l, Long l2, Long l3, List<ChunkInfo> list) {
        return new PoiNetworkDetailTime(l, l2, l3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiNetworkDetailTime)) {
            return false;
        }
        PoiNetworkDetailTime poiNetworkDetailTime = (PoiNetworkDetailTime) obj;
        return Intrinsics.areEqual(this.requestStartTime, poiNetworkDetailTime.requestStartTime) && Intrinsics.areEqual(this.responseBackTime, poiNetworkDetailTime.responseBackTime) && Intrinsics.areEqual(this.officialWaitToReturnTime, poiNetworkDetailTime.officialWaitToReturnTime) && Intrinsics.areEqual(this.chunkInfoList, poiNetworkDetailTime.chunkInfoList);
    }

    public int hashCode() {
        Long l = this.requestStartTime;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.responseBackTime;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.officialWaitToReturnTime;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        List<ChunkInfo> list = this.chunkInfoList;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiNetworkDetailTime(requestStartTime=");
        sb.append(this.requestStartTime);
        sb.append(", responseBackTime=");
        sb.append(this.responseBackTime);
        sb.append(", officialWaitToReturnTime=");
        sb.append(this.officialWaitToReturnTime);
        sb.append(", chunkInfoList=");
        sb.append(this.chunkInfoList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ChunkInfo> getChunkInfoList() {
        return this.chunkInfoList;
    }

    public final Long getOfficialWaitToReturnTime() {
        return this.officialWaitToReturnTime;
    }

    public final Long getRequestStartTime() {
        return this.requestStartTime;
    }

    public final Long getResponseBackTime() {
        return this.responseBackTime;
    }

    public PoiNetworkDetailTime() {
        this(null, null, null, null);
    }

    public final void setChunkInfoList(List<ChunkInfo> list) {
        this.chunkInfoList = list;
    }

    public final void setOfficialWaitToReturnTime(Long l) {
        this.officialWaitToReturnTime = l;
    }

    public final void setRequestStartTime(Long l) {
        this.requestStartTime = l;
    }

    public final void setResponseBackTime(Long l) {
        this.responseBackTime = l;
    }

    public PoiNetworkDetailTime(Long l, Long l2, Long l3, List<ChunkInfo> list) {
        this.requestStartTime = l;
        this.responseBackTime = l2;
        this.officialWaitToReturnTime = l3;
        this.chunkInfoList = list;
    }
}
