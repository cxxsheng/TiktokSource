package com.bytedance.bdlocation.network.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes41.dex */
public class BaseResp {

    @SerializedName("StatusCode")
    public int statusCode;

    @SerializedName("StatusMessage")
    public String statusMessage;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseResp{statusMessage='");
        sb.append(this.statusMessage);
        sb.append('\'');
        sb.append(", statusCode=");
        sb.append(this.statusCode);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
