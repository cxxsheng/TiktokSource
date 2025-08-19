package com.ss.android.ugc.aweme.app.tea.track_sdk;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Flowable;
import java.util.Map;

/* loaded from: classes17.dex */
public interface EcomShowInfoUploadApi {
    @GET("https://report.snssdk.com/aweme/sdk/report")
    void requestWithComplete();

    @GET("https://report.snssdk.com/aweme/sdk/report")
    Flowable<BaseResponse> requestWithParams(@QueryMap(encode = true) Map<String, String> map, @Query("retry") int i);
}
