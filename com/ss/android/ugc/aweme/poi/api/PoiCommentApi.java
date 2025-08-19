package com.ss.android.ugc.aweme.poi.api;

import X.C1494205mL;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.poi.bean.PoiCommentCommitResponse;
import com.ss.android.ugc.aweme.poi.bean.PoiCommentGetResponse;
import com.ss.android.ugc.aweme.poi.ugc.response.AnonymousStatusResponse;
import io.reactivex.Single;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes23.dex */
public interface PoiCommentApi {
    public static final C1494205mL LIZ = C1494205mL.LIZ;

    @POST("/aweme/v1/poi/tag/rate/delete/")
    Single<BaseResponse> deletePoiTagRate(@Query("rate_id") String str);

    @GET("/aweme/v1/poi/tag/rate/card/")
    Single<PoiCommentGetResponse> getCommentUrl(@Query("poi_id") String str, @Query("source_type") Integer num, @Query("source_id") String str2);

    @POST("/aweme/v1/poi/tag/rate/commit/")
    Single<PoiCommentCommitResponse> submitCommentUrl(@Query("poi_id") String str, @Query("source_type") Integer num, @Query("source_id") String str2, @Query("rate_grade") Integer num2, @Query("rate_tag_ids") String str3, @Query("rate_content") String str4, @Query("need_comment_coupon") int i);

    @POST("/aweme/v1/life/rate/update/anonymous_status/")
    Single<AnonymousStatusResponse> updateAnonymousStatus(@Query("rate_id") String str, @Query("user_id") String str2, @Query("nick_name") String str3, @Query("update_option") int i);
}
