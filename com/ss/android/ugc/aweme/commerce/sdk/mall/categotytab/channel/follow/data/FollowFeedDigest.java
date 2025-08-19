package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FollowFeedDigest {

    @SerializedName("need_fetch_next_recommend_feed")
    public final Boolean needFetchNextRecommendFeed;

    public final FollowFeedDigest copy(Boolean bool) {
        return new FollowFeedDigest(bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FollowFeedDigest) && Intrinsics.areEqual(this.needFetchNextRecommendFeed, ((FollowFeedDigest) obj).needFetchNextRecommendFeed);
    }

    public int hashCode() {
        Boolean bool = this.needFetchNextRecommendFeed;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowFeedDigest(needFetchNextRecommendFeed=");
        sb.append(this.needFetchNextRecommendFeed);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getNeedFetchNextRecommendFeed() {
        return this.needFetchNextRecommendFeed;
    }

    public FollowFeedDigest() {
        this(null);
    }

    public FollowFeedDigest(Boolean bool) {
        this.needFetchNextRecommendFeed = bool;
    }
}
