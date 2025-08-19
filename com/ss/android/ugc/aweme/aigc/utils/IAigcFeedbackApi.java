package com.ss.android.ugc.aweme.aigc.utils;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes11.dex */
public interface IAigcFeedbackApi {
    @POST("/aweme/v1/ai/event/report/")
    Observable<BaseResponse> aigcUgcFusionFeedback(@Body AigcFeedBackInput aigcFeedBackInput);
}
