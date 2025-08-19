package com.ss.android.ugc.aweme.flashmob.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.trends.model.TrendCollectInfoStruct;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FlashMobCollectListResponse extends BaseResponse {

    @SerializedName("flash_mob_list")
    public final List<FlashMobInfoStruct> flashMobList;

    @SerializedName("has_more")
    public final Boolean hasMore;

    @SerializedName("next_cursor")
    public final Long nextCursor;

    @SerializedName("trends_collect_list")
    public final List<TrendCollectInfoStruct> trendsCollectList;

    public final FlashMobCollectListResponse copy(List<FlashMobInfoStruct> list, Long l, Boolean bool, List<TrendCollectInfoStruct> list2) {
        return new FlashMobCollectListResponse(list, l, bool, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlashMobCollectListResponse)) {
            return false;
        }
        FlashMobCollectListResponse flashMobCollectListResponse = (FlashMobCollectListResponse) obj;
        return Intrinsics.areEqual(this.flashMobList, flashMobCollectListResponse.flashMobList) && Intrinsics.areEqual(this.nextCursor, flashMobCollectListResponse.nextCursor) && Intrinsics.areEqual(this.hasMore, flashMobCollectListResponse.hasMore) && Intrinsics.areEqual(this.trendsCollectList, flashMobCollectListResponse.trendsCollectList);
    }

    public int hashCode() {
        List<FlashMobInfoStruct> list = this.flashMobList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Long l = this.nextCursor;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.hasMore;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<TrendCollectInfoStruct> list2 = this.trendsCollectList;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlashMobCollectListResponse(flashMobList=");
        sb.append(this.flashMobList);
        sb.append(", nextCursor=");
        sb.append(this.nextCursor);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", trendsCollectList=");
        sb.append(this.trendsCollectList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<FlashMobInfoStruct> getFlashMobList() {
        return this.flashMobList;
    }

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final Long getNextCursor() {
        return this.nextCursor;
    }

    public final List<TrendCollectInfoStruct> getTrendsCollectList() {
        return this.trendsCollectList;
    }

    public FlashMobCollectListResponse() {
        this(null, null, null, null);
    }

    public FlashMobCollectListResponse(List<FlashMobInfoStruct> list, Long l, Boolean bool, List<TrendCollectInfoStruct> list2) {
        this.flashMobList = list;
        this.nextCursor = l;
        this.hasMore = bool;
        this.trendsCollectList = list2;
    }
}
