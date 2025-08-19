package com.ss.android.ugc.aweme.commerce.sdk.tagdetail.api;

import X.C104C;
import X.C20631515hW;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes38.dex */
public interface TagDetailApi {
    public static final C104C LIZ = C104C.LIZ;

    @GET("https://ecom.snssdk.com/ecom/video/tag_detail/product")
    Observable<C20631515hW> getHeadData(@Query("id") String str);

    @GET("https://search.amemv.com/aweme/v2/shop/search/aggregate/shopping/")
    Observable<TagDetailRelatedProductResponse> getRelatedProduct(@Query("count") int i, @Query("offset") int i2, @Query("query") String str, @Query("search_source") String str2, @Query("search_channel") String str3);

    @GET("https://search.amemv.com/aweme/v1/search/item/")
    Observable<TagDetailRelatedVideoResponse> getRelatedVideo(@Query("count") int i, @Query("offset") int i2, @Query("keyword") String str, @Query("search_source") String str2, @Query("search_channel") String str3);

    @FormUrlEncoded
    @POST("https://ecom.snssdk.com/aweme/v2/shop/want")
    Observable<TagDetailWillListResponse> tagWillList(@Field("aweme_id") String str, @Field("type") int i, @Field("meta_param") String str2, @Field("item_type") Integer num, @Field("item_id") String str3);
}
