package com.bytedance.android.shopping.anchorv4.data.api;

import X.C335110CyA;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.shopping.anchorv4.dto.AddCartResponse;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.IFindSameGoodsResponseWrapperDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.PicSearchGoodsResponseWrapperDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.ShopGuideInfoResponse;
import com.bytedance.android.shopping.anchorv4.productlist.dto.ProductListResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public interface AnchorV4Api {
    public static final C335110CyA LIZ = C335110CyA.LIZ;

    @FormUrlEncoded
    @POST("https://ec.snssdk.com/cart/cartAdd")
    Observable<AddCartResponse> addShopCartWithParams(@Query("ecom_page_type") String str, @FieldMap Map<String, String> map);

    @FormUrlEncoded
    @POST("https://ecom.snssdk.com/ecom/product/detail/product_list/")
    Observable<ProductListResponse> fetchProductList(@Field("author_id") String str, @Field("sec_author_id") String str2, @Field("room_id") String str3, @Field("promotion_id") String str4, @Field("product_id") String str5, @Field(Scene.SCENE_SERVICE) String str6, @Field("ecom_scene_id") String str7, @Field("entrance_info") String str8, @Field("v3_event_additions") String str9, @Field("extra_params") String str10);

    @FormUrlEncoded
    @POST("https://ecom.snssdk.com/aweme/v2/ecom/search/goods/similar/simple/")
    Observable<PicSearchGoodsResponseWrapperDTO> getPicSearchGoodsList(@Field("enter_from") String str, @Field("search_channel") String str2, @Field("search_source") String str3, @Field("product_id") String str4, @Field("shown_count") Integer num, @Field("product_name") String str5, @Field("image_uri") String str6);

    @GET("https://ecom.snssdk.com/aweme/v2/commerce/product/similar/entrance")
    Observable<IFindSameGoodsResponseWrapperDTO> getSameGoodsList(@Query("page_cursor") Long l, @Query("page_count") Long l2, @Query("scene_id") String str, @Query("block_name") String str2, @Query("scene_product_id") String str3, @Query("recommend_product_id") String str4);

    @GET("https://aweme.snssdk.com/ecom_member/facade_douyin/shop_guide/v1/get_shop_guide_info/")
    Observable<ShopGuideInfoResponse> getShopGuideId(@Query("caller") int i);

    @FormUrlEncoded
    @POST("https://growth.ecombdapi.com/fission/back_flow")
    Observable<CommerceBaseResponse> postFissionBackFlow(@Field("sec_activity_info") String str, @Field("business_scene_key") String str2);

    @FormUrlEncoded
    @POST
    Observable<PackResponseDTO> requestPack(@Url String str, @Field("schema_v2") String str2);

    @FormUrlEncoded
    @POST
    Observable<PackResponseDTO> requestPack(@Url String str, @Field("user_id") String str2, @Field("sec_user_id") String str3, @Field("author_id") String str4, @Field("author_open_id") String str5, @Field("sec_author_id") String str6, @Field("promotion_ids") List<String> list, @Field("item_id") String str7, @Field("enter_from") String str8, @Field("meta_param") String str9, @Field("width") Integer num, @Field("height") Integer num2, @Field("rank_id") String str10, @Field("internal_feed_ab") Integer num3, @Field("source_type") String str11, @Field("qianchuan_ab") String str12, @Field("use_new_price") Integer num4, @Field("cps_track") String str13, @Field("user_addr_id") String str14, @Field("marketing_channel") String str15, @Field("gps_on") Integer num5, @Field("product_id") String str16, @Field("creative_id") String str17, @Field("promotion_id") String str18, @Field("bff_type") int i, @Field("ui_params") String str19, @FieldMap Map<String, String> map, @FieldMap Map<String, String> map2, @Field("same_product_scene") Integer num6, @Field("is_preload_req") Boolean bool, @Field("slice_sdk_version") String str20, @Field("channel_id") String str21, @Field("channel_type") Integer num7, @Field("ecom_sdk_version") String str22, @Field("biz_campaign_type") String str23, @Field("ngroup_buy_token") String str24);

    @FormUrlEncoded
    @POST("https://olympus.bytedance.net/faas/services/invoke/olympus_ecomm/pdp_btm_events_manager")
    Observable<ProductListResponse> saveEventRelations(@Field("event_list") JSONObject jSONObject);
}
