package com.ss.android.ugc.aweme.shortvideo.publish;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes11.dex */
public interface PublishCheckApi {
    @FormUrlEncoded
    @POST("aweme/v1/post/assistant/post/task/")
    Observable<PublishCheckModel> checkPublish(@Field("video_id") String str, @Field("task_id") String str2, @Field("video_duration") float f);
}
