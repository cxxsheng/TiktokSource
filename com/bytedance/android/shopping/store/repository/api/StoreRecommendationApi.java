package com.bytedance.android.shopping.store.repository.api;

import com.bytedance.android.shopping.store.repository.dto.DymallRecommendInfoResponseDTO;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes7.dex */
public interface StoreRecommendationApi {
    @FormUrlEncoded
    @POST("/aweme/v1/store/recommend/mall")
    Observable<DymallRecommendInfoResponseDTO> getDymallOrGuessLikeCardRecommendInfoInStore(@Field("sec_shop_id") String str, @Field("pass_through_api") String str2, @Field("page_param") String str3, @Field("tab_visit_his") String str4, @Field("module_type") int i, @Query("click_products") String str5);
}
