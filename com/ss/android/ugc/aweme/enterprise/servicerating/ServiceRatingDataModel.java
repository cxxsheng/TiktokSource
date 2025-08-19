package com.ss.android.ugc.aweme.enterprise.servicerating;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ServiceRatingDataModel implements Serializable {

    @SerializedName("comment_list")
    public final List<ServiceRatingCommentInfo> commentList;

    @SerializedName("has_more")
    public final Boolean hasMore;

    @SerializedName("next_cursor")
    public final int nextCursor;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("total")
    public final int total;

    public final ServiceRatingDataModel copy(int i, int i2, Boolean bool, List<ServiceRatingCommentInfo> list, int i3) {
        return new ServiceRatingDataModel(i, i2, bool, list, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceRatingDataModel)) {
            return false;
        }
        ServiceRatingDataModel serviceRatingDataModel = (ServiceRatingDataModel) obj;
        return this.total == serviceRatingDataModel.total && this.nextCursor == serviceRatingDataModel.nextCursor && Intrinsics.areEqual(this.hasMore, serviceRatingDataModel.hasMore) && Intrinsics.areEqual(this.commentList, serviceRatingDataModel.commentList) && this.statusCode == serviceRatingDataModel.statusCode;
    }

    public int hashCode() {
        int i = ((this.total * 31) + this.nextCursor) * 31;
        Boolean bool = this.hasMore;
        int iHashCode = (i + (bool == null ? 0 : bool.hashCode())) * 31;
        List<ServiceRatingCommentInfo> list = this.commentList;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.statusCode;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceRatingDataModel(total=");
        sb.append(this.total);
        sb.append(", nextCursor=");
        sb.append(this.nextCursor);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", commentList=");
        sb.append(this.commentList);
        sb.append(", statusCode=");
        sb.append(this.statusCode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ServiceRatingCommentInfo> getCommentList() {
        return this.commentList;
    }

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final int getNextCursor() {
        return this.nextCursor;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final int getTotal() {
        return this.total;
    }

    public ServiceRatingDataModel() {
        this(0, 0, Boolean.FALSE, null, 0);
    }

    public ServiceRatingDataModel(int i, int i2, Boolean bool, List<ServiceRatingCommentInfo> list, int i3) {
        this.total = i;
        this.nextCursor = i2;
        this.hasMore = bool;
        this.commentList = list;
        this.statusCode = i3;
    }
}
