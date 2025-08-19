package com.bytedance.android.shopping.searchsimilar.api;

import X.C336840D2h;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.shopping.searchsimilar.model.QuerySimilarProductGuideResponse;
import com.bytedance.android.shopping.searchsimilar.model.SimilarProductResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes53.dex */
public interface SimilarProductApi {
    public static final C336840D2h LIZ = C336840D2h.LIZ;

    @GET("https://ecom.snssdk.com/ecom/video/similar_product/feed")
    Observable<SimilarProductResponse> fetchSimilarProductData(@Query("aweme_id") String str, @Query("product_frame_id") String str2, @Query("cursor") int i, @Query("count") int i2, @Query("penetrate_data") String str3, @Query("sort_rule") String str4, @Query("feedback") String str5, @Query("filters") String str6);

    @GET("https://ecom.snssdk.com/ecom/video/similar_product/query_toast")
    Observable<QuerySimilarProductGuideResponse> queryShowSimilarProductGuide();

    @POST("https://ecom.snssdk.com/ecom/video/similar_product/update_toast")
    Observable<CommerceBaseResponse> updateShowSimilarProductGuide();
}
