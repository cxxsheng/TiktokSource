package com.bytedance.android.shopping.sku.inner.repo;

import X.C350140DhJ;
import X.C351420DjN;
import com.bytedance.android.shopping.sku.inner.repo.model.SkuYataAutoApplyCouponResponse;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes53.dex */
public interface SkuYataApi {
    public static final C351420DjN LIZ = C351420DjN.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v2/shop/coupon/apply/auto/")
    Observable<SkuYataAutoApplyCouponResponse> applyCouponAuto(@Field("product_id") String str, @Field("shop_id") String str2, @Field("price") long j, @Field("marketing_channel") String str3, @Field("author_id") String str4, @Field("sec_author_id") String str5, @Field("channel_id") String str6, @Field("channel_type") Integer num);

    @POST("aweme/v2/sku/yata/query")
    Observable<SsResponse<String>> getQuery(@Body C350140DhJ c350140DhJ);
}
