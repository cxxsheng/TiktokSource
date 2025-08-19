package com.ss.android.ugc.aweme.publishcheck.publicationexamine;

import com.bytedance.retrofit2.http.Field;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;

/* loaded from: classes11.dex */
public interface PublicationExamineApi {
    @FormUrlEncoded
    @POST("/aweme/v3/product/detect/post/cancel/")
    Observable<BaseResponse> cancelExamine(@Field("token") String str);

    @FormUrlEncoded
    @POST("/aweme/v3/product/detect/post/check/")
    Observable<ExamineBeforePublishResult> checkAndUseExamineBeforePublish(@Field("item_type") int i);

    @GET("/aweme/v3/product/detect/info/")
    Observable<PublicationExamineConfig> getPublicationExamineConfig();
}
