package com.bytedance.android.shopping.sku.outer.business.cart.repo;

import X.C349830Dgo;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;

/* loaded from: classes53.dex */
public interface SkuOuterAddToCartApi {
    public static final C349830Dgo LIZ = C349830Dgo.LIZ;

    @FormUrlEncoded
    @POST("https://ec.snssdk.com/cart/cartAdd")
    Observable<SsResponse<SkuOuterAddToCartResponse>> addShopCart(@Query("ecom_page_type") String str, @Field("campaign_id") String str2, @Field("product_id") String str3, @Field("origin_type") String str4, @Field("origin_id") String str5, @Field("combo_id") String str6, @Field("combo_num") String str7, @Field("spec_desc") String str8, @Field("device_id") String str9, @Field(MiPushMessage.KEY_EXTRA) String str10, @Field("author_id") String str11, @Field("sec_author_id") String str12, @Field("product_channel_id") String str13, @Field("product_channel_type") int i, @Field("bcm_chain") String str14, @Field("custom_property_list") String str15, @Field("sale_package_list") String str16);

    @FormUrlEncoded
    @POST("https://ec.snssdk.com/cart/cartAdd_new")
    Observable<SsResponse<String>> addShopCartNew(@Field("product_id") String str, @Field("combo_id") String str2, @Field("combo_num") String str3, @Field(MiPushMessage.KEY_EXTRA) String str4, @Field("product_channel_id") String str5, @Field("product_channel_type") int i, @Field("bcm_chain") String str6, @Field("custom_property_list") String str7, @Field("sale_package_list") String str8);
}
