package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.rate.model.PoiTagRateStruct;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LifeCardSimpleTagRateStruct implements Serializable {

    @SerializedName("impressions")
    public final List<Object> impressions;

    @SerializedName("recommend_tag")
    public final String recommendTag;

    @SerializedName("tag_rate_list")
    public final List<PoiTagRateStruct> tagRateList;

    @SerializedName("tag_rates_count")
    public final Long tagRatesCount;

    public final LifeCardSimpleTagRateStruct copy(Long l, String str, List<Object> list, List<PoiTagRateStruct> list2) {
        return new LifeCardSimpleTagRateStruct(l, str, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LifeCardSimpleTagRateStruct)) {
            return false;
        }
        LifeCardSimpleTagRateStruct lifeCardSimpleTagRateStruct = (LifeCardSimpleTagRateStruct) obj;
        return Intrinsics.areEqual(this.tagRatesCount, lifeCardSimpleTagRateStruct.tagRatesCount) && Intrinsics.areEqual(this.recommendTag, lifeCardSimpleTagRateStruct.recommendTag) && Intrinsics.areEqual(this.impressions, lifeCardSimpleTagRateStruct.impressions) && Intrinsics.areEqual(this.tagRateList, lifeCardSimpleTagRateStruct.tagRateList);
    }

    public int hashCode() {
        Long l = this.tagRatesCount;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.recommendTag;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<Object> list = this.impressions;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<PoiTagRateStruct> list2 = this.tagRateList;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeCardSimpleTagRateStruct(tagRatesCount=");
        sb.append(this.tagRatesCount);
        sb.append(", recommendTag=");
        sb.append(this.recommendTag);
        sb.append(", impressions=");
        sb.append(this.impressions);
        sb.append(", tagRateList=");
        sb.append(this.tagRateList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Object> getImpressions() {
        return this.impressions;
    }

    public final String getRecommendTag() {
        return this.recommendTag;
    }

    public final List<PoiTagRateStruct> getTagRateList() {
        return this.tagRateList;
    }

    public final Long getTagRatesCount() {
        return this.tagRatesCount;
    }

    public LifeCardSimpleTagRateStruct() {
        this(null, null, null, null);
    }

    public LifeCardSimpleTagRateStruct(Long l, String str, List<Object> list, List<PoiTagRateStruct> list2) {
        this.tagRatesCount = l;
        this.recommendTag = str;
        this.impressions = list;
        this.tagRateList = list2;
    }
}
