package com.bytedance.android.shopping.store.repository.api;

import X.C0E4U;
import com.bytedance.android.shopping.store.repository.dto.StoreV3SearchResponseExpDTO;
import com.bytedance.android.shopping.store.repository.vo.SearchSuggestWordResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.coroutines.Continuation;

/* loaded from: classes53.dex */
public interface StoreSearchV3Api {
    public static final C0E4U LIZ = C0E4U.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v2/shop/search/aggregate/shopping/")
    Observable<StoreV3SearchResponseExpDTO> getSearchV3ProductList(@Field("cursor") long j, @Field("count") int i, @Field("query") String str, @Field("search_id") String str2, @Field("sec_shop_id") String str3, @Field("sort_params") String str4, @Field("enter_from") String str5, @Field("search_source") String str6, @Field("request_type") Integer num, @Field("search_channel") String str7, @Field("pass_through_api") String str8, @Field("bcm_chain") String str9);

    @GET("/api/suggest_words/")
    Object getSuggestWords(@Query("business_id") String str, @Query("penetrate_params") String str2, @Query("count") int i, Continuation<? super SearchSuggestWordResponse> continuation);
}
