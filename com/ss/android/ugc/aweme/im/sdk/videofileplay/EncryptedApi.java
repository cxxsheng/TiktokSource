package com.ss.android.ugc.aweme.im.sdk.videofileplay;

import X.C963610b4e;
import bolts.Task;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.model.AudioUrlResponse;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.model.BatchVideoInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.model.VideoReqInfoList;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes17.dex */
public interface EncryptedApi {
    @GET("aweme/v1/im/message/audio_play_url/")
    Task<AudioUrlResponse> getEncryptAudioUrl(@Query(encoded = true, value = "tos_key") String str);

    @POST("/maya/story/batch_play_info/v1/")
    Task<BatchVideoInfoResponse> getVideoInfoByNewApi(@Body VideoReqInfoList videoReqInfoList);

    @GET("maya/story/video_play_url/")
    Task<C963610b4e> getVideoPlayUrl(@Query(encoded = true, value = "tos_key") String str);
}
