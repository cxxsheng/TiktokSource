package com.ss.android.ugc.aweme.enterprise.servicerating;

import com.bytedance.retrofit2.http.Body;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public interface ServiceRatingApi {
    @GET("/aweme/v1/saiyan/service/comment/list/")
    Object getCommentInfo(@Query("aweme_id") String str, @Query("cursor") int i, @Query("count") int i2, @Query("service_page_id") String str2, @Query("sort") int i3, @Query("comment_entity_types") String str3, Continuation<? super ServiceRatingDataModel> continuation);

    @POST("/aweme/v1/saiyan/service/comment/action/")
    Object updateDiggStatus(@Body ServiceRatingDiggRequestBody serviceRatingDiggRequestBody, Continuation<? super Unit> continuation);
}
