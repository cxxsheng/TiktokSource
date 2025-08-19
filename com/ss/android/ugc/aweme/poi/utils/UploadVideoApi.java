package com.ss.android.ugc.aweme.poi.utils;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Query;

/* loaded from: classes5.dex */
public interface UploadVideoApi {
    @FormUrlEncoded
    @POST("/aweme/v1/life/rate/upload/auth/")
    Observable<UploadVideoTokenResponse> getUploadVideoToken(@Field(Scene.SCENE_SERVICE) String str);

    @GET(" /aweme/v1/life/rate/video/meta/")
    Observable<LifeVideoResponse> getVideoDetail(@Query("video_id") String str);
}
