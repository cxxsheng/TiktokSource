package com.ss.android.ugc.aweme.teen.commonfeed.actionapi;

import X.C1314940kDJ;
import X.C782770UgS;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenAwemeActionApi {
    public static final RetrofitApi LIZ;

    public interface RetrofitApi {
        @POST("/aweme/v1/minor/item/collect/")
        Observable<BaseResponse> collectAweme(@Query("aweme_id") String str, @Query("action_type") int i);

        @GET("/aweme/v1/minor/item/like/")
        Observable<BaseResponse> diggAweme(@Query("aweme_id") String str, @Query("type") int i, @Query("channel_id") int i2);

        @FormUrlEncoded
        @POST("/aweme/v1/commit/dislike/item/")
        Observable<BaseResponse> disLikeAweme(@Query("aweme_id") String str, @FieldMap Map<String, String> map);
    }

    static {
        C1314940kDJ c1314940kDJ = C1314940kDJ.LIZIZ;
        String API_URL_PREFIX = C782770UgS.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX, "API_URL_PREFIX");
        LIZ = (RetrofitApi) c1314940kDJ.create(API_URL_PREFIX).create(RetrofitApi.class);
    }
}
