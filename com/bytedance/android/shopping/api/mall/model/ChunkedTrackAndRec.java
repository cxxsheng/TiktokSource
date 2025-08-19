package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.android.ec.hybrid.list.entity.dto.ECTrackDataDTO;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ChunkedTrackAndRec {

    @SerializedName("id")
    public final String id;

    @SerializedName("recommend_info")
    public final String recommendInfo;

    @SerializedName("track_data")
    public final ECTrackDataDTO trackData;

    public final ChunkedTrackAndRec copy(String str, String str2, ECTrackDataDTO eCTrackDataDTO) {
        return new ChunkedTrackAndRec(str, str2, eCTrackDataDTO);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChunkedTrackAndRec)) {
            return false;
        }
        ChunkedTrackAndRec chunkedTrackAndRec = (ChunkedTrackAndRec) obj;
        return Intrinsics.areEqual(this.id, chunkedTrackAndRec.id) && Intrinsics.areEqual(this.recommendInfo, chunkedTrackAndRec.recommendInfo) && Intrinsics.areEqual(this.trackData, chunkedTrackAndRec.trackData);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.recommendInfo;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ECTrackDataDTO eCTrackDataDTO = this.trackData;
        return iHashCode2 + (eCTrackDataDTO != null ? eCTrackDataDTO.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChunkedTrackAndRec(id=");
        sb.append(this.id);
        sb.append(", recommendInfo=");
        sb.append(this.recommendInfo);
        sb.append(", trackData=");
        sb.append(this.trackData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final String getRecommendInfo() {
        return this.recommendInfo;
    }

    public final ECTrackDataDTO getTrackData() {
        return this.trackData;
    }

    public ChunkedTrackAndRec() {
        this(null, null, null);
    }

    public ChunkedTrackAndRec(String str, String str2, ECTrackDataDTO eCTrackDataDTO) {
        this.id = str;
        this.recommendInfo = str2;
        this.trackData = eCTrackDataDTO;
    }
}
