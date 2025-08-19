package com.bytedance.ies.ugc.aweme.interest.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ActivityInnerVideoResponse extends BaseResponse implements Serializable {

    @SerializedName("aweme_list")
    public final List<Aweme> awemeList;

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("offset")
    public final long offset;

    public final ActivityInnerVideoResponse copy(List<? extends Aweme> list, boolean z, long j) {
        return new ActivityInnerVideoResponse(list, z, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityInnerVideoResponse)) {
            return false;
        }
        ActivityInnerVideoResponse activityInnerVideoResponse = (ActivityInnerVideoResponse) obj;
        return Intrinsics.areEqual(this.awemeList, activityInnerVideoResponse.awemeList) && this.hasMore == activityInnerVideoResponse.hasMore && this.offset == activityInnerVideoResponse.offset;
    }

    public int hashCode() {
        List<Aweme> list = this.awemeList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        int i = this.hasMore ? 1231 : 1237;
        long j = this.offset;
        return ((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)));
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityInnerVideoResponse(awemeList=");
        sb.append(this.awemeList);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final long getOffset() {
        return this.offset;
    }

    public ActivityInnerVideoResponse() {
        this(CollectionsKt__CollectionsKt.emptyList(), false, 0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActivityInnerVideoResponse(List<? extends Aweme> list, boolean z, long j) {
        this.awemeList = list;
        this.hasMore = z;
        this.offset = j;
    }
}
