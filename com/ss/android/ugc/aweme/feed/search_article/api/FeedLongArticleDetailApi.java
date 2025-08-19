package com.ss.android.ugc.aweme.feed.search_article.api;

import X.C1226620hur;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes20.dex */
public interface FeedLongArticleDetailApi {
    public static final C1226620hur LIZ = C1226620hur.LIZ;

    @GET("/aweme/v1/aweme/detail/")
    Observable<ArticleDetailResponse> fetchArticleDetail(@Query("aweme_id") String str, @Query("offset") Integer num, @Query("count") Integer num2);
}
