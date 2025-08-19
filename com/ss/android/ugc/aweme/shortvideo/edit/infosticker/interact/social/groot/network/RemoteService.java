package com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.social.groot.network;

import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface RemoteService {
    @POST("/media/api/pic/groot/check/")
    Observable<Object> checkCategory(@Query("creation_id") String str, @Query("pic_zip_uri") String str2, @Query("pic_video_uri") String str3, @Query("camera_direction") String str4);

    @GET("/media/api/pic/groot/list/")
    Observable<Object> getCategory(@Query("creation_id") String str, @Query("pic_zip_uri") String str2, @Query("pic_video_uri") String str3, @Query("camera_direction") String str4);
}
