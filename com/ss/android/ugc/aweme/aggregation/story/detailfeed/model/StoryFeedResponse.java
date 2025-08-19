package com.ss.android.ugc.aweme.aggregation.story.detailfeed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class StoryFeedResponse extends BaseResponse {

    @SerializedName("data")
    public List<Aweme> a;

    @SerializedName("has_more")
    public final Boolean b;

    @SerializedName("max_timestamp")
    public final Long c;

    @SerializedName("min_timestamp")
    public final Long d;

    @SerializedName("level")
    public final Integer e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoryFeedResponse)) {
            return false;
        }
        StoryFeedResponse storyFeedResponse = (StoryFeedResponse) obj;
        return Intrinsics.areEqual(this.a, storyFeedResponse.a) && Intrinsics.areEqual(this.b, storyFeedResponse.b) && Intrinsics.areEqual(this.c, storyFeedResponse.c) && Intrinsics.areEqual(this.d, storyFeedResponse.d) && Intrinsics.areEqual(this.e, storyFeedResponse.e);
    }

    public final int hashCode() {
        List<Aweme> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.c;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.d;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.e;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryFeedResponse(data=");
        sb.append(this.a);
        sb.append(", hasMore=");
        sb.append(this.b);
        sb.append(", maxTimestamp=");
        sb.append(this.c);
        sb.append(", minTimestamp=");
        sb.append(this.d);
        sb.append(", level=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LJJLIIIJLJLI() {
        return this.e;
    }

    public final Long LJJLIIIJLLLLLLLZ() {
        return this.d;
    }

    public final List<Aweme> getData() {
        return this.a;
    }

    public final Boolean getHasMore() {
        return this.b;
    }

    public StoryFeedResponse() {
        this(null, Boolean.FALSE, 0L, 0L, 0);
    }

    public StoryFeedResponse(List<Aweme> list, Boolean bool, Long l, Long l2, Integer num) {
        this.a = list;
        this.b = bool;
        this.c = l;
        this.d = l2;
        this.e = num;
    }
}
