package com.bytedance.android.shopping.anchorv4.dto;

import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ShopRecommendRevisionResponse implements Serializable {

    @SerializedName("feeds_other_req_params")
    public final Map<String, Object> feedsOtherReqParams;

    @SerializedName("has_more")
    public final Boolean hasMore;

    @SerializedName("slice_groups")
    public final List<ISlice> sliceGroups;

    public final ShopRecommendRevisionResponse copy(List<? extends ISlice> list, Boolean bool, Map<String, ? extends Object> map) {
        return new ShopRecommendRevisionResponse(list, bool, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShopRecommendRevisionResponse)) {
            return false;
        }
        ShopRecommendRevisionResponse shopRecommendRevisionResponse = (ShopRecommendRevisionResponse) obj;
        return Intrinsics.areEqual(this.sliceGroups, shopRecommendRevisionResponse.sliceGroups) && Intrinsics.areEqual(this.hasMore, shopRecommendRevisionResponse.hasMore) && Intrinsics.areEqual(this.feedsOtherReqParams, shopRecommendRevisionResponse.feedsOtherReqParams);
    }

    public int hashCode() {
        List<ISlice> list = this.sliceGroups;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.hasMore;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Map<String, Object> map = this.feedsOtherReqParams;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopRecommendRevisionResponse(sliceGroups=");
        sb.append(this.sliceGroups);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", feedsOtherReqParams=");
        sb.append(this.feedsOtherReqParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> getFeedsOtherReqParams() {
        return this.feedsOtherReqParams;
    }

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final List<ISlice> getSliceGroups() {
        return this.sliceGroups;
    }

    public ShopRecommendRevisionResponse() {
        this(null, Boolean.FALSE, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShopRecommendRevisionResponse(List<? extends ISlice> list, Boolean bool, Map<String, ? extends Object> map) {
        this.sliceGroups = list;
        this.hasMore = bool;
        this.feedsOtherReqParams = map;
    }
}
