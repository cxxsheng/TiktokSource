package com.ss.android.ugc.aweme.feed.search_article.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FilterDetail;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ArticleDetailResponse extends BaseResponse {

    @SerializedName("aweme_detail")
    public final Aweme a;

    @SerializedName("filter_detail")
    public final FilterDetail b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ArticleDetailResponse)) {
            return false;
        }
        ArticleDetailResponse articleDetailResponse = (ArticleDetailResponse) obj;
        return Intrinsics.areEqual(this.a, articleDetailResponse.a) && Intrinsics.areEqual(this.b, articleDetailResponse.b);
    }

    public final int hashCode() {
        Aweme aweme = this.a;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        FilterDetail filterDetail = this.b;
        return iHashCode + (filterDetail != null ? filterDetail.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ArticleDetailResponse(aweme=");
        sb.append(this.a);
        sb.append(", filterDetail=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FilterDetail LJJLIIIJLJLI() {
        return this.b;
    }

    public final Aweme getAweme() {
        return this.a;
    }

    public ArticleDetailResponse() {
        this(null, null);
    }

    public ArticleDetailResponse(Aweme aweme, FilterDetail filterDetail) {
        this.a = aweme;
        this.b = filterDetail;
    }
}
