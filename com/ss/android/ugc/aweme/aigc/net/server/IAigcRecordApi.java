package com.ss.android.ugc.aweme.aigc.net.server;

import X.C084C;
import X.C0GPD;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AIReportRecordViewedRequest;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public interface IAigcRecordApi {
    @GET("/aweme/v1/ai/mark/point/")
    Object getAIRecordTipInfo(Continuation<? super C0GPD> continuation);

    @POST("/aweme/v1/ai/impression/report/")
    Object reportRecordViewed(@Body AIReportRecordViewedRequest aIReportRecordViewedRequest, Continuation<? super C084C> continuation);
}
