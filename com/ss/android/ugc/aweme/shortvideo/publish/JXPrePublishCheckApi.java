package com.ss.android.ugc.aweme.shortvideo.publish;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface JXPrePublishCheckApi {
    @GET("/aweme/v1/select/preupload/cancel/")
    Observable<BaseResponse> cancelPrePublish(@Query("video_id") String str);

    @GET("/aweme/v1/select/preupload/end/")
    Observable<BaseResponse> completePrePublish(@Query("video_id") String str);
}
