package com.ss.android.ugc.aweme.basic.bubbleState;

import io.reactivex.Maybe;
import retrofit2.http.GET;
import retrofit2.http.Header;

/* loaded from: classes13.dex */
public interface NearbyBubbleApi {
    @GET("/aweme/v1/social/heartbeat/")
    Maybe<Object> heartBeat(@Header("x-tt-request-tag") String str);
}
