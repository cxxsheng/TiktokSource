package com.bytedance.android.shopping.store.home.api;

import X.C2002907mC;
import X.C598430NSk;
import com.bytedance.android.ec.model.response.ECCurrentPromotion;
import com.bytedance.android.ec.store.repository.dto.StoreV2ProductListResponseDTO;
import com.bytedance.android.shopping.store.home.entity.ECFansClubResponse;
import com.bytedance.android.shopping.store.home.entity.ECShopBlockInfoDTO;
import com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock;
import com.bytedance.android.shopping.store.home.entity.ECStoreHomeActivityResponse;
import com.bytedance.android.shopping.store.home.entity.ECStoreHomeInfoResponse;
import com.bytedance.android.shopping.store.home.entity.ECStoreHomeTabResponseTabkit;
import com.bytedance.android.shopping.store.home.entity.ShopCommitIMResponse;
import com.bytedance.android.shopping.store.hybrid.entity.ECStorePreloadInfoResponse;
import com.bytedance.android.shopping.store.hybridproduct.dto.ECShopProductListBffResponseDTO;
import com.bytedance.android.shopping.store.hybridproduct.dto.ShopCouponResponseDTO;
import com.bytedance.android.shopping.store.hybridproduct.dto.SubscribeProductRes;
import com.bytedance.android.shopping.store.moments.dto.ECStoreMomentResponse;
import com.bytedance.android.shopping.store.moments.dto.ECStoreRefreshResponse;
import com.bytedance.android.shopping.store.repository.dto.StoreModuleDetailDTO;
import com.bytedance.android.shopping.store.repository.dto.StoreV3DeleteCommitDTO;
import com.bytedance.android.shopping.store.repository.dto.StoreV3FollowCommitDTO;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.scene.Scene;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public interface ECStoreApi {
    public static final C598430NSk LIZ = C598430NSk.LIZ;

    @POST("/shop/coupon/apply/")
    Observable<ShopCouponResponseDTO> applyCoupon(@Query("coupon_item_list") String str, @Query("coupon_biz_type_list") String str2, @Query("pass_through_api") String str3, @Query(Scene.SCENE_SERVICE) String str4);

    @FormUrlEncoded
    @POST("/aweme/v2/shop/follow/delete")
    Observable<StoreV3DeleteCommitDTO> deleteFollowCommit(@Field("sec_author_id") String str);

    @FormUrlEncoded
    @POST("/aweme/v2/shop/follow/commit")
    Observable<StoreV3FollowCommitDTO> doFollowCommit(@Field("sec_author_id") String str, @Field("gift_ids") String str2, @Field("gift_type") Integer num, @Field("pass_through_api") String str3);

    @GET("/sws/block/")
    Observable<ECShopBlockInfoDTO> getBlockInfo(@Query("block_code") String str, @Query("biz_param") String str2, @Query("pass_through_api") String str3, @Query("client_experiment_list") String str4, @QueryMap Map<String, String> map, @Query("client_params") String str5);

    @GET("{path}")
    Observable<String> getEntranceLocations(@Path(encode = false, value = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str);

    @GET("/ecom/fansclub/entrance/")
    Observable<ECFansClubResponse> getFansClubInfo(@Query("author_id") String str, @Query(Scene.SCENE_SERVICE) Integer num, @Query("need_switch") Boolean bool);

    @FormUrlEncoded
    @POST("/shop/home/activity/")
    Observable<ECStoreHomeActivityResponse> getHomeActivityByPost(@Field("sec_shop_id") String str, @FieldMap Map<String, String> map, @Field("pass_through_api") String str2, @Field("extra_schema") String str3, @Field("custom_ids") String str4, @Field("custom_id_type") Integer num, @Field(Scene.SCENE_SERVICE) String str5, @Field("client_experiment_list") String str6, @Field("pass_through_marketing_info") String str7, @Field("storage") String str8);

    @GET("{path}")
    Observable<ECShopHeadInfoBlock> getHomeBlock(@Path(encode = false, value = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str, @Query("biz_param") String str2, @Query("pass_through_api") String str3, @Query("client_experiment_list") String str4, @QueryMap Map<String, String> map, @Query("client_params") String str5, @Query("client_slice_templates") String str6);

    @FormUrlEncoded
    @POST("{path}")
    Observable<ECShopHeadInfoBlock> getHomeBlockByPost(@Path(encode = false, value = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str, @Field("biz_param") String str2, @Field("pass_through_api") String str3, @Field("client_experiment_list") String str4, @FieldMap Map<String, String> map, @Field("client_params") String str5, @Field("client_slice_templates") String str6);

    @GET("{path}")
    Observable<ECStoreHomeInfoResponse> getHomeInfo(@Path(encode = false, value = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str, @Query("sec_shop_id") String str2, @QueryMap Map<String, String> map, @Query("pass_through_api") String str3, @Query("ext_param") String str4, @Query("preload_request") int i, @Query("client_experiment_list") String str5);

    @GET("{path}")
    Observable<ECStoreHomeTabResponseTabkit> getHomeTabBFF(@Path(encode = false, value = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str, @Query("sec_shop_id") String str2, @Query("hit_bottom_tab_test") int i, @QueryMap Map<String, String> map, @QueryMap Map<String, String> map2, @Query("pass_through_api") String str3, @Query("search_params") String str4, @Query("hit_static_ui_change") Integer num, @Query("shuffle_product_ids") String str5, @Query("preload_request") int i2, @Query("client_experiment_list") String str6, @Query("local_decoration_channels") String str7, @Query("client_params") String str8, @Query("client_slice_templates") String str9);

    @FormUrlEncoded
    @POST("{path}")
    Observable<ECStoreHomeTabResponseTabkit> getHomeTabBFFByPost(@Path(encode = false, value = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str, @Field("sec_shop_id") String str2, @Field("hit_bottom_tab_test") int i, @FieldMap Map<String, String> map, @FieldMap Map<String, String> map2, @Field("pass_through_api") String str3, @Field("search_params") String str4, @Field("hit_static_ui_change") Integer num, @Field("shuffle_product_ids") String str5, @Field("preload_request") int i2, @Field("client_experiment_list") String str6, @Field("local_decoration_channels") String str7, @Field("client_params") String str8, @Field("client_slice_templates") String str9);

    @GET("/ecom/im/cardmsg")
    Observable<ShopCommitIMResponse> getImCardInfo(@Query("card_type") String str, @Query("biz_params") String str2);

    @GET("/shop/moments/")
    Observable<ECStoreMomentResponse> getMoments(@Query("sec_shop_id") String str, @Query("cursor") Long l, @Query("size") Integer num, @Query("search_params") String str2);

    @GET("/shop/preload/info/")
    Observable<ECStorePreloadInfoResponse> getPreloadInfo(@Query("sec_shop_id") String str, @Query("activate_tab_type") Integer num, @Query("pass_through_api") String str2, @Query("entrance_location") String str3, @Query("pre_store_source_page") String str4, @Query("pre_store_group_type") String str5, @Query("hit_bottom_tab_test") int i);

    @GET("/aweme/v1/store/product/list/")
    Observable<StoreV2ProductListResponseDTO> getProductList(@Query("sec_shop_id") String str, @QueryMap HashMap<String, Object> map, @Query("page_params") String str2, @Query("query_source") String str3, @Query("client_experiment_list") String str4);

    @GET("/aweme/v1/store/product/bff/")
    Observable<ECShopProductListBffResponseDTO> getProductListBFF(@Query("request_tab_type") int i, @Query("sec_shop_id") String str, @Query("filter_params") String str2, @Query("pagination_params") String str3, @Query("passthrough_api") String str4, @Query("client_state") String str5, @Query("unexposed_ids") String str6, @Query("click_products") String str7, @Query("hybrid_params") String str8, @Query("client_slice_templates") String str9, @Query("client_experiment_list") String str10);

    @FormUrlEncoded
    @POST("/aweme/v1/store/product/bff/")
    Observable<ECShopProductListBffResponseDTO> getProductListBFFByPost(@Field("request_tab_type") int i, @Field("sec_shop_id") String str, @Field("filter_params") String str2, @Field("pagination_params") String str3, @Field("passthrough_api") String str4, @Field("client_state") String str5, @Field("unexposed_ids") String str6, @Field("click_products") String str7, @Field("hybrid_params") String str8, @Field("client_slice_templates") String str9, @Field("client_experiment_list") String str10);

    @FormUrlEncoded
    @POST("/aweme/v1/store/product/list/")
    Observable<StoreV2ProductListResponseDTO> getProductListByPost(@Field("sec_shop_id") String str, @FieldMap HashMap<String, Object> map, @Field("page_params") String str2, @Field("query_source") String str3, @Field("client_experiment_list") String str4);

    @GET("/aweme/v1/store/product/list/")
    Observable<StoreV2ProductListResponseDTO> getProductListSearchExp(@Query("sec_shop_id") String str, @Query("material_id") String str2, @Query("goods_type") Long l, @Query("sort_type") Long l2, @Query("sort") Integer num, @Query("key_word") String str3, @Query("cursor") Long l3, @Query("size") long j, @Query("tmp_id") String str4, @Query("token") String str5, @Query("entrances") String str6, @Query("pass_through_api") String str7, @Query("custom_ids") String str8, @Query("custom_id_type") Integer num2, @Query("filter_product_ids") String str9);

    @FormUrlEncoded
    @GET("/aweme/v1/store/product/list/")
    Observable<StoreV2ProductListResponseDTO> getProductListSearchExpByPost(@Field("sec_shop_id") String str, @Field("material_id") String str2, @Field("goods_type") Long l, @Field("sort_type") Long l2, @Field("sort") Integer num, @Field("key_word") String str3, @Field("cursor") Long l3, @Field("size") long j, @Field("tmp_id") String str4, @Field("token") String str5, @Field("entrances") String str6, @Field("pass_through_api") String str7, @Field("custom_ids") String str8, @Field("custom_id_type") Integer num2, @Field("filter_product_ids") String str9);

    @GET("/shop/preload/frame/info/")
    Observable<ECStorePreloadInfoResponse> getShopPreloadFrameInfo(@Query("sec_shop_id") String str, @Query("pass_through_api") String str2, @Query("client_experiment_list") String str3);

    @GET("/aweme/v1/store/module/detail/")
    Observable<StoreModuleDetailDTO> getStoreModuleDetail(@Query("sec_shop_id") String str, @Query("pass_through_api") String str2);

    @GET("{path}")
    Observable<ECCurrentPromotion> getStorePopData(@Path(encode = false, value = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str, @Query("author_id") long j, @Query("sec_author_id") String str2, @Query("live_scene_id") int i, @Query("entrance_info") String str3, @Query("room_id") String str4);

    @POST("/shop/home/activity/")
    Observable<ECStoreHomeActivityResponse> postHomeActivity(@Query("sec_shop_id") String str, @QueryMap Map<String, String> map, @Query("pass_through_api") String str2, @Query("extra_schema") String str3, @Query("custom_ids") String str4, @Query("custom_id_type") Integer num, @Query(Scene.SCENE_SERVICE) String str5, @Query("client_experiment_list") String str6, @Query("pass_through_marketing_info") String str7, @Query("storage") String str8);

    @POST("/shop/refresh/")
    Observable<ECStoreRefreshResponse> refreshTab(@Query("sec_shop_id") String str, @Query(Scene.SCENE_SERVICE) String str2, @Query("pass_through_api") String str3);

    @POST("/aweme/v2/shop/appointment/create/")
    Observable<SubscribeProductRes> subscribeProduct(@Query("shop_id") String str, @Body C2002907mC c2002907mC, @Query("source") String str2, @Query("appointment_id") String str3, @Query("pass_through_api") String str4);
}
