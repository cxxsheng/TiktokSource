package com.bytedance.android.shopping.feed.repository.api;

import X.C0DIL;
import X.C340230DFi;
import com.bytedance.android.shopping.feed.model.CartNumResponse;
import com.bytedance.android.shopping.feed.model.InflowGuessFeedResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.google.gson.JsonObject;
import io.reactivex.Observable;

/* loaded from: classes53.dex */
public interface InnerGuessULikeApi {
    public static final C340230DFi LIZ = C340230DFi.LIZ;

    @GET("https://growth.ecombdapi.com/growth/user_lifecycle/newer_channel_card/product")
    Observable<C0DIL> fetchNewerChannelCardFeed(@Query("request_scene") String str, @Query("session_time") int i, @Query("first_category") int i2);

    @GET("https://aweme.snssdk.com/aweme/v2/commerce/favorite/feed")
    Observable<InflowGuessFeedResponse> fetchRecommendData(@Query("product_id") String str, @Query("count") int i, @Query("page_num") int i2, @Query("page_name") String str2, @Query("cursor") int i3, @Query("feedbacks") String str3, @Query("filters") String str4, @Query("enter_from") String str5, @Query("internal_feed_ab") int i4, @Query("meta_param") String str6, @Query("author_id") String str7, @Query("author_open_id") String str8, @Query("shop_id") String str9, @Query("item_id") String str10, @Query("pre_topics") String str11, @Query("video_page_source") String str12, @Query("show_internal_list_style") Integer num, @Query("same_product_scene") Integer num2, @Query("front_category_id") Long l, @Query("front_category_name") String str13, @Query("first_category_id") Long l2, @Query("first_category_name") String str14, @Query("agg_params") String str15, @Query("is_star") boolean z, @Query("is_ads") boolean z2, @Query("good_price_param") String str16);

    @Headers({"Content-Type: application/json"})
    @POST("/ecom/video/inner/feed")
    Observable<String> fetchRecommendDataV2(@Body JsonObject jsonObject);

    @GET("https://aweme.snssdk.com/aweme/v2/commerce/favorite/feed")
    Observable<InflowGuessFeedResponse> fetchResourceCard(@Query("product_id") String str, @Query("count") int i, @Query("page_num") int i2, @Query("page_name") String str2, @Query("cursor") int i3, @Query("feedbacks") String str3, @Query("filters") String str4, @Query("enter_from") String str5, @Query("internal_feed_ab") int i4, @Query("meta_param") String str6, @Query("author_id") String str7, @Query("author_open_id") String str8, @Query("shop_id") String str9, @Query("item_id") String str10, @Query("resource") int i5, @Query("pre_recommend") String str11, @Query("video_source_page") String str12, @Query("resource_scene") int i6, @Query("search_filter_query_ids") String str13, @Query("search_filter_pids") String str14);

    @GET("https://ec.ecombdapi.com/cart/cartNum_new")
    Observable<CartNumResponse> getCartNum();
}
