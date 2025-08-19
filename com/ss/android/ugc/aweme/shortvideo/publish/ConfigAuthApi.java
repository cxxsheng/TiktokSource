package com.ss.android.ugc.aweme.shortvideo.publish;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface ConfigAuthApi {
    @GET("/aweme/v1/publish/config/")
    Observable<PublishConfigModel> getConfigAuth(@Query("publish_video_id") String str, @Query("video_id_reuse_scene") String str2);
}
