package com.bytedance.android.shopping.order.api;

import X.C01OL;
import X.C0DY9;
import X.C407550Fri;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;

/* loaded from: classes38.dex */
public interface OrderApi {
    public static final C0DY9 LIZ = C0DY9.LIZ;

    @GET("/aweme/v2/shop/promotion/comment/getShareInfo/")
    Observable<C407550Fri> getShareInfo(@Query("order_id") Long l, @Query("product_id") Long l2, @Query(MiPushMessage.KEY_CONTENT) String str, @Query("rank_shop") Long l3, @Query("rank_logistic") Long l4, @Query("rank_good") Long l5);

    @FormUrlEncoded
    @POST("/aweme/v2/shop/promotion/comment/post/")
    Observable<C01OL> publishComment(@Field("user_id") Long l, @Field(Constants.APP_ID) Long l2, @Field("user_type") Long l3, @Field("anonymous") Long l4, @Field(MiPushMessage.KEY_CONTENT) String str, @Field("content_count") Long l5, @Field("order_id") Long l6, @Field("product_id") Long l7, @Field("rank_good") Long l8, @Field("rank_logistic") Long l9, @Field("rank_shop") Long l10, @Field("photos") String str2, @Field("videos") String str3, @Field("from_reason_select") Boolean bool);
}
