package com.ss.android.ugc.aweme.mate.apply;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.coroutines.Continuation;
import retrofit2.http.FormUrlEncoded;

/* loaded from: classes54.dex */
public interface IMateApplyApi {
    @FormUrlEncoded
    @POST("/aweme/v1/mate/reply/")
    Object commitMateReply(@Field("mate_apply_id") String str, @Field("reply_message") String str2, Continuation<? super BaseResponse> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/mate/apply/delete/")
    Object deleteMateApply(@Field("mate_apply_id") String str, Continuation<? super BaseResponse> continuation);

    @GET("/aweme/v1/mate/apply/list/")
    Object fetchMateApplyList(@Query("is_refresh") boolean z, @Query("max_timestamp") long j, @Query("min_timestamp") long j2, @Query("count") int i, Continuation<? super MateApplyListResponse> continuation);
}
