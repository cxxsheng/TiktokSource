package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommoditySearchWordRegion implements Serializable {

    @SerializedName("region_name")
    public final String regionName;

    @SerializedName("search_word_list")
    public final List<SearchWord> searchWordList;

    public final CommoditySearchWordRegion copy(String str, List<SearchWord> list) {
        return new CommoditySearchWordRegion(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommoditySearchWordRegion)) {
            return false;
        }
        CommoditySearchWordRegion commoditySearchWordRegion = (CommoditySearchWordRegion) obj;
        return Intrinsics.areEqual(this.regionName, commoditySearchWordRegion.regionName) && Intrinsics.areEqual(this.searchWordList, commoditySearchWordRegion.searchWordList);
    }

    public int hashCode() {
        String str = this.regionName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<SearchWord> list = this.searchWordList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommoditySearchWordRegion(regionName=");
        sb.append(this.regionName);
        sb.append(", searchWordList=");
        sb.append(this.searchWordList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getRegionName() {
        return this.regionName;
    }

    public final List<SearchWord> getSearchWordList() {
        return this.searchWordList;
    }

    public CommoditySearchWordRegion() {
        this(null, null);
    }

    public CommoditySearchWordRegion(String str, List<SearchWord> list) {
        this.regionName = str;
        this.searchWordList = list;
    }
}
