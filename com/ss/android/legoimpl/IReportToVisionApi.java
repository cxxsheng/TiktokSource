package com.ss.android.legoimpl;

import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes2.dex */
public interface IReportToVisionApi {
    @POST("/api/monitor/report/")
    ListenableFuture<BaseResponse> report(@Query("scenario") String str, @Body CIInstallInfoEvent cIInstallInfoEvent);
}
