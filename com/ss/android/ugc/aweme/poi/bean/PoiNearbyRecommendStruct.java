package com.ss.android.ugc.aweme.poi.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PoiLynxStruct;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PoiNearbyRecommendStruct implements Serializable {

    @SerializedName("lynx_data")
    public final PoiLynxStruct lynxData;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    public final PoiNearbyRecommendStruct copy(int i, String str, PoiLynxStruct poiLynxStruct) {
        return new PoiNearbyRecommendStruct(i, str, poiLynxStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiNearbyRecommendStruct)) {
            return false;
        }
        PoiNearbyRecommendStruct poiNearbyRecommendStruct = (PoiNearbyRecommendStruct) obj;
        return this.statusCode == poiNearbyRecommendStruct.statusCode && Intrinsics.areEqual(this.statusMsg, poiNearbyRecommendStruct.statusMsg) && Intrinsics.areEqual(this.lynxData, poiNearbyRecommendStruct.lynxData);
    }

    public int hashCode() {
        int i = this.statusCode * 31;
        String str = this.statusMsg;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        PoiLynxStruct poiLynxStruct = this.lynxData;
        return iHashCode + (poiLynxStruct != null ? poiLynxStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiNearbyRecommendStruct(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", lynxData=");
        sb.append(this.lynxData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PoiLynxStruct getLynxData() {
        return this.lynxData;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public PoiNearbyRecommendStruct() {
        this(-1, "", null);
    }

    public PoiNearbyRecommendStruct(int i, String str, PoiLynxStruct poiLynxStruct) {
        this.statusCode = i;
        this.statusMsg = str;
        this.lynxData = poiLynxStruct;
    }
}
