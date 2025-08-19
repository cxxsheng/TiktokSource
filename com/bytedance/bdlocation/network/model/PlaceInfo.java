package com.bytedance.bdlocation.network.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes32.dex */
public class PlaceInfo {

    @SerializedName("ASCIName")
    public String asciName;

    @SerializedName("Code")
    public String code;

    @SerializedName("GeoNameID")
    public long geoNameID;

    @SerializedName("LocalID")
    public String localID;

    @SerializedName("MetropolitanCode")
    public String metropolitanCode;

    @SerializedName("Name")
    public String name;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlaceInfo{code='");
        sb.append(this.code);
        sb.append('\'');
        sb.append(", geoNameID=");
        sb.append(this.geoNameID);
        sb.append(", asciName='");
        sb.append(this.asciName);
        sb.append('\'');
        sb.append(", name='");
        sb.append(this.name);
        sb.append('\'');
        sb.append(", localID='");
        sb.append(this.localID);
        sb.append('\'');
        sb.append(", metropolitanCode='");
        sb.append(this.metropolitanCode);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
