package com.bytedance.android.shopping.feed.repository.api;

import X.C339730DDk;
import com.bytedance.android.shopping.feed.model.InflowGuessFeedResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes53.dex */
public interface GoodPriceApi {
    public static final C339730DDk LIZ = C339730DDk.LIZ;

    @FormUrlEncoded
    @POST("/ecom/video/get_good_products/")
    Observable<InflowGuessFeedResponse> getGoodPriceProducts(@Field("base_products") String str, @Field("is_star") boolean z, @Field("is_ads") boolean z2, @Field("enter_from") String str2, @Field("scene_list") String str3, @Field("item_id") String str4, @Field("current_scene") String str5, @Field("author_id") String str6);
}
