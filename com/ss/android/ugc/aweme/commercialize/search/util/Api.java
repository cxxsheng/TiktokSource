package com.ss.android.ugc.aweme.commercialize.search.util;

import X.C18ER;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes40.dex */
public interface Api {
    @FormUrlEncoded
    @POST("/reward/api/reward/coupon")
    Observable<C18ER> queryLotteryResult(@Field("token") String str, @Field("reqid") String str2, @Field("cid") String str3, @Field("ad_id") String str4, @Field("product_id") String str5, @Field("biz_tag") String str6, @Field("entrance_info") String str7);

    @FormUrlEncoded
    @POST("/reward/api/reward/coupon")
    Observable<C18ER> queryLotteryResultForSearch(@Field("token") String str, @Field("reqid") String str2, @Field("cid") String str3, @Field("ad_id") String str4, @Field("product_id") String str5, @Field("biz_tag") String str6, @Field("entrance_info") String str7, @Field("room_id") String str8);
}
