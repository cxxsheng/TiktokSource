package com.ss.android.ugc.aweme.similarvideo.api;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.similarvideo.model.HasSimilarVideoResult;
import com.ss.android.ugc.aweme.similarvideo.model.SimilarFeedResult;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface SimilarVideoSearchApi$RealApi {
    @POST("/aweme/v1/ug/similar/entry/")
    ListenableFuture<HasSimilarVideoResult> hasSimilarVideo(@Query("aweme_id") String str);

    @POST("/aweme/v1/ug/similar/feed/")
    ListenableFuture<SimilarFeedResult> searchSimilarVideoList(@Query("aweme_id") String str, @Query("offset") long j, @Query("count") int i);
}
