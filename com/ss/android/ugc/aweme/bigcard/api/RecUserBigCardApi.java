package com.ss.android.ugc.aweme.bigcard.api;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;

/* loaded from: classes2.dex */
public interface RecUserBigCardApi {
    @GET("/aweme/v2/user/recommend/item/list/")
    Observable<RecUserAwemeResponse> fetchRecUserAweme(@Query("pack_uids") String str);

    @GET("/aweme/v2/user/recommend/item/list/")
    Observable<RecUserAwemeResponse> fetchRecUserAwemeWithQueryMap(@QueryMap Map<String, Object> map);

    @FormUrlEncoded
    @POST("/aweme/v1/social/card/feedback/")
    Observable<BaseResponse> reportFeedback(@Field("card_id") String str, @Field("action_type") int i, @Field("business_id") String str2, @Field(Scene.SCENE_SERVICE) int i2);

    @GET("/aweme/v2/user/recommend/report/rate/")
    Observable<BaseResponse> reportRate(@Query(Scene.SCENE_SERVICE) int i);
}
