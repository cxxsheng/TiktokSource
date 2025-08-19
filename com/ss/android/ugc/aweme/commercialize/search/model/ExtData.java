package com.ss.android.ugc.aweme.commercialize.search.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ExtData implements Serializable {

    @SerializedName("ext_json")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public final ExtJson extJson;

    @SerializedName("poi_latitude")
    public final Double poiLat;

    @SerializedName("poi_longitude")
    public final Double poiLng;

    @SerializedName("poi_name")
    public final String poiName;

    public final ExtData copy(String str, ExtJson extJson, Double d, Double d2) {
        return new ExtData(str, extJson, d, d2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtData)) {
            return false;
        }
        ExtData extData = (ExtData) obj;
        return Intrinsics.areEqual(this.poiName, extData.poiName) && Intrinsics.areEqual(this.extJson, extData.extJson) && Intrinsics.areEqual((Object) this.poiLng, (Object) extData.poiLng) && Intrinsics.areEqual((Object) this.poiLat, (Object) extData.poiLat);
    }

    public int hashCode() {
        String str = this.poiName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ExtJson extJson = this.extJson;
        int iHashCode2 = (iHashCode + (extJson == null ? 0 : extJson.hashCode())) * 31;
        Double d = this.poiLng;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.poiLat;
        return iHashCode3 + (d2 != null ? d2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtData(poiName=");
        sb.append(this.poiName);
        sb.append(", extJson=");
        sb.append(this.extJson);
        sb.append(", poiLng=");
        sb.append(this.poiLng);
        sb.append(", poiLat=");
        sb.append(this.poiLat);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ExtJson getExtJson() {
        return this.extJson;
    }

    public final Double getPoiLat() {
        return this.poiLat;
    }

    public final Double getPoiLng() {
        return this.poiLng;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public ExtData() {
        this(null, null, null, null);
    }

    public ExtData(String str, ExtJson extJson, Double d, Double d2) {
        this.poiName = str;
        this.extJson = extJson;
        this.poiLng = d;
        this.poiLat = d2;
    }
}
