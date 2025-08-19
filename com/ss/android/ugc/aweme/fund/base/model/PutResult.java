package com.ss.android.ugc.aweme.fund.base.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PutResult implements Serializable {

    @SerializedName("PlaceNo")
    public String placeNo;

    @SerializedName("ResourceResultMap")
    public Map<String, ? extends List<ResourceResult>> resourceResultMap;

    public final PutResult copy(String str, Map<String, ? extends List<ResourceResult>> map) {
        return new PutResult(str, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PutResult)) {
            return false;
        }
        PutResult putResult = (PutResult) obj;
        return Intrinsics.areEqual(this.placeNo, putResult.placeNo) && Intrinsics.areEqual(this.resourceResultMap, putResult.resourceResultMap);
    }

    public int hashCode() {
        String str = this.placeNo;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, ? extends List<ResourceResult>> map = this.resourceResultMap;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String getPlaceNo() {
        return this.placeNo;
    }

    public final Map<String, List<ResourceResult>> getResourceResultMap() {
        return this.resourceResultMap;
    }

    public PutResult() {
        this(null, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PutResult(placeNo=");
        sb.append(this.placeNo);
        sb.append(", resourceResultMap=");
        sb.append(this.resourceResultMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setPlaceNo(String str) {
        this.placeNo = str;
    }

    public final void setResourceResultMap(Map<String, ? extends List<ResourceResult>> map) {
        this.resourceResultMap = map;
    }

    public PutResult(String str, Map<String, ? extends List<ResourceResult>> map) {
        this.placeNo = str;
        this.resourceResultMap = map;
    }
}
