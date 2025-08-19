package com.ss.android.ugc.aweme.favorites.api;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.flashmob.model.FlashMobCollectListResponse;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface FlashMobCollectListApi {
    @GET("/aweme/v1/flashmob/collect/list/")
    ListenableFuture<FlashMobCollectListResponse> getCollectList(@Query("cursor") long j, @Query("count") int i);
}
