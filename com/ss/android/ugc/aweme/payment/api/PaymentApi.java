package com.ss.android.ugc.aweme.payment.api;

import X.C2124608Dx;
import X.C2318408vz;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes28.dex */
public interface PaymentApi {
    public static final C2318408vz LIZ = C2318408vz.LIZ;

    @FormUrlEncoded
    @POST("/entertainment/paid/privileges_query/")
    Observable<PrivilegeQueryResponse> getPrivileges(@Field("query_scene") String str, @Field("query_params") String str2, @Field("current_content_id") String str3, @Field("parent_content_id") String str4, @Field("current_spu_id") String str5, @Field("current_sku_id") String str6, @Field("biz_type") int i);

    @FormUrlEncoded
    @POST("/aweme/v1/multi/aweme/detail/")
    Observable<BatchDetailList> queryMultiAweme(@Field("aweme_ids") String str);

    @GET("aweme/v1/series/aweme/detail/")
    Observable<C2124608Dx> queryPaymentAwemeData(@Query("aweme_id") String str, @Query("aweme_detail_type") int i);
}
