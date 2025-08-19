package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RecommendListResponse implements Serializable {

    @SerializedName("data_list")
    public final List<Cell> dataList;

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("next_cursor")
    public final String nextCursor;

    public final RecommendListResponse copy(List<Cell> list, String str, boolean z) {
        return new RecommendListResponse(list, str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecommendListResponse)) {
            return false;
        }
        RecommendListResponse recommendListResponse = (RecommendListResponse) obj;
        return Intrinsics.areEqual(this.dataList, recommendListResponse.dataList) && Intrinsics.areEqual(this.nextCursor, recommendListResponse.nextCursor) && this.hasMore == recommendListResponse.hasMore;
    }

    public int hashCode() {
        List<Cell> list = this.dataList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.nextCursor;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.hasMore ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendListResponse(dataList=");
        sb.append(this.dataList);
        sb.append(", nextCursor=");
        sb.append(this.nextCursor);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Cell> getDataList() {
        return this.dataList;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getNextCursor() {
        return this.nextCursor;
    }

    public RecommendListResponse() {
        this(null, null, false);
    }

    public RecommendListResponse(List<Cell> list, String str, boolean z) {
        this.dataList = list;
        this.nextCursor = str;
        this.hasMore = z;
    }
}
