package com.bytedance.android.shopping.anchorv3.repository.api;

import X.C335100Cy9;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.shopping.anchorv3.repository.dto.AppointmentResponse;
import com.bytedance.android.shopping.anchorv3.repository.dto.DepositPresaleAppointResponse;
import com.bytedance.android.shopping.anchorv3.repository.dto.GroupInfoResponse;
import com.bytedance.android.shopping.anchorv3.repository.dto.PreviewLikeListResponse;
import com.bytedance.android.shopping.anchorv3.repository.dto.PreviewWillListResponse;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionAutoApplyCouponResponse;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionPackResponse;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionProductDetailResponse;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionRecommendResponse;
import com.bytedance.android.shopping.anchorv3.repository.dto.SearchSuggestWordResponse;
import com.bytedance.android.shopping.anchorv4.dto.business.ShopGuideInfoResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;

/* loaded from: classes53.dex */
public interface AnchorV3Api {
    public static final C335100Cy9 LIZ = C335100Cy9.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v2/shop/coupon/apply/auto/")
    Observable<PromotionAutoApplyCouponResponse> applyCouponAuto(@Field("product_id") String str, @Field("shop_id") String str2, @Field("price") long j, @Field("marketing_channel") String str3, @Field("author_id") String str4, @Field("sec_author_id") String str5, @Field("channel_id") String str6, @Field("channel_type") Integer num);

    @GET("/aweme/v1/promotion/appoint/")
    Observable<AppointmentResponse> appointPromotion(@Query("promotion_id") String str, @Query("product_id") String str2, @Query("aweme_id") String str3, @Query("kol_id") String str4, @Query("sec_kol_id") String str5, @Query("author_open_id") String str6, @Query("user_open_id") String str7, @Query("op_type") int i, @Query("meta_param") String str8);

    @GET("/aweme/v1/promotion/appoint/")
    Observable<AppointmentResponse> appointPromotionWithParams(@Query("user_open_id") String str, @QueryMap Map<String, String> map);

    @FormUrlEncoded
    @POST("https://lianmengapi.snssdk.com/live/campaign/deposit/reservation/")
    Observable<CommerceBaseResponse> depositPresaleAppointPromotion(@Field("room_id") String str, @Field("author_id") String str2, @Field("product_id") String str3, @Field("enter_from") String str4, @Field("promotion_id") String str5);

    @FormUrlEncoded
    @POST("https://lianmengapi.snssdk.com/live/campaign/deposit/reservation/")
    Observable<DepositPresaleAppointResponse> depositPresaleAppointWithParams(@FieldMap Map<String, String> map);

    @GET("/aweme/v2/shop/promotion/group/")
    Observable<GroupInfoResponse> getGroupInfo(@Query("item_id") String str, @Query("sec_author_id") String str2, @Query("promotion_id") String str3, @Query("meta_param") String str4, @Query("enter_from") String str5);

    @FormUrlEncoded
    @POST("/aweme/v2/shop/promotion/pack/detail/")
    Observable<PromotionProductDetailResponse> getPromotionDetail(@Field("promotion_id") String str, @Field("enter_from") String str2, @Field("meta_param") String str3, @FieldMap Map<String, String> map, @Field("tag_guarantee_header") String str4, @Field("pdp_new_edition") Integer num, @Field("is_short_screen") int i, @Field("channel_id") String str5, @Field("channel_type") Integer num2);

    @GET("https://tsearch.snssdk.com/api/suggest_words/")
    Observable<SearchSuggestWordResponse> getSearchSuggestWords(@Query("business_id") String str, @Query("pd") String str2, @Query("category_name") String str3, @Query("words_source") String str4, @Query("from_group_id") String str5, @Query("penetrate_params") String str6);

    @GET("https://aweme.snssdk.com/ecom_member/facade_douyin/shop_guide/v1/get_shop_guide_info/")
    Observable<ShopGuideInfoResponse> getShopGuideIdAnchorV3(@Query("caller") int i);

    @FormUrlEncoded
    @POST("/aweme/v2/shop/promotion/pack/")
    Observable<PromotionPackResponse> getShopPromotion(@Field("user_id") String str, @Field("user_open_id") String str2, @Field("sec_user_id") String str3, @Field("promotion_ids") List<String> list, @Field("item_id") String str4, @Field("sec_author_id") String str5, @Field("enter_from") String str6, @Field("meta_param") String str7, @Field("author_id") String str8, @Field("author_open_id") String str9, @Field("width") Integer num, @Field("height") Integer num2, @Field("rank_id") String str10, @Field("internal_feed_ab") Integer num3, @Field("source_type") String str11, @Field("qianchuan_ab") String str12, @Field("use_new_price") Integer num4, @Field("cps_track") String str13, @Field("user_addr_id") String str14, @Field("marketing_channel") String str15, @Field("gps_on") Integer num5, @Field("product_id") String str16, @Field("creative_id") String str17, @Field("promotion_id") String str18, @Field("inflow_meta_param") String str19, @FieldMap Map<String, String> map, @Field("video_page_source") String str20, @Field("same_product_scene") Integer num6, @Field("is_preload_req") Boolean bool);

    @FormUrlEncoded
    @POST("/aweme/v2/shop/promotion/pack/inner/")
    Observable<PromotionPackResponse> getShopPromotionInner(@Field("user_id") String str, @Field("user_open_id") String str2, @Field("sec_user_id") String str3, @Field("promotion_ids") List<String> list, @Field("item_id") String str4, @Field("sec_author_id") String str5, @Field("enter_from") String str6, @Field("meta_param") String str7, @Field("author_id") String str8, @Field("author_open_id") String str9, @Field("width") Integer num, @Field("height") Integer num2, @Field("rank_id") String str10, @Field("internal_feed_ab") Integer num3, @Field("source_type") String str11, @Field("qianchuan_ab") String str12, @Field("use_new_price") Integer num4, @Field("cps_track") String str13, @Field("user_addr_id") String str14, @Field("marketing_channel") String str15, @Field("gps_on") Integer num5, @Field("product_id") String str16, @Field("creative_id") String str17, @Field("promotion_id") String str18, @Field("inflow_meta_param") String str19, @FieldMap Map<String, String> map, @Field("video_page_source") String str20, @Field("same_product_scene") Integer num6);

    @FormUrlEncoded
    @POST("/aweme/v2/shop/promotion/recommend/")
    Observable<PromotionRecommendResponse> getShopPromotionRecommend(@Field("according_product_id") String str, @Field("source") String str2, @Field("type") String str3, @Field("room_id") String str4, @Field("video_id") String str5, @FieldMap Map<String, String> map);

    @GET("https://report.snssdk.com/aweme/track/report")
    Observable<CommerceBaseResponse> reportTrackParams(@Query("product_id") String str, @Query("cps_track") String str2, @Query("report_type") int i);

    @FormUrlEncoded
    @POST("https://ecom.snssdk.com/aweme/v2/shop/like")
    Observable<PreviewLikeListResponse> shopLikeList(@Field("target_id") String str, @Field(Scene.SCENE_SERVICE) int i, @Field("action") int i2, @Field("item_type") int i3, @Field("commission_info") String str2);

    @POST("https://ecom.snssdk.com/aweme/v2/shop/want")
    Observable<PreviewWillListResponse> shopWillList(@Query("aweme_id") String str, @Query("promotion_id") String str2, @Query("product_id") String str3, @Query("author_id") String str4, @Query("sec_author_id") String str5, @Query("type") int i, @Query("meta_param") String str6, @Query("item_type") Integer num, @Query("item_id") String str7, @Query("page_source") String str8, @Query("extra_info") String str9);
}
