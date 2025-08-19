package com.ss.android.ugc.aweme.poi.rate.api;

import X.C20785616Ff;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.POST;

/* loaded from: classes38.dex */
public interface PoiCommentDiggApi {
    public static final C20785616Ff LIZ = C20785616Ff.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/poi/ugc_item/digg/")
    Observable<BaseResponse> diggUgcItem(@Field("item_id") long j, @Field("item_type") int i, @Field("digg_type") int i2, @Field("enter_from") String str, @Field("poi_id") String str2);

    @FormUrlEncoded
    @POST("/aweme/v1/poi/tag/rate/digg/")
    Observable<BaseResponse> ratePoi(@Field("rate_id") String str, @Field("digg_type") int i);
}
