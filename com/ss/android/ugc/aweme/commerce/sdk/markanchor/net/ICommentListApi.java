package com.ss.android.ugc.aweme.commerce.sdk.markanchor.net;

import X.C1047000dF9;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.model.SpuCommentsResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes18.dex */
public interface ICommentListApi {
    public static final C1047000dF9 LIZ = C1047000dF9.LIZ;

    @GET("/ecom/video/anchor/mark/homepage/preload/")
    Observable<String> queryMarkSpuHomePagePreload(@Query("spu_id") long j);

    @FormUrlEncoded
    @POST("/ecom/video/anchor/mark/comment/list/")
    Observable<SpuCommentsResponse> querySpuComments(@Field("spu_id") Long l, @Field("cursor") Long l2, @Field("count") Long l3, @Field("anchor_type") Long l4, @Field("select_aggregated_id") Long l5, @Field("valid_time") String str, @Field("pass_through") String str2, @Field("client_pass_through") String str3);
}
