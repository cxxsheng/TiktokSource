package com.ss.android.ugc.aweme.im.sdk.videofileplay;

import com.bytedance.retrofit2.http.Header;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes19.dex */
public interface NewEncryptedApi {
    @GET("im_communication/video/download")
    Observable<VideoDownResponse> getEncryptDownVideoUrl(@Query(encoded = true, value = "conversation_short_id") Long l, @Query(encoded = true, value = "server_message_id") Long l2, @Query(encoded = true, value = "inbox") Long l3);

    @GET("im_communication/video/model")
    Observable<ViewModelResponse> getEncryptVideoUrl(@Header("x-tt-request-tag") String str, @Query(encoded = true, value = "conversation_short_id") Long l, @Query(encoded = true, value = "server_message_id") Long l2);
}
