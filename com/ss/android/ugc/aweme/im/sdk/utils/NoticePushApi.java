package com.ss.android.ugc.aweme.im.sdk.utils;

import bolts.Task;
import com.ss.android.ugc.aweme.im.sdk.model.NoticePushResponse;
import com.ss.android.ugc.aweme.im.service.Cacheable;
import retrofit2.http.GET;
import retrofit2.http.Header;

/* loaded from: classes31.dex */
public interface NoticePushApi {
    @Cacheable(cacheTime = 0)
    @GET("familiar/inapp_push/list/")
    Task<NoticePushResponse> fetchNoticePush(@Header("x-tt-request-tag") String str);
}
