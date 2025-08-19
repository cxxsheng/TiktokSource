package com.bytedance.android.shopping.feed.cardlist.framework.api;

import X.C0D2M;
import X.C342510DOc;
import com.bytedance.android.shopping.feed.cardlist.framework.model.InflowCardListResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes53.dex */
public interface InflowCardListApi {
    public static final C342510DOc LIZ = C342510DOc.LIZ;

    @Headers({"Content-Type: application/json"})
    @POST("/ecom/video/feedcard/list/feed/")
    Observable<InflowCardListResponse> fetchContentCardRecommendData(@Query("page_num") Integer num, @Query("cursor") Integer num2, @Query("filters") String str, @Query("ecom_sdk_version") Integer num3, @Query("ecom_appid") String str2, @QueryMap Map<String, String> map);

    @Headers({"Content-Type: application/json"})
    @POST("/ecom/video/inner/list/feed/")
    Observable<InflowCardListResponse> fetchRecommendData(@Body C0D2M c0d2m, @Query("ecom_scene_id") String str, @Query("enter_from") String str2, @Query("force_ids") String str3);
}
