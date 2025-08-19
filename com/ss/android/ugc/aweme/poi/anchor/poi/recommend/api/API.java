package com.ss.android.ugc.aweme.poi.anchor.poi.recommend.api;

import X.C20979083q;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface API {
    @GET("/aweme/v1/life/video_api/frame_config/")
    Observable<C20979083q> getUploadConfig(@Query("uniq_create_id") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/life/video_api/send_video_frame/")
    Observable<BaseResponse> sendPoiFrameResult(@Field("uniq_create_id") String str, @Field("uri") String str2);
}
