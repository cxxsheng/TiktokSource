package com.bytedance.locallife.aweme.groupon.struct;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PoiHalfScreenFilterConfig {

    @SerializedName("biz_code_list")
    public List<String> bizCodeList;

    @SerializedName("poi_backend_type_prefix_list")
    public List<String> poiBackendTypePrefixList;

    @SerializedName("poi_id_list")
    public List<String> poiIdList;

    public final PoiHalfScreenFilterConfig copy(List<String> list, List<String> list2, List<String> list3) {
        return new PoiHalfScreenFilterConfig(list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiHalfScreenFilterConfig)) {
            return false;
        }
        PoiHalfScreenFilterConfig poiHalfScreenFilterConfig = (PoiHalfScreenFilterConfig) obj;
        return Intrinsics.areEqual(this.poiIdList, poiHalfScreenFilterConfig.poiIdList) && Intrinsics.areEqual(this.poiBackendTypePrefixList, poiHalfScreenFilterConfig.poiBackendTypePrefixList) && Intrinsics.areEqual(this.bizCodeList, poiHalfScreenFilterConfig.bizCodeList);
    }

    public int hashCode() {
        List<String> list = this.poiIdList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.poiBackendTypePrefixList;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.bizCodeList;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiHalfScreenFilterConfig(poiIdList=");
        sb.append(this.poiIdList);
        sb.append(", poiBackendTypePrefixList=");
        sb.append(this.poiBackendTypePrefixList);
        sb.append(", bizCodeList=");
        sb.append(this.bizCodeList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getBizCodeList() {
        return this.bizCodeList;
    }

    public final List<String> getPoiBackendTypePrefixList() {
        return this.poiBackendTypePrefixList;
    }

    public final List<String> getPoiIdList() {
        return this.poiIdList;
    }

    public PoiHalfScreenFilterConfig() {
        this(null, null, null);
    }

    public final void setBizCodeList(List<String> list) {
        this.bizCodeList = list;
    }

    public final void setPoiBackendTypePrefixList(List<String> list) {
        this.poiBackendTypePrefixList = list;
    }

    public final void setPoiIdList(List<String> list) {
        this.poiIdList = list;
    }

    public PoiHalfScreenFilterConfig(List<String> list, List<String> list2, List<String> list3) {
        this.poiIdList = list;
        this.poiBackendTypePrefixList = list2;
        this.bizCodeList = list3;
    }
}
