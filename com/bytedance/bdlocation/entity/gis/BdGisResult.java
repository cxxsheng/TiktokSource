package com.bytedance.bdlocation.entity.gis;

import com.bytedance.bdlocation.network.model.BaseResp;
import com.bytedance.bdlocation.network.model.LocationResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes41.dex */
public class BdGisResult {

    @SerializedName("BaseResp")
    public BaseResp baseResp;

    @SerializedName("IsDisputed")
    public boolean isDisputed;

    @SerializedName("location")
    public LocationResult location;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdGisResult{location=");
        sb.append(this.location);
        sb.append(", isDisputed=");
        sb.append(this.isDisputed);
        sb.append(", baseResp=");
        sb.append(this.baseResp);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
