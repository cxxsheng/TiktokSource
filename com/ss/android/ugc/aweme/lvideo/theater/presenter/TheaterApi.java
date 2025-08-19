package com.ss.android.ugc.aweme.lvideo.theater.presenter;

import com.bytedance.retrofit2.Call;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.RecommendResp;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockListResp;
import io.reactivex.Single;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public interface TheaterApi {
    @POST("/aweme/v1/lvideo/collect/")
    Call<BaseResponse> collectLongVideo(@Query("album_id") String str, @Query("action") int i);

    @GET("/aweme/v1/long/video/entity")
    Single<BlockListResp> getAmon(@Query("entity_id") String str, @Query("id_type") int i, @Query("count") int i2, @Query("offset") int i3, @Query("theater_from") Integer num);

    @GET("/aweme/v1/long/video/feed")
    Single<RecommendResp> getRecommend(@Query("loop") int i, @Query("source") int i2);
}
