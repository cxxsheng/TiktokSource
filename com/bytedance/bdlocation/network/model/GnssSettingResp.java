package com.bytedance.bdlocation.network.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class GnssSettingResp {

    @SerializedName("traceroute")
    public JsonObject traceroute;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GnssSettingResp{traceroute=");
        sb.append(this.traceroute);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
